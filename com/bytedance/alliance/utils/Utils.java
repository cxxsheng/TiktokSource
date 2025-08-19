package com.bytedance.alliance.utils;

import O.O;
import X.C0HLE;
import X.C0HTH;
import X.C0HWI;
import X.C0HWM;
import X.C0HWS;
import X.C0HWX;
import X.C0HYX;
import X.C0HZA;
import X.C440770HAa;
import X.C441120HBj;
import X.C443700HLh;
import X.C446500HWb;
import X.C446590HWk;
import X.ServiceConnectionC440690H9s;
import android.app.ActivityManager;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alive.monitor.IMonitorCallback;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.model.SyncConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.partner.MrService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.ICommonParamProvider;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ILogger;
import com.bytedance.sync.interfaze.IWsService;
import com.bytedance.sync.interfaze.IWsStatusChangedListener;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Utils {
    public static Boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static Method LJFF;
    public static boolean LJI;
    public static final Map<String, JSONObject> LJII = new HashMap();

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-154255124);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static boolean LJIILJJIL() {
        if (!LIZJ) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    LIZIZ = true;
                    LIZJ = true;
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "ismiu", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZJ = true;
        }
        return LIZIZ;
    }

    public static boolean LJIIL() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || (!str.toLowerCase().startsWith("huawei") && !str.toLowerCase().startsWith("honor"))) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    if (!str2.toLowerCase().startsWith("honor")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "isHw", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LIZJ(Context context) {
        HashMap map = new HashMap();
        LJII(context, map);
        return (String) map.get("device_id");
    }

    public static boolean LJIILL(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.endsWith(":smp") || str.endsWith(":widgetProvider")) {
                LIZ = Boolean.FALSE;
                return true;
            }
            return false;
        }
        return false;
    }

    public static int LJ(Context context) {
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData;
            int i = bundle.getInt("APPKEY");
            String string = bundle.getString(Constants.HUAWEI_HMS_CLIENT_APPID);
            C0HTH.LIZ("BDAlliance", O.C("[getHwAppIdFromManifest]appIdStr:", string));
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("=([0-9]+)").matcher(string);
            if (matcher.find()) {
                int i2 = Integer.parseInt(matcher.group(1));
                if (i2 == i) {
                    return i2;
                }
                return -1;
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "getHwAppIdFromManifest", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZIZ("BDAlliance", O.C("[getHwAppIdFromManifest]exception:", th.getLocalizedMessage()));
            return -1;
        }
    }

    public static Pair<Long, Throwable> LJFF(int i) {
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/");
        sb.append(i);
        sb.append("/stat");
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(StringBuilderCache.release(sb)));
            String line = dataInputStream.readLine();
            dataInputStream.close();
            j = (Long.parseLong(line.substring(line.lastIndexOf(") ")).split(" ")[20]) * 1000) / Os.sysconf(OsConstants._SC_CLK_TCK);
            th = null;
        } catch (Throwable th) {
            th = th;
            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "getProcElapsedRealTime", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "Utils.getProcessStartTime error", th);
            j = -1;
        }
        return new Pair<>(Long.valueOf(j), th);
    }

    public static String LJIILLIIL(List<String> list) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (TextUtils.isEmpty((String) it.next())) {
                    it.remove();
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) arrayList.get(i));
                if (i < size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        return sb.toString();
    }

    public static List<String> LJIJI(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            try {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                Iterator it = new ArrayList(Arrays.asList(strArrSplit)).iterator();
                while (it.hasNext()) {
                    if (TextUtils.isEmpty((String) it.next())) {
                        it.remove();
                    }
                }
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "stringDividedByCommaToList", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return arrayList;
    }

    public static void LJIIJJI(final Context context) {
        if (!LJIILL(ToolUtils.LJIIIIZZ(context)) || LJ) {
            return;
        }
        LJ = true;
        C0HTH.LIZ("BDAlliance", "initOnSmp");
        PushServiceManager.get().getAliveMonitorService().monitorAssociationStart(context, new IMonitorCallback() { // from class: com.bytedance.alliance.utils.Utils.2
            @Override // com.bytedance.android.service.manager.alive.monitor.IMonitorCallback
            public void onHookActivityTaskManagerResult(boolean z) {
            }

            @Override // com.bytedance.android.service.manager.alive.monitor.IMonitorCallback
            public void onHookActivityManagerResult(boolean z) {
                if (z) {
                    C0HTH.LIZ("BDAlliance", "initOnSmp: AssociationStartMonitorService.onHookActivityManagerResult is true , try update sender");
                    Utils.LJIJJLI(context);
                }
            }
        });
        C0HWX c0hwx = C443700HLh.LIZ;
        C446590HWk c446590HWk = (C446590HWk) c0hwx.LIZLLL();
        c446590HWk.getClass();
        if (((C0HWM) c0hwx.LJIIJJI()).LIZLLL(c446590HWk.LIZ()).LJLILLLLZI()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context.getApplicationContext(), new BroadcastReceiver() { // from class: X.0Gyy
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(context2, intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public static void LIZ(Context context2, Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        if (intent != null) {
                            if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                        } else {
                            return;
                        }
                    } else if (intent == null) {
                        return;
                    }
                    if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && context2 != null) {
                        try {
                            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) context2.getSystemService("connectivity"));
                            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                                    C0HLO.LIZ(context2).LIZJ(0, false);
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "isnetava", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }, intentFilter);
        }
        if (((C446590HWk) c0hwx.LIZLLL()).LIZJ) {
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HGI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (!TextUtils.isEmpty(Utils.LIZJ(context))) {
                            Intent intent = new Intent(context, (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.message.NotifyService"));
                            intent.setAction("com.ss.android.message.action.PUSH_SERVICE");
                            intent.setPackage(context.getPackageName());
                            Utils.LJIJ(context, intent);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HTH.LIZJ("BDAlliance", "initPushProcess startOrBindService NotifyService error", th);
                    }
                    try {
                        Uri contentUri = PushMultiProcessSharedProvider.getContentUri(context, "all", "integer");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initPushProcess: uri = ");
                        sb.append(contentUri);
                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), contentUri, null, null, null, null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initPushProcess: cursor = ");
                        sb2.append(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.all.ut.Utils$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HTH.LIZJ("BDAlliance", "initPushProcess query PushMultiProcessSharedProvider error", th2);
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        C0HLE c0hle = (C0HLE) C0HLE.LJJII();
        c0hle.getClass();
        C440770HAa c440770HAaLIZJ = C440770HAa.LIZJ();
        c440770HAaLIZJ.LIZ(c0hle);
        c440770HAaLIZJ.a.sendEmptyMessage(341757);
    }

    public static JSONObject LJI(Context context) {
        JSONObject jSONObject = new JSONObject();
        if (context != null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = ToolUtils.LJIILLIIL();
                int size = listLJIILLIIL.size();
                ArrayList arrayList = new ArrayList();
                if (size > 0) {
                    String packageName = context.getPackageName();
                    for (int i = 0; i < size; i++) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = listLJIILLIIL.get(i);
                        if (runningAppProcessInfo != null && !TextUtils.isEmpty(runningAppProcessInfo.processName) && runningAppProcessInfo.processName.contains(packageName) && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.endsWith(":smp") || runningAppProcessInfo.processName.endsWith(":widgetProvider"))) {
                            arrayList.add(runningAppProcessInfo);
                        }
                    }
                    int size2 = arrayList.size();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long jLJFF = ToolUtils.LJFF();
                    jSONObject.put("elapse_millisecond_since_boot", jElapsedRealtime);
                    jSONObject.put("current_timestamp", jLJFF);
                    if (size2 > 0) {
                        JSONArray jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo2 = (ActivityManager.RunningAppProcessInfo) arrayList.get(i2);
                            if (runningAppProcessInfo2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                Pair<Long, Throwable> pairLJFF = LJFF(runningAppProcessInfo2.pid);
                                long jLongValue = ((Long) pairLJFF.first).longValue();
                                Throwable th = (Throwable) pairLJFF.second;
                                long j = (jLJFF - jElapsedRealtime) + jLongValue;
                                jSONObject2.put("process_name", runningAppProcessInfo2.processName);
                                jSONObject2.put("elapse_millisecond_since_boot", jLongValue);
                                jSONObject2.put("get_process_start_time_error_info", Log.getStackTraceString(th));
                                jSONObject2.put("process_start_timestamp", j);
                                jSONObject2.put("readable_time_process_start_timestamp", C0HWS.LIZ.format(new Date(j)));
                                jSONArray.put(jSONObject2);
                            }
                        }
                        jSONObject.put("process_info_array", jSONArray);
                        return jSONObject;
                    }
                    C0HTH.LIZIZ("BDAlliance", "Utils.getProcessInfo has no own process");
                    return jSONObject;
                }
                C0HTH.LIZIZ("BDAlliance", "Utils.getProcessInfo get process info error no process");
                return jSONObject;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.all.ut.Utils", "getProcessInfo", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "Utils.getProcessInfo error", th2);
                return jSONObject;
            }
        }
        C0HTH.LIZIZ("BDAlliance", "Utils.getProcessInfo get process info error context is null");
        return jSONObject;
    }

    public static void LJIJJLI(Context context) {
        int i;
        if (!LJI) {
            C0HTH.LIZ("BDAlliance", "tryUpdateSender: networkHasReady is false , not update sender now");
            return;
        }
        if (!((C446590HWk) C443700HLh.LIZ.LIZLLL()).LIZJ) {
            if (ToolUtils.LJIJJLI(context)) {
                ArrayList arrayList = new ArrayList();
                try {
                    List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = ToolUtils.LJIILLIIL();
                    int size = listLJIILLIIL.size();
                    String packageName = context.getPackageName();
                    for (int i2 = 0; i2 < size; i2++) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = listLJIILLIIL.get(i2);
                        if (runningAppProcessInfo != null && !TextUtils.isEmpty(runningAppProcessInfo.processName) && runningAppProcessInfo.processName.contains(packageName) && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.endsWith(":smp") || runningAppProcessInfo.processName.endsWith(":widgetProvider"))) {
                            arrayList.add(runningAppProcessInfo.processName);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "getProcessList", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (!arrayList.contains(context.getPackageName())) {
                    C0HTH.LIZ("BDAlliance", "initOnSmp: allowStartOthersProcess is false and main process is not alive so try update sender on smp");
                    if (!PushServiceManager.get().getIAllianceService().allowSyncInSmpWhenProcessIsolate()) {
                        C0HTH.LIZ("BDAlliance", "[initSyncMsg]:do nothing because allowSyncInSmpWhenProcessIsolate is false");
                    } else {
                        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
                        SyncConfig syncConfig = pushCommonConfiguration.mIPushCommonConfiguration.getSyncConfig();
                        if (syncConfig == null) {
                            C0HTH.LIZ("BDAlliance", "[initSyncMsg]:do nothing because syncConfig is null");
                        } else {
                            Application application = pushCommonConfiguration.mApplication;
                            if (!ToolUtils.LJIJJLI(application)) {
                                C0HTH.LIZ("BDAlliance", "[initSyncMsg]:do nothing because cur is un active user");
                            } else {
                                try {
                                    Configuration.Builder builder = new Configuration.Builder(String.valueOf(pushCommonConfiguration.mAid), 1, 0);
                                    builder.host(syncConfig.syncHost);
                                    builder.monitorHost(syncConfig.syncMonitorHost);
                                    builder.LJIIJJI = true;
                                    if (pushCommonConfiguration.mIsBoe) {
                                        i = 878;
                                    } else {
                                        i = 21;
                                    }
                                    if (builder.LJIILIIL == null) {
                                        builder.LJIILIIL = new ArrayList();
                                    }
                                    if (!((ArrayList) builder.LJIILIIL).contains(Integer.valueOf(i))) {
                                        ((ArrayList) builder.LJIILIIL).add(Integer.valueOf(i));
                                    }
                                    builder.LJIIL = false;
                                    builder.logger(new ILogger() { // from class: X.0HWP
                                        @Override // com.bytedance.sync.interfaze.ILogger
                                        public final void d(String str) {
                                            C0HTH.LIZ("Sync", str);
                                        }

                                        @Override // com.bytedance.sync.interfaze.ILogger
                                        public final void e(String str) {
                                            C0HTH.LIZIZ("Sync", str);
                                        }

                                        @Override // com.bytedance.sync.interfaze.ILogger
                                        public final void i(String str) {
                                            C0HTH.LIZLLL("Sync", str);
                                        }

                                        @Override // com.bytedance.sync.interfaze.ILogger
                                        public final void v(String str) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Sync");
                                            sb.append(" --> ");
                                            sb.append(str);
                                            C0HZA.LJIIIIZZ("BDAlliance", StringBuilderCache.release(sb));
                                        }
                                    });
                                    builder.commonParam(new ICommonParamProvider() { // from class: X.0HWR
                                        @Override // com.bytedance.sync.ICommonParamProvider
                                        public final Map<String, String> getCommonParams() {
                                            return new HashMap();
                                        }
                                    });
                                    builder.wsService(new IWsService() { // from class: X.0HWU
                                        @Override // com.bytedance.sync.interfaze.IWsService
                                        public final boolean isConnect() {
                                            return false;
                                        }

                                        @Override // com.bytedance.sync.interfaze.IWsService
                                        public final void registerOnWsStatusChangedListener(IWsStatusChangedListener iWsStatusChangedListener) {
                                        }

                                        @Override // com.bytedance.sync.interfaze.IWsService
                                        public final void send(WsChannelMsg wsChannelMsg) {
                                        }
                                    });
                                    SyncSDK.init(application, builder.build());
                                    HashMap map = new HashMap();
                                    LJII(application, map);
                                    SyncSDK.start((String) map.get("device_id"), (String) map.get("install_id"));
                                    C0HTH.LIZ("BDAlliance", "[initSyncMsg]:success start sync sdk");
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.all.ut.Utils", "initSyncMsg", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0HTH.LIZJ("BDAlliance", "[initSyncMsg]:error when start sync sdk ", th2);
                                }
                            }
                        }
                    }
                    PushServiceManager.get().getPushExternalService().tryUpdateSender();
                    return;
                }
                return;
            }
            C0HTH.LIZ("BDAlliance", "initOnSmp: not try update sender because cur user is un active");
        }
    }

    public static void LJII(Context context, Map<String, String> map) {
        String string = KevaSpAopHook.getSharedPreferences(context, "push_multi_process_config", 4).getString("ssids", "");
        if (StringUtils.isEmpty(string)) {
            return;
        }
        StringUtils.stringToMap(string, map);
    }

    public static String LJIIJ(String str, String str2) {
        String str3 = str2;
        String string = UUID.randomUUID().toString();
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return O.C("uuid:", string, ",aid:", str, ",device_id:", str3, ",timestamp:", Long.valueOf(ToolUtils.LJFF()));
    }

    public static boolean LJIILIIL(Context context, String str) {
        C0HTH.LIZ("BDAlliance", "[isIsApp]packageName:" + str);
        boolean z = false;
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) != null) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "isins3app", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "[isIsApp]exception ", th);
            }
        }
        C0HTH.LIZ("BDAlliance", "[isIsApp]result:" + z);
        return z;
    }

    public static void LJIJ(Context context, Intent intent) {
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (context.getApplicationInfo().targetSdkVersion >= 26) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context.getApplicationContext(), intent, new ServiceConnectionC440690H9s(context.getApplicationContext(), intent), 1);
                        return;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "needBindService", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "Utils.needBindService error", th);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context.getApplicationContext(), intent);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.all.ut.Utils", "startOrBindService", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "Utils.startOrBindService error", th2);
        }
    }

    public static void LJIJJ(Context context, String str) {
        if (context == null) {
            if (!C0HZA.LIZ) {
                C0HTH.LIZIZ("BDAlliance", "tryCreateDefaultChannels context is null");
                return;
            }
            throw new RuntimeException("tryCreateDefaultChannels context is null");
        }
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = context.getString(R.string.__res_0x7f117287);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null && notificationManager.getNotificationChannel("push") == null) {
            NotificationChannel notificationChannel = new NotificationChannel("push", str, 4);
            notificationChannel.setShowBadge(true);
            notificationChannel.enableVibration(true);
            notificationChannel.enableLights(true);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    public static Pair<String, Throwable> LIZIZ(String str, String str2) throws IOException {
        String strPost;
        byte[] bytes = str2.getBytes(Charset.forName("UTF-8"));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArrEncrypt = TTEncryptUtils.encrypt(byteArray, byteArray.length);
            if (bArrEncrypt != null) {
                HashMap map = new HashMap();
                map.put("Content-Type", "application/octet-stream;tt-data=a");
                C0HYX c0hyx = ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LJFF;
                Map<String, String> mapLIZ = ToolUtils.LIZ(map);
                c0hyx.getClass();
                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                reqContext.addCommonParams = false;
                strPost = PushNetworkClient.getDefault().post(str, bArrEncrypt, ToolUtils.LIZ(mapLIZ), reqContext);
            } else {
                strPost = "";
            }
            return new Pair<>(strPost, null);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "encryptSend", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZ("BDAlliance", "compress with gzip exception: " + th);
                return new Pair<>(null, th);
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map LIZLLL(int i, Context context) {
        String str;
        Map linkedHashMap;
        String string;
        Map<String, String> httpCommonParams = PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams();
        boolean zLIZLLL = C441120HBj.LIZIZ().LIZLLL();
        String str2 = ProfileManager.VERSION;
        if (zLIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        httpCommonParams.put("is_foreground", str);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (i == 2) {
            Map mapStringToMap = StringUtils.stringToMap(((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(context).LLLFFI(), linkedHashMap2);
            linkedHashMap = mapStringToMap;
            if (mapStringToMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
        } else {
            linkedHashMap = linkedHashMap2;
            if (i == 1) {
                Pair<String, String> pair = ((C446500HWb) C443700HLh.LIZ.LJ()).LIZLLL;
                linkedHashMap = linkedHashMap2;
                if (pair != null) {
                    linkedHashMap = linkedHashMap2;
                    if (!TextUtils.isEmpty((CharSequence) pair.first)) {
                        linkedHashMap = linkedHashMap2;
                        if (!TextUtils.isEmpty((CharSequence) pair.second)) {
                            linkedHashMap2.put(pair.first, pair.second);
                            linkedHashMap = linkedHashMap2;
                        }
                    }
                }
            }
        }
        boolean zIsSupportProxyNotification = false;
        if (!linkedHashMap.isEmpty()) {
            if (linkedHashMap.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
                String[] strArr = (String[]) linkedHashMap3.keySet().toArray(new String[0]);
                int length = strArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    if (!StringUtils.isEmpty(strArr[i2]) && !TextUtils.isEmpty((CharSequence) linkedHashMap3.get(strArr[i2]))) {
                        sb.append(strArr[i2]);
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append((String) linkedHashMap3.get(strArr[i2]));
                    }
                    if (i2 < length - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                string = sb.toString();
            }
            httpCommonParams.put("pull_aid_and_dids", string);
        }
        httpCommonParams.put("alliance_sdk_version_code", String.valueOf(30917));
        httpCommonParams.put("alliance_sdk_version_name", "3.9.17-rc.0-bugfix");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Uitls getHttpCommonParams params=");
        sb2.append(StringUtils.mapToString(httpCommonParams));
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
        try {
            zIsSupportProxyNotification = PushServiceManager.get().getIPushNotificationService().isSupportProxyNotification();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "isSupportProxyNotification", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (zIsSupportProxyNotification) {
            str2 = "3";
        }
        httpCommonParams.put("proxy_support_type", str2);
        return httpCommonParams;
    }

    public static JSONObject LJIIIIZZ(Context context, String str) {
        JSONObject jSONObject;
        PackageManager packageManager;
        Bundle bundle;
        Object obj;
        Object obj2;
        Object obj3;
        if (context != null && !TextUtils.isEmpty(str) && LJIILIIL(context, str)) {
            HashMap map = (HashMap) LJII;
            if (map.containsKey(str)) {
                jSONObject = (JSONObject) map.get(str);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128);
                packageManager = context.getPackageManager();
                bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128).metaData;
                if (Build.VERSION.SDK_INT >= 30) {
                    if (((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LJJIII().LIZ) {
                        if (bundle.get("com.depths.sdk.support.mr") != null) {
                            ServiceInfo[] serviceInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 516).services;
                            Boolean boolValueOf = Boolean.FALSE;
                            int length = serviceInfoArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                ServiceInfo serviceInfo = serviceInfoArr[i];
                                if (TextUtils.equals(serviceInfo.name, MrService.class.getName())) {
                                    C0HTH.LIZ("BDAlliance", "[getSdkByAppInfo]find mr service,enabled:" + serviceInfo.enabled);
                                    int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(str, MrService.class.getName()));
                                    C0HTH.LIZ("BDAlliance", "[getSdkByAppInfo]mr service status:" + componentEnabledSetting);
                                    boolean z = true;
                                    if ((!serviceInfo.enabled || (componentEnabledSetting != 1 && componentEnabledSetting != 0)) && componentEnabledSetting != 1) {
                                        z = false;
                                    }
                                    boolValueOf = Boolean.valueOf(z);
                                } else {
                                    i++;
                                }
                            }
                            C0HTH.LIZ("BDAlliance", "[getSdkByAppInfo]supportMrDepths for " + str + " :" + boolValueOf);
                            jSONObject2.put("support_mr", String.valueOf(boolValueOf));
                        }
                    } else {
                        C0HTH.LIZ("BDAlliance", "not judge mr status because mEnableMrDepths is false");
                    }
                }
                obj = bundle.get("com.alliance.sdk.version.name");
                obj2 = bundle.get("com.alliance.sdk.version.code");
                obj3 = bundle.get("com.alliance.sdk.update.version.code");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "getSdkByAppInfo", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "error when getSdkByAppInfo for " + str, th);
            }
            if (obj != null && obj2 != null) {
                String strValueOf = String.valueOf(obj);
                String strValueOf2 = String.valueOf(obj2);
                jSONObject2.put("passive_alliance_sdk_version_name", strValueOf);
                jSONObject2.put("passive_alliance_sdk_version_code", strValueOf2);
                Object obj4 = bundle.get("com.depths.sdk.support.mr");
                if (obj4 != null) {
                    jSONObject2.put("support_md", String.valueOf(obj4));
                }
                try {
                    jSONObject2.put("first_install_timestamp", LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0)));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.all.ut.Utils", "getSdkByAppInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("BDAlliance", "error when get i time for " + str + " ", th2);
                }
                if (obj3 != null) {
                    String strValueOf3 = String.valueOf(obj3);
                    jSONObject2.put("alliance_sdk_update_version_code", strValueOf3);
                    int i2 = Integer.parseInt(strValueOf3);
                    C0HWX c0hwx = C443700HLh.LIZ;
                    if (i2 >= ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJJIJIIJIL()) {
                        C0HTH.LIZ("BDAlliance", "start detect " + str + " alive status because iUpdateVersionCode>=DetectPartnerMinSdkVersionCode, iUpdateVersionCode:" + i2);
                        String partnerAllianceStick = c0hwx.LJIIIIZZ().getPartnerAllianceStick(context, str);
                        if (!TextUtils.isEmpty(partnerAllianceStick)) {
                            jSONObject2.put("pass_through_info", partnerAllianceStick);
                        }
                        boolean zLJJIII = ((C0HWI) c0hwx.LJI()).LJJIII(str, null);
                        boolean zLJJIII2 = ((C0HWI) c0hwx.LJI()).LJJIII(str, "smp");
                        JSONArray jSONArray = new JSONArray();
                        if (zLJJIII) {
                            jSONArray.put("master");
                        }
                        if (zLJJIII2) {
                            jSONArray.put("smp");
                        }
                        jSONObject2.put("active_process", jSONArray);
                        C0HTH.LIZ("BDAlliance", "finished detect " + str + " alive status,activeProcess:" + jSONArray);
                        return jSONObject2;
                    }
                    C0HTH.LIZ("BDAlliance", "not detect " + str + " alive status because iUpdateVersionCode<DetectPartnerMinSdkVersionCode, iUpdateVersionCode:" + i2);
                    Map<String, JSONObject> map2 = LJII;
                    if (!((HashMap) map2).containsKey(str)) {
                        ((HashMap) map2).put(str, jSONObject2);
                        return jSONObject2;
                    }
                }
                return jSONObject2;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    public static JSONObject LJIIIZ(Context context, int i, List list) {
        JSONObject jSONObjectLJIIIIZZ;
        HashSet hashSet;
        if (list == null) {
            list = new ArrayList();
        }
        HashSet hashSet2 = new HashSet(list);
        JSONObject jSONObject = new JSONObject();
        if (hashSet2.isEmpty()) {
            C0HWM c0hwm = (C0HWM) C443700HLh.LIZ.LJIIJJI();
            if (context != null) {
                c0hwm.LIZ = context;
            }
            HashSet hashSet3 = new HashSet();
            String strLJZI = c0hwm.LIZJ(context).LJZI();
            if (!TextUtils.isEmpty(strLJZI)) {
                List<String> listLJIJI = LJIJI(strLJZI);
                hashSet = hashSet3;
                if (!((ArrayList) listLJIJI).isEmpty()) {
                    hashSet3.addAll(listLJIJI);
                    hashSet = hashSet3;
                }
            } else {
                hashSet = C0HWM.LIZIZ;
            }
            hashSet2.addAll(hashSet);
        }
        if (((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LJLJJI()) {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("com.ss.android.message");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
            if (listQueryIntentServices != null) {
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    C0HTH.LIZ("BDAlliance", O.C("add pkg:", resolveInfo.serviceInfo.packageName));
                    hashSet2.add(resolveInfo.serviceInfo.packageName);
                }
            }
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        if (!((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJLI()) {
            hashSet2.remove(context.getPackageName());
        }
        C0HWM c0hwm2 = (C0HWM) c0hwx.LJIIJJI();
        if (!hashSet2.isEmpty()) {
            c0hwm2.LIZJ(context).LJIIZILJ(LJIILLIIL(new ArrayList(hashSet2)));
        }
        ArrayList arrayList = new ArrayList(hashSet2);
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayListSubList = arrayList;
        if (!((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJLJJI()) {
            int size = arrayList.size();
            arrayListSubList = arrayList;
            arrayListSubList = arrayList;
            if (size > i && i > 0) {
                arrayListSubList = arrayList.subList(0, i);
            }
        }
        int size2 = arrayListSubList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size2; i2++) {
            String str = (String) arrayListSubList.get(i2);
            if (!TextUtils.isEmpty(str) && (jSONObjectLJIIIIZZ = LJIIIIZZ(context, str)) != null) {
                try {
                    jSONObject.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "getSdksByPkgList", "java/lang/Throwable", ProfileManager.VERSION);
                }
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        return jSONObject;
    }

    public static void LJIIZILJ(String str, Context context, WakeUpLog wakeUpLog, Uri uri, JSONObject jSONObject) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        StringBuilder sb;
        if (context != null && uri != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    try {
                        str = "content://" + context.getPackageName() + ".alliance.provider1";
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "querySmpProviderFromMainProc", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HTH.LIZJ("BDAlliance", "Utils.querySmpProviderFromMainProc query smp error", th);
                        return;
                    }
                }
                String queryParameter = uri.getQueryParameter("wakeup_device_id");
                String queryParameter2 = uri.getQueryParameter("wakeup_aid");
                String queryParameter3 = uri.getQueryParameter("session_id");
                String queryParameter4 = uri.getQueryParameter("alliance_sdk_version_code");
                String str2 = "";
                if (TextUtils.isEmpty(queryParameter4)) {
                    queryParameter4 = jSONObject.optString("initiative_alliance_sdk_version_code", "");
                }
                String queryParameter5 = uri.getQueryParameter("alliance_sdk_version_name");
                if (TextUtils.isEmpty(queryParameter5)) {
                    queryParameter5 = jSONObject.optString("initiative_alliance_sdk_version_name", "");
                }
                String strOptString = jSONObject.optString("extra_on_create_timestamp", "");
                String strOptString2 = jSONObject.optString("extra_query_timestamp", "");
                String strOptString3 = jSONObject.optString("extra_get_type_timestamp", "");
                String strOptString4 = jSONObject.optString("passthrough_data", "");
                String queryParameter6 = uri.getQueryParameter("use_compose_data");
                String queryParameter7 = uri.getQueryParameter("compose_data_sign");
                String queryParameter8 = uri.getQueryParameter("compose_data");
                String queryParameter9 = uri.getQueryParameter("not_report_terminate_event");
                String queryParameter10 = uri.getQueryParameter("isolation");
                String queryParameter11 = uri.getQueryParameter("isolation_mode");
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                if (!TextUtils.isEmpty(queryParameter9)) {
                    builderBuildUpon.appendQueryParameter("not_report_terminate_event", queryParameter9);
                }
                if (!TextUtils.isEmpty(queryParameter10)) {
                    builderBuildUpon.appendQueryParameter("isolation", queryParameter10);
                }
                if (!TextUtils.isEmpty(queryParameter11)) {
                    builderBuildUpon.appendQueryParameter("isolation_mode", queryParameter11);
                }
                if (!TextUtils.isEmpty(wakeUpLog.b)) {
                    builderBuildUpon.appendQueryParameter("source_app_package", wakeUpLog.b);
                }
                if (!TextUtils.isEmpty(wakeUpLog.c)) {
                    builderBuildUpon.appendQueryParameter("source_app_name", wakeUpLog.c);
                }
                builderBuildUpon.appendQueryParameter("md5", DigestUtils.md5Hex("com.bytedance.push.alliance"));
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = "";
                    }
                    builderBuildUpon.appendQueryParameter("wakeup_device_id", queryParameter);
                }
                if (!TextUtils.isEmpty(strOptString4)) {
                    if (TextUtils.isEmpty(strOptString4)) {
                        strOptString4 = "";
                    }
                    builderBuildUpon.appendQueryParameter("passthrough_data", strOptString4);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    builderBuildUpon.appendQueryParameter("wakeup_aid", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    builderBuildUpon.appendQueryParameter("session_id", queryParameter3);
                }
                try {
                    builderBuildUpon.appendQueryParameter("is_from_main_process", ProfileManager.VERSION);
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        builderBuildUpon.appendQueryParameter("alliance_sdk_version_name", queryParameter5);
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        builderBuildUpon.appendQueryParameter("alliance_sdk_version_code", queryParameter4);
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        builderBuildUpon.appendQueryParameter("main_provider_on_create_timestamp", strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        if (TextUtils.isEmpty(strOptString2)) {
                            strOptString2 = "";
                        }
                        builderBuildUpon.appendQueryParameter("main_provider_query_timestamp", strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            str2 = strOptString3;
                        }
                        builderBuildUpon.appendQueryParameter("main_provider_get_type_timestamp", str2);
                    }
                    if (ProfileManager.VERSION.equals(queryParameter6)) {
                        builderBuildUpon.appendQueryParameter("use_compose_data", ProfileManager.VERSION);
                        if (!TextUtils.isEmpty(queryParameter8)) {
                            builderBuildUpon.appendQueryParameter("compose_data", queryParameter8);
                        }
                        if (!TextUtils.isEmpty(queryParameter7)) {
                            builderBuildUpon.appendQueryParameter("compose_data_sign", queryParameter7);
                        }
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), builderBuildUpon.build(), null, null, null, null);
                    sb = StringBuilderCache.get();
                    sb.append("Utils.querySmpProviderFromMainProc cursor = ");
                    sb.append(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return;
                }
                return;
            } catch (Throwable th4) {
                th = th4;
                CatcherTrace.reportThrowable(th, "c.b.all.ut.Utils", "querySmpProviderFromMainProc", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "Utils.querySmpProviderFromMainProc query smp error", th);
                return;
            }
        }
        C0HTH.LIZIZ("BDAlliance", "Utils.querySmpProviderFromMainProc uri or context is null");
    }
}
