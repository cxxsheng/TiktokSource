package com.bytedance.android.bst.impl.filter;

import X.C1F2O;
import X.C1F2Q;
import android.app.Activity;
import android.app.Application;
import com.bytedance.android.btm.api.BtmHostDependManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PageFilter implements C1F2Q {
    public static final List<String> LIZ;
    public static final List<WeakReference<Activity>> LIZIZ;
    public static final PageFilter LIZJ = new PageFilter();

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        LIZIZ = new ArrayList();
        arrayList.add("com.ss.android.ugc.aweme.main.MainActivity");
        arrayList.add("com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity");
        arrayList.add("com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity");
        arrayList.add("com.ss.android.ugc.aweme.splash.MainRedirectActivity");
        arrayList.add("com.ss.android.ugc.aweme.splash.SplashActivity");
        arrayList.add("com.ss.android.ugc.aweme.crossplatform.activity.CrossPlatformActivity");
        arrayList.add("com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity");
        arrayList.add("com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity");
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 != null) {
            C1F2O c1f2o = new C1F2O(null);
            app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
            c1f2o.LIZIZ((AnonymousClass1) new Function1<Activity, Boolean>() { // from class: com.bytedance.android.bst.impl.filter.PageFilter.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Activity activity) {
                    List<String> list = PageFilter.LIZ;
                    CollectionsKt__MutableCollectionsKt.removeAll((List) PageFilter.LIZIZ, new Function1<WeakReference<Activity>, Boolean>() { // from class: com.bytedance.android.bst.impl.filter.PageFilter$cleanCache$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(WeakReference<Activity> weakReference) {
                            boolean z;
                            if (weakReference.get() == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    });
                    return false;
                }
            });
        }
    }

    @Override // X.C1F2Q
    public final boolean filter(Object obj) {
        if (!(obj instanceof Activity)) {
            return false;
        }
        Iterator<WeakReference<Activity>> it = LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference<Activity> next = it.next();
            if (Intrinsics.areEqual(next.get(), obj)) {
                if (next != null) {
                    return true;
                }
            }
        }
        return !((ArrayList) LIZ).contains(obj.getClass().getName());
    }
}
