package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1FOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2310191FOc {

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
    public Map<String, Map<String, DataSource.Element>> LJIIJ;

    @SerializedName("vibrate_path")
    public String LJIIJJI;

    @SerializedName("has_audio")
    public int LJIIL;

    @SerializedName("icons")
    public C1FIA LJIILIIL;

    @SerializedName("foreground")
    public HashMap<String, C2310191FOc> LJIILJJIL = new HashMap<>();

    @SerializedName("background")
    public HashMap<String, C2310191FOc> LJIILL = new HashMap<>();

    @SerializedName("layers")
    public List<Object> LJIILLIIL;
}
