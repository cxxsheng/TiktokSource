package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0n0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422590n0w implements IParamModel {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("showCancel")
    public Boolean LIZJ;

    @SerializedName("confirmText")
    public String LIZLLL;

    @SerializedName("cancelText")
    public String LJ;

    @SerializedName("tapMaskToDismiss")
    public Boolean LJFF;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final Boolean LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
