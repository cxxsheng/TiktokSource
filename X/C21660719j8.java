package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.DBHelper;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21660719j8 {
    public static volatile C21660719j8 LIZIZ;
    public final Context LIZ;

    public C21660719j8(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    public static C21660719j8 LIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C21660719j8.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C21660719j8(context);
                }
            }
        }
        return LIZIZ;
    }

    public final Pair<Long, String> LIZIZ(C21661019jB c21661019jB, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("magic_tag", "ss_app_log");
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("datetime", AppLog.formatDate(c21661019jB.LIZ));
            jSONObject3.put("local_time_ms", System.currentTimeMillis());
            jSONObject3.put("session_id", c21661019jB.LIZIZ);
            int i = 1;
            jSONObject3.put("bg_session", 1);
            if (!TextUtils.isEmpty(c21661019jB.LIZLLL)) {
                jSONObject3.put("from_session", c21661019jB.LIZLLL);
            }
            if (!TextUtils.isEmpty(c21661019jB.LJFF)) {
                jSONObject3.put("to_session", c21661019jB.LJFF);
            }
            jSONObject3.put("duration", Math.max(1L, Math.max(0L, (c21661019jB.LJI - c21661019jB.LIZ) - c21661019jB.LJII) / 1000));
            boolean z = c21661019jB.LIZJ;
            boolean z2 = c21661019jB.LJ;
            if (z || z2) {
                if (z && !z2) {
                    i = 2;
                } else if (!z && z2) {
                    i = 3;
                } else {
                    i = 4;
                }
            }
            jSONObject3.put("session_type", i);
            jSONObject3.put("is_background", false);
            AppLog.tryPutEventIndex(jSONObject3);
            jSONArray.put(jSONObject3);
            jSONObject2.put("terminate", jSONArray);
            c21661019jB.LIZ();
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.TaskSessionDao", "saveTaskSession", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            return Pair.create(Long.valueOf(DBHelper.getInstance(this.LIZ).insertLog(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, -1, 0)), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.TaskSessionDao", "saveTaskSession", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
