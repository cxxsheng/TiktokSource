package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19618911ia {

    @SerializedName("data_channel_config_struct")
    public final C19546011Sl LIZ;

    @SerializedName("structure_config")
    public final C399830FfG LIZIZ;

    @SerializedName("team_play_status")
    public final Boolean LIZJ;

    @SerializedName("interaction_play_status")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19618911ia)) {
            return false;
        }
        C19618911ia c19618911ia = (C19618911ia) obj;
        return Intrinsics.areEqual(this.LIZ, c19618911ia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19618911ia.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19618911ia.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19618911ia.LIZLLL);
    }

    public final int hashCode() {
        C19546011Sl c19546011Sl = this.LIZ;
        int iHashCode = (c19546011Sl == null ? 0 : c19546011Sl.hashCode()) * 31;
        C399830FfG c399830FfG = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c399830FfG == null ? 0 : c399830FfG.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonMetaData(dataChannelConfigStruct=");
        sb.append(this.LIZ);
        sb.append(", structureConfig=");
        sb.append(this.LIZIZ);
        sb.append(", teamPlayStatus=");
        sb.append(this.LIZJ);
        sb.append(", interactionPlayStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19546011Sl LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final C399830FfG LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C19618911ia() {
        this(null, null, null, null);
    }

    public C19618911ia(C19546011Sl c19546011Sl, C399830FfG c399830FfG, Boolean bool, Boolean bool2) {
        this.LIZ = c19546011Sl;
        this.LIZIZ = c399830FfG;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
    }
}
