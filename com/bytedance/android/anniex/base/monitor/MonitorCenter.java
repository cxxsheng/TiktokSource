package com.bytedance.android.anniex.base.monitor;

import X.C01HV;
import X.C1534550pvW;
import Y.ACallableS16S1300000_31;
import bolts.Task;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MonitorCenter implements C01HV {
    public static final MonitorCenter LIZJ = new MonitorCenter();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(47));
    public final ConcurrentHashMap<String, C1534550pvW> LIZIZ = new ConcurrentHashMap<>();

    @Override // X.C01HV
    public void onEvent(String str, Map<String, String> event, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (str == null) {
            return;
        }
        Task.callInBackground(new ACallableS16S1300000_31(this, event, map, str, 0));
    }
}
