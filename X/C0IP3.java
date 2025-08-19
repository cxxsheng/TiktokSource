package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0IP3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IP3 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;

    public final Map<String, Object> LIZIZ() {
        HashMap map = new HashMap();
        map.put("file_id", LIZLLL(2));
        map.put("media_type", "mask");
        map.put("file_size", Long.valueOf(this.LJ));
        map.put("bitrate", Integer.valueOf(LIZJ(6)));
        String strLIZLLL = LIZLLL(1);
        if (!TextUtils.isEmpty(strLIZLLL)) {
            map.put("urls", new String[]{strLIZLLL});
        }
        map.put("file_hash", LIZLLL(3));
        return map;
    }

    public final int LIZJ(int i) {
        if (i != 6) {
            if (i != 7) {
                return -1;
            }
            return this.LJI;
        }
        return this.LJFF;
    }

    public final String LIZLLL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "";
                    }
                    return this.LIZLLL;
                }
                return this.LIZJ;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = jSONObject.optString("version");
            this.LIZIZ = jSONObject.optString("barrage_mask_url");
            this.LIZJ = jSONObject.optString("file_id");
            this.LIZLLL = jSONObject.optString("file_hash");
            this.LJ = jSONObject.optLong("file_size");
            jSONObject.optLong("updated_at");
            this.LJFF = jSONObject.optInt("bitrate");
            this.LJI = jSONObject.optInt("head_len");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.BarrageMaskInfo", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
    }
}
