package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19TV, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19TV implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;

    public abstract void LIZ(String str);

    @Override // java.lang.Runnable
    public final void run() {
        LIZ(this.a);
    }

    public C19TV(String str) {
        this.a = str;
    }
}
