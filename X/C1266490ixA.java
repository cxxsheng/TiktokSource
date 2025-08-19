package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ixA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266490ixA {
    public static boolean LIZ;

    public static void LIZ(final String str, final Throwable th) {
        if (LIZ) {
            return;
        }
        C1266470ix8.LIZ.add(new Runnable() { // from class: X.0ix7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                Throwable th2 = th;
                C1265990iwM c1265990iwM = C1265990iwM.LIZIZ;
                if (c1265990iwM != null) {
                    c1265990iwM.LIZ.reportEnsure(str2, th2);
                }
            }
        });
    }
}
