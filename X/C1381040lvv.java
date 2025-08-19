package X;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381040lvv {
    public final InterfaceC741680SwN LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C693630R2o<Unit> LJFF;
    public final float LJI;
    public final JediUnitEvent LJII;
    public final JediUnitEvent LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381040lvv)) {
            return false;
        }
        C1381040lvv c1381040lvv = (C1381040lvv) obj;
        return Intrinsics.areEqual(this.LIZ, c1381040lvv.LIZ) && this.LIZIZ == c1381040lvv.LIZIZ && this.LIZJ == c1381040lvv.LIZJ && this.LIZLLL == c1381040lvv.LIZLLL && this.LJ == c1381040lvv.LJ && Intrinsics.areEqual(this.LJFF, c1381040lvv.LJFF) && Float.compare(this.LJI, c1381040lvv.LJI) == 0 && Intrinsics.areEqual(this.LJII, c1381040lvv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1381040lvv.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C693630R2o<Unit> c693630R2o = this.LJFF;
        int iHashCode2 = (((iHashCode + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31) + Float.floatToIntBits(this.LJI)) * 31;
        JediUnitEvent jediUnitEvent = this.LJII;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.LJIIIIZZ;
        return iHashCode3 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniNoteThumbnailStates(curPack=");
        sb.append(this.LIZ);
        sb.append(", minImageCnt=");
        sb.append(this.LIZIZ);
        sb.append(", autoPlay=");
        sb.append(this.LIZJ);
        sb.append(", canTouch=");
        sb.append(this.LIZLLL);
        sb.append(", isPlaying=");
        sb.append(this.LJ);
        sb.append(", updateThumbnailData=");
        sb.append(this.LJFF);
        sb.append(", packProgress=");
        sb.append(this.LJI);
        sb.append(", scrollToCurPackWhenCountDownFinish=");
        sb.append(this.LJII);
        sb.append(", scrollToLastWithoutSelect=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1381040lvv(InterfaceC741680SwN curPack, int i, boolean z, boolean z2, boolean z3, C693630R2o<Unit> c693630R2o, float f, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        this.LIZ = curPack;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c693630R2o;
        this.LJI = f;
        this.LJII = jediUnitEvent;
        this.LJIIIIZZ = jediUnitEvent2;
    }

    public static C1381040lvv LIZ(C1381040lvv c1381040lvv, InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2, C693630R2o c693630R2o, float f, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, int i) {
        int i2;
        boolean z3;
        JediUnitEvent jediUnitEvent3 = jediUnitEvent2;
        JediUnitEvent jediUnitEvent4 = jediUnitEvent;
        float f2 = f;
        boolean z4 = z2;
        boolean z5 = z;
        C693630R2o c693630R2o2 = c693630R2o;
        InterfaceC741680SwN curPack = interfaceC741680SwN;
        if ((i & 1) != 0) {
            curPack = c1381040lvv.LIZ;
        }
        if ((i & 2) != 0) {
            i2 = c1381040lvv.LIZIZ;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            z3 = c1381040lvv.LIZJ;
        } else {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z5 = c1381040lvv.LIZLLL;
        }
        if ((i & 16) != 0) {
            z4 = c1381040lvv.LJ;
        }
        if ((i & 32) != 0) {
            c693630R2o2 = c1381040lvv.LJFF;
        }
        if ((i & 64) != 0) {
            f2 = c1381040lvv.LJI;
        }
        if ((i & 128) != 0) {
            jediUnitEvent4 = c1381040lvv.LJII;
        }
        if ((i & 256) != 0) {
            jediUnitEvent3 = c1381040lvv.LJIIIIZZ;
        }
        c1381040lvv.getClass();
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        return new C1381040lvv(curPack, i2, z3, z5, z4, c693630R2o2, f2, jediUnitEvent4, jediUnitEvent3);
    }
}
