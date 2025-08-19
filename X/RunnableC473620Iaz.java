package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC473620Iaz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a = "MiniAppSpData";
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() {
        C483820IrR.LIZIZ().saveSpData(this.a, this.b, this.c);
    }

    public RunnableC473620Iaz(String str, String str2) {
        this.b = str;
        this.c = str2;
    }
}
