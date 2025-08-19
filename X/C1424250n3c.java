package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0n3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424250n3c implements IParamModel {

    @SerializedName("panel")
    public String LIZ;

    @SerializedName("effectId")
    public String LIZIZ;

    @SerializedName("isApplied")
    public Boolean LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
