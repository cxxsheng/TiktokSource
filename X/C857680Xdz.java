package X;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CaseAiChannel;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.OscarFinalNetResponse;
import com.bytedance.oscar.channel.model.OscarNetRequest;
import com.bytedance.oscar.common.device.DeviceUtils;
import com.bytedance.oscar.common.launch.LaunchTimeProvider;
import com.bytedance.oscar.common.net.NetMgr;
import com.bytedance.oscar.core.SpearCollector;
import com.bytedance.oscar.filecache.service.FileCacheService;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xdz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857680Xdz {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static String LIZIZ(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, str);
        }
        Object[] objArr = {contentResolver, str};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(446306720);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, str);
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }

    static {
        try {
            SpearCollector.LIZLLL.getClass();
            SpearCollector.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.co.OscarInit", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("OscarInit", th, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc A[LOOP:0: B:39:0x00d5->B:41:0x00dc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011a A[LOOP:1: B:46:0x0114->B:48:0x011a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158 A[LOOP:2: B:53:0x0152->B:55:0x0158, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9 A[PHI: r3
      0x01b9: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:70:0x01ab, B:72:0x01b1, B:74:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C857680Xdz.LJ():void");
    }

    public static void LIZ(Application application) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "oscar_sp_file", 0);
        boolean z = sharedPreferences.getBoolean("oscar_on", false);
        String string = sharedPreferences.getString("account_id", "");
        String string2 = sharedPreferences.getString("anydoor_id", "");
        String string3 = sharedPreferences.getString("libra_id", "");
        LLog.LIZIZ("OscarInit", "clearSp", new Object[0]);
        sharedPreferences.edit().clear().putBoolean("oscar_on", z).putString("account_id", string).putString("anydoor_id", string2).putString("libra_id", string3).apply();
    }

    public static void LIZJ(Application application) {
        boolean z;
        Object objInvoke;
        InterfaceC824000WDz interfaceC824000WDz;
        Object objInvoke2;
        String strLIZIZ = LIZIZ(application.getContentResolver(), "caseai_port");
        if (!Intrinsics.areEqual(LIZIZ(application.getContentResolver(), "debug.trigger"), "caseai") && !Intrinsics.areEqual(LIZIZ(application.getContentResolver(), "trigger"), "caseai")) {
            z = false;
        } else {
            z = true;
        }
        CmdManager.LJJI.getClass();
        CmdManager.LJIIZILJ = z;
        Object obj = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (objInvoke2 instanceof InterfaceC824000WDz) {
                obj = objInvoke2;
            }
            interfaceC824000WDz = (InterfaceC824000WDz) obj;
            if (interfaceC824000WDz == null) {
                throw new RuntimeException("get " + InterfaceC824000WDz.class.getName() + " before init, please check your init logic, and ensure deploy by reflect in SpearCollector");
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(InterfaceC824000WDz.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof InterfaceC824000WDz)) {
                    objInvoke = null;
                }
                interfaceC824000WDz = (InterfaceC824000WDz) objInvoke;
                if (interfaceC824000WDz != null) {
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.co.OscarInit", "initAdbParams", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LLog.LIZJ("OscarInit", "launch from usb port=" + strLIZIZ + ", isReplay=" + z, new Object[0]);
        }
        interfaceC824000WDz.setReplaying(z);
        LLog.LIZJ("OscarInit", "launch from usb port=" + strLIZIZ + ", isReplay=" + z, new Object[0]);
    }

    public static void LJFF(Application application) {
        if (!LIZ.get()) {
            if (C0WE2.LIZIZ == null) {
                C0WE2.LIZIZ = application;
            }
            C856950Xco.LIZ(application);
            try {
                try {
                    C856890Xci.LIZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.os.co.OscarInit", "preInit", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                C827690WSe c827690WSe = LaunchTimeProvider.Companion;
                long jUptimeMillis = SystemClock.uptimeMillis();
                c827690WSe.getClass();
                LaunchTimeProvider.LAUNCH_UPTIME_MILLS = jUptimeMillis;
                C857660Xdx.LIZJ = true;
                C2220861BpJ.LIZ(application);
                NetMgr.LIZLLL.getClass();
                Lazy lazy = NetMgr.LIZJ;
                KProperty[] kPropertyArr = NetMgr.LIZ;
                ((C857000Xct) lazy.getValue()).LIZ();
                C23447090o.LIZ(new Runnable() { // from class: X.0WSd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LaunchTimeProvider.Companion.getClass();
                        LaunchTimeProvider.IS_LAUNCHING = false;
                    }
                });
                C857040Xcx.e.LJI();
                DeviceUtils.LJI.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, C856840Xcd.LIZIZ, C856840Xcd.LIZ);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.os.co.OscarInit", "preInit", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            C0WE2.LIZ = true;
            C857660Xdx.LIZJ = true;
            C857660Xdx.LJ = C857670Xdy.LIZ;
            FileCacheService fileCacheService = FileCacheService.LJI;
            Context context = C0WE2.LIZIZ;
            if (context != null) {
                ExecutorCoroutineDispatcher executorCoroutineDispatcher = OscarDispatcher.LIZJ;
                boolean z = C0WE2.LIZ;
                fileCacheService.getClass();
                if (FileCacheService.LJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Init multiple times by ");
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                    sb.append(threadCurrentThread.getName());
                    sb.append(" at ");
                    sb.append(System.currentTimeMillis());
                    StringBuilderCache.release(sb);
                } else {
                    FileCacheService.LJFF = z;
                    FileCacheService.LIZJ = context;
                    FileCacheService.LIZLLL = executorCoroutineDispatcher;
                    FileCacheService.LJ = true;
                }
            }
            LIZ.set(true);
            CaseAiChannel caseAiChannel = CaseAiChannel.INSTANCE;
            caseAiChannel.loadSo();
            caseAiChannel.nativeCaseAiRegisterAcceptCallback(new CaseAiChannel.IAcceptCallback() { // from class: X.0Xe1
                @Override // com.bytedance.oscar.channel.CaseAiChannel.IAcceptCallback
                public final void onAccept(int i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nativeCaseAiRegisterAcceptCallback code ");
                    sb2.append(i);
                    LLog.LIZIZ("OscarInit", StringBuilderCache.release(sb2), new Object[0]);
                }
            });
            caseAiChannel.nativeCaseAiRegisterReceiveCallback(new CaseAiChannel.IReceiveMessage() { // from class: X.0Xe0
                @Override // com.bytedance.oscar.channel.CaseAiChannel.IReceiveMessage
                public final String onReceive(String str) throws InterruptedException {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nativeCaseAiRegisterReceiveCallback message:");
                    sb2.append(str);
                    LLog.LIZIZ("OscarInit", StringBuilderCache.release(sb2), new Object[0]);
                    if (str == null) {
                        Intrinsics.throwNpe();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("server cmd: ");
                    sb3.append(str);
                    LLog.LIZIZ("ToolchainCmdManager", StringBuilderCache.release(sb3), new Object[0]);
                    CmdManager.LJJI.getClass();
                    String strLJII = CmdManager.LJII(str, false, false);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("client cmd consume:");
                    sb4.append(strLJII);
                    LLog.LIZIZ("OSCAR_TAG", StringBuilderCache.release(sb4), new Object[0]);
                    return strLJII;
                }
            });
            int iNativeCaseAiUsbChannelInit = caseAiChannel.nativeCaseAiUsbChannelInit(15858);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("nativeCaseAiUsbChannelInitDefault code ");
            sb2.append(iNativeCaseAiUsbChannelInit);
            LLog.LIZIZ("OscarInit", StringBuilderCache.release(sb2), new Object[0]);
        }
    }

    public static void LIZLLL(Application application) {
        JsonObject asJsonObject;
        List<OscarNetRequest> data;
        Map<String, List<OscarNetRequest>> map;
        List<OscarNetRequest> list;
        List<OscarNetRequest> data2;
        int i = 0;
        String string = KevaSpAopHook.getSharedPreferences(application, "oscar_sp_file", 0).getString("launchGesture", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMockData launchGesture:");
        sb.append(string);
        LLog.LIZIZ("OscarInit", StringBuilderCache.release(sb), new Object[0]);
        CmdManager.LJJI.getClass();
        CmdManager.LJIJJ = string;
        Context context = C0WE2.LIZIZ;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Integer numValueOf = null;
        List listLIZLLL = C0HPS.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null), new C857860XeH(), false);
        if (listLIZLLL != null) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) listLIZLLL).iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file != null && file.exists() && file.isFile()) {
                        Intrinsics.checkExpressionValueIsNotNull(file, "file");
                        String path = file.getPath();
                        Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
                        arrayList.add(path);
                        if (Intrinsics.areEqual(file.getName(), "network.json")) {
                            C857740Xe5.LIZ.getClass();
                            String strLIZIZ = C857750Xe6.LIZIZ(file);
                            if (!TextUtils.isEmpty(strLIZIZ)) {
                                Gson gson = C857760Xe7.LIZ;
                                try {
                                    new JSONObject(strLIZIZ);
                                    CmdManager cmdManager = CmdManager.LJJI;
                                    OscarFinalNetResponse oscarFinalNetResponse = (OscarFinalNetResponse) C857760Xe7.LIZ.fromJson(strLIZIZ, OscarFinalNetResponse.class);
                                    cmdManager.getClass();
                                    CmdManager.LJIIJJI = oscarFinalNetResponse;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("init replayNetResp size is ");
                                    OscarFinalNetResponse oscarFinalNetResponse2 = CmdManager.LJIIJJI;
                                    if (oscarFinalNetResponse2 != null && (data2 = oscarFinalNetResponse2.getData()) != null) {
                                        numValueOf = Integer.valueOf(data2.size());
                                    }
                                    sb2.append(numValueOf);
                                    LLog.LIZIZ("OscarInit", StringBuilderCache.release(sb2), new Object[i]);
                                    OscarFinalNetResponse oscarFinalNetResponse3 = CmdManager.LJIIJJI;
                                    if (oscarFinalNetResponse3 != null && (data = oscarFinalNetResponse3.getData()) != null) {
                                        int size = data.size();
                                        for (int i2 = 0; i2 < size; i2++) {
                                            CmdManager.LJJI.getClass();
                                            Map<String, Map<String, List<OscarNetRequest>>> map2 = CmdManager.LJIIL;
                                            Map<String, List<OscarNetRequest>> map3 = (Map) ((LinkedHashMap) map2).get(data.get(i2).getPath());
                                            String relatedGesture = data.get(i2).getRelatedGesture();
                                            if (relatedGesture != null) {
                                                if (map3 == null) {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    ArrayList arrayList2 = new ArrayList();
                                                    arrayList2.add(data.get(i2));
                                                    linkedHashMap.put(relatedGesture, arrayList2);
                                                    map = linkedHashMap;
                                                } else {
                                                    List<OscarNetRequest> list2 = map3.get(relatedGesture);
                                                    if (list2 != null) {
                                                        list2.add(data.get(i2));
                                                        list = list2;
                                                    } else {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        arrayList3.add(data.get(i2));
                                                        list = arrayList3;
                                                    }
                                                    map3.put(relatedGesture, list);
                                                    map = map3;
                                                }
                                                map2.put(data.get(i2).getPath(), map);
                                            }
                                        }
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.os.com.gs.GsonUtils", "isValidJson", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                        } else {
                            String name = file.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                            numValueOf = null;
                            if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "AWEMock.zip", false, 2, (Object) null)) {
                                LLog.LIZIZ("OscarInit", "prepare 2 unzip AWEMock.zip", new Object[0]);
                                if (C0HPS.LJ(file.getAbsolutePath())) {
                                    LLog.LIZIZ("CmdManager", "unzip AWEMock.zip success!", new Object[0]);
                                    File file2 = new File(file.getParent(), "record_ab_data.json");
                                    if (file2.exists()) {
                                        String text$default = FilesKt__FileReadWriteKt.readText$default(file2, null, 1, null);
                                        if (!TextUtils.isEmpty(text$default)) {
                                            Gson gson2 = C857760Xe7.LIZ;
                                            try {
                                                new JSONObject(text$default);
                                                LLog.LIZIZ("CmdManager", "load record_ab_data.json success!", new Object[0]);
                                                CmdManager cmdManager2 = CmdManager.LJJI;
                                                try {
                                                    JsonElement jsonElement = new JsonParser().parse(text$default);
                                                    Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(mockedAbJson)");
                                                    asJsonObject = jsonElement.getAsJsonObject();
                                                } catch (Exception e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.b.os.co.OscarInit", "initMockData", "java/lang/Exception", ProfileManager.VERSION);
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("parse AWEMock.zip jsonObject failed ");
                                                    sb3.append(e2);
                                                    LLog.LIZJ("CmdManager", StringBuilderCache.release(sb3), new Object[0]);
                                                    asJsonObject = null;
                                                }
                                                cmdManager2.getClass();
                                                CmdManager.LJJ = asJsonObject;
                                            } catch (JSONException e3) {
                                                CatcherTrace.reportThrowable(e3, "c.b.os.com.gs.GsonUtils", "isValidJson", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("mock_ab_data not exists:");
                                        sb4.append(file2.getAbsolutePath());
                                        LLog.LIZIZ("CmdManager", StringBuilderCache.release(sb4), new Object[0]);
                                    }
                                }
                            }
                        }
                        numValueOf = null;
                    }
                    i = 0;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.co.OscarInit", "initMockData", "java/lang/Throwable", ProfileManager.VERSION);
                LLog.LJIIIZ.getClass();
                LLog.LJFF("OscarInit", th, "", new Object[0]);
            }
        }
    }
}
