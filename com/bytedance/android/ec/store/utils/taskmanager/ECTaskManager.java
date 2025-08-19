package com.bytedance.android.ec.store.utils.taskmanager;

import X.C0E43;
import X.C2079707ya;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECTaskManager {
    public static final Lazy<ECTaskManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS311S0000000_14.get$arr$(BuildConfig.VERSION_CODE));
    public final Map<Long, C2079707ya> LIZ = new LinkedHashMap();

    public static void LIZIZ(Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0E43.LIZ.LIZ(ExecutorType.IO, runnable);
    }

    public static void LIZJ(Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0E43.LIZ.LIZ(ExecutorType.COMPUTE, runnable);
    }

    public final void LIZLLL(long j, TaskPriority priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        C2079707ya c2079707ya = (C2079707ya) ((LinkedHashMap) this.LIZ).get(Long.valueOf(j));
        if (c2079707ya != null) {
            c2079707ya.LIZIZ = priority;
            c2079707ya.LIZ();
        }
    }

    public final void LIZ(long j, TaskPriority priority, Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (((LinkedHashMap) this.LIZ).get(Long.valueOf(j)) == null) {
            this.LIZ.put(Long.valueOf(j), new C2079707ya());
        }
        C2079707ya c2079707ya = (C2079707ya) ((LinkedHashMap) this.LIZ).get(Long.valueOf(j));
        if (c2079707ya != null) {
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                ECExceptionMonitor.ensureNotReachHere(new Throwable("you should invoke PriorityTask.addTask on main thread"));
            }
            if (!c2079707ya.LIZ.containsKey(Integer.valueOf(priority.getValue()))) {
                c2079707ya.LIZ.put(Integer.valueOf(priority.getValue()), new ArrayList());
            }
            List list = (List) ((LinkedHashMap) c2079707ya.LIZ).get(Integer.valueOf(priority.getValue()));
            if (list != null) {
                list.add(runnable);
            }
            c2079707ya.LIZ();
        }
    }
}
