package X;

import com.bytedance.android.gamecp.base.orderdownload.GameDownloadSdkInitStatusEnum;
import org.json.JSONObject;

/* renamed from: X.11Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19534011Nv {
    public final JSONObject LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C11O4 LIZLLL;
    public final long LJ;
    public final int LJFF;
    public GameDownloadSdkInitStatusEnum LJI = GameDownloadSdkInitStatusEnum.DEFAULT;

    public C19534011Nv(JSONObject jSONObject) {
        this.LIZ = jSONObject;
        if (jSONObject != null) {
            this.LIZIZ = jSONObject.optInt("service_id");
            this.LIZJ = jSONObject.optInt("method_id");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
            if (jSONObjectOptJSONObject != null) {
                this.LIZLLL = new C11O4(jSONObjectOptJSONObject);
            }
            this.LJ = jSONObject.optLong("log_id");
            this.LJFF = jSONObject.optInt("message_state", 0);
        }
    }
}
