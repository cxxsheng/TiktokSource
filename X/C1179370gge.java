package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.search.common.absettings.ECSearchVideoQueryPrefetch;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179370gge {
    public static Map LIZ(ECSearchRequestParam eCSearchRequestParam, ECSearchRequestParam eCSearchRequestParam2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        HashMap map = new HashMap();
        if (eCSearchRequestParam2 != null && eCSearchRequestParam != null) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Class<ECSearchRequestParam> superclass = ECSearchRequestParam.class; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Field field = (Field) it.next();
                    boolean zEquals = true;
                    field.setAccessible(true);
                    String name = field.getName();
                    try {
                        Object obj = field.get(eCSearchRequestParam);
                        Object obj2 = field.get(eCSearchRequestParam2);
                        if (obj != null || obj2 != null) {
                            if (obj != null && obj2 != null) {
                                zEquals = obj.equals(obj2);
                            } else {
                                zEquals = false;
                            }
                        }
                        if (!zEquals) {
                            map.put(name, "旧值: " + obj + ", 新值: " + obj);
                            ALog.i("ReflectionUtils", "originVal:" + obj + "originVal:" + obj);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.new13.ReflectionUtils", "compareFields", "java/lang/Exception", ProfileManager.VERSION);
                        map.put(name, "字段访问异常: " + e.getMessage());
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.ab.new13.ReflectionUtils", "compareFields", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2);
            }
        }
        return map;
    }

    public static void LIZIZ(C1181660gkL c1181660gkL, C1181660gkL c1181660gkL2, boolean z) throws JSONException {
        ECSearchRequestParam eCSearchRequestParam;
        int i;
        String str;
        ECSearchRequestParam eCSearchRequestParam2;
        try {
            if (((Boolean) ECSearchVideoQueryPrefetch.LIZ.getValue()).booleanValue()) {
                ECSearchRequestParam eCSearchRequestParam3 = c1181660gkL.b;
                if (c1181660gkL2 != null) {
                    eCSearchRequestParam = c1181660gkL2.b;
                } else {
                    eCSearchRequestParam = null;
                }
                Map mapLIZ = LIZ(eCSearchRequestParam3, eCSearchRequestParam);
                IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                if (iECMonitorService == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("diff_params", new JSONObject(mapLIZ));
                if (((HashMap) mapLIZ).isEmpty()) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.put("has_diff", i);
                jSONObject.put("hit_prefetch", z);
                ECSearchRequestParam eCSearchRequestParam4 = c1181660gkL.b;
                String str2 = "";
                if (eCSearchRequestParam4 == null) {
                    str = "";
                } else {
                    str = eCSearchRequestParam4.enterFromSecond;
                }
                jSONObject.put("origin_enter_from_second", str);
                if (c1181660gkL2 != null && (eCSearchRequestParam2 = c1181660gkL2.b) != null) {
                    str2 = eCSearchRequestParam2.enterFromSecond;
                }
                jSONObject.put("target_enter_from_second", str2);
                iECMonitorService.monitorEvent("search_merchandis_prerequest_params_differ", jSONObject, null, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.new13.ReflectionUtils", "re", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
