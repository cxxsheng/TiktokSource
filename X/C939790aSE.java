package X;

import com.bytedance.android.live.browser.jsbridge.base.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0aSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939790aSE implements IParamModel {

    @SerializedName("enter_from_merge")
    public String LIZ;

    @SerializedName("enter_method")
    public String LIZIZ;

    @SerializedName("user_id")
    public String LIZJ;

    @SerializedName("sec_user_id")
    public String LIZLLL;

    @SerializedName("room_id")
    public String LJ;

    @SerializedName("follow_status")
    public Integer LJFF;

    @SerializedName("args")
    public C939810aSG LJI;

    public final C939810aSG LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.base.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
