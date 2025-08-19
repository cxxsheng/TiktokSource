package com.bytedance.android.ad.sheo.utils;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class CoroutineExtendKt {
    public static final CoroutineScope IOScope(ICoroutineJobManager coroutineJobManager) {
        Intrinsics.checkNotNullParameter(coroutineJobManager, "coroutineJobManager");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        getCoroutineScope(CoroutineScope, coroutineJobManager);
        return CoroutineScope;
    }

    public static final CoroutineScope MainImmediateScope(ICoroutineJobManager coroutineJobManager) {
        Intrinsics.checkNotNullParameter(coroutineJobManager, "coroutineJobManager");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        getCoroutineScope(CoroutineScope, coroutineJobManager);
        return CoroutineScope;
    }

    public static final CoroutineScope UnconfinedScope(ICoroutineJobManager coroutineJobManager) {
        Intrinsics.checkNotNullParameter(coroutineJobManager, "coroutineJobManager");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getUnconfined()));
        getCoroutineScope(CoroutineScope, coroutineJobManager);
        return CoroutineScope;
    }

    public static final CoroutineScope getCoroutineScope(CoroutineScope coroutineScope, ICoroutineJobManager iCoroutineJobManager) {
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key);
        if (job != null) {
            iCoroutineJobManager.addJob(job);
        }
        return coroutineScope;
    }
}
