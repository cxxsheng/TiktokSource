package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066410dkS {
    public static C1066400dkR LIZ;

    @JvmStatic
    public static final synchronized void LIZIZ(boolean z, boolean z2) {
        int i;
        C1066400dkR c1066400dkR = LIZ;
        if (c1066400dkR != null && CommentPreloadHelper.LJFF(c1066400dkR.LIZ, c1066400dkR.LIZIZ)) {
            if (z2) {
                LIZ(4, c1066400dkR.LIZ);
            } else {
                String str = c1066400dkR.LIZ;
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                LIZ(i, str);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String str) throws JSONException {
        try {
            C1070610drE c1070610drE = SmartCommentPreloadService.Companion;
            c1070610drE.getClass();
            ISmartCommentPreloadService iSmartCommentPreloadService = C1067430dm6.LIZ;
            if (iSmartCommentPreloadService.enable()) {
                c1070610drE.getClass();
                iSmartCommentPreloadService.preloadRealResult(str, i);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, UGCMonitor.EVENT_COMMENT);
            jSONObject.put("cache_state", i);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_preload_stat", jSONObject, "com.ss.android.ugc.aweme.feed.utils.CommentPreloadReportHelper", "com.ss.android.ugc.aweme.feed.utils.CommentPreloadReportHelper", "report", "(Ljava/lang/String;I)V", ProfileManager.VERSION);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.com322", "r", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = null;
    }
}
