package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07R7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07R7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bundle bundle, Map logMap) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (bundle.getBoolean("paid_room", false)) {
            ((HashMap) logMap).put("is_paidlive", ProfileManager.VERSION);
        } else {
            ((HashMap) logMap).put("is_paidlive", "0");
        }
        if (bundle.containsKey("paid_room_try_duration")) {
            ((HashMap) logMap).put("try_duration", String.valueOf(bundle.getInt("paid_room_try_duration", 0)));
        }
        if (bundle.getBoolean("subscribe_room", false)) {
            ((HashMap) logMap).put("is_member_live", ProfileManager.VERSION);
        } else {
            ((HashMap) logMap).put("is_member_live", "0");
        }
    }

    @JvmStatic
    public static final void LIZIZ(Bundle bundle, String enterType) {
        ILiveDouPlusService iLiveDouPlusService;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        if (bundle == null) {
            return;
        }
        long j = 0;
        long j2 = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String uidStrFromBundle = companion.readUidStrFromBundle(bundle, "anchor_id", "0");
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (enterLiveExtra == null) {
            enterLiveExtra = new Bundle();
        }
        if (!companion.isValidUid(uidStrFromBundle)) {
            uidStrFromBundle = companion.readUidStrFromBundle(enterLiveExtra, "anchor_id", "0");
        }
        if (!TextUtils.isEmpty(bundle.getString("ad_schema_enter_time"))) {
            HashMap map = new HashMap();
            try {
                String string = bundle.getString("ad_schema_enter_time");
                if (string != null) {
                    j = Long.parseLong(string);
                }
                map.put("enter_room_cost_duration", String.valueOf(System.currentTimeMillis() - j));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.cor6", "ladpl", "java/lang/NumberFormatException", ProfileManager.VERSION);
                ALogger.e("AdSchemaEnterRoom", "timestamp format fail");
            }
            C2359291HGy.LIZLLL().sendLog("ad_schema_enter_live", map, Room.class, LiveAdLog.inst());
        }
        if (C278020AoH.LJIILL().LJIIJ(j2, bundle)) {
            JSONObject jSONObject = new JSONObject();
            Serializable serializable = null;
            try {
                jSONObject.put("anchor_id", uidStrFromBundle);
                jSONObject.put("room_id", String.valueOf(j2));
                jSONObject.put("enter_from_merge", C18452074l.LIZJ());
                jSONObject.put("enter_method", C18452074l.LIZLLL());
                jSONObject.put("action_type", enterType);
            } catch (Exception e2) {
                e = e2;
            }
            try {
                if (bundle.getBoolean("enter_from_effect_ad")) {
                    serializable = bundle.getSerializable("live_effect_ad_log_extra_map");
                    jSONObject.put("is_dou_plus_ad", false);
                } else if (bundle.getBoolean("enter_from_dou_plus")) {
                    serializable = bundle.getSerializable("live_douplus_log_extra");
                    jSONObject.put("is_dou_plus_ad", true);
                }
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.cor6", "adReportForDouyin", "java/lang/Exception", ProfileManager.VERSION);
                if (!(serializable instanceof Map)) {
                    return;
                } else {
                    return;
                }
            }
            if (!(serializable instanceof Map) && serializable != null && (iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)) != null) {
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll((Map) serializable);
                extraObtain.put("refer", "live");
                iLiveDouPlusService.logEvent(true, "live_ad", "live_play", extraObtain.map());
            }
        }
    }
}
