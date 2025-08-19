package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Q9P, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9P implements IParamModel {

    @SerializedName("appId")
    public String LIZ;

    @SerializedName("appToken")
    public String LIZIZ;

    @SerializedName("cluster")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }
}
