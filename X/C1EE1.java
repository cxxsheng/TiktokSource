package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EE1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EE1 {

    @SerializedName("music_info")
    public final Music LIZ;

    @SerializedName("heat")
    public final Integer LIZIZ;

    @SerializedName("rank")
    public Integer LIZJ;

    @SerializedName("can_background_play")
    public final Boolean LIZLLL;

    @SerializedName("has_copyright")
    public final Boolean LJ;

    @SerializedName("chart_music_meta")
    public final C963590b4c LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EE1)) {
            return false;
        }
        C1EE1 c1ee1 = (C1EE1) obj;
        return Intrinsics.areEqual(this.LIZ, c1ee1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ee1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ee1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ee1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ee1.LJ) && Intrinsics.areEqual(this.LJFF, c1ee1.LJFF);
    }

    public final int hashCode() {
        Music music = this.LIZ;
        int iHashCode = (music == null ? 0 : music.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C963590b4c c963590b4c = this.LJFF;
        return iHashCode5 + (c963590b4c != null ? c963590b4c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartMusicStruct(musicInfo=");
        sb.append(this.LIZ);
        sb.append(", heat=");
        sb.append(this.LIZIZ);
        sb.append(", rank=");
        sb.append(this.LIZJ);
        sb.append(", canBackGroundPlay=");
        sb.append(this.LIZLLL);
        sb.append(", hasCopyright=");
        sb.append(this.LJ);
        sb.append(", chartMusicMeta=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Music LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final void LIZLLL(Integer num) {
        this.LIZJ = num;
    }

    public C1EE1(Music music, Integer num, Integer num2, Boolean bool, Boolean bool2, C963590b4c c963590b4c) {
        this.LIZ = music;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = c963590b4c;
    }
}
