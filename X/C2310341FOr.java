package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1FOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310341FOr {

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

    @SerializedName("layers")
    public final List<C2310351FOs> LJIIJJI;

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

    public final Map<String, Map<String, DataSource.Element>> LJFF() {
        return this.LJIIJ;
    }

    public final int[] LJI() {
        return this.LJIIIZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LIZJ;
    }

    public final int LJIIIZ() {
        return this.LJII;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public final List<DataSource.Layer> LJ() {
        if (this.LJIIJJI == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C2310351FOs c2310351FOs : this.LJIIJJI) {
            DataSource.Layer layer = new DataSource.Layer();
            layer.name = c2310351FOs.LIZJ();
            int iLJ = c2310351FOs.LJ();
            layer.type = iLJ;
            if (iLJ != 0 && iLJ != 1) {
                if (iLJ == 2) {
                    layer.alphaArea = new DataSource.Area(c2310351FOs.LIZ());
                    layer.rgbArea = new DataSource.Area(c2310351FOs.LIZLLL());
                }
            } else {
                layer.enableTap = c2310351FOs.LIZIZ();
            }
            arrayList.add(layer);
        }
        return arrayList;
    }
}
