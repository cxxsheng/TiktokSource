package X;

import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JV8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JV8 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.LJI;
        if (str != null) {
            jSONObject.put("open_id", str);
        }
        jSONObject.put("aweme_id", this.LIZ);
        jSONObject.put(Constants.APP_ID, this.LIZIZ);
        jSONObject.put("aid", this.LIZJ);
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZLLL);
        String str2 = this.LJII;
        if (str2 != null) {
            jSONObject.put("device_id", str2);
        }
        String str3 = this.LJIIIIZZ;
        if (str3 != null) {
            jSONObject.put("device_platform", str3);
        }
        String str4 = this.LJIIIZ;
        if (str4 != null) {
            jSONObject.put("version_code", str4);
        }
        jSONObject.put("strongly_check_bc", this.LJ);
        jSONObject.put("capacity_name", this.LJFF);
        return jSONObject;
    }

    public C0JV8(String awemeid, String appid, long j, long j2, String stronglycheckbc) {
        Intrinsics.checkNotNullParameter(awemeid, "awemeid");
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(stronglycheckbc, "stronglycheckbc");
        this.LIZ = awemeid;
        this.LIZIZ = appid;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = stronglycheckbc;
        this.LJFF = "showLivePreview";
    }
}
