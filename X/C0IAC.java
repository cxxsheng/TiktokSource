package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IAC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAC {
    public static final Map<String, Long> LIZ = new ConcurrentHashMap();
    public static final Map<String, Long> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, List<C0IBP>> LIZJ = new ConcurrentHashMap();
    public static final Random LIZLLL;

    public static void LIZ() {
        ((ConcurrentHashMap) LIZ).clear();
        ((ConcurrentHashMap) LIZIZ).clear();
        ((ConcurrentHashMap) LIZJ).clear();
    }

    static {
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        LIZLLL = new SecureRandom();
    }

    public static void LJ(String str) {
        ((ConcurrentHashMap) LIZ).put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LJFF(String str) {
        ((ConcurrentHashMap) LIZIZ).put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public static long LIZIZ(String str) {
        Map<String, Long> map = LIZ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            Map<String, Long> map2 = LIZIZ;
            if (((ConcurrentHashMap) map2).containsKey(str)) {
                return ((Long) ((ConcurrentHashMap) map2).get(str)).longValue() - ((Long) ((ConcurrentHashMap) map).get(str)).longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static void LIZLLL(Context context) {
        C0I94 c0i94;
        SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context);
        long j = sharedPreferencesLIZ.getLong("dtrait_report_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j < 600000) {
            return;
        }
        sharedPreferencesLIZ.edit().putLong("dtrait_report_time", jCurrentTimeMillis).apply();
        try {
            c0i94 = C0I92.LJIJI;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ut.DTraitTraceUtil", "reportLogs", "java/lang/Exception", ProfileManager.VERSION);
        } catch (Throwable th) {
            LIZ();
            throw th;
        }
        if (c0i94 == null) {
            LIZ();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((ConcurrentHashMap) LIZJ).entrySet()) {
            String str = (String) entry.getKey();
            List<C0IBP> list = (List) entry.getValue();
            long jLIZIZ = LIZIZ(str);
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (C0IBP c0ibp : list) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("businessTag", c0ibp.LIZLLL);
                jSONObject3.put("level", c0ibp.LIZ.toString());
                jSONObject3.put("msg", c0ibp.LIZIZ);
                jSONObject3.put("error", c0ibp.LIZJ);
                jSONArray.put(jSONObject3);
            }
            if (jLIZIZ < 0) {
                jLIZIZ = -1;
            }
            jSONObject2.put("duration", jLIZIZ);
            jSONObject2.put("logs", jSONArray);
            jSONObject.put(str, jSONObject2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
        c0i94.onDeviceRegisterEvent("dtrait_logs", jSONObject);
        Logger.debug();
        LIZ();
    }

    public static void LIZJ(DTraitLogLevel dTraitLogLevel, String str, String str2, String str3, Throwable th) {
        String string;
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        } else {
            string = "";
        }
        C0IBP c0ibp = new C0IBP(dTraitLogLevel, str, str3, string);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        List arrayList = (List) concurrentHashMap.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(str2, arrayList);
        }
        arrayList.add(c0ibp);
        if (Logger.debug()) {
            int[] iArr = C466350IAk.LIZ;
            dTraitLogLevel.ordinal();
        }
    }
}
