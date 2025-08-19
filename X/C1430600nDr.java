package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430600nDr implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("videoId")
    public String LIZIZ;

    @SerializedName("adrDuplicateDetect")
    public Integer LIZJ;

    @SerializedName("anchorId")
    public String LIZLLL;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
