package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764600vuZ implements InterfaceC1764440vuJ {
    public final Handler LIZ;
    public final InterfaceC1764440vuJ LIZIZ;

    @Override // X.InterfaceC1764440vuJ
    public final void LIZ(int i) {
        this.LIZIZ.LIZ(i);
    }

    @Override // X.InterfaceC1764440vuJ
    public final void LIZIZ(final int i) {
        this.LIZ.post(new Runnable() { // from class: X.0vuY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.LIZIZ(i);
            }
        });
    }

    public C1764600vuZ(HandlerC285110Azi mHandler, C703960Rcd mNativeInitListener) {
        Intrinsics.checkNotNullParameter(mHandler, "mHandler");
        Intrinsics.checkNotNullParameter(mNativeInitListener, "mNativeInitListener");
        this.LIZ = mHandler;
        this.LIZIZ = mNativeInitListener;
    }
}
