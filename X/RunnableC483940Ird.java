package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ird, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC483940Ird implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    @Override // java.lang.Runnable
    public final void run() {
        C483820IrR.LIZIZ().addHostEventListener(this.a, this.b);
    }

    public RunnableC483940Ird(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
