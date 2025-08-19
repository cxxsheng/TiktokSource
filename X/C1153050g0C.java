package X;

import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153050g0C {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("url_regex_list")
    public String[] LIZIZ = new String[0];

    @SerializedName("optimize_v2")
    public boolean LIZJ = true;

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZ(C1546750qFC optContext) throws JSONException {
        Intrinsics.checkNotNullParameter(optContext, "optContext");
        JSONObject jSONObject = new JSONObject();
        if (this.LIZ) {
            jSONObject.put("skipBizLogic", true);
            jSONObject.put("asyncAdblockInit", true);
        }
        if (this.LIZJ) {
            jSONObject.put("skipAnimation", true);
            jSONObject.put("skipPageProvideView", true);
            UIUtils.INSTANCE.setEnableCacheScale(true);
            BulletDeviceUtils.INSTANCE.getClass();
            BulletDeviceUtils.LIZIZ = true;
        }
        optContext.LIZIZ(jSONObject, new JSONObject());
    }
}
