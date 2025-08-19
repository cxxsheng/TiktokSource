package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1DW8, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DW8 {

    @SerializedName("music_cover")
    public C1C7T LIZ;

    @SerializedName("music_singer")
    public String LIZIZ;

    @SerializedName("lyrics")
    public List<C1DW6> LIZJ;

    @SerializedName("music_name")
    public String LIZLLL;

    @SerializedName("music_id")
    public String LJ;

    @SerializedName("music_duration")
    public Double LJFF;

    @SerializedName("music_timestamp")
    public Double LJI;

    @SerializedName("system_timestamp")
    public Double LJII;

    @SerializedName("play_range_length")
    public Double LJIIIIZZ;

    @SerializedName("play_range_location")
    public Double LJIIIZ;

    public C1DW8() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void LIZ(Double d) {
        this.LJI = d;
    }

    public final void LIZIZ(Double d) {
        this.LJIIIIZZ = d;
    }

    public final void LIZJ(Double d) {
        this.LJIIIZ = d;
    }

    public final void LIZLLL(Double d) {
        this.LJII = d;
    }

    public C1DW8(C1C7T c1c7t, String str, List<C1DW6> list, String str2, String str3, Double d, Double d2, Double d3, Double d4, Double d5) {
        this.LIZ = c1c7t;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = d;
        this.LJI = d2;
        this.LJII = d3;
        this.LJIIIIZZ = d4;
        this.LJIIIZ = d5;
    }
}
