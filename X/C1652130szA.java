package X;

import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652130szA {
    public final IImageModel LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public C1652130szA() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652130szA)) {
            return false;
        }
        C1652130szA c1652130szA = (C1652130szA) obj;
        return Intrinsics.areEqual(this.LIZ, c1652130szA.LIZ) && this.LIZIZ == c1652130szA.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1652130szA.LIZJ) && this.LIZLLL == c1652130szA.LIZLLL && this.LJ == c1652130szA.LJ && this.LJFF == c1652130szA.LJFF && this.LJI == c1652130szA.LJI && this.LJII == c1652130szA.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1652130szA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1652130szA.LJIIIZ) && this.LJIIJ == c1652130szA.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1652130szA.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1652130szA.LJIIL);
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (((iImageModel == null ? 0 : iImageModel.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJI;
        int iHashCode3 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        long j5 = this.LJIIJ;
        return ((((iHashCode3 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode();
    }

    public final String toString() {
        return "PropInfo(diamondLabel=" + this.LIZ + ", count=" + this.LIZIZ + ", name=" + this.LIZJ + ", nextExpire=" + this.LIZLLL + ", nowTimeDiff=" + this.LJ + ", propType=" + this.LJFF + ", diamond=" + this.LJI + ", setGray=" + this.LJII + ", propDescription=" + this.LJIIIIZZ + ", expiredException=" + this.LJIIIZ + ", propDefSubType=" + this.LJIIJ + ", description=" + this.LJIIJJI + ", refId=" + this.LJIIL + ')';
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final long LIZJ() {
        return this.LJIIJ;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public /* synthetic */ C1652130szA(int i) {
        this(null, 0, null, 0L, 0L, 0L, 0L, false, "", "", 0L, "", "");
    }

    public C1652130szA(IImageModel iImageModel, int i, String str, long j, long j2, long j3, long j4, boolean z, String propDescription, String expiredException, long j5, String description, String refId) {
        Intrinsics.checkNotNullParameter(propDescription, "propDescription");
        Intrinsics.checkNotNullParameter(expiredException, "expiredException");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(refId, "refId");
        this.LIZ = iImageModel;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = j4;
        this.LJII = z;
        this.LJIIIIZZ = propDescription;
        this.LJIIIZ = expiredException;
        this.LJIIJ = j5;
        this.LJIIJJI = description;
        this.LJIIL = refId;
    }
}
