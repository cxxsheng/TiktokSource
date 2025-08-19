package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21178317nW implements IParamModel {

    @SerializedName("status")
    public Integer LIZ;

    @SerializedName("type")
    public String LIZIZ;

    @SerializedName("exchange_session_id")
    public String LIZJ;

    @SerializedName("added_diamonds")
    public Integer LIZLLL;

    @SerializedName("error_code")
    public Integer LJ;

    @SerializedName("error_msg")
    public String LJFF;

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
