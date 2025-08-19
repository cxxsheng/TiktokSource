package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0Oy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC640850Oy8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC640790Oy2 a;

    @Override // java.lang.Runnable
    public final void run() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oy7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                RunnableC640790Oy2 runnableC640790Oy2 = this.a.a;
                runnableC640790Oy2.b.LJJIIZ(runnableC640790Oy2.a);
                this.a.a.b.LIZLLL();
                if (this.a.a.b.LJJLL()) {
                    this.a.a.b.LJIILJJIL();
                }
            }
        });
    }

    public RunnableC640850Oy8(RunnableC640790Oy2 runnableC640790Oy2) {
        this.a = runnableC640790Oy2;
    }
}
