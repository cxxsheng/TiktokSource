package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;

/* renamed from: X.0ncD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445700ncD {
    public static void LIZJ(String str) {
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_type", "click");
        map.put("event_page", "live_take_page");
        map.put("event_module", "location");
        map.put("user_id", String.valueOf(str));
        C2359291HGy.LIZLLL().sendLog("remind_location_click", map, new Object[0]);
    }

    public static void LIZ(String str) {
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_type", "pv");
        map.put("event_page", "live_take_page");
        map.put("enter_from", "live_take_page");
        map.put("source", "location");
        map.put("user_id", String.valueOf(str));
        map.put("is_success", String.valueOf(0));
        C2359291HGy.LIZLLL().sendLog("location_feedback", map, new Object[0]);
    }

    public static void LIZIZ(String str) {
        HashMap map = new HashMap();
        map.put("event_belong", "live");
        map.put("event_type", "pv");
        map.put("event_page", "live_take_page");
        map.put("enter_from", "live_take_page");
        map.put("source", "location");
        map.put("user_id", String.valueOf(str));
        map.put("is_success", String.valueOf(1));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "pv";
        iLiveLoggerLIZLLL.sendLog("location_feedback", map, c274780Aj3);
    }

    public static void LJ(String str, String str2) {
        if (TextUtils.isEmpty("system_position")) {
            return;
        }
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(null)) {
            c274780Aj3.LIZLLL = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            c274780Aj3.LJI = str2;
        }
        map.put("popup_type", "system_position");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        c274780Aj3.LIZ = UGCMonitor.TYPE_VIDEO;
        c274780Aj3.LJFF = str;
        iLiveLoggerLIZLLL.sendLog("system_popup", map, c274780Aj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0778  */
    /* JADX WARN: Type inference failed for: r0v245, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r16, com.bytedance.android.livesdkapi.depend.model.live.Room r17, com.bytedance.android.livesdkapi.depend.model.live.LiveMode r18, com.bytedance.android.live.broadcast.api.model.Game r19, java.lang.String r20, java.lang.String r21, java.lang.Boolean r22, java.lang.String r23, java.lang.String r24, com.bytedance.android.live.broadcast.model.Challenge r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.util.HashMap r29, java.lang.Long r30, java.lang.Boolean r31, com.bytedance.android.live.broadcast.api.model.MiniGame r32, com.bytedance.android.live.broadcast.model.AudioInteractMode r33, com.bytedance.android.live.broadcast.model.VideoInteractMode r34, X.C1445810ncO r35, java.lang.String r36, java.lang.String r37, java.lang.Boolean r38, java.lang.String r39) {
        /*
            Method dump skipped, instructions count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1445700ncD.LIZLLL(java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdkapi.depend.model.live.LiveMode, com.bytedance.android.live.broadcast.api.model.Game, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, com.bytedance.android.live.broadcast.model.Challenge, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.lang.Long, java.lang.Boolean, com.bytedance.android.live.broadcast.api.model.MiniGame, com.bytedance.android.live.broadcast.model.AudioInteractMode, com.bytedance.android.live.broadcast.model.VideoInteractMode, X.0ncO, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String):void");
    }
}
