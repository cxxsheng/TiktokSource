package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428280nA7 implements IParamModel {

    @SerializedName("isDisableAutoJump")
    public Boolean LIZ;

    @SerializedName("cameraOnly")
    public boolean LIZIZ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
