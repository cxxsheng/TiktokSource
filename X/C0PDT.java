package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0PDT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDT implements IParamModel {

    @SerializedName("container_id")
    public String LIZ;

    @SerializedName("url")
    public String LIZIZ;

    @SerializedName("payload")
    public String LIZJ;

    @SerializedName("position")
    public String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(String str) {
        this.LIZJ = str;
    }

    public final void LJII(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZIZ = str;
    }
}
