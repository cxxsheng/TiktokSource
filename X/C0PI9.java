package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PI9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PI9 implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("mediaType")
    public Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
