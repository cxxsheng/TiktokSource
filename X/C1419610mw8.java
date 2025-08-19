package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419610mw8 implements IParamModel {

    @SerializedName("autoOpenSchema")
    public String LIZ;

    @SerializedName("toast")
    public String LIZIZ;

    @SerializedName("delayTime")
    public String LIZJ;

    @SerializedName("loadingToast")
    public String LIZLLL;

    @SerializedName("errorToast")
    public String LJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
