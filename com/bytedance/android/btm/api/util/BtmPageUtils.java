package com.bytedance.android.btm.api.util;

import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmPageClass;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BtmPageUtils {
    public static final BtmPageUtils INSTANCE = new BtmPageUtils();
    public static final ConcurrentHashMap<Class<?>, BtmPage> annotationMap = new ConcurrentHashMap<>();

    public final boolean isPage(Object obj) {
        if (getPageProp(obj) != null) {
            return true;
        }
        return false;
    }

    public final boolean isAutoPage(Object obj) {
        PageProp pageProp;
        if (obj == null || (pageProp = getPageProp(obj)) == null || !pageProp.getAuto()) {
            return false;
        }
        return true;
    }

    public final PageProp getPageProp(Object obj) {
        if (obj == null) {
            return null;
        }
        Iterator<BtmPageClass> it = BtmHostDependManager.INSTANCE.getPageClassSet().iterator();
        while (it.hasNext()) {
            BtmPageClass next = it.next();
            if (Intrinsics.areEqual(next.getClazz(), obj.getClass()) || obj.getClass().getName().equals(next.getClazzName())) {
                return new PageProp(next.getBtm(), next.getAuto(), next.getSingleton(), next.getReuse(), null);
            }
        }
        Iterator<BtmPageInstance> it2 = BtmHostDependManager.INSTANCE.getPageInstanceSet().iterator();
        while (it2.hasNext()) {
            BtmPageInstance next2 = it2.next();
            if (Intrinsics.areEqual(next2.getPageRef().get(), obj)) {
                return new PageProp(next2.getBtm(), next2.getAuto(), next2.getSingleton(), next2.getReuse(), null);
            }
        }
        if (BtmHostDependManager.INSTANCE.getEnableBtmPageAnnotation()) {
            try {
                ConcurrentHashMap<Class<?>, BtmPage> concurrentHashMap = annotationMap;
                BtmPage btmPage = concurrentHashMap.get(obj.getClass());
                if (btmPage == null && (btmPage = (BtmPage) obj.getClass().getAnnotation(BtmPage.class)) == null) {
                    Result.m1866constructorimpl(null);
                    return null;
                }
                concurrentHashMap.put(obj.getClass(), btmPage);
                return new PageProp(btmPage.value(), btmPage.auto(), btmPage.singleton(), false, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.api.uti.BtmPageUtils", "getPageProp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }
}
