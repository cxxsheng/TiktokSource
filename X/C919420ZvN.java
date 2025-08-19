package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919420ZvN {
    public static boolean LJJIII = true;
    public static String LJJIIJ = "";
    public static final Map<String, Long> LJJIIJZLJL = new HashMap();
    public static final Map<String, Long> LJJIIZ = new HashMap();
    public static final Map<String, String> LJJIIZI = new HashMap();
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public long LJII;
    public String LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public final Map<String, Long> LIZ = new HashMap(6);
    public boolean LJIIIIZZ = false;
    public long LJIIIZ = 0;
    public long LJIIJ = 0;
    public long LJIIJJI = 0;
    public long LJIIL = 0;

    /* JADX WARN: Removed duplicated region for block: B:342:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0807  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdk.room.data.RoomError r47, java.lang.String r48, java.lang.String r49, com.bytedance.android.livesdk.chatroom.room.RoomSession r50, android.os.Bundle r51, X.C919440ZvP r52) {
        /*
            Method dump skipped, instructions count: 2276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919420ZvN.LJFF(com.bytedance.android.livesdk.room.data.RoomError, java.lang.String, java.lang.String, com.bytedance.android.livesdk.chatroom.room.RoomSession, android.os.Bundle, X.0ZvP):void");
    }

    public final void LJIIJJI() {
        long jCurrentTimeMillis;
        if (this.LJIJJ && this.LJIJI) {
            if (this.LJIILJJIL == 0) {
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILJJIL;
            }
            this.LJIILJJIL = 0L;
            JSONObject jSONObject = new JSONObject();
            LJIIIIZZ(Long.valueOf(jCurrentTimeMillis), "user_feed_duration", jSONObject);
            LJIIIIZZ(Long.valueOf(this.LJII), "room_id", jSONObject);
            LJIIIZ(jSONObject, "enter_room_type", this.LIZJ);
            LJII(jSONObject, Integer.valueOf(new SSettingKey<Boolean>() { // from class: X.0ZvQ
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue() ? 1 : 0), "slide_opt_enable");
            LJII(jSONObject, Integer.valueOf(C910490Zgy.LIZ.getValue().booleanValue() ? 1 : 0), "multi_player_enable");
            C936910aNa.LJIIJ("ttlive_audience_enter_room_feel_time_all", 0, jCurrentTimeMillis, jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919420ZvN.LJ():void");
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_end");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_start");
        return StringBuilderCache.release(sb);
    }

    public final long LIZ(String str) {
        long jLJI = LJI(LIZIZ(str), this.LIZ) - LJI(LJIIJ(str), this.LIZ);
        if (jLJI <= 0) {
            return 0L;
        }
        return jLJI;
    }

    public final void LIZLLL(String str) {
        LIZJ(str, false);
        if ("apiDuration".equals(str)) {
            this.LJIJ = System.currentTimeMillis();
        }
    }

    public static long LJI(String str, Map map) {
        Long l = (Long) ((HashMap) map).get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void LIZJ(String str, boolean z) {
        String strLIZIZ;
        if (this.LIZIZ == 1 && TextUtils.equals(str, "apiDuration")) {
            return;
        }
        if (z) {
            strLIZIZ = LJIIJ(str);
        } else {
            strLIZIZ = LIZIZ(str);
        }
        ((HashMap) this.LIZ).put(strLIZIZ, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJII(JSONObject jSONObject, Integer num, String str) throws JSONException {
        try {
            jSONObject.put(str, num);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.h.ent22", "safpuint3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIIIZZ(Long l, String str, JSONObject jSONObject) {
        try {
            jSONObject.put(str, l);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.h.ent22", "safpulon", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIIZ(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.h.ent22", "safpustr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
