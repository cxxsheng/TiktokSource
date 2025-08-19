package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646930PIy implements IParamModel {

    @SerializedName("accessKey")
    public String LIZ;

    @SerializedName("channel")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
