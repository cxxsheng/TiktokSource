package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439960nSx implements IParamModel {

    @SerializedName("memory_rest")
    public Boolean LIZ;

    @SerializedName("cpu_usage")
    public Boolean LIZIZ;

    @SerializedName("temperature")
    public Boolean LIZJ;

    @SerializedName("fps")
    public Boolean LIZLLL;

    @SerializedName("batteryLevel")
    public Boolean LJ;

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZ;
    }

    public final Boolean LJ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
