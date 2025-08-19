package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1222, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1222 implements IParamModel {

    @SerializedName("downloadPage")
    public String LIZ;

    @SerializedName("cloudGameId")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
