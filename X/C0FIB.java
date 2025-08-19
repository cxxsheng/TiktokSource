package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIB {
    public static final long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    static {
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        LIZ = C0FIR.LIZJ;
    }

    public static final C0FIA LIZ(C0FIA c0fia, int i, int i2, long j, C0FIC c0fic, C391920FId c391920FId, C0FD0 c0fd0, int i3, int i4, C392020FIn c392020FIn) {
        C392020FIn c392020FIn2 = c392020FIn;
        int i5 = i4;
        int i6 = i3;
        C0FD0 c0fd02 = c0fd0;
        int i7 = i2;
        int i8 = i;
        C0FIC c0fic2 = c0fic;
        long j2 = j;
        if ((i8 != Integer.MIN_VALUE && i8 != c0fia.LIZ) || (((!C0FIE.LIZLLL(j2)) && !C0FIR.LIZ(j2, c0fia.LIZJ)) || ((c0fic2 != null && !Intrinsics.areEqual(c0fic2, c0fia.LIZLLL)) || ((i7 != Integer.MIN_VALUE && i7 != c0fia.LIZIZ) || ((c391920FId != null && !Intrinsics.areEqual(c391920FId, c0fia.LJ)) || ((c0fd02 != null && !Intrinsics.areEqual(c0fd02, c0fia.LJFF)) || ((i6 != 0 && i6 != c0fia.LJI) || ((i5 != Integer.MIN_VALUE && i5 != c0fia.LJII) || (c392020FIn2 != null && !Intrinsics.areEqual(c392020FIn2, c0fia.LJIIIIZZ)))))))))) {
            if (C0FIE.LIZLLL(j2)) {
                j2 = c0fia.LIZJ;
            }
            if (c0fic2 == null) {
                c0fic2 = c0fia.LIZLLL;
            }
            if (i8 == Integer.MIN_VALUE) {
                i8 = c0fia.LIZ;
            }
            if (i7 == Integer.MIN_VALUE) {
                i7 = c0fia.LIZIZ;
            }
            C391920FId c391920FId2 = c0fia.LJ;
            if (c391920FId2 == null || c391920FId != null) {
                c391920FId2 = c391920FId;
            }
            if (c0fd02 == null) {
                c0fd02 = c0fia.LJFF;
            }
            if (i6 == 0) {
                i6 = c0fia.LJI;
            }
            if (i5 == Integer.MIN_VALUE) {
                i5 = c0fia.LJII;
            }
            if (c392020FIn2 == null) {
                c392020FIn2 = c0fia.LJIIIIZZ;
            }
            return new C0FIA(i8, i7, j2, c0fic2, c391920FId2, c0fd02, i6, i5, c392020FIn2);
        }
        return c0fia;
    }
}
