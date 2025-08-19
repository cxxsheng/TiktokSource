package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03A0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03A0 {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("creation_past_memory")
    public final C8402039x LIZIZ;

    @SerializedName("creation_effect")
    public final C8402039x LIZJ;

    @SerializedName("creation_challenge")
    public final C8402039x LIZLLL;

    @SerializedName("creation_music")
    public final C8402039x LJ;

    @SerializedName("creation_template")
    public final C8402039x LJFF;

    @SerializedName("creation_anniversary")
    public final C8402039x LJI;

    @SerializedName("creation_milestone")
    public final C8402039x LJII;

    @SerializedName("creation_theme_story")
    public final C8402039x LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03A0)) {
            return false;
        }
        C03A0 c03a0 = (C03A0) obj;
        return Intrinsics.areEqual(this.LIZ, c03a0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03a0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03a0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03a0.LIZLLL) && Intrinsics.areEqual(this.LJ, c03a0.LJ) && Intrinsics.areEqual(this.LJFF, c03a0.LJFF) && Intrinsics.areEqual(this.LJI, c03a0.LJI) && Intrinsics.areEqual(this.LJII, c03a0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c03a0.LJIIIIZZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        C8402039x c8402039x = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c8402039x == null ? 0 : c8402039x.hashCode())) * 31;
        C8402039x c8402039x2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c8402039x2 == null ? 0 : c8402039x2.hashCode())) * 31;
        C8402039x c8402039x3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c8402039x3 == null ? 0 : c8402039x3.hashCode())) * 31;
        C8402039x c8402039x4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c8402039x4 == null ? 0 : c8402039x4.hashCode())) * 31;
        C8402039x c8402039x5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c8402039x5 == null ? 0 : c8402039x5.hashCode())) * 31;
        C8402039x c8402039x6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c8402039x6 == null ? 0 : c8402039x6.hashCode())) * 31;
        C8402039x c8402039x7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c8402039x7 == null ? 0 : c8402039x7.hashCode())) * 31;
        C8402039x c8402039x8 = this.LJIIIIZZ;
        return iHashCode8 + (c8402039x8 != null ? c8402039x8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationFeedCardMigrateConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", pastMemoryConfig=");
        sb.append(this.LIZIZ);
        sb.append(", effectConfig=");
        sb.append(this.LIZJ);
        sb.append(", challengeConfig=");
        sb.append(this.LIZLLL);
        sb.append(", musicConfig=");
        sb.append(this.LJ);
        sb.append(", templateConfig=");
        sb.append(this.LJFF);
        sb.append(", anniversaryConfig=");
        sb.append(this.LJI);
        sb.append(", milestoneConfig=");
        sb.append(this.LJII);
        sb.append(", themeStoryConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C8402039x LIZ() {
        return this.LJI;
    }

    public final C8402039x LIZIZ() {
        return this.LIZLLL;
    }

    public final C8402039x LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZ;
    }

    public final C8402039x LJ() {
        return this.LJII;
    }

    public final C8402039x LJFF() {
        return this.LJ;
    }

    public final C8402039x LJI() {
        return this.LIZIZ;
    }

    public final C8402039x LJII() {
        return this.LJFF;
    }

    public final C8402039x LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C03A0() {
        this(Boolean.FALSE, null, null, null, null, null, null, null, null);
    }

    public C03A0(Boolean bool, C8402039x c8402039x, C8402039x c8402039x2, C8402039x c8402039x3, C8402039x c8402039x4, C8402039x c8402039x5, C8402039x c8402039x6, C8402039x c8402039x7, C8402039x c8402039x8) {
        this.LIZ = bool;
        this.LIZIZ = c8402039x;
        this.LIZJ = c8402039x2;
        this.LIZLLL = c8402039x3;
        this.LJ = c8402039x4;
        this.LJFF = c8402039x5;
        this.LJI = c8402039x6;
        this.LJII = c8402039x7;
        this.LJIIIIZZ = c8402039x8;
    }
}
