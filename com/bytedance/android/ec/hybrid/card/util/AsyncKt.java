package com.bytedance.android.ec.hybrid.card.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AsyncKt {
    public static final void safeAsync(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Schedulers.single().scheduleDirect(new Runnable() { // from class: X.01cd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.uti.AsyncKt$safeAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th, "EC_SDK ");
                }
            }
        });
    }
}
