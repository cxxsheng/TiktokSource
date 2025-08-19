package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Paddings;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354501GzN {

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

    @SerializedName("layers")
    public List<C2354551GzS> LJIIJJI;

    public final List<DataSource.Layer> LIZ() {
        DataSource.MaskContainer maskContainer;
        Paddings paddings;
        Paddings paddings2;
        if (this.LJIIJJI == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C2354551GzS c2354551GzS : this.LJIIJJI) {
            c2354551GzS.getClass();
            DataSource.Layer layer = new DataSource.Layer();
            layer.name = c2354551GzS.LIZ;
            int i = c2354551GzS.LIZIZ;
            layer.type = i;
            if (i != 0 && i != 1) {
                if (i == 2) {
                    layer.alphaArea = new DataSource.Area(c2354551GzS.LJ);
                    layer.rgbArea = new DataSource.Area(c2354551GzS.LIZLLL);
                }
            } else {
                layer.enableTap = c2354551GzS.LIZJ;
            }
            C2354521GzP c2354521GzP = c2354551GzS.LJI;
            if (c2354521GzP != null) {
                if (c2354521GzP.LJ != null && c2354521GzP.LIZLLL != null) {
                    maskContainer = new DataSource.MaskContainer();
                    maskContainer.containerType = c2354521GzP.LIZ;
                    maskContainer.alignType = c2354521GzP.LIZIZ;
                    maskContainer.alphaArea = new DataSource.Area(c2354521GzP.LJ);
                    maskContainer.rgbArea = new DataSource.Area(c2354521GzP.LIZLLL);
                    int[] iArr = c2354521GzP.LIZJ;
                    if (iArr != null && iArr.length == 4) {
                        paddings = new Paddings(iArr[1], iArr[3], iArr[0], iArr[2]);
                    } else {
                        paddings = null;
                    }
                    maskContainer.contentPadding = paddings;
                    int[] iArr2 = c2354521GzP.LJI;
                    if (iArr2 != null && c2354521GzP.LJFF != null) {
                        if (iArr2.length != 4) {
                            paddings2 = null;
                        } else {
                            paddings2 = new Paddings(iArr2[1], iArr2[3], iArr2[0], iArr2[2]);
                        }
                        maskContainer.flexPadding = paddings2;
                        int[] iArr3 = c2354521GzP.LJFF;
                        maskContainer.anchorPoint = new int[]{iArr3[0], iArr3[1]};
                        maskContainer.disableFlexX = c2354521GzP.LJII;
                        maskContainer.disableFlexY = c2354521GzP.LJIIIIZZ;
                    }
                    maskContainer.fallbackLayer = c2354521GzP.LJIIIZ;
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
