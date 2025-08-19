package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ibv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC474200Ibv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C474190Ibu a;
    public final /* synthetic */ String b;

    public RunnableC474200Ibv(C474190Ibu c474190Ibu, String str) {
        this.a = c474190Ibu;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZIZ.evaluateJavascript(this.b, null);
    }
}
