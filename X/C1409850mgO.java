package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409850mgO implements IParamModel {

    @SerializedName("maxLength")
    public Integer LIZ;

    @SerializedName("placeHolder")
    public String LIZIZ;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
