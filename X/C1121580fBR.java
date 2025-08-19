package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0fBR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121580fBR implements IParamModel {

    @SerializedName("sceneName")
    public String LIZ;

    @SerializedName("enterFrom")
    public String LIZIZ;

    @SerializedName("passControlLevel")
    public String LIZJ;

    @SerializedName("guideStyleType")
    public String LIZLLL;

    @SerializedName("needLoading")
    public Integer LJ;

    @SerializedName("extraParams")
    public JsonObject LJFF;

    @SerializedName("needFrequency")
    public Boolean LJI;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
