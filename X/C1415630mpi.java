package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0mpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415630mpi implements IParamModel {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("message")
    public String LIZIZ;

    @SerializedName("actionButton")
    public String LIZJ;

    @SerializedName("cancelButton")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
