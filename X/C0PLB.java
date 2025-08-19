package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PLB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLB implements IParamModel {

    @SerializedName("game_id")
    public String LIZ;

    @SerializedName("room_id")
    public String LIZIZ;

    @SerializedName("anchor_id")
    public String LIZJ;

    @SerializedName("enter_from")
    public String LIZLLL;

    @SerializedName("start_page")
    public String LJ;

    @SerializedName("coupon_type")
    public String LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
