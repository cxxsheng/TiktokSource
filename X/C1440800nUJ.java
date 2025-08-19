package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0nUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440800nUJ implements IParamModel {

    @SerializedName("isShowNotPreviewOption")
    public Boolean LIZ;

    @SerializedName("visibleType")
    public Integer LIZIZ;

    @SerializedName("userList")
    public List<? extends User> LIZJ;

    public final List<User> LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
