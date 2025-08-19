package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nuq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457250nuq implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("durationLimit")
    public Integer LIZIZ;

    @SerializedName("params")
    public C1457260nur LIZJ;

    @SerializedName("commonRecordTips")
    public String LIZLLL;

    @SerializedName("customRecordTips")
    public String LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1457260nur LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
