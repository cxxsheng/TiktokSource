package X;

import Y.AObjectS325S0100000_35;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1777090wEi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1777080wEh a;

    public RunnableC1777090wEi(C1777080wEh c1777080wEh) {
        this.a = c1777080wEh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1777080wEh c1777080wEh = this.a;
        String str = c1777080wEh.f;
        Integer numValueOf = Integer.valueOf(c1777080wEh.getImageFinialWidth());
        Integer numValueOf2 = Integer.valueOf(this.a.getImageFinialHeight());
        AObjectS325S0100000_35 aObjectS325S0100000_35 = new AObjectS325S0100000_35(this.a, 3);
        if (str != null && str.length() != 0) {
            ImageExtensionsKt.LJFF(str, null, numValueOf, numValueOf2, null, aObjectS325S0100000_35, 96);
        }
    }
}
