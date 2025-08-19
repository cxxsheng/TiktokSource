package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928380a9p {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list) throws JSONException {
        Iterator it;
        if (!SettingsManager.getInstance().getBooleanValue("live_invalid_filter_setting", true)) {
            return;
        }
        LiveOuterService.LLLLLLIL().LLIILZL();
        if (C2329561G0p.LIZ.hasPluginInstalled() || list == null || (it = list.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme != null && (aweme.isLive() || aweme.isVS())) {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LJJIII();
                    C904940ZVh c904940ZVh = C904940ZVh.LIZ;
                    PreviewScene previewScene = PreviewScene.SHARE_LIVE_FEED;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("aweme_id", aweme.getAid());
                    jSONObject.put("request_id", aweme.getRequestId());
                    c904940ZVh.LIZLLL(previewScene, "plugin_not_installed", jSONObject);
                }
                it.remove();
            }
        }
    }
}
