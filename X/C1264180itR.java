package X;

import android.app.ApplicationExitInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0itR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264180itR {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static File LIZJ;
    public static File LIZLLL;
    public static volatile boolean LJ;
    public static final Map<String, List<C1264200itT>> LJFF = new HashMap();
    public static List<ApplicationExitInfo> LJI;

    public static void LJ() {
        try {
            FileUtils.LJI(new File(LIZJ, "lastReasonTime"), String.valueOf(System.currentTimeMillis()), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "setExitReasonTime", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ() {
        if (!LIZIZ || !C1255310if8.LIZ() || LJ) {
            return;
        }
        LJ = true;
        if (LIZJ == null) {
            LIZJ = new File(C1264990iuk.LJFF(), "crash_exit_history");
        }
        if (!LIZJ.exists()) {
            LIZJ.mkdirs();
        }
        if (LIZLLL == null) {
            LIZLLL = new File(LIZJ, "history_crash_list");
        }
        if (!LIZLLL.exists()) {
            LIZLLL.mkdirs();
        }
    }

    public static void LIZ() {
        long jLongValue;
        if (!LIZIZ || !C1255310if8.LIZ() || LIZ) {
            return;
        }
        LIZ = true;
        LIZIZ();
        if (!new File(LIZJ, "lastReasonTime").exists()) {
            LJ();
            return;
        }
        List<ApplicationExitInfo> listLIZIZ = C1255310if8.LIZIZ();
        if (listLIZIZ == null) {
            return;
        }
        LJI = new ArrayList();
        LIZIZ();
        File file = new File(LIZJ, "lastReasonTime");
        if (file.exists()) {
            try {
                try {
                    jLongValue = Long.decode(FileUtils.LIZIZ(file)).longValue();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "decodeWithCatch", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.terminate.CrashAccessibilityMonitor", "getLastExitReasonTime", "java/io/IOException", ProfileManager.VERSION);
            }
        } else {
            jLongValue = -1;
        }
        for (ApplicationExitInfo applicationExitInfo : listLIZIZ) {
            if (applicationExitInfo.getTimestamp() < jLongValue) {
                break;
            } else {
                ((ArrayList) LJI).add(applicationExitInfo);
            }
        }
        LJ();
    }

    public static void LJFF() {
        CrashType crashType;
        CrashType crashType2;
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) LJI).iterator();
            while (it.hasNext()) {
                ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) it.next();
                if (applicationExitInfo.getReason() == 6 || applicationExitInfo.getReason() == 4 || applicationExitInfo.getReason() == 5) {
                    List list = (List) ((HashMap) LJFF).get(applicationExitInfo.getProcessName());
                    if (list == null) {
                        arrayList.add(applicationExitInfo);
                    } else {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                C1264200itT c1264200itT = (C1264200itT) it2.next();
                                long timestamp = applicationExitInfo.getTimestamp() - c1264200itT.LIZJ;
                                int reason = applicationExitInfo.getReason();
                                if (reason == 6) {
                                    crashType2 = CrashType.ANR;
                                } else if (reason == 5) {
                                    crashType2 = CrashType.NATIVE;
                                } else if (reason == 4) {
                                    crashType2 = CrashType.JAVA;
                                } else {
                                    crashType2 = CrashType.UNKNOWN;
                                }
                                if (!crashType2.getName().equals(c1264200itT.LIZIZ.getName()) || applicationExitInfo.getPid() != c1264200itT.LIZ || timestamp <= 0 || timestamp >= 30000) {
                                }
                            } else {
                                arrayList.add(applicationExitInfo);
                                break;
                            }
                        }
                    }
                }
            }
            LJ();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) it3.next();
                int reason2 = applicationExitInfo2.getReason();
                if (reason2 == 6) {
                    crashType = CrashType.ANR;
                } else if (reason2 == 5) {
                    crashType = CrashType.NATIVE;
                } else if (reason2 == 4) {
                    crashType = CrashType.JAVA;
                } else {
                    crashType = CrashType.UNKNOWN;
                }
                int i = C1264190itS.LIZ[crashType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            LJII(applicationExitInfo2);
                        }
                    } else {
                        LJIIIIZZ(applicationExitInfo2);
                    }
                } else {
                    LJI(applicationExitInfo2);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "up", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LIZJ(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        if (inputStream == null) {
            return "";
        }
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                StringBuilder sb = new StringBuilder();
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr, 0, 8192);
                    if (i <= 0) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i));
                }
                String string = sb.toString();
                try {
                    inputStream.close();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "readTrace", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    bufferedInputStream.close();
                    return string;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.CrashAccessibilityMonitor", "readTrace", "java/lang/Throwable", ProfileManager.VERSION);
                    return string;
                }
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "readTrace", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    inputStream.close();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.cr.terminate.CrashAccessibilityMonitor", "readTrace", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                        return "";
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.b.cr.terminate.CrashAccessibilityMonitor", "readTrace", "java/lang/Throwable", ProfileManager.VERSION);
                        return "";
                    }
                }
                return "";
            }
        } catch (Throwable th6) {
            th = th6;
            bufferedInputStream = null;
        }
    }

    public static void LJII(ApplicationExitInfo applicationExitInfo) throws JSONException {
        String strLIZJ;
        Object obj;
        Object obj2;
        if (!C1255310if8.LIZ()) {
            return;
        }
        Header headerCreateHeaderWithoutCommon = Header.createHeaderWithoutCommon(MonitorManager.getAppMonitor(), applicationExitInfo.getTimestamp(), CrashType.JAVA, applicationExitInfo.getPid());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        C1265410ivQ.LJIIIZ(jSONObject, "header", headerCreateHeaderWithoutCommon.getJson());
        try {
            jSONObject.put("filters", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadJavaCrash", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            strLIZJ = LIZJ(applicationExitInfo.getTraceInputStream());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadJavaCrash", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZJ = null;
        }
        String str = "at ApplicationExit InvalidStack.NoStackAvailable(Invalid.java:1).\n";
        if (TextUtils.isEmpty(strLIZJ) || strLIZJ.contains("failed to read status response from tombstoned:")) {
            strLIZJ = "at ApplicationExit InvalidStack.NoStackAvailable(Invalid.java:1).\n";
        }
        C1265410ivQ.LJIIIZ(jSONObject, "isJava", 1);
        C1265410ivQ.LJIIIZ(jSONObject, "crash_time", Long.valueOf(applicationExitInfo.getTimestamp()));
        String str2 = "true";
        C1265410ivQ.LJIIIZ(jSONObject, "has_dump", "true");
        C1265410ivQ.LJIIIZ(jSONObject, "jiffy", Long.valueOf(C1265590ivi.LIZJ()));
        if (!TextUtils.isEmpty(strLIZJ)) {
            str = strLIZJ;
        }
        C1265410ivQ.LJIIIZ(jSONObject, "data", str);
        C1265410ivQ.LJIIIZ(jSONObject2, "sdk_version", C284240AyJ.LIZ);
        if (NativeBridge.LJJIJIIJI()) {
            obj = "true";
        } else {
            obj = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_64_runtime", obj);
        String strOptString = headerCreateHeaderWithoutCommon.getJson().optString("cpu_abi");
        if (!TextUtils.isEmpty(strOptString)) {
            boolean zContains = strOptString.contains("64");
            C1265410ivQ.LJIIIZ(jSONObject2, "is_x86_devices", Boolean.valueOf(strOptString.contains("86")));
            C1265410ivQ.LJIIIZ(jSONObject2, "is_64_devices", Boolean.valueOf(zContains));
        }
        if (C1265590ivi.LJ()) {
            obj2 = "true";
        } else {
            obj2 = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_root", obj2);
        C1265410ivQ.LJIIIZ(jSONObject2, "kernel_version", headerCreateHeaderWithoutCommon.getJson().optString("kernel_version"));
        C1265410ivQ.LJIIIZ(jSONObject2, "is_hm_os", String.valueOf(C443500HKn.LIZ()));
        if (!C1265590ivi.LJ()) {
            str2 = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_root", str2);
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_reason", String.valueOf(applicationExitInfo.getReason()));
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_status", String.valueOf(applicationExitInfo.getStatus()));
        C1265410ivQ.LJIIIZ(jSONObject2, "crash_from", "app_exit_history");
        C1265410ivQ.LJIIIZ(jSONObject2, MiPushMessage.KEY_DESC, String.valueOf(applicationExitInfo.getDescription()));
        C1265410ivQ.LJIIIZ(jSONObject2, "importance", String.valueOf(applicationExitInfo.getImportance()));
        C1265410ivQ.LJIIIZ(jSONObject2, "pss", String.valueOf(applicationExitInfo.getPss()));
        C1265410ivQ.LJIIIZ(jSONObject2, "rss", String.valueOf(applicationExitInfo.getRss()));
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("custom", jSONObject3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadJavaCrash", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1265410ivQ.LJIIIZ(jSONObject3, "app_info_description", applicationExitInfo.toString());
        CrashType crashType = CrashType.JAVA;
        String urlByCrashTypeAndHeader = UploaderUrl.getUrlByCrashTypeAndHeader(crashType, headerCreateHeaderWithoutCommon.getJson());
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIZJ);
        CrashUploader.uploadCrashLogWithAttachment(crashType.getName(), urlByCrashTypeAndHeader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), arrayList);
    }

    public static void LJIIIIZZ(ApplicationExitInfo applicationExitInfo) throws JSONException {
        Object obj;
        Object obj2;
        String strLIZJ;
        if (!C1255310if8.LIZ()) {
            return;
        }
        Header headerCreateHeaderWithoutCommon = Header.createHeaderWithoutCommon(MonitorManager.getAppMonitor(), applicationExitInfo.getTimestamp(), CrashType.NATIVE, applicationExitInfo.getPid());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        C1265410ivQ.LJIIIZ(jSONObject, "header", headerCreateHeaderWithoutCommon.getJson());
        try {
            jSONObject.put("filters", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadNativeCrash", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1265410ivQ.LJIIIZ(jSONObject, "is_native_crash", 1);
        C1265410ivQ.LJIIIZ(jSONObject, "crash_time", Long.valueOf(applicationExitInfo.getTimestamp()));
        String str = "true";
        C1265410ivQ.LJIIIZ(jSONObject, "has_dump", "true");
        C1265410ivQ.LJIIIZ(jSONObject, "jiffy", Long.valueOf(C1265590ivi.LIZJ()));
        C1265410ivQ.LJIIIZ(jSONObject, "data", "Signal 111(CRASH_FROM_EXIT)\n\n");
        C1265410ivQ.LJIIIZ(jSONObject2, "sdk_version", C284240AyJ.LIZ);
        if (NativeBridge.LJJIJIIJI()) {
            obj = "true";
        } else {
            obj = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_64_runtime", obj);
        String strOptString = headerCreateHeaderWithoutCommon.getJson().optString("cpu_abi");
        if (!TextUtils.isEmpty(strOptString)) {
            boolean zContains = strOptString.contains("64");
            C1265410ivQ.LJIIIZ(jSONObject2, "is_x86_devices", Boolean.valueOf(strOptString.contains("86")));
            C1265410ivQ.LJIIIZ(jSONObject2, "is_64_devices", Boolean.valueOf(zContains));
        }
        if (C1265590ivi.LJ()) {
            obj2 = "true";
        } else {
            obj2 = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_root", obj2);
        C1265410ivQ.LJIIIZ(jSONObject2, "kernel_version", headerCreateHeaderWithoutCommon.getJson().optString("kernel_version"));
        C1265410ivQ.LJIIIZ(jSONObject2, "is_hm_os", String.valueOf(C443500HKn.LIZ()));
        if (!C1265590ivi.LJ()) {
            str = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_root", str);
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_reason", String.valueOf(applicationExitInfo.getReason()));
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_status", String.valueOf(applicationExitInfo.getStatus()));
        C1265410ivQ.LJIIIZ(jSONObject2, "crash_from", "app_exit_history");
        C1265410ivQ.LJIIIZ(jSONObject2, MiPushMessage.KEY_DESC, String.valueOf(applicationExitInfo.getDescription()));
        C1265410ivQ.LJIIIZ(jSONObject2, "importance", String.valueOf(applicationExitInfo.getImportance()));
        C1265410ivQ.LJIIIZ(jSONObject2, "pss", String.valueOf(applicationExitInfo.getPss()));
        C1265410ivQ.LJIIIZ(jSONObject2, "rss", String.valueOf(applicationExitInfo.getRss()));
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("custom", jSONObject3);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadNativeCrash", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1265410ivQ.LJIIIZ(jSONObject3, "app_info_description", applicationExitInfo.toString());
        try {
            strLIZJ = LIZJ(applicationExitInfo.getTraceInputStream());
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadNativeCrash", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ) && !strLIZJ.contains("failed to read status response from tombstoned:")) {
            C1265410ivQ.LJIIIZ(jSONObject3, "native_crash_trace", strLIZJ);
        }
        CrashType crashType = CrashType.NATIVE;
        String urlByCrashTypeAndHeader = UploaderUrl.getUrlByCrashTypeAndHeader(crashType, headerCreateHeaderWithoutCommon.getJson());
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIZJ);
        CrashUploader.uploadCrashLogWithAttachment(crashType.getName(), urlByCrashTypeAndHeader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), arrayList);
    }

    public static void LJI(ApplicationExitInfo applicationExitInfo) throws JSONException {
        Object obj;
        if (!C1255310if8.LIZ()) {
            return;
        }
        Header headerCreateHeaderWithoutCommon = Header.createHeaderWithoutCommon(MonitorManager.getAppMonitor(), applicationExitInfo.getTimestamp(), CrashType.ANR, applicationExitInfo.getPid());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        C1265410ivQ.LJIIIZ(jSONObject, "header", headerCreateHeaderWithoutCommon.getJson());
        try {
            jSONObject.put("filters", jSONObject2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadANR", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1265410ivQ.LJIIIZ(jSONObject, "is_anr", 1);
        C1265410ivQ.LJIIIZ(jSONObject, "crash_time", Long.valueOf(applicationExitInfo.getTimestamp()));
        String str = "true";
        C1265410ivQ.LJIIIZ(jSONObject, "has_dump", "true");
        String description = applicationExitInfo.getDescription();
        if (TextUtils.isEmpty(description)) {
            description = "invalid";
        }
        C1265410ivQ.LJIIIZ(jSONObject, "anr_info", description);
        C1265410ivQ.LJIIIZ(jSONObject, "app_start_time", Long.valueOf(applicationExitInfo.getTimestamp()));
        C1265410ivQ.LJIIIZ(jSONObject, "jiffy", Long.valueOf(C1265590ivi.LIZJ()));
        JSONObject jSONObject3 = new JSONObject();
        C1265410ivQ.LJIIIZ(jSONObject3, "thread_number", 1);
        C1265410ivQ.LJIIIZ(jSONObject3, "mainStackFromTrace", "at ApplicationExit InvalidStack.NoStackAvailable(Invalid.java:1).\n");
        C1265410ivQ.LJIIIZ(jSONObject3, "pid", Integer.valueOf(applicationExitInfo.getPid()));
        C1265410ivQ.LJIIIZ(jSONObject3, "package", applicationExitInfo.getProcessName());
        C1265410ivQ.LJIIIZ(jSONObject3, "invalid", Boolean.FALSE);
        C1265410ivQ.LJIIIZ(jSONObject3, "is_new_stack", 10);
        C1265410ivQ.LJIIIZ(jSONObject3, "not_current", 1);
        C1265410ivQ.LJIIIZ(jSONObject3, "is_remote_process", 0);
        C1265410ivQ.LJIIIZ(jSONObject, "data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        C1265410ivQ.LJIIIZ(jSONObject2, "sdk_version", C284240AyJ.LIZ);
        if (NativeBridge.LJJIJIIJI()) {
            obj = "true";
        } else {
            obj = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_64_runtime", obj);
        String strOptString = headerCreateHeaderWithoutCommon.getJson().optString("cpu_abi");
        if (!TextUtils.isEmpty(strOptString)) {
            boolean zContains = strOptString.contains("64");
            C1265410ivQ.LJIIIZ(jSONObject2, "is_x86_devices", Boolean.valueOf(strOptString.contains("86")));
            C1265410ivQ.LJIIIZ(jSONObject2, "is_64_devices", Boolean.valueOf(zContains));
        }
        if (!C1265590ivi.LJ()) {
            str = "false";
        }
        C1265410ivQ.LJIIIZ(jSONObject2, "is_root", str);
        C1265410ivQ.LJIIIZ(jSONObject2, "kernel_version", headerCreateHeaderWithoutCommon.getJson().optString("kernel_version"));
        C1265410ivQ.LJIIIZ(jSONObject2, "is_hm_os", String.valueOf(C443500HKn.LIZ()));
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_reason", String.valueOf(applicationExitInfo.getReason()));
        C1265410ivQ.LJIIIZ(jSONObject2, "exit_status", String.valueOf(applicationExitInfo.getStatus()));
        C1265410ivQ.LJIIIZ(jSONObject2, "crash_from", "app_exit_history");
        C1265410ivQ.LJIIIZ(jSONObject2, MiPushMessage.KEY_DESC, String.valueOf(applicationExitInfo.getDescription()));
        C1265410ivQ.LJIIIZ(jSONObject2, "importance", String.valueOf(applicationExitInfo.getImportance()));
        C1265410ivQ.LJIIIZ(jSONObject2, "pss", String.valueOf(applicationExitInfo.getPss()));
        C1265410ivQ.LJIIIZ(jSONObject2, "rss", String.valueOf(applicationExitInfo.getRss()));
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject.put("custom", jSONObject4);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadANR", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String description2 = applicationExitInfo.getDescription();
        if (description2 != null) {
            C1265410ivQ.LJIIIZ(jSONObject2, MiPushMessage.KEY_DESC, description2);
            C1265410ivQ.LJIIIZ(jSONObject4, MiPushMessage.KEY_DESC, description2);
            if (description2.contains("bg anr")) {
                C1265410ivQ.LJIIIZ(jSONObject, "is_background", Boolean.TRUE);
            } else {
                C1265410ivQ.LJIIIZ(jSONObject, "is_background", Boolean.FALSE);
            }
            if (description2.contains("Input dispatching timed out")) {
                C1265410ivQ.LJIIIZ(jSONObject2, "anr_reason", "Input dispatching timed out");
                int iIndexOf = description2.indexOf("Activity");
                int i = iIndexOf;
                while (i > 0 && '/' != description2.charAt(i)) {
                    i--;
                }
                if (iIndexOf != i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(description2.substring(i + 1, iIndexOf));
                    sb.append("Activity");
                    String strRelease = StringBuilderCache.release(sb);
                    C1265410ivQ.LJIIIZ(jSONObject2, "last_resume_activity", strRelease);
                    C1265410ivQ.LJIIIZ(jSONObject2, "anr_tag", strRelease);
                }
            } else if (description2.contains("executing service")) {
                C1265410ivQ.LJIIIZ(jSONObject2, "anr_reason", "executing service");
                int iIndexOf2 = description2.indexOf("Service");
                int i2 = iIndexOf2;
                while (i2 > 0 && '/' != description2.charAt(i2)) {
                    i2--;
                }
                if (iIndexOf2 != i2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(description2.substring(i2 + 1, iIndexOf2));
                    sb2.append("Service");
                    C1265410ivQ.LJIIIZ(jSONObject2, "anr_tag", StringBuilderCache.release(sb2));
                }
            } else if (description2.contains("Broadcast of Intent")) {
                C1265410ivQ.LJIIIZ(jSONObject2, "anr_reason", "Broadcast of Intent");
                int iIndexOf3 = description2.indexOf("{");
                int iIndexOf4 = description2.indexOf("}");
                if (iIndexOf3 != -1 && iIndexOf4 != -1) {
                    C1265410ivQ.LJIIIZ(jSONObject2, "anr_tag", description2.substring(iIndexOf3 + 1, iIndexOf4).trim());
                }
            }
        }
        C1265410ivQ.LJIIIZ(jSONObject4, "importance", String.valueOf(applicationExitInfo.getImportance()));
        C1265410ivQ.LJIIIZ(jSONObject4, "pss", String.valueOf(applicationExitInfo.getPss()));
        C1265410ivQ.LJIIIZ(jSONObject4, "rss", String.valueOf(applicationExitInfo.getRss()));
        C1265410ivQ.LJIIIZ(jSONObject4, "app_info_description", applicationExitInfo.toString());
        try {
            String strLIZJ = LIZJ(applicationExitInfo.getTraceInputStream());
            if (strLIZJ != null) {
                C1265410ivQ.LJIIIZ(jSONObject4, "anr_trace_description", strLIZJ);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.CrashAccessibilityMonitor", "uploadANR", "java/lang/Throwable", ProfileManager.VERSION);
        }
        CrashType crashType = CrashType.ANR;
        String urlByCrashTypeAndHeader = UploaderUrl.getUrlByCrashTypeAndHeader(crashType, headerCreateHeaderWithoutCommon.getJson());
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIZJ);
        CrashUploader.uploadCrashLogWithAttachment(crashType.getName(), urlByCrashTypeAndHeader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), arrayList);
    }

    public static void LIZLLL(CrashType crashType, String str, int i, long j) {
        List arrayList;
        List<ApplicationExitInfo> list = LJI;
        if (list != null && ((ArrayList) list).size() != 0) {
            try {
                C1264200itT c1264200itT = new C1264200itT();
                if (crashType == CrashType.LAUNCH) {
                    c1264200itT.LIZIZ = CrashType.JAVA;
                } else {
                    c1264200itT.LIZIZ = crashType;
                }
                c1264200itT.LIZ = i;
                c1264200itT.LIZJ = j;
                Map<String, List<C1264200itT>> map = LJFF;
                if (!((HashMap) map).containsKey(str) || (arrayList = (List) ((HashMap) map).get(str)) == null) {
                    arrayList = new ArrayList();
                    ((HashMap) map).put(str, arrayList);
                }
                arrayList.add(c1264200itT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.terminate.CrashAccessibilityMonitor", "setCrashInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
