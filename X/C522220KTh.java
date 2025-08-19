package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0KTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522220KTh implements IParamModel {

    @SerializedName("mediaType")
    public List<String> LIZ;

    @SerializedName("maxCount")
    public Integer LIZIZ;

    @SerializedName("sourceType")
    public String LIZJ;

    @SerializedName("cameraType")
    public String LIZLLL;

    @SerializedName("imageParams")
    public C522210KTg LJ;

    @SerializedName("videoParams")
    public C522230KTi LJFF;

    @SerializedName("needBase64Data")
    public Boolean LJI;

    @SerializedName("saveToPhotoAlbum")
    public Boolean LJII;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
