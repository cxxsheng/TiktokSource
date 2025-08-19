package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0S3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719470S3y {
    @JvmStatic
    public static C719460S3x LIZ(int i, int i2, int i3, int i4, int i5) {
        C719460S3x c719460S3x = new C719460S3x(i);
        c719460S3x.LJ = 0;
        c719460S3x.LJFF = i2;
        c719460S3x.LJI = i3;
        c719460S3x.LJII = i4;
        return c719460S3x;
    }

    @JvmStatic
    public static C719460S3x LIZIZ(int i, int i2, int i3, int i4, int i5, boolean z) {
        C719460S3x c719460S3x = new C719460S3x(i);
        c719460S3x.LJ = 0;
        c719460S3x.LJFF = i2;
        c719460S3x.LJI = i3;
        c719460S3x.LJII = i4;
        c719460S3x.LJIIIIZZ = z;
        c719460S3x.LJIIIZ = true;
        return c719460S3x;
    }

    public static C719460S3x LIZJ(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7) {
        if ((i7 & 64) != 0) {
            z = true;
        }
        if ((i7 & 256) != 0) {
            z2 = false;
        }
        C719460S3x c719460S3x = new C719460S3x(1, i, z, false);
        c719460S3x.LJ = i6;
        c719460S3x.LJFF = i2;
        c719460S3x.LJI = i3;
        c719460S3x.LJII = i4;
        c719460S3x.LJIIIIZZ = z2;
        c719460S3x.LJIIIZ = false;
        return c719460S3x;
    }
}
