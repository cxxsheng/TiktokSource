package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430950nEQ implements IParamModel {

    @SerializedName("filename")
    public String LIZ;

    @SerializedName("dataURL")
    public String LIZIZ;

    @SerializedName("extension")
    public String LIZJ;

    @SerializedName("saveToAlbum")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
