package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.AlignType;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680710tjG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String reason) {
        String aid;
        Intrinsics.checkNotNullParameter(reason, "reason");
        GameInfo gameInfoLIZIZ = C1680700tjF.LIZIZ(aweme);
        JSONObject jSONObjectLIZJ = LIZJ(aweme, gameInfoLIZIZ);
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor = HostProxy.getHostService().getLiveService().getCloudGameTraceMonitor();
        if (cloudGameTraceMonitor != null) {
            if (gameInfoLIZIZ == null || (aid = gameInfoLIZIZ.getTraceId()) == null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
            }
            cloudGameTraceMonitor.reportTraceEvent("directplay", "", "card_control", aid, null, LIZLLL(gameInfoLIZIZ, -1, reason), jSONObjectLIZJ, null, null);
        }
    }

    public static JSONObject LIZJ(Aweme aweme, GameInfo gameInfo) {
        String gameId;
        String gameName;
        String promoteGameId;
        String sceneName;
        String schema;
        AlignType alignType;
        JSONObject jSONObject = new JSONObject();
        Integer numValueOf = null;
        if (gameInfo != null) {
            try {
                gameId = gameInfo.getGameId();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir5", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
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
            promoteGameId = gameInfo.getPromoteGameId();
        } else {
            promoteGameId = null;
        }
        jSONObject.put("unified_game_id", promoteGameId);
        if (gameInfo != null) {
            sceneName = gameInfo.getSceneName();
        } else {
            sceneName = null;
        }
        jSONObject.put("scene_name", sceneName);
        if (gameInfo != null) {
            schema = gameInfo.getSchema();
        } else {
            schema = null;
        }
        jSONObject.put("schema", schema);
        C1680490tiu c1680490tiu = AlignType.Companion;
        if (gameInfo != null) {
            numValueOf = Integer.valueOf(gameInfo.getAlignType());
        }
        c1680490tiu.getClass();
        if (numValueOf != null && numValueOf.intValue() == 1) {
            alignType = AlignType.START;
        } else if (numValueOf == null || numValueOf.intValue() != 2) {
            alignType = AlignType.CENTER;
        } else {
            alignType = AlignType.END;
        }
        jSONObject.put("align_type", alignType.name());
        Set<String> set = C1675600tb1.LIZ;
        Result.m1866constructorimpl(jSONObject.put("card_type", C1675600tb1.LIZIZ(aweme)));
        return jSONObject;
    }

    public static void LIZIZ(Aweme aweme, GameInfo gameInfo, AbstractC1680750tjK failStruct) {
        String aid;
        Intrinsics.checkNotNullParameter(failStruct, "failStruct");
        JSONObject jSONObjectLIZJ = LIZJ(aweme, gameInfo);
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor = HostProxy.getHostService().getLiveService().getCloudGameTraceMonitor();
        if (cloudGameTraceMonitor != null) {
            if (gameInfo == null || (aid = gameInfo.getTraceId()) == null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
            }
            cloudGameTraceMonitor.reportTraceEvent("directplay", "", "card_not_show", aid, null, LIZLLL(gameInfo, Integer.valueOf(failStruct.LIZ), failStruct.LIZIZ), jSONObjectLIZJ, null, null);
        }
    }

    public static Map LIZLLL(GameInfo gameInfo, Integer num, String str) {
        String gameId;
        String gameName;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String promoteGameId = null;
        if (gameInfo != null) {
            gameId = gameInfo.getGameId();
        } else {
            gameId = null;
        }
        linkedHashMap.put("game_id", gameId);
        if (gameInfo != null) {
            gameName = gameInfo.getGameName();
        } else {
            gameName = null;
        }
        linkedHashMap.put("game_name", gameName);
        if (gameInfo != null) {
            promoteGameId = gameInfo.getPromoteGameId();
        }
        linkedHashMap.put("unified_game_id", promoteGameId);
        if (num != null) {
            linkedHashMap.put("error_code", Integer.valueOf(num.intValue()));
        }
        if (str != null) {
            linkedHashMap.put("error_msg", str);
        }
        return linkedHashMap;
    }
}
