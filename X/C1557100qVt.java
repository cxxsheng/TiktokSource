package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0qVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557100qVt implements IParamModel {

    @SerializedName("url")
    public String LIZ;

    @SerializedName("replace")
    public Boolean LIZIZ;

    @SerializedName("replaceType")
    public String LIZJ;

    @SerializedName("initialProps")
    public JsonObject LIZLLL;

    @SerializedName("useSysBrowser")
    public Boolean LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> LJFF;

    public final Map<String, Object> LIZ() {
        return this.LJFF;
    }

    public final JsonObject LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
