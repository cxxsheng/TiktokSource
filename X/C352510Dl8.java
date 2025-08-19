package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352510Dl8 {
    public final String LIZ;
    public final C350410Dhk LIZIZ;
    public final boolean LIZJ;
    public final Throwable LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public C352510Dl8(String sessionId, String str, C350410Dhk c350410Dhk, boolean z, Throwable th, Integer num, int i, boolean z2, boolean z3, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        c350410Dhk = (i2 & 4) != 0 ? null : c350410Dhk;
        z = (i2 & 8) != 0 ? false : z;
        th = (i2 & 16) != 0 ? null : th;
        i = (i2 & 64) != 0 ? 0 : i;
        z2 = (i2 & 128) != 0 ? false : z2;
        z3 = (i2 & 256) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = str;
        this.LIZIZ = c350410Dhk;
        this.LIZJ = z;
        this.LIZLLL = th;
        this.LJ = num;
        this.LJFF = i;
        this.LJI = z2;
        this.LJII = z3;
    }
}
