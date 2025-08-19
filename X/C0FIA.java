package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIA {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final C0FIC LIZLLL;
    public final C391920FId LJ;
    public final C0FD0 LJFF;
    public final int LJI;
    public final int LJII;
    public final C392020FIn LJIIIIZZ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iLIZLLL = ((((this.LIZ * 31) + this.LIZIZ) * 31) + C0FIR.LIZLLL(this.LIZJ)) * 31;
        C0FIC c0fic = this.LIZLLL;
        int iHashCode4 = 0;
        if (c0fic != null) {
            iHashCode = c0fic.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iLIZLLL + iHashCode) * 31;
        C391920FId c391920FId = this.LJ;
        if (c391920FId != null) {
            iHashCode2 = c391920FId.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        C0FD0 c0fd0 = this.LJFF;
        if (c0fd0 != null) {
            iHashCode3 = c0fd0.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (((((i2 + iHashCode3) * 31) + this.LJI) * 31) + this.LJII) * 31;
        C392020FIn c392020FIn = this.LJIIIIZZ;
        if (c392020FIn != null) {
            iHashCode4 = c392020FIn.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParagraphStyle(textAlign=");
        sb.append((Object) C0FJK.LIZ(this.LIZ));
        sb.append(", textDirection=");
        sb.append((Object) C391970FIi.LIZ(this.LIZIZ));
        sb.append(", lineHeight=");
        sb.append((Object) C0FIR.LJ(this.LIZJ));
        sb.append(", textIndent=");
        sb.append(this.LIZLLL);
        sb.append(", platformStyle=");
        sb.append(this.LJ);
        sb.append(", lineHeightStyle=");
        sb.append(this.LJFF);
        sb.append(", lineBreak=");
        sb.append((Object) C0FJZ.LIZ(this.LJI));
        sb.append(", hyphens=");
        sb.append((Object) C0FIL.LIZ(this.LJII));
        sb.append(", textMotion=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FIA)) {
            return false;
        }
        C0FIA c0fia = (C0FIA) obj;
        if (this.LIZ == c0fia.LIZ && this.LIZIZ == c0fia.LIZIZ && C0FIR.LIZ(this.LIZJ, c0fia.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0fia.LIZLLL) && Intrinsics.areEqual(this.LJ, c0fia.LJ) && Intrinsics.areEqual(this.LJFF, c0fia.LJFF) && this.LJI == c0fia.LJI && this.LJII == c0fia.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0fia.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public C0FIA(int i, int i2, long j, C0FIC c0fic, C391920FId c391920FId, C0FD0 c0fd0, int i3, int i4, C392020FIn c392020FIn) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = c0fic;
        this.LJ = c391920FId;
        this.LJFF = c0fd0;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = c392020FIn;
        if (!C0FIR.LIZ(j, C0FIR.LIZJ) && C0FIR.LIZJ(j) < 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lineHeight can't be negative (");
            sb.append(C0FIR.LIZJ(j));
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }
}
