package X;

import bolts.Task;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12IV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IV {
    public static void LIZIZ(Aweme aweme) {
        Object objCreateFailure;
        String str;
        String str2;
        String str3;
        String string;
        if (aweme != null && aweme.videoGameDataChannelConfig != null) {
            try {
                str = aweme.getvideoGameDataChannelConfigGameId();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.an.mon8.gam76", "gacon2con15clmo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (str != null && str.length() != 0 && (str2 = aweme.getvideoGameDataChannelConfigGumId()) != null && str2.length() != 0) {
                HashMap map = new HashMap();
                map.put("game_id", str);
                if (aweme.isAd()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                map.put("is_ads", str3);
                map.put("action_type", "promote_icon_click");
                Long l = aweme.authorUserId;
                String str4 = "";
                if (l == null || (string = l.toString()) == null) {
                    string = "";
                }
                map.put("host_id", string);
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put("content_id", aid);
                map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                String requestId = aweme.getRequestId();
                if (requestId != null) {
                    str4 = requestId;
                }
                map.put("req_id", str4);
                map.put("if_promote_icon", ProfileManager.VERSION);
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService != null) {
                    gameCPService.LLLLLILLIL("douyin_game_content_consume_click_monitor", map);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    GameCPLogger.LIZIZ("GameAnchorMonitorLinkImpl", "sendClickEventSync Exception=" + thM1869exceptionOrNullimpl);
                }
            }
        }
    }

    public final void LIZ(Aweme aweme, String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Task.call(new C12IW(this, aweme, eventType, "livesdk_game_promote_user_btn_click", str), MobClickHelper.getExecutorService());
    }

    public final void LIZLLL(Aweme aweme, String eventType, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Task.call(new C12IW(this, aweme, eventType, "livesdk_game_promote_user_btn_show", str), MobClickHelper.getExecutorService());
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005a A[PHI: r15
      0x005a: PHI (r15v3 long) = (r15v1 long), (r15v4 long) binds: [B:37:0x0056, B:31:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0076 A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #0 {all -> 0x019d, blocks: (B:4:0x0008, B:9:0x0014, B:10:0x0018, B:19:0x002f, B:43:0x0061, B:44:0x0069, B:47:0x0070, B:49:0x0076, B:52:0x0081, B:54:0x0085, B:56:0x0089, B:59:0x008e, B:61:0x0095, B:64:0x009c, B:67:0x00a5, B:69:0x00ac, B:72:0x00b3, B:74:0x00ba, B:76:0x00be, B:78:0x00c2, B:81:0x00c7, B:83:0x00da, B:86:0x00e1, B:88:0x00e8, B:91:0x00ef, B:93:0x00f6, B:95:0x00fc, B:97:0x0102, B:100:0x0109, B:102:0x0110, B:104:0x0116, B:108:0x0127, B:110:0x015c, B:113:0x0163, B:115:0x016a, B:117:0x016e, B:119:0x0172, B:120:0x0174, B:122:0x0178, B:124:0x017c, B:125:0x017e, B:134:0x018f, B:135:0x0199, B:36:0x0052, B:33:0x0048, B:35:0x004e, B:13:0x0021), top: B:142:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12IV.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
