package X;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907630zdG {
    public int LIZ;
    public int LIZIZ;
    public byte[] LIZJ;
    public byte[] LIZLLL;
    public final long LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;

    public C1907630zdG(int i, int i2, byte[] xArray, byte[] yArray) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(xArray, "xArray");
        Intrinsics.checkNotNullParameter(yArray, "yArray");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = xArray;
        this.LIZLLL = yArray;
        this.LJ = jElapsedRealtime;
        this.LJFF = jElapsedRealtime2;
        this.LJI = false;
        this.LJII = false;
    }
}
