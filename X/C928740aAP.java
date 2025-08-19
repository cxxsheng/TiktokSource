package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarJsonOpt;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarJsonOptV2;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarRoomJsonOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928740aAP {
    public static long LIZ = -1;

    public static boolean LIZIZ(long j) {
        if (LIZ == j) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(User user) {
        if (user.liveStatus == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        IRoom liveRoom;
        if (aweme == null || aweme.getLiveRoom() == null || (liveRoom = aweme.getLiveRoom()) == null || liveRoom.getEpisodeExtra() == null || liveRoom.getEpisodeExtra().getMod() == null || liveRoom.getEpisodeExtra().getMod().getEpisodeStage() != 2) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZ(User user) {
        if (user != null && !TextUtils.isEmpty(user.roomData)) {
            try {
                IRoom room = user.getRoom();
                if (LiveFeedAvatarJsonOptV2.LIZ() && room != null) {
                    ILiveStatusInfo liveStatusInfo = room.getLiveStatusInfo();
                    if (liveStatusInfo == null) {
                        return null;
                    }
                    return FastJSONObject.anyToJSONObject(GsonUtil.getGson(), liveStatusInfo);
                }
                if (((Boolean) LiveFeedAvatarJsonOpt.LIZ.getValue()).booleanValue() && user.getRoom() != null && user.getRoom().getLiveStatusInfo() != null) {
                    return FastJSONObject.anyToJSONObject(GsonUtil.getGson(), user.getRoom().getLiveStatusInfo());
                }
                return new JSONObject(user.roomData).optJSONObject("live_status_info");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee35", "glivstai", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static boolean LJFF(User user) {
        if (user != null && !TextUtils.isEmpty(user.roomData)) {
            try {
                if (((Boolean) LiveFeedAvatarRoomJsonOpt.LIZ.getValue()).booleanValue() && user.getRoom() != null) {
                    return user.getRoom().getLiveTypeVsLive();
                }
                return new JSONObject(user.roomData).optBoolean("live_type_vs_live");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee35", "isvsliv", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LJI(User user) {
        if (user != null && !TextUtils.isEmpty(user.roomData)) {
            try {
                if (((Boolean) LiveFeedAvatarRoomJsonOpt.LIZ.getValue()).booleanValue() && user.getRoom() != null) {
                    return user.getRoom().getLiveTypeVsPremiere();
                }
                return new JSONObject(user.roomData).optBoolean("live_type_vs_premiere");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee35", "isvspre18", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean LJ(User user) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        IBaseEpisodeMod mod;
        if (user != null && !TextUtils.isEmpty(user.roomData)) {
            try {
                IRoom room = user.getRoom();
                if (LiveFeedAvatarJsonOptV2.LIZ() && room != null) {
                    IEpisodeExtraInfo episodeExtra = room.getEpisodeExtra();
                    if (episodeExtra == null || (mod = episodeExtra.getMod()) == null || mod.getEpisodeStage() != 2) {
                        return false;
                    }
                    return true;
                }
                if (((Boolean) LiveFeedAvatarJsonOpt.LIZ.getValue()).booleanValue() && user.getRoom() != null && user.getRoom().getLiveStatusInfo() != null) {
                    jSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), user.getRoom().getLiveStatusInfo());
                } else {
                    jSONObject = new JSONObject(user.roomData);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("episode_extra");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("mod")) == null || jSONObjectOptJSONObject.optInt("episode_stage") != 2) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee35", "ismervspre18", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LJIIIIZZ(Context context, User user, String str, Bundle bundle, View view) {
        if (context != null && user != null) {
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            C923160a1P c923160a1P = new C923160a1P(context, user);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = str;
            abstractC922680a0d.LJII = bundle;
            Intrinsics.checkNotNullParameter(view, "view");
            c923160a1P.LIZLLL = view;
            c937470aOU.LIZJ(c923160a1P);
        }
    }

    public static void LJII(Context context, Aweme aweme, User user, String str, Bundle bundle) {
        if (context != null && user != null) {
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            if (aweme != null) {
                String vSBarContent = aweme.getVSBarContent();
                if (!TextUtils.isEmpty(vSBarContent)) {
                    bundle.putString("live.intent.extra.VS_EPISODE_CONTENT", vSBarContent);
                }
                if (LJI(user) || LJFF(user)) {
                    bundle.putString("live.intent.extra.LOG_PB", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                    bundle.putString("live.intent.extra.VS_AWEME_VIDEO_ID", aweme.getAid());
                }
            }
            C923160a1P c923160a1P = new C923160a1P(context, user);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = str;
            abstractC922680a0d.LJII = bundle;
            c937470aOU.LIZJ(c923160a1P);
        }
    }
}
