package X;

import com.bytedance.gamecenter.base.order.SdkInitStatusEnum;
import org.json.JSONObject;

/* renamed from: X.11Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19534111Nw {
    public final JSONObject LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C11O5 LIZLLL;
    public final long LJ;
    public final int LJFF;
    public SdkInitStatusEnum LJI = SdkInitStatusEnum.DEFAULT;

    public C19534111Nw(JSONObject jSONObject) {
        this.LIZ = jSONObject;
        if (jSONObject != null) {
            this.LIZIZ = jSONObject.optInt("service_id");
            this.LIZJ = jSONObject.optInt("method_id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
            if (jSONObjectOptJSONObject != null) {
                this.LIZLLL = new C11O5(jSONObjectOptJSONObject);
            }
            this.LJ = jSONObject.optLong("log_id");
            this.LJFF = jSONObject.optInt("message_state", 0);
        }
    }
}
