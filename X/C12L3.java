package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VideoGameDataChannelConfigStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12L3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12L3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String actionType) {
        VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct;
        String str;
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (aweme != null && (videoGameDataChannelConfigStruct = aweme.videoGameDataChannelConfig) != null && (str = videoGameDataChannelConfigStruct.gameId) != null && videoGameDataChannelConfigStruct.gumId != null) {
            HashMap map = new HashMap();
            map.put("game_id", str);
            String str2 = "0";
            if (!aweme.isAd()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_ads", obj);
            map.put("action_type", actionType);
            Long l = aweme.authorUserId;
            String str3 = "";
            if (l == null) {
                string = "";
            } else {
                try {
                    string = l.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.gam27.dat55", "dcha2molin", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            map.put("host_id", string);
            String aid = aweme.getAid();
            if (aid == null || aid.length() <= 0) {
                aid = "";
            }
            map.put("content_id", aid);
            map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            String requestId = aweme.getRequestId();
            if (requestId != null && requestId.length() > 0) {
                str3 = requestId;
            }
            map.put("req_id", str3);
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                Integer type = anchorInfo.getType();
                int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
                if (type != null && type.intValue() == type2) {
                    str2 = ProfileManager.VERSION;
                }
            }
            map.put("if_promote_icon", str2);
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService != null) {
                gameCPService.LLLLLILLIL("douyin_game_content_consume_click_monitor", map);
            }
        }
    }
}
