package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Paddings;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354491GzM {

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
    public C1639620sez LJIILIIL;

    @SerializedName("foreground")
    public HashMap<String, C2354491GzM> LJIILJJIL = new HashMap<>();

    @SerializedName("background")
    public HashMap<String, C2354491GzM> LJIILL = new HashMap<>();

    @SerializedName("layers")
    public List<C1641750siQ> LJIILLIIL;

    public final List<DataSource.Layer> LIZ() {
        DataSource.MaskContainer maskContainer;
        Paddings paddings;
        Paddings paddings2;
        if (this.LJIILLIIL == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C1641750siQ c1641750siQ : this.LJIILLIIL) {
            c1641750siQ.getClass();
            DataSource.Layer layer = new DataSource.Layer();
            layer.name = c1641750siQ.LIZ;
            int i = c1641750siQ.LIZIZ;
            layer.type = i;
            if (i != 0 && i != 1) {
                if (i == 2) {
                    layer.alphaArea = new DataSource.Area(c1641750siQ.LJ);
                    layer.rgbArea = new DataSource.Area(c1641750siQ.LIZLLL);
                }
            } else {
                layer.enableTap = c1641750siQ.LIZJ;
            }
            C2354531GzQ c2354531GzQ = c1641750siQ.LJI;
            if (c2354531GzQ != null) {
                if (c2354531GzQ.LJ != null && c2354531GzQ.LIZLLL != null) {
                    maskContainer = new DataSource.MaskContainer();
                    maskContainer.containerType = c2354531GzQ.LIZ;
                    maskContainer.alignType = c2354531GzQ.LIZIZ;
                    maskContainer.alphaArea = new DataSource.Area(c2354531GzQ.LJ);
                    maskContainer.rgbArea = new DataSource.Area(c2354531GzQ.LIZLLL);
                    int[] iArr = c2354531GzQ.LIZJ;
                    if (iArr != null && iArr.length == 4) {
                        paddings = new Paddings(iArr[1], iArr[3], iArr[0], iArr[2]);
                    } else {
                        paddings = null;
                    }
                    maskContainer.contentPadding = paddings;
                    int[] iArr2 = c2354531GzQ.LJI;
                    if (iArr2 != null && c2354531GzQ.LJFF != null) {
                        if (iArr2.length != 4) {
                            paddings2 = null;
                        } else {
                            paddings2 = new Paddings(iArr2[1], iArr2[3], iArr2[0], iArr2[2]);
                        }
                        maskContainer.flexPadding = paddings2;
                        int[] iArr3 = c2354531GzQ.LJFF;
                        maskContainer.anchorPoint = new int[]{iArr3[0], iArr3[1]};
                        maskContainer.disableFlexX = c2354531GzQ.LJII;
                        maskContainer.disableFlexY = c2354531GzQ.LJIIIIZZ;
                    }
                    maskContainer.fallbackLayer = c2354531GzQ.LJIIIZ;
                } else {
                    maskContainer = null;
                }
                layer.maskContainer = maskContainer;
            }
            arrayList.add(layer);
        }
        return arrayList;
    }
}
