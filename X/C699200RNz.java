package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699200RNz implements C0ROA {
    public final C0ROA LIZ;
    public final InterfaceC692890Qzs LIZIZ;
    public final HandlerC285110Azi LIZJ;
    public final C0RO3 LIZLLL;

    @Override // X.C0ROA
    public final void onResult(String[] strArr) {
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
        this.LIZ.onResult(strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0RO3, java.lang.Runnable] */
    public C699200RNz(C699150RNu proxy, InterfaceC692890Qzs recordControlApi, HandlerC285110Azi safeHandler) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(safeHandler, "safeHandler");
        this.LIZ = proxy;
        this.LIZIZ = recordControlApi;
        this.LIZJ = safeHandler;
        ?? r2 = new Runnable() { // from class: X.0RO3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.hn(true);
            }
        };
        this.LIZLLL = r2;
        safeHandler.postDelayed(r2, 1000L);
    }
}
