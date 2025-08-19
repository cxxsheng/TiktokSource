package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpGetHostSettingsCloseOpt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.025j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5736025j implements BdpHostSettingService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final boolean closeOpt() {
        return ((Boolean) BdpGetHostSettingsCloseOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final List<String> getExposeVids() {
        String abSDKVersion = TeaAgent.getAbSDKVersion();
        BdpLogger.i("bdpHostSettingServiceImpl", "getExposeVids", abSDKVersion);
        if (abSDKVersion != null && !abSDKVersion.isEmpty()) {
            return Arrays.asList(abSDKVersion.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
        }
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final JSONArray getSettingJsonArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strLIZ = LIZ(str);
        BdpLogger.i("bdpHostSettingServiceImpl", "getSettingsArray", strLIZ);
        if (strLIZ != null) {
            try {
                return new JSONArray(strLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "getSettingJsonArray", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        BdpLogger.i("bdpHostSettingServiceImpl", "getSettingsArray", str, " is null");
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final boolean setExposeVids(List<String> list) {
        BdpLogger.i("bdpHostSettingServiceImpl", "setExposeVids", list);
        try {
            ExperimentManager.LJIIJ.addAll(new HashSet(list));
            if (ExperimentManager.LJ) {
                ExperimentManager.LJ();
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "setExposeVids", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("bdpHostSettingServiceImpl", "setExposeVids", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final JSONObject getSettingJson(String str) {
        JSONObject hostSettingsJSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (DebugUtil.DEBUG && BdpLocalAB.PerfTools.getValue() && (hostSettingsJSONObject = ((BdpLocalSettingsService) BdpManager.getInst().getService(BdpLocalSettingsService.class)).getHostSettingsJSONObject(str)) != null) {
            return hostSettingsJSONObject;
        }
        String strLIZ = LIZ(str);
        BdpLogger.i("bdpHostSettingServiceImpl", "getSettings", strLIZ);
        if (strLIZ != null) {
            try {
                return new JSONObject(strLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "getSettingJson", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        BdpLogger.i("bdpHostSettingServiceImpl", "getSettings", str, " is null");
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService
    public final JSONObject getSettingJsonNoLog(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JsonElement jsonElement = (JsonElement) ConfigCenter.getInstance().getValue(str, false, true, JsonElement.class);
            if (jsonElement != null) {
                return FastJSONObject.LIZIZ(jsonElement);
            }
            try {
                JsonElement jsonElementLJ = C02EM.LJ.LJ(str);
                if (jsonElementLJ != null) {
                    return new JSONObject(jsonElementLJ.toString());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "getSettingJsonNoLog", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "getSettingJsonNoLog", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZ(String str) {
        try {
            JsonElement jsonElement = (JsonElement) ConfigCenter.getInstance().getValue(str, false, true, JsonElement.class);
            if (jsonElement != null) {
                BdpLogger.i("bdpHostSettingServiceImpl", "getSettingsString", str, jsonElement.toString());
                return jsonElement.toString();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("bdpHostSettingServiceImpl", th);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JsonElement jsonElementLJ = C02EM.LJ.LJ(str);
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#getSettingsStringOpt [getUnregisteredValue] ");
                sb.append(str);
                sb.append(" ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(" ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms ");
                sb.append(jsonElementLJ);
                ALog.e("bdpHostSettingServiceImpl", StringBuilderCache.release(sb), new Exception("stack"));
            }
            if (jsonElementLJ != null) {
                return jsonElementLJ.toString();
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.bd.se.set.BdpHostSettingServiceImpl", "gset1str", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("bdpHostSettingServiceImpl", th2);
            return null;
        }
    }
}
