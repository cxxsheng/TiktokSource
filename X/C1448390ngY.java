package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ngY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448390ngY implements IParamModel {

    @SerializedName("game_id")
    public String LIZ;

    @SerializedName("anchor_id")
    public String LIZIZ;

    @SerializedName("status")
    public Integer LIZJ = 0;

    @SerializedName("promoting_quantity")
    public Integer LIZLLL = 0;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
