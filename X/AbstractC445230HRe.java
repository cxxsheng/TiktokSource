package X;

import com.bytedance.apm.logging.Logger;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.entity.CloudMessageException;
import com.monitor.cloudmessage.utils.NetworkUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0HRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC445230HRe implements C0HS6 {
    public static final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();

    public abstract String LJFF();

    public abstract boolean LJI(C445400HRv c445400HRv);

    public static void LJIIIZ(C445400HRv c445400HRv) {
        C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, null);
        c0hrn.LIZLLL = 2;
        C0HRM.LIZJ(c0hrn);
    }

    public static boolean LIZJ(C445400HRv c445400HRv) {
        String str = c445400HRv.LIZJ;
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(str)) {
            if (System.currentTimeMillis() - concurrentHashMap.get(str).longValue() < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return false;
            }
            concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
            return true;
        }
        concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
        return true;
    }

    public static boolean LIZLLL(C445400HRv c445400HRv) {
        C445260HRh c445260HRh = C445250HRg.LIZ;
        if (((HashMap) c445260HRh.LIZ).get(c445400HRv.LIZJ) == Boolean.TRUE) {
            CloudMessageManager.getInstance().getClass();
            if (!NetworkUtils.LJIIL(CloudMessageManager.LJI)) {
                C0HRQ.LIZ(0, c445400HRv.LIZJ, "产物超过阈值，等待WiFi环境执行", null);
                return false;
            }
        }
        return true;
    }

    @Override // X.C0HS6
    public final synchronized boolean LIZ(C445400HRv c445400HRv) {
        if (!LJFF().equals(c445400HRv.LIZIZ)) {
            return false;
        }
        try {
            if (LIZJ(c445400HRv) && LIZLLL(c445400HRv)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start handle message:");
                sb.append(c445400HRv);
                Logger.d("cloudmessage", StringBuilderCache.release(sb));
                return LJI(c445400HRv);
            }
            Logger.d("cloudmessage", "checkCmdInterval false: ignored for now.");
            return false;
        } catch (CloudMessageException e) {
            LJIIIIZZ(e.getMessage(), c445400HRv);
            return false;
        } catch (Exception e2) {
            StringWriter stringWriter = new StringWriter();
            e2.printStackTrace(new PrintWriter(stringWriter));
            LJIIIIZZ(String.format("系统错误：%s", stringWriter.toString()), c445400HRv);
            return false;
        }
    }

    public static void LJIIIIZZ(String str, C445400HRv c445400HRv) {
        C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, null);
        c0hrn.LIZLLL = 3;
        c0hrn.LJ = str;
        C0HRM.LIZJ(c0hrn);
    }

    public static boolean LJ(JSONObject jSONObject, C445400HRv c445400HRv) {
        if (jSONObject.optBoolean("wifiOnly", false)) {
            CloudMessageManager.getInstance().getClass();
            if (!NetworkUtils.LJIIL(CloudMessageManager.LJI)) {
                C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, null);
                c0hrn.LIZLLL = 0;
                c0hrn.LJ = "4G环境下不执行指令";
                C0HRM.LIZJ(c0hrn);
                return true;
            }
        }
        return false;
    }

    public static void LJII(String str, HashMap map, C445400HRv c445400HRv) {
        C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, map);
        c0hrn.LIZLLL = 3;
        c0hrn.LJ = str;
        C0HRM.LIZJ(c0hrn);
    }
}
