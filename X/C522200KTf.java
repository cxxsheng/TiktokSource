package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522200KTf implements IParamModel {

    @SerializedName("mediaType")
    public List<String> LIZ;

    @SerializedName("maxCount")
    public Integer LIZIZ;

    @SerializedName("sourceType")
    public String LIZJ;

    @SerializedName("cameraType")
    public String LIZLLL;

    @SerializedName("imageParams")
    public C522180KTd LJ;

    @SerializedName("videoParams")
    public C522190KTe LJFF;

    @SerializedName("needBase64Data")
    public Boolean LJI;

    @SerializedName("saveToPhotoAlbum")
    public Boolean LJII;

    @SerializedName("url")
    public String LJIIIIZZ = "";

    @SerializedName("header")
    public Map<String, ? extends Object> LJIIIZ;

    @SerializedName("params")
    public Map<String, ? extends Object> LJIIJ;

    @SerializedName("needCommonParams")
    public Boolean LJIIJJI;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
