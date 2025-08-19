package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647160PJv implements IParamModel {

    @SerializedName("maxImageCount")
    public Integer LIZ;

    @SerializedName("privacyCert")
    public String LIZIZ;

    @SerializedName("bottomViewTitle")
    public String LIZJ;

    @SerializedName("nextButtonTitle")
    public String LIZLLL;

    @SerializedName("limitTips")
    public String LJ;

    @SerializedName("selectedImageCount")
    public Integer LJFF;

    @SerializedName("maxFileSize")
    public Integer LJI;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
