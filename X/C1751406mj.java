package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1751406mj implements IParamModel {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("single_privilege_detail")
    public C1751506mk LIZIZ;

    @SerializedName("detail_url")
    public String LIZJ;

    @SerializedName("video_start_index")
    public Integer LIZLLL;

    @SerializedName("need_ban_record")
    public Boolean LJ;

    @SerializedName("need_history_start")
    public Boolean LJFF;

    @SerializedName("extra_map")
    public JsonObject LJI;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final JsonObject LIZIZ() {
        return this.LJI;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final C1751506mk LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
