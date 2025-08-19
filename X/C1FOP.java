package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;

/* renamed from: X.1FOP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FOP {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZ;

    @SerializedName("align")
    public int LIZIZ;

    @SerializedName("v")
    public int LIZJ;

    @SerializedName("f")
    public int LIZLLL;

    @SerializedName("w")
    public int LJ;

    @SerializedName("h")
    public int LJFF;

    @SerializedName("videoW")
    public int LJI;

    @SerializedName("videoH")
    public int LJII;

    @SerializedName("aFrame")
    public int[] LJIIIIZZ;

    @SerializedName("rgbFrame")
    public int[] LJIIIZ;

    @SerializedName("masks")
    public Map<String, ? extends Map<String, DataSource.Element>> LJIIJ;

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int[] LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Map<String, Map<String, DataSource.Element>> LJ() {
        return this.LJIIJ;
    }

    public final int[] LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }
}
