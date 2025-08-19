package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Iad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC473400Iad implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaP = new C473260IaP("mp_game_preload_result", null, null, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("tech_type", "2");
        c473260IaP.LIZ.kv("init_from", this.a);
        c473260IaP.LIZ.kv("duration", Long.valueOf(this.b));
        c473260IaP.LIZ();
    }

    public RunnableC473400Iad(String str, long j) {
        this.a = str;
        this.b = j;
    }
}
