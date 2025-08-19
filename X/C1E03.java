package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveXplayMsgType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E03, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E03 {
    public static final C1E03 LIZ = new C1E03();

    public static Pair LIZIZ() {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity == null) {
            mainActivity = ActivityStack.getValidTopActivity();
        }
        return new Pair(Integer.valueOf(ScreenUtils.getScreenWidth(mainActivity)), Integer.valueOf(ScreenUtils.getScreenHeight(mainActivity)));
    }

    public static Pair LIZ() {
        Pair pairLIZIZ = LIZIZ();
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        if (!C1E0O.LIZ().LIZLLL()) {
            return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        try {
            int iLJFF = C1E0O.LIZ().LJFF();
            return new Pair(Integer.valueOf(iLJFF), Integer.valueOf((int) (iIntValue2 * (iLJFF / iIntValue))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.cloudplay.FormatLiveXplayUtils", "getDisplaySize", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1E0M] */
    public static void LIZJ(final C1E04 c1e04) {
        if (c1e04 == null || c1e04.LJIJI) {
            return;
        }
        c1e04.LJIJI = true;
        C1E02 c1e02 = c1e04.LIZIZ;
        if (c1e02 == 0) {
            return;
        }
        Pair pairLIZ = LIZ();
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
        String str = c1e04.LJIILJJIL;
        String str2 = c1e04.LJIILL;
        String str3 = c1e04.LJIIZILJ;
        String str4 = c1e04.LJIILLIIL;
        String str5 = c1e04.LJIIJJI;
        String str6 = c1e04.LJIIL;
        String str7 = c1e04.LJIILIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iIntValue);
        sb.append('x');
        sb.append(iIntValue2);
        c1e02.LIZJ(FormatExtensionKtKt.toJSONString(new C1E00(FormatLiveXplayMsgType.CloudGameMsgType_PrepareRoomInfo.getType(), FormatExtensionKtKt.toJSONString(new C12E4(str, str2, str3, str4, str5, str6, str7, StringBuilderCache.release(sb))), c1e04.LJIILJJIL, null, 0L)), new C12DK() { // from class: X.1E0M
            public boolean LIZ;

            @Override // X.C12DK
            public final void LIZ(boolean z) {
                if (!z) {
                    if (!this.LIZ) {
                        this.LIZ = true;
                        C1E03 c1e03 = C1E03.LIZ;
                        C1E04 c1e042 = c1e04;
                        c1e03.getClass();
                        C1E03.LIZJ(c1e042);
                        return;
                    }
                    c1e04.LIZ(ConstValue$LinkStatus.LINK_STATUS_ERROR);
                }
            }
        });
    }

    public static void LIZLLL(Context context, C1E02 engine, FormatLiveRoom formatLiveRoom, C1E04 c1e04, C12DI c12di) {
        String str;
        String gameId;
        String gameChannel;
        String roleAssetId;
        String sceneAssetId;
        String actionId;
        String roomId;
        String videoUid;
        String serverUid;
        String str2;
        String videoToken;
        Map<String, String> extra;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (formatLiveRoom != null && c1e04 != null) {
            Pair pairLIZ = LIZ();
            int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
            int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
            FormatLiveRoom.CharacterInfo characterInfo = formatLiveRoom.getCharacterInfo();
            String str3 = "";
            if (characterInfo == null || (extra = characterInfo.getExtra()) == null || (str = extra.get("ue_start_command")) == null) {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iIntValue);
            sb.append('x');
            sb.append(iIntValue2);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" -res=");
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            FormatLiveRoom.CharacterInfo characterInfo2 = formatLiveRoom.getCharacterInfo();
            if (characterInfo2 == null || (gameId = characterInfo2.getGameId()) == null) {
                gameId = "";
            }
            c1e04.LJIIIZ = gameId;
            FormatLiveRoom.CharacterInfo characterInfo3 = formatLiveRoom.getCharacterInfo();
            if (characterInfo3 == null || (gameChannel = characterInfo3.getGameChannel()) == null) {
                gameChannel = "";
            }
            c1e04.LJIIJ = gameChannel;
            FormatLiveRoom.CharacterInfo characterInfo4 = formatLiveRoom.getCharacterInfo();
            if (characterInfo4 == null || (roleAssetId = characterInfo4.getRoleAssetId()) == null) {
                roleAssetId = "";
            }
            c1e04.LJIIJJI = roleAssetId;
            FormatLiveRoom.CharacterInfo characterInfo5 = formatLiveRoom.getCharacterInfo();
            if (characterInfo5 == null || (sceneAssetId = characterInfo5.getSceneAssetId()) == null) {
                sceneAssetId = "";
            }
            c1e04.LJIIL = sceneAssetId;
            FormatLiveRoom.CharacterInfo characterInfo6 = formatLiveRoom.getCharacterInfo();
            if (characterInfo6 == null || (actionId = characterInfo6.getActionId()) == null) {
                actionId = "";
            }
            c1e04.LJIILIIL = actionId;
            FormatLiveRoom.RtcInfo rtcInfo = formatLiveRoom.getRtcInfo();
            if (rtcInfo == null || (roomId = rtcInfo.getRoomId()) == null) {
                roomId = "";
            }
            c1e04.LJIILJJIL = roomId;
            FormatLiveRoom.RtcInfo rtcInfo2 = formatLiveRoom.getRtcInfo();
            if (rtcInfo2 == null || (videoUid = rtcInfo2.getVideoUid()) == null) {
                videoUid = "";
            }
            c1e04.LJIILL = videoUid;
            FormatLiveRoom.RtcInfo rtcInfo3 = formatLiveRoom.getRtcInfo();
            if (rtcInfo3 == null || (serverUid = rtcInfo3.getServerUid()) == null) {
                serverUid = "";
            }
            c1e04.LJIILLIIL = serverUid;
            FormatLiveRoom.RtcInfo rtcInfo4 = formatLiveRoom.getRtcInfo();
            if (rtcInfo4 != null && (videoToken = rtcInfo4.getVideoToken()) != null) {
                str3 = videoToken;
            }
            c1e04.LJIIZILJ = str3;
            c1e04.LIZ(ConstValue$LinkStatus.LINK_STATUS_INITIALIZING);
            HashMap<String, String> map = new HashMap<>();
            map.put("game_id", c1e04.LJIIIZ);
            map.put("channel", c1e04.LJIIJ);
            map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            IService service = ServiceManager.getService(IHostContext.class);
            Intrinsics.checkNotNull(service);
            map.put("device_id", ((IHostContext) service).getServerDeviceId());
            map.put("display_width", String.valueOf(iIntValue));
            map.put("display_height", String.valueOf(iIntValue2));
            map.put("width_ratio", String.valueOf(iIntValue));
            map.put("height_ratio", String.valueOf(iIntValue2));
            map.put("start_params", strRelease2);
            if (c1e04.LJIJ) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("enable_hot_load", str2);
            engine.LJFF(context, map, c12di);
            return;
        }
        if (c12di != null) {
            c12di.LIZ();
        }
    }
}
