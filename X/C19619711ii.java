package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619711ii {

    @SerializedName("video_switch")
    public final String LIZ;

    @SerializedName("player_direction")
    public final String LIZIZ;

    @SerializedName("is_active")
    public final Boolean LIZJ;

    @SerializedName("reserved_status")
    public final Long LIZLLL;

    @SerializedName("map_id")
    public final String LJ;

    @SerializedName("map_name")
    public final String LJFF;

    @SerializedName("related_game_id")
    public final List<String> LJI;

    @SerializedName("user_playing_count")
    public final Long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619711ii)) {
            return false;
        }
        C19619711ii c19619711ii = (C19619711ii) obj;
        return Intrinsics.areEqual(this.LIZ, c19619711ii.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619711ii.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619711ii.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619711ii.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619711ii.LJ) && Intrinsics.areEqual(this.LJFF, c19619711ii.LJFF) && Intrinsics.areEqual(this.LJI, c19619711ii.LJI) && Intrinsics.areEqual(this.LJII, c19619711ii.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.LJII;
        return iHashCode7 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaffoldData(videoSwitch=");
        sb.append(this.LIZ);
        sb.append(", playerDirection=");
        sb.append(this.LIZIZ);
        sb.append(", isActive=");
        sb.append(this.LIZJ);
        sb.append(", reserveStatus=");
        sb.append(this.LIZLLL);
        sb.append(", mapId=");
        sb.append(this.LJ);
        sb.append(", mapName=");
        sb.append(this.LJFF);
        sb.append(", relatedGames=");
        sb.append(this.LJI);
        sb.append(", userPlayingCount=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJI;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final Long LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final Boolean LJII() {
        return this.LIZJ;
    }

    public C19619711ii() {
        this(null, null, null, null, "", "", null, null);
    }

    public C19619711ii(String str, String str2, Boolean bool, Long l, String str3, String str4, List<String> list, Long l2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = l;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = list;
        this.LJII = l2;
    }
}
