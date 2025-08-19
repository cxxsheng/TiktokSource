package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0naY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444670naY {
    @JvmStatic
    public static String LIZ() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            return "0";
        }
        return currentUserIdStr;
    }

    public static String LIZIZ(AudioInteractMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C1443700nYz.LIZIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return "party";
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return "chorus";
                }
                return "ktv";
            }
            return "radio";
        }
        return "live";
    }

    public static String LIZJ(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C1443700nYz.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return "media";
                            }
                            return "";
                        }
                        return "voice_live";
                    }
                    return "third_party";
                }
                return "game";
            }
            return "video_live";
        }
        return "";
    }

    @JvmStatic
    public static String LJFF(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C1443700nYz.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return "media";
                            }
                            return "";
                        }
                        return "voice_live";
                    }
                    return "pc_live";
                }
                return "obs_live";
            }
            return "video_live";
        }
        return "";
    }

    public static String LIZLLL(InterfaceC1445080nbD interfaceC1445080nbD) {
        AbstractC1444290nZw abstractC1444290nZwLIZLLL;
        C280670AsY c280670AsYLIZIZ;
        C1443760nZ5 c1443760nZ5;
        C280670AsY c280670AsYLIZIZ2;
        C1444370na4 c1444370na4;
        AbstractC1444760nah abstractC1444760nahLIZJ = null;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ2 = interfaceC1445080nbD.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ2.getAbility(C1444370na4.class)) != null) {
            abstractC1444290nZwLIZLLL = c1444370na4.getValue();
        } else {
            abstractC1444290nZwLIZLLL = null;
        }
        if (Intrinsics.areEqual(abstractC1444290nZwLIZLLL, C1444340na1.LIZJ)) {
            if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (c1443760nZ5 = (C1443760nZ5) c280670AsYLIZIZ.getAbility(C1443760nZ5.class)) != null) {
                abstractC1444760nahLIZJ = c1443760nZ5.getValue();
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444820nan.LIZIZ)) {
                return "radio";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444780naj.LIZIZ)) {
                return "voice";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444790nak.LIZIZ)) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444810nam.LIZIZ)) {
                return "ktv";
            }
            if (Intrinsics.areEqual(abstractC1444760nahLIZJ, C1444800nal.LIZIZ)) {
                return "chorus";
            }
            return "";
        }
        return "";
    }

    public static JSONObject LJ(String sourceParams, Map map) {
        Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            JSONObject jSONObject = new JSONObject(sourceParams);
            if (!TextUtils.isEmpty(jSONObject.optString("enter_from_merge"))) {
                map.put("enter_from_merge", jSONObject.optString("enter_from_merge"));
            }
            if (!TextUtils.isEmpty(jSONObject.optString("enter_method"))) {
                map.put("enter_method", jSONObject.optString("enter_method"));
            }
            if (!TextUtils.isEmpty(jSONObject.optString("enter_from"))) {
                map.put("enter_from", jSONObject.optString("enter_from"));
            }
            if (!TextUtils.isEmpty(jSONObject.optString("task_id"))) {
                map.put("task_id", jSONObject.optString("task_id"));
            }
            if (!TextUtils.isEmpty(jSONObject.optString("challenge_id"))) {
                map.put("challenge_id", jSONObject.optString("challenge_id"));
            }
            if (jSONObject.optBoolean("enter_with_paid_live_info")) {
                map.put("push_reason", "start_paidlive");
            }
            if (TextUtils.equals(jSONObject.optString("item_type"), "anchor_reminder")) {
                if (TextUtils.isEmpty(jSONObject.optString("enter_from_merge"))) {
                    map.put("enter_from_merge", "push");
                }
                if (!TextUtils.isEmpty(jSONObject.optString("event_type"))) {
                    map.put("push_reason", jSONObject.optString("event_type"));
                }
                map.put("anchor_id", LIZ());
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.liv400", "pusop", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
