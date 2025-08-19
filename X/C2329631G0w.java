package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.ml.api.ISmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329631G0w {
    public static C1G11 LIZ;

    @JvmStatic
    public static final synchronized void LIZ(String str, String str2) {
        C1G11 c1g11 = LIZ;
        if (c1g11 != null && TextUtils.equals(c1g11.LIZIZ, str) && TextUtils.equals(c1g11.LIZJ, str2)) {
            c1g11.LIZLLL = true;
        }
    }

    @JvmStatic
    public static final synchronized void LIZJ(boolean z, boolean z2) {
        int i;
        C1G11 c1g11 = LIZ;
        if (c1g11 != null && ProfilePreloadHelper.LJII(c1g11.LIZJ, c1g11.LIZIZ)) {
            if (z2) {
                LIZIZ(4, c1g11.LIZ);
            } else {
                String str = c1g11.LIZ;
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                LIZIZ(i, str);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, String str) throws JSONException {
        try {
            if (C1975507hm.LIZ.LIZJ()) {
                SmartProfilePreloadService.Companion.getClass();
                ISmartProfilePreloadService iSmartProfilePreloadService = C199871132c.LIZ;
                if (iSmartProfilePreloadService.enable()) {
                    iSmartProfilePreloadService.preloadRealResult(str, i);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, "user_profile");
            jSONObject.put("cache_state", i);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_preload_stat", jSONObject, "com.ss.android.ugc.aweme.feed.utils.ProfilePreloadReportHelper", "com.ss.android.ugc.aweme.feed.utils.ProfilePreloadReportHelper", "report", "(Ljava/lang/String;I)V", ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.pro203", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = null;
    }
}
