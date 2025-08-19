package X;

import com.google.common.util.concurrent.AbstractFuture;

/* renamed from: X.1GFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333501GFt {
    public static final C2333501GFt LIZJ;
    public static final C2333501GFt LIZLLL;
    public final boolean LIZ;
    public final Throwable LIZIZ;

    static {
        if (AbstractFuture.d) {
            LIZLLL = null;
            LIZJ = null;
        } else {
            LIZLLL = new C2333501GFt(null, false);
            LIZJ = new C2333501GFt(null, true);
        }
    }

    public C2333501GFt(Throwable th, boolean z) {
        this.LIZ = z;
        this.LIZIZ = th;
    }
}
