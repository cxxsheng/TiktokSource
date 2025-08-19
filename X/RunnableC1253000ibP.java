package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0ibP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1253000ibP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1253570icK a;
    public final /* synthetic */ String b;
    public final /* synthetic */ JSONObject c;
    public final /* synthetic */ Throwable d;

    public RunnableC1253000ibP(AbstractC1253570icK abstractC1253570icK, String str, JSONObject jSONObject, Throwable th) {
        this.a = abstractC1253570icK;
        this.b = str;
        this.c = jSONObject;
        this.d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            this.a.LIZ.put(this.b, this.c);
            this.a.LJIIJ(this.d);
        }
    }
}
