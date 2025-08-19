package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0PKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647370PKq implements IParamModel {

    @SerializedName("giftId")
    public Long LIZ;

    @SerializedName("toUserId")
    public Long LIZIZ;

    @SerializedName("secToUserId")
    public String LIZJ;

    @SerializedName("count")
    public Integer LIZLLL;

    @SerializedName("diamondCount")
    public Integer LJ;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Long LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
