package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0j3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1270570j3k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a == null) {
            C1259900imX.LIZIZ(this.b, this.c).edit().remove(this.d).apply();
        } else {
            C1259900imX.LIZIZ(this.b, this.c).edit().putString(this.d, this.a).apply();
        }
    }

    public RunnableC1270570j3k(String str, Context context, String str2, String str3) {
        this.a = str;
        this.b = context;
        this.c = str2;
        this.d = str3;
    }
}
