package X;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12ZN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZN implements IResultModel {

    @SerializedName("code")
    public Number LIZ;

    @SerializedName("data")
    public C12ZO LIZIZ;

    @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
    public final String empty() {
        return IResultModel.DefaultImpls.empty(this);
    }

    public final void LIZ(Number number) {
        this.LIZ = number;
    }

    public final void LIZIZ(C12ZO c12zo) {
        this.LIZIZ = c12zo;
    }
}
