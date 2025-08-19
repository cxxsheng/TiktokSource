package com.bytedance.android.live.initialize;

import X.C20324614Xx;
import com.GlobalProxyLancet;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WTOSingleTaskCollection {
    public static final WTOSingleTaskCollection INSTANCE;
    public static final ConcurrentHashMap<IWTOTask, WTOTaskProxy> singleTask2Proxy;
    public static final CopyOnWriteArrayList<IWTOTask> singleTasks;

    public final ConcurrentHashMap<IWTOTask, WTOTaskProxy> getSingleTask2Proxy$live_initialize_scheduler_release() {
        return singleTask2Proxy;
    }

    public final List<IWTOTask> getSingleTasks() {
        return singleTasks;
    }

    private final void collectAutoRegisterTask() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.InitializeTaskCollection");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("collectionTasks", CopyOnWriteArrayList.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE").get(null), new Object[]{singleTasks});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ini1.wto", "col1autregta", "java/lang/Throwable", ProfileManager.VERSION);
            C20324614Xx.LIZIZ("collection task error", th);
            throw th;
        }
    }

    static {
        WTOSingleTaskCollection wTOSingleTaskCollection = new WTOSingleTaskCollection();
        INSTANCE = wTOSingleTaskCollection;
        CopyOnWriteArrayList<IWTOTask> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        singleTasks = copyOnWriteArrayList;
        singleTask2Proxy = new ConcurrentHashMap<>();
        wTOSingleTaskCollection.collectAutoRegisterTask();
        CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList, (Function1) AFLambdaS399S0000000_41.get$arr$(6));
        Iterator<IWTOTask> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            IWTOTask next = it.next();
            ConcurrentHashMap<IWTOTask, WTOTaskProxy> concurrentHashMap = singleTask2Proxy;
            Intrinsics.checkNotNull(next);
            concurrentHashMap.put(next, new WTOTaskProxy(next));
        }
    }
}
