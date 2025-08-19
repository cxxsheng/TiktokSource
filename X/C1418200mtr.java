package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0mtr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418200mtr implements IParamModel {

    @SerializedName("giftId")
    public Integer LIZ;

    @SerializedName("toUserId")
    public String LIZIZ;

    @SerializedName("giftCount")
    public Integer LIZJ;

    @SerializedName("giftSource")
    public String LIZLLL;

    @SerializedName("giftBuffLevel")
    public Integer LJ;

    @SerializedName("giftPrice")
    public Integer LJFF;

    @SerializedName("trackJsonString")
    public String LJI;

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
