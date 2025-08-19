package X;

import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PV8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PV8 extends AbstractC650230PVq {

    @SerializedName("anchor_id")
    public final long LIZ;

    @SerializedName("cmd")
    public final int LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZJ;

    @SerializedName("lyrics_type")
    public final int LIZLLL;

    @SerializedName("lyrics_info")
    public List<C0AEK> LJ;

    @SerializedName("playTime")
    public final float LJFF;

    @SerializedName("id")
    public final long LJI;

    @SerializedName("duration")
    public final float LJII;

    @SerializedName("lyrics_offset")
    public final float LJIIIIZZ;

    @SerializedName("show_score")
    public final Boolean LJIIIZ;

    @SerializedName("mode")
    public final int LJIIJ;

    @SerializedName("cover_url")
    public final String LJIIJJI;

    @SerializedName("force_hide")
    public final boolean LJIIL;

    @SerializedName("sender_user_id")
    public final long LJIILIIL;

    @SerializedName("state")
    public final int LJIILJJIL;

    @SerializedName("order_info")
    public C269910AbC LJIILL;

    @SerializedName("play_flag")
    public final int LJIILLIIL;

    @SerializedName("start")
    public final float LJIIZILJ;

    @SerializedName("music_play_status")
    public final int LJIJ;

    @SerializedName("lyric_url")
    public String LJIJI;

    @SerializedName("song_type")
    public final int LJIJJ;

    @SerializedName("roomState")
    public final C0PVF LJIJJLI;

    @SerializedName("sync_index")
    public final int LJIL;

    @SerializedName("vid")
    public final String LJJ;

    @SerializedName("midi_url")
    public String LJJI;

    @SerializedName("midi_status")
    public final Integer LJJIFFI;

    @SerializedName("midi_cover")
    public Integer LJJII;

    @SerializedName("is_in_chorus")
    public final boolean LJJIII;

    @SerializedName("grid_y")
    public final float LJJIIJ;

    @SerializedName("midi_dress_id")
    public final String LJJIIJZLJL;

    @SerializedName("want_listen_info")
    public final C0APE LJJIIZ;

    @SerializedName("copyrighted_app_ids")
    public final List<Integer> LJJIIZI;

    @SerializedName("copyrighted_region_ids")
    public final List<String> LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;

    public final void LJJIZ() {
        this.LJ = null;
    }

    public final void LJJJ() {
        this.LJIJI = null;
    }

    public final void LJJJI() {
        this.LJJI = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PV8)) {
            return false;
        }
        C0PV8 c0pv8 = (C0PV8) obj;
        return this.LIZ == c0pv8.LIZ && this.LIZIZ == c0pv8.LIZIZ && this.LIZJ == c0pv8.LIZJ && this.LIZLLL == c0pv8.LIZLLL && Intrinsics.areEqual(this.LJ, c0pv8.LJ) && Float.compare(this.LJFF, c0pv8.LJFF) == 0 && this.LJI == c0pv8.LJI && Float.compare(this.LJII, c0pv8.LJII) == 0 && Float.compare(this.LJIIIIZZ, c0pv8.LJIIIIZZ) == 0 && Intrinsics.areEqual(this.LJIIIZ, c0pv8.LJIIIZ) && this.LJIIJ == c0pv8.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0pv8.LJIIJJI) && this.LJIIL == c0pv8.LJIIL && this.LJIILIIL == c0pv8.LJIILIIL && this.LJIILJJIL == c0pv8.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c0pv8.LJIILL) && this.LJIILLIIL == c0pv8.LJIILLIIL && Float.compare(this.LJIIZILJ, c0pv8.LJIIZILJ) == 0 && this.LJIJ == c0pv8.LJIJ && Intrinsics.areEqual(this.LJIJI, c0pv8.LJIJI) && this.LJIJJ == c0pv8.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c0pv8.LJIJJLI) && this.LJIL == c0pv8.LJIL && Intrinsics.areEqual(this.LJJ, c0pv8.LJJ) && Intrinsics.areEqual(this.LJJI, c0pv8.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c0pv8.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c0pv8.LJJII) && this.LJJIII == c0pv8.LJJIII && Float.compare(this.LJJIIJ, c0pv8.LJJIIJ) == 0 && Intrinsics.areEqual(this.LJJIIJZLJL, c0pv8.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c0pv8.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c0pv8.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c0pv8.LJJIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        List<C0AEK> list = this.LJ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + Float.floatToIntBits(this.LJFF)) * 31;
        long j2 = this.LJI;
        int iFloatToIntBits = (((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode2 = (((((iFloatToIntBits + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJIIJ) * 31) + this.LJIIJJI.hashCode()) * 31;
        int i2 = this.LJIIL ? 1231 : 1237;
        long j3 = this.LJIILIIL;
        int i3 = (((((iHashCode2 + i2) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31) + this.LJIILJJIL) * 31;
        C269910AbC c269910AbC = this.LJIILL;
        int iHashCode3 = (((((((i3 + (c269910AbC == null ? 0 : c269910AbC.hashCode())) * 31) + this.LJIILLIIL) * 31) + Float.floatToIntBits(this.LJIIZILJ)) * 31) + this.LJIJ) * 31;
        String str = this.LJIJI;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIJJ) * 31;
        C0PVF c0pvf = this.LJIJJLI;
        int iHashCode5 = (((iHashCode4 + (c0pvf == null ? 0 : c0pvf.hashCode())) * 31) + this.LJIL) * 31;
        String str2 = this.LJJ;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJJIFFI;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJJII;
        int iHashCode9 = (((((((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJJIIJ)) * 31) + this.LJJIIJZLJL.hashCode()) * 31;
        C0APE c0ape = this.LJJIIZ;
        int iHashCode10 = (iHashCode9 + (c0ape == null ? 0 : c0ape.hashCode())) * 31;
        List<Integer> list2 = this.LJJIIZI;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJJIJ;
        return iHashCode11 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return "KtvSeiModelCompat(anchorId=" + this.LIZ + ", cmd=" + this.LIZIZ + ", scene=" + this.LIZJ + ", lyricsType=" + this.LIZLLL + ", lyricsInfo=" + this.LJ + ", playTime=" + this.LJFF + ", id=" + this.LJI + ", duration=" + this.LJII + ", lyricsOffset=" + this.LJIIIIZZ + ", showScore=" + this.LJIIIZ + ", mode=" + this.LJIIJ + ", coverUrl=" + this.LJIIJJI + ", forceHide=" + this.LJIIL + ", senderUserID=" + this.LJIILIIL + ", state=" + this.LJIILJJIL + ", orderInfo=" + this.LJIILL + ", playFlag=" + this.LJIILLIIL + ", start=" + this.LJIIZILJ + ", musicPlayStatus=" + this.LJIJ + ", lyricsUrl=" + this.LJIJI + ", songType=" + this.LJIJJ + ", ktvRoomState=" + this.LJIJJLI + ", sync_index=" + this.LJIL + ", vId=" + this.LJJ + ", midiUrl=" + this.LJJI + ", midiStatus=" + this.LJJIFFI + ", midiCover=" + this.LJJII + ", isInChorus=" + this.LJJIII + ", ballPos=" + this.LJJIIJ + ", midiDressId=" + this.LJJIIJZLJL + ", wantListenInfo=" + this.LJJIIZ + ", copyrightedAppIds=" + this.LJJIIZI + ", copyrightedRegionIds=" + this.LJJIJ + ')';
    }

    public final float LIZJ() {
        return this.LJJIIJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final List<Integer> LJ() {
        return this.LJJIIZI;
    }

    public final List<String> LJFF() {
        return this.LJJIJ;
    }

    public final String LJI() {
        return this.LJIIJJI;
    }

    public final float LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIL;
    }

    public final long LJIIIZ() {
        return this.LJI;
    }

    public final C0PVF LJIIJ() {
        return this.LJIJJLI;
    }

    public final List<C0AEK> LJIIJJI() {
        return this.LJ;
    }

    public final float LJIIL() {
        return this.LJIIIIZZ;
    }

    public final int LJIILIIL() {
        return this.LIZLLL;
    }

    public final String LJIILL() {
        return this.LJIJI;
    }

    public final Integer LJIILLIIL() {
        return this.LJJII;
    }

    public final String LJIIZILJ() {
        return this.LJJIIJZLJL;
    }

    public final Integer LJIJ() {
        return this.LJJIFFI;
    }

    public final String LJIJI() {
        return this.LJJI;
    }

    public final int LJIJJ() {
        return this.LJIIJ;
    }

    public final int LJIJJLI() {
        return this.LJIJ;
    }

    public final C269910AbC LJIL() {
        return this.LJIILL;
    }

    public final int LJJ() {
        return this.LJIILLIIL;
    }

    public final float LJJI() {
        return this.LJFF;
    }

    public final int LJJIFFI() {
        return this.LIZJ;
    }

    public final float LJJIII() {
        return this.LJIIZILJ;
    }

    public final int LJJIIJ() {
        return this.LJIILJJIL;
    }

    public final String LJJIIJZLJL() {
        return this.LJJ;
    }

    public final C0APE LJJIIZ() {
        return this.LJJIIZ;
    }

    public final boolean LJJIJL() {
        return this.LJJIII;
    }

    public final boolean LJJIJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJJIL() {
        if (this.LJIJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL() {
        int i = this.LIZLLL;
        if (i != 3 && i != 2) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIZI() {
        int i = this.LIZJ;
        if (i != 3 && i != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJI() {
        if (this.LIZJ == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJJIJIIJIL() {
        if (this.LIZJ == 3) {
            return true;
        }
        return false;
    }

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LJJIJIIJI)) {
            this.LJJIJIIJI = String.valueOf(this.LIZ);
        }
        return this.LJJIJIIJI;
    }

    public final String LJJII() {
        if (TextUtils.isEmpty(this.LJJIJIIJIL)) {
            this.LJJIJIIJIL = String.valueOf(this.LJIILIIL);
        }
        return this.LJJIJIIJIL;
    }

    public final boolean LJJIJLIJ() {
        List<C0AEK> list = this.LJ;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        String str = this.LJIJI;
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIL(String str) {
        if (TextUtils.isEmpty(LIZIZ())) {
            return Intrinsics.areEqual(C0PVC.LJFF(), str);
        }
        return Intrinsics.areEqual(LIZIZ(), str);
    }

    public C0PV8(long j, int i, int i2, int i3, List<C0AEK> list, float f, long j2, float f2, float f3, Boolean bool, int i4, String coverUrl, boolean z, long j3, int i5, C269910AbC c269910AbC, int i6, float f4, int i7, String str, int i8, C0PVF c0pvf, int i9, String str2, String str3, Integer num, Integer num2, boolean z2, float f5, String midiDressId, C0APE c0ape, List<Integer> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(midiDressId, "midiDressId");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = list;
        this.LJFF = f;
        this.LJI = j2;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
        this.LJIIIZ = bool;
        this.LJIIJ = i4;
        this.LJIIJJI = coverUrl;
        this.LJIIL = z;
        this.LJIILIIL = j3;
        this.LJIILJJIL = i5;
        this.LJIILL = c269910AbC;
        this.LJIILLIIL = i6;
        this.LJIIZILJ = f4;
        this.LJIJ = i7;
        this.LJIJI = str;
        this.LJIJJ = i8;
        this.LJIJJLI = c0pvf;
        this.LJIL = i9;
        this.LJJ = str2;
        this.LJJI = str3;
        this.LJJIFFI = num;
        this.LJJII = num2;
        this.LJJIII = z2;
        this.LJJIIJ = f5;
        this.LJJIIJZLJL = midiDressId;
        this.LJJIIZ = c0ape;
        this.LJJIIZI = list2;
        this.LJJIJ = list3;
        this.LJJIJIIJI = "";
        this.LJJIJIIJIL = "";
    }
}
