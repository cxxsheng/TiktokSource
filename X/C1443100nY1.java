package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443100nY1 implements IParamModel {

    @SerializedName("maxFileSize")
    public Integer LIZ;

    @SerializedName("maxSelectCount")
    public Integer LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
