package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Paddings;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354511GzO {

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
    public List<C2354561GzT> LJIIJJI;

    public final List<DataSource.Layer> LIZ() {
        DataSource.MaskContainer maskContainer;
        Paddings paddings;
        Paddings paddings2;
        int[] iArr;
        if (this.LJIIJJI == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C2354561GzT c2354561GzT : this.LJIIJJI) {
            c2354561GzT.getClass();
            DataSource.Layer layer = new DataSource.Layer();
            layer.name = c2354561GzT.LIZ;
            int i = c2354561GzT.LIZIZ;
            layer.type = i;
            if (i != 0 && i != 1) {
                if (i == 2 && (iArr = c2354561GzT.LJ) != null && c2354561GzT.LIZLLL != null) {
                    layer.alphaArea = new DataSource.Area(iArr);
                    layer.rgbArea = new DataSource.Area(c2354561GzT.LIZLLL);
                }
            } else {
                layer.enableTap = c2354561GzT.LIZJ;
            }
            C2354541GzR c2354541GzR = c2354561GzT.LJI;
            if (c2354541GzR != null) {
                if (c2354541GzR.LJ != null && c2354541GzR.LIZLLL != null) {
                    maskContainer = new DataSource.MaskContainer();
                    maskContainer.containerType = c2354541GzR.LIZ;
                    maskContainer.alignType = c2354541GzR.LIZIZ;
                    maskContainer.alphaArea = new DataSource.Area(c2354541GzR.LJ);
                    maskContainer.rgbArea = new DataSource.Area(c2354541GzR.LIZLLL);
                    int[] iArr2 = c2354541GzR.LIZJ;
                    if (iArr2 != null && iArr2.length == 4) {
                        paddings = new Paddings(iArr2[1], iArr2[3], iArr2[0], iArr2[2]);
                    } else {
                        paddings = null;
                    }
                    maskContainer.contentPadding = paddings;
                    int[] iArr3 = c2354541GzR.LJI;
                    if (iArr3 != null && c2354541GzR.LJFF != null) {
                        if (iArr3.length != 4) {
                            paddings2 = null;
                        } else {
                            paddings2 = new Paddings(iArr3[1], iArr3[3], iArr3[0], iArr3[2]);
                        }
                        maskContainer.flexPadding = paddings2;
                        int[] iArr4 = c2354541GzR.LJFF;
                        maskContainer.anchorPoint = new int[]{iArr4[0], iArr4[1]};
                        maskContainer.disableFlexX = c2354541GzR.LJII;
                        maskContainer.disableFlexY = c2354541GzR.LJIIIIZZ;
                    }
                    maskContainer.fallbackLayer = c2354541GzR.LJIIIZ;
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
