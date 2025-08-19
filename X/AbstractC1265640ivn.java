package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.event.EnsureReportData;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1265640ivn {
    public final C1265600ivj LIZ;
    public final File LIZIZ;
    public final String LIZJ;

    public abstract boolean LJII(File file, C1265820iw5 c1265820iw5);

    public final void LJIIIIZZ() {
        File[] fileArrListFiles = this.LIZIZ.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            File file = fileArrListFiles[i2];
            if (!this.LIZJ.equals(file.getAbsolutePath()) && !file.isFile()) {
                String[] list = file.list();
                if (list != null && list.length != 0) {
                    int i3 = i + 1;
                    if (i >= 10) {
                        i = i3;
                    } else {
                        C1265820iw5 c1265820iw5 = new C1265820iw5();
                        HashMap map = new HashMap();
                        try {
                            if (LJII(file, c1265820iw5)) {
                                LJI(map, c1265820iw5);
                                NativeBridge.LJJJ(file.getAbsolutePath());
                                LJ(file, map, c1265820iw5);
                            } else {
                                FileUtils.deleteFile(file);
                            }
                        } finally {
                            try {
                                FileUtils.deleteFile(file);
                                i = i3;
                            } finally {
                            }
                        }
                        FileUtils.deleteFile(file);
                        i = i3;
                    }
                }
            }
        }
    }

    public static String LIZ(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.res2.ResourceMonitorAdapter$ResourceMonitorUploader", "buildIDToUUID", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return sb.toString().toUpperCase();
    }

    public static String LIZLLL(String str) {
        long jLongValue = Long.decode(str.substring(0, str.indexOf("MB"))).longValue();
        if (jLongValue >= 1 && jLongValue <= 100) {
            return "1MB~100MB";
        }
        if (jLongValue > 100 && jLongValue <= 250) {
            return "100MB~250MB";
        }
        if (jLongValue > 250 && jLongValue <= 350) {
            return "250MB~350MB";
        }
        if (jLongValue > 350 && jLongValue <= 450) {
            return "350MB~450MB";
        }
        if (jLongValue > 450 && jLongValue <= 550) {
            return "450MB~550MB";
        }
        if (jLongValue > 550 && jLongValue <= 650) {
            return "550MB~650MB";
        }
        if (jLongValue > 650 && jLongValue <= 750) {
            return "650MB~750MB";
        }
        if (jLongValue > 750 && jLongValue <= 850) {
            return "750MB~850MB";
        }
        if (jLongValue > 850 && jLongValue <= 950) {
            return "850MB~950MB";
        }
        if (jLongValue > 950 && jLongValue <= 1050) {
            return "950MB~1050MB";
        }
        if (jLongValue > 1050 && jLongValue <= 1250) {
            return "1050MB~1250MB";
        }
        if (jLongValue > 1250 && jLongValue <= 1450) {
            return "1250MB~1450MB";
        }
        if (jLongValue > 1450 && jLongValue <= 1650) {
            return "1450MB~1650MB";
        }
        if (jLongValue > 1650 && jLongValue <= 1850) {
            return "1650MB~1850MB";
        }
        if (jLongValue > 1850 && jLongValue <= 2050) {
            return "1850MB~2050MB";
        }
        return ">2.3G";
    }

    public void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
        ((HashMap) map).putAll(c1265820iw5.LJII);
    }

    public AbstractC1265640ivn(C1265600ivj c1265600ivj, File file) {
        this.LIZ = c1265600ivj;
        this.LIZIZ = file;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getAbsolutePath());
        sb.append("/");
        sb.append(C1265010ium.LIZ());
        this.LIZJ = StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str, String str2) {
        if (str == null) {
            return "other";
        }
        if (str2 == null || str2.length() == 0) {
            str2 = "B";
        }
        if (!str2.equals("GB")) {
            if (!str2.equals("MB")) {
                return "0~1MB";
            }
            try {
                int i = Integer.parseInt(str.substring(0, str.indexOf(46)));
                if (i < 200) {
                    return "0~200MB";
                }
                if (i < 500) {
                    return "200~500MB";
                }
                if (i < 800) {
                    return "500~800MB";
                }
                return "800~1024MB(1G)";
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.res2.ResourceMonitorAdapter$ResourceMonitorUploader", "getSizeRange", "java/lang/Throwable", ProfileManager.VERSION);
                return "other";
            }
        }
        return "1GB+";
    }

    public static int LIZIZ(int i, JSONArray jSONArray, String str) {
        while (i < jSONArray.length()) {
            String strOptString = jSONArray.optString(i, null);
            if (strOptString != null && strOptString.startsWith(str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void LJ(final File file, Map<String, String> map, final C1265820iw5 c1265820iw5) throws JSONException {
        C1265600ivj c1265600ivj = this.LIZ;
        if (c1265600ivj != null) {
            c1265600ivj.getEnsureDeliver();
            if (c1265820iw5.LJ == 0) {
                c1265820iw5.LJ = Process.myPid();
            }
            final EnsureReportData ensureReportData = new EnsureReportData(c1265820iw5.LIZ, c1265820iw5.LIZIZ, c1265820iw5.LIZLLL, map, c1265820iw5.LIZJ, ProfileManager.VERSION, "native_exception", (int) c1265820iw5.LJ);
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
                LJFF(ensureReportData, file, c1265820iw5);
            } else {
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.d.LJFF(ensureReportData, file, c1265820iw5);
                    }
                });
            }
        }
    }

    public final void LJFF(EnsureReportData ensureReportData, File file, C1265820iw5 c1265820iw5) throws JSONException {
        try {
            JSONObject json = Header.createEventHeader(this.LIZ, System.currentTimeMillis(), CrashType.NATIVE_CUSTOMIZE, (int) c1265820iw5.LJ).getJson();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(ensureReportData.toJsonObject(this.LIZ));
            jSONObject.put("data", jSONArray);
            jSONObject.put("crash_lib_uuid", c1265820iw5.LJI);
            jSONObject.put("header", json);
            if (CrashUploader.uploadNativeExceptionLog(UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionZipUploadUrl(), json), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), file)) {
                C1264610iu8.LIZ();
                FileUtils.deleteFile(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.res2.ResourceMonitorAdapter$ResourceMonitorUploader", "nativeCustomizeExceptionUploadInner", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
