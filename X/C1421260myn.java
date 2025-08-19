package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0myn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421260myn implements IParamModel {

    @SerializedName("mute")
    public Boolean LIZ;

    @SerializedName("long_mute")
    public Boolean LIZIZ;

    @SerializedName("stop_live_play")
    public Boolean LIZJ;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
