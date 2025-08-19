package cn.ever.cloud.utils.monitor;

import cn.ever.cloud.utils.DebugUtil;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.base.AppInfo;
import cn.ever.cloud.utils.convert.GsonAdapter;
import cn.ever.cloud.utils.monitor.ModuleConfig;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class MonitorHelper {
    public static final MonitorHelper INSTANCE = new MonitorHelper();
    public static final ArrayList<MonitorDelegate> monitorDelegateList = new ArrayList<>();

    public final void clearMonitorDelegate() {
        monitorDelegateList.clear();
    }

    private final Object wrapJsonObjectIfNecessary(Object obj) {
        Object objWrap = JSONObject.wrap(obj);
        if (obj != null && objWrap == null) {
            try {
                return GsonAdapter.INSTANCE.toJson(obj, false);
            } catch (Throwable unused) {
                return objWrap;
            }
        }
        return objWrap;
    }

    public final void addMonitorDelegate(MonitorDelegate monitorDelegate) {
        Intrinsics.checkNotNullParameter(monitorDelegate, "monitorDelegate");
        ArrayList<MonitorDelegate> arrayList = monitorDelegateList;
        if (!arrayList.contains(monitorDelegate)) {
            arrayList.add(monitorDelegate);
        }
    }

    private final String upper1stChar(String str) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String upperCase = strSubstring.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
            sb.append(upperCase);
            String strSubstring2 = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final void ensureNotNull(Object obj) {
        ArrayList<MonitorDelegate> arrayList = monitorDelegateList;
        if (arrayList.isEmpty()) {
            LogHelper.INSTANCE.w("MonitorHelper", "monitor delegate list is empty!");
        }
        Iterator<MonitorDelegate> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().ensureNotNull(obj);
        }
    }

    public final void ensureNotReachHere(String str) {
        ArrayList<MonitorDelegate> arrayList = monitorDelegateList;
        if (arrayList.isEmpty()) {
            LogHelper.INSTANCE.w("MonitorHelper", "monitor delegate list is empty!");
        }
        Iterator<MonitorDelegate> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().ensureNotReachHere(str);
        }
    }

    private final void logAndMonitor(String str, JSONObject jSONObject) {
        printEvent(str, jSONObject);
        logAnalyticEvent(str, jSONObject);
        logMonitorEvent(str, jSONObject, null);
    }

    private final void logAnalyticEvent(String str, JSONObject jSONObject) {
        ArrayList<MonitorDelegate> arrayList = monitorDelegateList;
        if (arrayList.isEmpty()) {
            LogHelper.INSTANCE.w("MonitorHelper", "monitor delegate list is empty!");
        }
        Iterator<MonitorDelegate> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().onEvent(str, jSONObject);
        }
    }

    private final void printEvent(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObjectProtectorUtils.getString(jSONObject, "module");
            JSONObjectProtectorUtils.getString(jSONObject, "event_name");
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": ");
            sb.append(jSONObject);
            logHelper.d("MonitorHelper", StringBuilderCache.release(sb));
        } catch (JSONException e) {
            if (DebugUtil.INSTANCE.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void logEvent(ModuleConfig module, String event, Object... values) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(values, "values");
        logEvent(module, event, true, Arrays.copyOf(values, values.length));
    }

    private final void logMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        ArrayList<MonitorDelegate> arrayList = monitorDelegateList;
        if (arrayList.isEmpty()) {
            LogHelper.INSTANCE.w("MonitorHelper", "monitor delegate list is empty!");
        }
        Iterator<MonitorDelegate> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().onSendMonitor(str, jSONObject, jSONObject2);
        }
    }

    private final JSONObject createJsonObject(ModuleConfig moduleConfig, String str, Object[] objArr) throws JSONException {
        ModuleConfig.EventEntry eventEntry = moduleConfig.getEntry().get(str);
        if (eventEntry != null) {
            String[] args = eventEntry.getArgs();
            String[] strArr = (String[]) Arrays.copyOf(args, args.length);
            int iCheckArgs = checkArgs(moduleConfig, str, strArr, objArr);
            HashMap map = new HashMap();
            for (int i = 0; i < iCheckArgs; i++) {
                map.put(strArr[i], wrapJsonObjectIfNecessary(objArr[i]));
            }
            JSONObject jSONObject = new JSONObject(map);
            try {
                jSONObject.put("module", moduleConfig.getName());
                AppInfo appInfo = AppInfo.INSTANCE;
                jSONObject.put("uid", String.valueOf(appInfo.getUid()));
                jSONObject.put("did", appInfo.getDid());
                jSONObject.put("event_name", str);
                jSONObject.put("source_from", appInfo.getSf());
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("sdk_version", appInfo.getSdkVersion());
                return jSONObject;
            } catch (JSONException e) {
                LogHelper logHelper = LogHelper.INSTANCE;
                String message = e.getMessage();
                Intrinsics.checkNotNull(message);
                logHelper.e("MonitorHelper", message);
                return jSONObject;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(moduleConfig.getName());
        sb.append(".");
        sb.append(str);
        sb.append(" doesn't registered.");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    private final int checkArgs(ModuleConfig moduleConfig, String str, String[] strArr, Object[] objArr) {
        int length = strArr.length;
        int length2 = objArr.length;
        if (length == length2) {
            return length;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(moduleConfig.getName());
        sb.append(".");
        sb.append(str);
        sb.append(" arguments are not compared to values, ");
        sb.append("values is ");
        sb.append(length2);
        sb.append(" and args is ");
        sb.append(length);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private final void logEvent(ModuleConfig moduleConfig, String str, boolean z, Object... objArr) {
        try {
            JSONObject jSONObjectCreateJsonObject = createJsonObject(moduleConfig, str, Arrays.copyOf(objArr, objArr.length));
            if (!z && !moduleConfig.isForSdk()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(moduleConfig.getName());
                sb.append("_");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                printEvent(strRelease, jSONObjectCreateJsonObject);
                if (moduleConfig instanceof AnalyticModule) {
                    logAnalyticEvent(strRelease, jSONObjectCreateJsonObject);
                    return;
                } else {
                    if (moduleConfig instanceof MonitorModule) {
                        logMonitorEvent(strRelease, jSONObjectCreateJsonObject, null);
                        return;
                    }
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(moduleConfig.getName());
            sb2.append("_");
            sb2.append(str);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (moduleConfig.isForSdk()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ec_");
                sb3.append(upper1stChar(strRelease2));
                strRelease2 = StringBuilderCache.release(sb3);
            }
            logAndMonitor(strRelease2, jSONObjectCreateJsonObject);
        } catch (Throwable th) {
            LogHelper logHelper = LogHelper.INSTANCE;
            String message = th.getMessage();
            Intrinsics.checkNotNull(message);
            logHelper.e("MonitorHelper", message);
            if (DebugUtil.INSTANCE.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
