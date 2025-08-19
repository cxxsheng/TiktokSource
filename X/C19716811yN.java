package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.11yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19716811yN implements IParamModel {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LIZ;

    @SerializedName("log_extra")
    public JsonObject LIZIZ;

    @SerializedName("react_id")
    public String LIZJ;

    @SerializedName("enter_from")
    public String LIZLLL;

    @SerializedName("aweme_id")
    public String LJ;

    @SerializedName("init_index")
    public Integer LJFF;

    @SerializedName("current_time")
    public Integer LJI;

    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
