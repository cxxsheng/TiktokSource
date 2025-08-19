package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;

/* renamed from: X.0j3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1270560j3j implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b = "SP_EXPERIMENT_CACHE";
    public final /* synthetic */ String c;
    public final /* synthetic */ Set d;

    @Override // java.lang.Runnable
    public final void run() {
        C1259900imX.LIZIZ(this.a, this.b).edit().putStringSet(this.c, this.d).apply();
    }

    public RunnableC1270560j3j(Context context, String str, Set set) {
        this.a = context;
        this.c = str;
        this.d = set;
    }
}
