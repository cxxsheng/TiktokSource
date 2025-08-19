package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855820yHh {

    @SerializedName("relation_id")
    public String LIZ;

    @SerializedName("conversation_id")
    public String LIZIZ;

    @SerializedName("conversation_short_id")
    public String LIZJ;

    @SerializedName("overall_progress")
    public long LIZLLL;

    @SerializedName("target_progress")
    public long LJ;

    @SerializedName("has_completed")
    public boolean LJFF;

    @SerializedName("version")
    public long LJI;

    @SerializedName("msg_create_time")
    public long LJII;

    @SerializedName("special_bonus")
    public int LJIIIIZZ;

    @SerializedName("cool_down_status")
    public C504940JkP LJIIIZ;

    @SerializedName("activation_status")
    public C504940JkP LJIIJ;

    @SerializedName("suppression_info")
    public C504950JkQ LJIIJJI;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJIIL;
    public transient int LJIILIIL;

    public final C504940JkP LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final C504940JkP LJ() {
        return this.LJIIIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final long LJI() {
        return this.LJII;
    }

    public final long LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final C504950JkQ LJIIJJI() {
        return this.LJIIJJI;
    }

    public final long LJIIL() {
        return this.LJ;
    }

    public final long LJIILIIL() {
        return this.LJI;
    }

    public C1855820yHh() {
        this(null, null, null, 0L, 0L, false, 0L, 0L, 0, null, null, null, null);
    }

    public final float LJIIIIZZ() {
        if (this.LJFF) {
            return 0.0f;
        }
        long j = this.LIZLLL;
        long j2 = this.LJ;
        if (j > j2) {
            return 1.0f;
        }
        if (j2 <= 0) {
            return 0.0f;
        }
        return (float) ((j * 1.0d) / j2);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        String str = this.LIZ;
        int iHashCode7 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        long j = this.LIZLLL;
        int i4 = (((i3 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i5 = (i4 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        if (this.LJFF) {
            i = 1231;
        } else {
            i = 1237;
        }
        long j3 = this.LJI;
        int i6 = (((((i5 + i) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJIIIIZZ) * 31;
        String str4 = this.LJIIL;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i7 = (i6 + iHashCode4) * 31;
        C504940JkP c504940JkP = this.LJIIIZ;
        if (c504940JkP != null) {
            iHashCode5 = c504940JkP.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i8 = (i7 + iHashCode5) * 31;
        C504940JkP c504940JkP2 = this.LJIIJ;
        if (c504940JkP2 != null) {
            iHashCode6 = c504940JkP2.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i9 = (i8 + iHashCode6) * 31;
        C504950JkQ c504950JkQ = this.LJIIJJI;
        if (c504950JkQ != null) {
            iHashCode7 = c504950JkQ.hashCode();
        }
        return i9 + iHashCode7;
    }

    public final String toString() {
        return "RelationProgress(relationId=" + this.LIZ + ", conversationId=" + this.LIZIZ + ", conversationShortId=" + this.LIZJ + ", overallLProgress=" + this.LIZLLL + ", targetProgress=" + this.LJ + ", hasCompleted=" + this.LJFF + ", version=" + this.LJI + ", msgCreateTime=" + this.LJII + ", specialBonus=" + this.LJIIIIZZ + ", coolDownStatusConfig=" + this.LJIIIZ + ", activationStatusConfig=" + this.LJIIJ + ", suppressionInfoConfig=" + this.LJIIJJI + ", scene=" + this.LJIIL + ", updateFrom=" + this.LJIILIIL + ')';
    }

    public final void LJIILJJIL(C504940JkP c504940JkP) {
        this.LJIIJ = c504940JkP;
    }

    public final void LJIILL(String str) {
        this.LIZIZ = str;
    }

    public final void LJIILLIIL(String str) {
        this.LIZJ = str;
    }

    public final void LJIIZILJ(C504940JkP c504940JkP) {
        this.LJIIIZ = c504940JkP;
    }

    public final void LJIJ(boolean z) {
        this.LJFF = z;
    }

    public final void LJIJI(long j) {
        this.LIZLLL = j;
    }

    public final void LJIJJ(String str) {
        this.LIZ = str;
    }

    public final void LJIJJLI(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJIL(C504950JkQ c504950JkQ) {
        this.LJIIJJI = c504950JkQ;
    }

    public final void LJJ(long j) {
        this.LJ = j;
    }

    public final void LJJI(long j) {
        this.LJI = j;
    }

    public static C1855820yHh LIZ(C1855820yHh c1855820yHh) {
        return new C1855820yHh(c1855820yHh.LIZ, c1855820yHh.LIZIZ, c1855820yHh.LIZJ, c1855820yHh.LIZLLL, c1855820yHh.LJ, c1855820yHh.LJFF, c1855820yHh.LJI, c1855820yHh.LJII, c1855820yHh.LJIIIIZZ, c1855820yHh.LJIIIZ, c1855820yHh.LJIIJ, c1855820yHh.LJIIJJI, c1855820yHh.LJIIL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855820yHh)) {
            return false;
        }
        C1855820yHh c1855820yHh = (C1855820yHh) obj;
        if (Intrinsics.areEqual(this.LIZ, c1855820yHh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1855820yHh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1855820yHh.LIZJ) && this.LIZLLL == c1855820yHh.LIZLLL && this.LJ == c1855820yHh.LJ && this.LJFF == c1855820yHh.LJFF && this.LJI == c1855820yHh.LJI && this.LJIIIIZZ == c1855820yHh.LJIIIIZZ && Intrinsics.areEqual(this.LJIIL, c1855820yHh.LJIIL) && Intrinsics.areEqual(this.LJIIIZ, c1855820yHh.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1855820yHh.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1855820yHh.LJIIJJI)) {
            return true;
        }
        return false;
    }

    public C1855820yHh(String str, String str2, String str3, long j, long j2, boolean z, long j3, long j4, int i, C504940JkP c504940JkP, C504940JkP c504940JkP2, C504950JkQ c504950JkQ, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = z;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = i;
        this.LJIIIZ = c504940JkP;
        this.LJIIJ = c504940JkP2;
        this.LJIIJJI = c504950JkQ;
        this.LJIIL = str4;
    }
}
