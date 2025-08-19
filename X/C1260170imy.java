package X;

import android.app.ApplicationExitInfo;
import android.icu.text.SimpleDateFormat;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IApmAgent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0imy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260170imy {
    public static String LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static File LIZLLL;
    public static File LJ;
    public static File LJFF;
    public static final ConcurrentLinkedQueue<InterfaceC1260190in0> LJI = new ConcurrentLinkedQueue<>();
    public static final ConcurrentLinkedQueue<InterfaceC1260200in1> LJII = new ConcurrentLinkedQueue<>();
    public static boolean LJIIIIZZ = false;
    public static boolean LJIIIZ = false;

    public static void LIZIZ(ApplicationExitInfo applicationExitInfo, Map<String, String> map) {
        try {
            C1264940iuf.LIZLLL(applicationExitInfo.getProcessName(), 0L, applicationExitInfo.getTimestamp(), CrashType.NATIVE_CUSTOMIZE);
            ((HashMap) map).put("has_alog", "true");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor", "dumpAlogInfo", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KillInfo:");
            sb.append(th);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZJ(File file, Map map) {
        try {
            C1252350iaM.LJ(file, true);
            if (C1252350iaM.LIZLLL(file)) {
                String strLIZIZ = FileUtils.LIZIZ(new File(file, "logcat.txt"));
                LIZ = strLIZIZ;
                if (!strLIZIZ.isEmpty() && LIZ.length() > 10) {
                    ((HashMap) map).put("has_logcat", "true");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor", "dumpLogcat", "java/lang/Throwable", ProfileManager.VERSION);
            th.toString();
        }
    }

    public static void LIZLLL(File file, Map map) {
        String strLIZIZ;
        try {
            NativeBridge.LJIILJJIL(file.getAbsolutePath());
            File file2 = new File(file, "os_memory.txt");
            if (file2.exists() && file2.length() > 10 && (strLIZIZ = FileUtils.LIZIZ(file2)) != null && strLIZIZ.contains("kB")) {
                ((HashMap) map).put("has_os_memory", "true");
            } else {
                ((HashMap) map).put("has_os_memory", "false");
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.terminate.TerminateMonitor", "dumpOsMemoryInfo", "java/io/IOException", ProfileManager.VERSION);
            e.toString();
        }
    }

    public static void LJFF(C1265600ivj c1265600ivj, ApplicationExitInfo applicationExitInfo) {
        HashMap map = new HashMap();
        final C1255260if3 c1255260if3LIZJ = C1255260if3.LIZJ(applicationExitInfo);
        final long[] jArr = {0};
        try {
            new File(LJ, c1255260if3LIZJ.LIZ.replace(".", "_").replace(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER)).listFiles(new FilenameFilter() { // from class: X.0if4
                public long LIZ = 2147483647L;

                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    try {
                        String[] strArrSplit = str.split("_");
                        int i = Integer.parseInt(strArrSplit[0]);
                        long j = Long.parseLong(strArrSplit[1]);
                        C1255260if3 c1255260if3 = c1255260if3LIZJ;
                        if (i == c1255260if3.LIZJ) {
                            long j2 = c1255260if3.LIZIZ - j;
                            if (j2 > 0 && j2 < this.LIZ) {
                                jArr[0] = j;
                                this.LIZ = j2;
                                return false;
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor$6", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return false;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.terminate.TerminateMonitor", "uploadOne", "java/lang/Throwable", ProfileManager.VERSION);
        }
        long j = jArr[0];
        if (j == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c1255260if3LIZJ.LIZLLL);
        sb.append("\npid:");
        sb.append(c1255260if3LIZJ.LIZJ);
        sb.append(" process:");
        sb.append(c1255260if3LIZJ.LIZ);
        sb.append(" alive_time:");
        sb.append(c1255260if3LIZJ.LIZIZ - j);
        sb.append(" last_alive_time:");
        sb.append(c1255260if3LIZJ.LIZIZ - j);
        sb.append("\n#exitInfo\n");
        if (Build.VERSION.SDK_INT >= 24) {
            sb.append(new SimpleDateFormat().format(new Date(c1255260if3LIZJ.LIZIZ)));
            sb.append("\n");
        }
        sb.append("importance=");
        sb.append(c1255260if3LIZJ.LJFF);
        sb.append("\nsub_reason=");
        sb.append(c1255260if3LIZJ.LJIIJJI);
        sb.append("\nstatus=");
        sb.append(c1255260if3LIZJ.LJ);
        sb.append("\ndescription=");
        sb.append(c1255260if3LIZJ.LJIIIIZZ);
        sb.append("\npss=");
        sb.append(c1255260if3LIZJ.LJI);
        sb.append("\nreason=");
        sb.append(c1255260if3LIZJ.LIZLLL);
        sb.append("\nprocess=");
        sb.append(c1255260if3LIZJ.LIZ);
        sb.append("\nrss=");
        sb.append(c1255260if3LIZJ.LJII);
        sb.append("\n");
        String string = sb.toString();
        map.put("exit_reason", c1255260if3LIZJ.LIZLLL);
        map.put("exit_sub_reason", c1255260if3LIZJ.LJIIJJI);
        map.put("exit_description", c1255260if3LIZJ.LJIIIIZZ);
        map.put("exit_status", String.valueOf(c1255260if3LIZJ.LJ));
        map.put("exit_pss", C1255310if8.LIZJ(c1255260if3LIZJ.LJIIIZ));
        map.put("exit_rss", C1255310if8.LIZJ(c1255260if3LIZJ.LJIIJ));
        map.put("importance", String.valueOf(c1255260if3LIZJ.LJFF));
        map.put("has_exit_info", "true");
        if (!((String) map.get("exit_reason")).equals("not obtained") && !((String) map.get("exit_reason")).equals("USER REQUESTED")) {
            long j2 = jArr[0];
            HashMap map2 = new HashMap();
            map2.put("exit_status", String.valueOf(c1255260if3LIZJ.LJ));
            map2.put("exit_pss", C1255310if8.LIZJ(c1255260if3LIZJ.LJIIIZ));
            map2.put("exit_rss", C1255310if8.LIZJ(c1255260if3LIZJ.LJIIJ));
            map2.put("has_exit_info", "true");
            map2.put("exit_reason", c1255260if3LIZJ.LIZLLL);
            map2.put("exit_sub_reason", c1255260if3LIZJ.LJIIJJI);
            HashMap map3 = new HashMap(map2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                jSONObject.put("crash_time", c1255260if3LIZJ.LIZIZ);
                jSONObject.put("log_type", "PROCESS_DIED");
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("message", "PROCESS_DIED");
                jSONObject.put("crash_thread_name", "UNKNOW");
                jSONObject.put("crash_md5", C1264300itd.LIZ(string));
                jSONObject.put("process_name", c1255260if3LIZJ.LIZ);
                jSONObject.put("app_start_time", j2);
                jSONObject.put("exception_type", 1);
                jSONObject.put("pid", c1255260if3LIZJ.LIZJ);
                jSONObject.put("class_ref", "Native");
                jSONObject.put("method", "Native");
                jSONObject.put("is_core", 1);
                jSONObject.put("line_num", -1);
                jSONObject.put("ensure_type", "EnsureNotReachHere");
                jSONObject.put("stack", string);
                jSONObject.put("has_dump", "true");
                jSONObject.put("java_data", "DiedProcess.unknownReason: App was killed, please see logcat.\n");
                C1255260if3.LIZ(map2, jSONObject);
                C1255260if3.LIZIZ(map3, jSONObject);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.terminate.AppExitInfo", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                File file = new File(LJFF, "custom_data");
                file.mkdirs();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1255260if3LIZJ.LIZIZ);
                sb2.append("_");
                sb2.append(c1255260if3LIZJ.LIZJ);
                File file2 = new File(file, StringBuilderCache.release(sb2));
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                LIZ(file2, map, c1255260if3LIZJ, jArr[0]);
                LIZJ(file2, map);
                LIZLLL(file2, map);
                LIZIZ(applicationExitInfo, map);
                C1255260if3.LIZIZ(map, jSONObject);
                boolean zLJ = LJ(c1265600ivj, c1255260if3LIZJ.LIZIZ, jSONObject, file2);
                if (zLJ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("upload success:");
                    sb3.append(zLJ);
                    StringBuilderCache.release(sb3);
                    C1265480ivX.LJ(file2);
                }
                C1265480ivX.LJ(file2);
                return;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.TerminateMonitor", "uploadOne", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("KillInfo:");
                sb4.append(th3);
                StringBuilderCache.release(sb4);
                return;
            }
        }
        try {
            IApmAgent iApmAgent = (IApmAgent) ServiceManager.getService(IApmAgent.class);
            JSONObject jSONObject2 = new JSONObject();
            if (iApmAgent != null) {
                jSONObject2.put(MiPushCommandMessage.KEY_REASON, map.get("exit_reason"));
                iApmAgent.monitorEvent("app_exit", jSONObject2, null, null);
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.cr.terminate.TerminateMonitor", "uploadOne", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean LJ(C1265600ivj c1265600ivj, long j, JSONObject jSONObject, File file) throws JSONException {
        try {
            JSONObject json = Header.createEventHeader(c1265600ivj, j, CrashType.NATIVE_CUSTOMIZE, Process.myPid()).getJson();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            jSONObject2.put("data", jSONArray);
            jSONObject2.put("header", json);
            if (LIZ != null) {
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put(LIZ);
                jSONObject2.put("logcat", jSONArray2);
            }
            return CrashUploader.uploadNativeExceptionLog(UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionZipUploadUrl(), json), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.terminate.TerminateMonitor", "killCustomizeExceptionUpload", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZ(File file, Map<String, String> map, C1255260if3 c1255260if3, long j) {
        String str;
        int iIndexOf;
        try {
            File fileLIZIZ = C1260270in8.LIZIZ(j, c1255260if3.LIZ);
            if (fileLIZIZ != null && fileLIZIZ.exists()) {
                File file2 = new File(file, "process_track.txt");
                BufferedReader bufferedReader = null;
                String str2 = null;
                try {
                    FileUtils.LIZ(fileLIZIZ, file2, true);
                    HashMap map2 = (HashMap) map;
                    map2.put("has_process_track", "true");
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            } else if (line.contains("onResume")) {
                                str2 = line;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            C1266030iwQ.LIZ(bufferedReader);
                            throw th;
                        }
                    }
                    if (str2 != null) {
                        String[] strArrSplit = str2.split(" ", 3);
                        if (strArrSplit.length > 1 && (iIndexOf = (str = strArrSplit[1]).indexOf(".onResume")) > 0) {
                            map2.put(Scene.SCENE_SERVICE, str.substring(0, iIndexOf));
                        }
                    }
                    C1266030iwQ.LIZ(bufferedReader2);
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                ((HashMap) map).put("has_process_track", "false");
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.terminate.TerminateMonitor", "dumpActivityInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZIZ("dumpActivityInfo", th3);
        }
    }
}
