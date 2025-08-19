package X;

import android.text.SpannableStringBuilder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Fu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2325741Fu5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2325851FuG a;
    public final /* synthetic */ SpannableStringBuilder b;

    public RunnableC2325741Fu5(C2325851FuG c2325851FuG, SpannableStringBuilder spannableStringBuilder) {
        this.a = c2325851FuG;
        this.b = spannableStringBuilder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2325851FuG c2325851FuG = this.a;
        c2325851FuG.LIZJ = RangesKt___RangesKt.coerceAtMost(c2325851FuG.LIZJ + 1, this.b.length());
        InterfaceC2326091Fue interfaceC2326091Fue = this.a.LJ;
        if (interfaceC2326091Fue != null) {
            interfaceC2326091Fue.LIZ(this.a.LIZJ, new SpannableStringBuilder(this.b, 0, this.a.LIZJ));
        }
        if (this.a.LIZJ < this.b.length()) {
            C2325851FuG c2325851FuG2 = this.a;
            SpannableStringBuilder spannableStringBuilder = c2325851FuG2.LIZLLL;
            if (spannableStringBuilder != null) {
                c2325851FuG2.LIZIZ.postDelayed(new RunnableC2325741Fu5(c2325851FuG2, spannableStringBuilder), c2325851FuG2.LIZ);
                return;
            }
            return;
        }
        C2325851FuG c2325851FuG3 = this.a;
        InterfaceC2326091Fue interfaceC2326091Fue2 = c2325851FuG3.LJ;
        QmiHandler.removeCallbacksAndMessages2(c2325851FuG3.LIZIZ, null);
        c2325851FuG3.LIZJ = 0;
        c2325851FuG3.LIZLLL = null;
        c2325851FuG3.LJ = null;
        if (interfaceC2326091Fue2 == null) {
            return;
        }
        interfaceC2326091Fue2.LIZIZ();
    }
}
