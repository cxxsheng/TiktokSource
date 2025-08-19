package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0y4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847930y4y implements IParamModel {

    @SerializedName("filter_not_friend_user")
    public Boolean LIZ;

    @SerializedName("filter_group_chat")
    public Boolean LIZIZ;

    @SerializedName("filter_count")
    public Integer LIZJ;

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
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
