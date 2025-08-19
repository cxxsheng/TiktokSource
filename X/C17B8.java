package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B8 {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C171D LJ;
    public final C902250ZKy LJFF;
    public final C17CN LJI;
    public final C21031617Bv LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17B8)) {
            return false;
        }
        C17B8 c17b8 = (C17B8) obj;
        return this.LIZ == c17b8.LIZ && this.LIZIZ == c17b8.LIZIZ && this.LIZJ == c17b8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c17b8.LIZLLL) && Intrinsics.areEqual(this.LJ, c17b8.LJ) && Intrinsics.areEqual(this.LJFF, c17b8.LJFF) && Intrinsics.areEqual(this.LJI, c17b8.LJI) && Intrinsics.areEqual(this.LJII, c17b8.LJII) && this.LJIIIIZZ == c17b8.LJIIIIZZ && this.LJIIIZ == c17b8.LJIIIZ;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C171D c171d = this.LJ;
        int iHashCode2 = (iHashCode + (c171d == null ? 0 : c171d.hashCode())) * 31;
        C902250ZKy c902250ZKy = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (c902250ZKy == null ? 0 : c902250ZKy.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        C21031617Bv c21031617Bv = this.LJII;
        return ((((iHashCode3 + (c21031617Bv != null ? c21031617Bv.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferParam(parentW=");
        sb.append(this.LIZ);
        sb.append(", parentH=");
        sb.append(this.LIZIZ);
        sb.append(", isFullScreen=");
        sb.append(this.LIZJ);
        sb.append(", sei=");
        sb.append(this.LIZLLL);
        sb.append(", seiCache=");
        sb.append(this.LJ);
        sb.append(", seiOptExtra=");
        sb.append(this.LJFF);
        sb.append(", statusBarOption=");
        sb.append(this.LJI);
        sb.append(", components=");
        sb.append(this.LJII);
        sb.append(", uiLayout=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isGameLink=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x017e A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Float LIZ() {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17B8.LIZ():java.lang.Float");
    }

    public /* synthetic */ C17B8(int i, int i2, boolean z, String str, C171D c171d, C902250ZKy c902250ZKy, C17CN c17cn, C21031617Bv c21031617Bv) {
        this(i, i2, z, str, c171d, c902250ZKy, c17cn, c21031617Bv, 0, false);
    }

    public C17B8(int i, int i2, boolean z, String str, C171D c171d, C902250ZKy c902250ZKy, C17CN statusBarOption, C21031617Bv c21031617Bv, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(statusBarOption, "statusBarOption");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = c171d;
        this.LJFF = c902250ZKy;
        this.LJI = statusBarOption;
        this.LJII = c21031617Bv;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = z2;
        this.LJIIJ = C1615780s2X.LIZLLL.getMultiSeiOpt();
    }
}
