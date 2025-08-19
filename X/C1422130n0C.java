package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0n0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422130n0C implements IParamModel {

    @SerializedName("socketTaskID")
    public String LIZ;

    @SerializedName("containerID")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
