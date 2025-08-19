package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784450wQa {
    public static C1784450wQa LJ;
    public final Map<String, Object> LIZ = new ConcurrentHashMap();
    public final Map<String, Object> LIZIZ = new ConcurrentHashMap();
    public final Map<Integer, Long> LIZJ = new ConcurrentHashMap();
    public String LIZLLL;

    public static C1784450wQa LIZ() {
        if (LJ == null) {
            synchronized (C1784450wQa.class) {
                if (LJ == null) {
                    LJ = new C1784450wQa();
                }
            }
        }
        return LJ;
    }

    public static void LJ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("error_msg", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", -1);
            jSONObject2.put("status", i);
            C1799610wp2.LIZ("grecorder_other_info", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.ErrorMonitorMgr", "reportOtherinfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZLLL(int i, int i2, long j) throws JSONException {
        if (((ConcurrentHashMap) this.LIZJ).containsKey(Integer.valueOf(i2))) {
            return;
        }
        ((ConcurrentHashMap) this.LIZJ).put(Integer.valueOf(i2), Long.valueOf(System.currentTimeMillis()));
        LIZIZ(i, i2, j, null);
    }

    public final void LIZIZ(int i, int i2, long j, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", this.LIZLLL);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("error_msg", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", i);
            jSONObject2.put("status", i2);
            jSONObject2.put("timestamp", j);
            C1799610wp2.LIZ("grecorder_frame_info", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.mon.ErrorMonitorMgr", "r", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r6, int r7, long r8, java.lang.String r10) {
        /*
            r5 = this;
            java.util.Map<java.lang.Integer, java.lang.Long> r1 = r5.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L1e
            java.util.Map<java.lang.Integer, java.lang.Long> r1 = r5.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L24
        L1e:
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L24:
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r0.longValue()
            long r3 = r3 - r0
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L34
            return
        L34:
            java.util.Map<java.lang.Integer, java.lang.Long> r3 = r5.LIZJ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            r3.put(r2, r0)
            r5.LIZIZ(r6, r7, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1784450wQa.LIZJ(int, int, long, java.lang.String):void");
    }
}
