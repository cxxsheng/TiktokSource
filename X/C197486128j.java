package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.128j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197486128j implements IParamModel {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("action")
    public Integer LIZIZ;

    @SerializedName("streamingInfo")
    public C197489128m LIZJ;

    @SerializedName("supplierSdkInfo")
    public C129E LIZLLL;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final C197489128m LIZIZ() {
        return this.LIZJ;
    }

    public final C129E LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
