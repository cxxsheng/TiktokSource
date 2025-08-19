package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1G7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331281G7f extends C21750819xf {
    public static boolean LJI;
    public final C1G7F LJFF;

    /* JADX WARN: Type inference failed for: r5v0, types: [X.19xg] */
    public C2331281G7f(final C1G7F c1g7f, String str) {
        super(c1g7f.LIZLLL.LIZIZ, "auto_fail_sync", 3, str, new Runnable() { // from class: X.19xg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1g7f.LIZJ.LJIIJJI = false;
            }
        });
        this.LJFF = c1g7f;
    }
}
