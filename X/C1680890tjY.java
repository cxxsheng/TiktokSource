package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.LaunchStage;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680890tjY {
    public static long LIZ;

    public static final JSONObject LIZ(GameInfo gameInfo) {
        String gameId;
        String gameName;
        JSONObject jSONObject = new JSONObject();
        String sceneName = null;
        if (gameInfo != null) {
            try {
                gameId = gameInfo.getGameId();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jSONObject;
            }
        } else {
            gameId = null;
        }
        jSONObject.put("game_id", gameId);
        if (gameInfo != null) {
            gameName = gameInfo.getGameName();
        } else {
            gameName = null;
        }
        jSONObject.put("game_name", gameName);
        if (gameInfo != null) {
            sceneName = gameInfo.getSceneName();
        }
        jSONObject.put("scene_name", sceneName);
        jSONObject.put("user_id", HostProxy.getHostService().getUserService().user().getCurrentUserId());
        Result.m1866constructorimpl(jSONObject.put("device_id", HostProxy.getHostService().getHostContext().getDeviceId()));
        return jSONObject;
    }

    public static final void LIZLLL(LaunchStage stage, GameInfo gameInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (stage == LaunchStage.LAUNCH_START) {
            LIZ = System.currentTimeMillis();
            return;
        }
        if (LIZ == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        LIZ = System.currentTimeMillis();
        JSONObject jSONObjectLIZ = LIZ(gameInfo);
        try {
            String lowerCase = stage.name().toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Result.m1866constructorimpl(jSONObjectLIZ.put("stage", lowerCase));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarlausta6ti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("duration", jCurrentTimeMillis));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarlausta6ti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        LiveTracingMonitor.LIZLLL("ttlive_cg_launch_duration_feed_tap", LiveTracingMonitor.EventModule.CLOUD_GAME, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObjectLIZ, jSONObject, new JSONObject());
    }

    public static final void LIZJ(int i, String errorMsg, GameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObjectLIZ = LIZ(gameInfo);
        try {
            jSONObjectLIZ.put("status", 1);
            jSONObjectLIZ.put("error_code", i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openCloudGame: fail ");
            sb.append(errorMsg);
            Result.m1866constructorimpl(jSONObjectLIZ.put("error_msg", StringBuilderCache.release(sb)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarlaufa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LiveTracingMonitor.LIZLLL("ttlive_cg_launch_fail_feed_tap", LiveTracingMonitor.EventModule.CLOUD_GAME, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObjectLIZ, new JSONObject(), new JSONObject());
    }

    public static final void LIZIZ(boolean z, String str, GameInfo gameInfo, String str2) {
        JSONObject jSONObjectLIZ = LIZ(gameInfo);
        try {
            if (!z) {
                jSONObjectLIZ.put("result", "failure");
                jSONObjectLIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            } else {
                jSONObjectLIZ.put("result", "success");
            }
            Result.m1866constructorimpl(jSONObjectLIZ.put("aweme_id", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir1", "modir1plcarcapres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LiveTracingMonitor.LIZLLL("ttlive_cg_capture_feed_tap_result", LiveTracingMonitor.EventModule.CLOUD_GAME, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObjectLIZ, new JSONObject(), new JSONObject());
    }
}
