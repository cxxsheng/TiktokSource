package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469900IOb {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL = 1;
    public String LJ;

    public final String LIZIZ() {
        HashMap map = new HashMap();
        map.put("scene_id", this.LIZ);
        map.put("brief_scene_id", this.LIZIZ);
        map.put("auto_play", Integer.valueOf(this.LIZJ));
        map.put("mute", 0);
        map.put("card_cnt", Integer.valueOf(this.LIZLLL));
        map.put("json", this.LJ);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
    }

    public C469900IOb(String str) {
        this.LIZ = str;
    }

    public final void LIZ(String str) {
        this.LJ = str;
        if (PlayerSettingCenter.getSCPreloadConfigOpt() || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "preload_strategy"), "name");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.pre1.PreloadScene", "setConfigJsonString", "org/json/JSONException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("Scene", e.toString());
            }
        }
    }
}
