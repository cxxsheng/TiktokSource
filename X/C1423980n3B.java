package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423980n3B implements IParamModel {

    @SerializedName("enterFrom")
    public String LIZ;

    @SerializedName("enterMethod")
    public String LIZIZ;

    @SerializedName("roomID")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
