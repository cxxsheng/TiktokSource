package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pe2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653870Pe2 {

    @SerializedName("song_id")
    public final Long LIZ;

    @SerializedName("duration")
    public final float LIZIZ;

    @SerializedName("anchor")
    public final String LIZJ;

    @SerializedName("song_title")
    public final String LIZLLL;

    @SerializedName("original_model")
    public final C653440PdL LJ;

    @SerializedName("accompany_model")
    public final C653440PdL LJFF;

    @SerializedName("lyric_model")
    public final C653420PdJ LJI;

    @SerializedName("midi_path")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653870Pe2)) {
            return false;
        }
        C653870Pe2 c653870Pe2 = (C653870Pe2) obj;
        return Intrinsics.areEqual(this.LIZ, c653870Pe2.LIZ) && Float.compare(this.LIZIZ, c653870Pe2.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c653870Pe2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c653870Pe2.LIZLLL) && Intrinsics.areEqual(this.LJ, c653870Pe2.LJ) && Intrinsics.areEqual(this.LJFF, c653870Pe2.LJFF) && Intrinsics.areEqual(this.LJI, c653870Pe2.LJI) && Intrinsics.areEqual(this.LJII, c653870Pe2.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C653440PdL c653440PdL = this.LJ;
        int iHashCode4 = (iHashCode3 + (c653440PdL == null ? 0 : c653440PdL.hashCode())) * 31;
        C653440PdL c653440PdL2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c653440PdL2 == null ? 0 : c653440PdL2.hashCode())) * 31;
        C653420PdJ c653420PdJ = this.LJI;
        int iHashCode6 = (iHashCode5 + (c653420PdJ == null ? 0 : c653420PdJ.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongSourceModel(songId=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", anchor=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", origin=");
        sb.append(this.LJ);
        sb.append(", accompany=");
        sb.append(this.LJFF);
        sb.append(", lyric=");
        sb.append(this.LJI);
        sb.append(", midiFilePath=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C653440PdL LIZIZ() {
        return this.LJFF;
    }

    public final C653420PdJ LIZJ() {
        return this.LJI;
    }

    public final C653440PdL LIZLLL() {
        return this.LJ;
    }

    public final Long LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public static C653870Pe2 LIZ(C653870Pe2 c653870Pe2) {
        Long l = c653870Pe2.LIZ;
        float f = c653870Pe2.LIZIZ;
        String str = c653870Pe2.LIZJ;
        String str2 = c653870Pe2.LIZLLL;
        C653440PdL c653440PdL = c653870Pe2.LJ;
        C653440PdL c653440PdL2 = c653870Pe2.LJFF;
        C653420PdJ c653420PdJ = c653870Pe2.LJI;
        String str3 = c653870Pe2.LJII;
        c653870Pe2.getClass();
        return new C653870Pe2(l, f, str, str2, c653440PdL, c653440PdL2, c653420PdJ, str3);
    }

    public C653870Pe2(Long l, float f, String str, String str2, C653440PdL c653440PdL, C653440PdL c653440PdL2, C653420PdJ c653420PdJ, String str3) {
        this.LIZ = l;
        this.LIZIZ = f;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = c653440PdL;
        this.LJFF = c653440PdL2;
        this.LJI = c653420PdJ;
        this.LJII = str3;
    }
}
