package X;

import Y.ACallableS109S0200000_12;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.experiment.PreloadMiniAppServiceAB;
import com.ss.android.ugc.aweme.miniapp_api.services.IInvokeHandler;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501440Jel implements IInvokeHandler {
    public volatile boolean LIZ;
    public boolean LIZIZ = true;

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IInvokeHandler
    public final void invoke() {
        LIZ();
        this.LIZIZ = false;
    }

    public final void LIZ() {
        if (!((Boolean) PreloadMiniAppServiceAB.LIZIZ.getValue()).booleanValue() || !this.LIZIZ || !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return;
        }
        final Throwable th = new Throwable();
        Task.callInBackground(new Callable() { // from class: X.01V4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EnsureManager.ensureNotReachHere(th, "reportFirstInvokeIfOnMainThread");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IInvokeHandler
    public final void invoke(int i, Function1<? super String, Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (i == 2) {
            if (((Number) PreloadMiniAppServiceAB.LIZJ.getValue()).intValue() == 2) {
                runnable.invoke("disable_always");
                return;
            } else if (C501450Jem.LIZ) {
                runnable.invoke("preload_degrade");
                return;
            }
        }
        if (!this.LIZ && Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && (i & ((Number) PreloadMiniAppServiceAB.LIZ.getValue()).intValue()) > 0) {
            Task.callInBackground(new ACallableS109S0200000_12(this, runnable, 10));
        } else {
            runnable.invoke(null);
            this.LIZ = true;
        }
        LIZ();
        this.LIZIZ = false;
    }
}
