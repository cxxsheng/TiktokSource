package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0xoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837530xoC implements IParamModel {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("uid")
    public String LIZIZ;

    @SerializedName("sec_uid")
    public String LIZJ;

    @SerializedName("cid")
    public String LIZLLL;

    @SerializedName("msg_type")
    public Integer LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public JsonObject LJFF;

    @SerializedName("need_error_code")
    public Boolean LJI;

    @SerializedName("need_snack_bar")
    public Boolean LJII;

    @SerializedName("ext")
    public String LJIIIIZZ;

    @SerializedName("mobs")
    public String LJIIIZ;

    @SerializedName("source")
    public String LJIIJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final Boolean LJFF() {
        return this.LJI;
    }

    public final Boolean LJI() {
        return this.LJII;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
