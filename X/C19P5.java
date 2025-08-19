package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.19P5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19P5 implements IParamModel {

    @SerializedName("platform")
    public Integer LIZ;

    @SerializedName("miniId")
    public String LIZIZ;

    @SerializedName("miniPath")
    public String LIZJ;

    @SerializedName("webUrl")
    public String LIZLLL;

    @SerializedName("trackParams")
    public String LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
