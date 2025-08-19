package X;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONObject;

/* renamed from: X.0iuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264990iuk {
    public static volatile C1264990iuk LJI = null;
    public static String LJII = "default";
    public static volatile boolean LJIIIIZZ;
    public static String LJIIIZ;
    public Context LIZ;
    public File LIZIZ;
    public Application LIZJ;
    public final long LJ;
    public long LIZLLL = System.currentTimeMillis();
    public final long LJFF = SystemClock.uptimeMillis();

    public static long LIZIZ() {
        return LIZ().LIZLLL;
    }

    public static Application LIZJ() {
        return LIZ().LIZJ;
    }

    public static Context LJ() {
        return LIZ().LIZ;
    }

    public static File LJFF() {
        return LIZ().LIZIZ;
    }

    public static C1264990iuk LIZ() {
        if (LJI == null) {
            synchronized (C1264990iuk.class) {
                if (LJI == null) {
                    LJI = new C1264990iuk();
                }
            }
        }
        return LJI;
    }

    public static String LIZLLL() {
        File file = new File(LJFF(), "configs");
        if (!file.exists()) {
            C1265480ivX.LIZJ(file);
        }
        return file.getAbsolutePath();
    }

    public C1264990iuk() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.LJ = jElapsedRealtime;
        if (Build.VERSION.SDK_INT >= 24) {
            this.LIZLLL -= jElapsedRealtime - Process.getStartElapsedRealtime();
        }
    }

    public static void LJII(Context context) {
        if (context != null) {
            C1264990iuk c1264990iukLIZ = LIZ();
            if (c1264990iukLIZ.LIZJ == null) {
                if (context instanceof Application) {
                    c1264990iukLIZ.LIZJ = (Application) context;
                } else {
                    c1264990iukLIZ.LIZJ = (Application) context.getApplicationContext();
                }
            }
            if (c1264990iukLIZ.LIZ == null) {
                synchronized (c1264990iukLIZ) {
                    if (c1264990iukLIZ.LIZ == null) {
                        c1264990iukLIZ.LIZ = context;
                    }
                }
            }
            if (c1264990iukLIZ.LIZIZ == null) {
                synchronized (c1264990iukLIZ) {
                    if (c1264990iukLIZ.LIZIZ == null) {
                        c1264990iukLIZ.LIZIZ = C1265480ivX.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "npth");
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static void LJI(long j, long j2, long j3, String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (LJIIIZ == null) {
            if (j != 0 && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("version_code", j);
                    jSONObject.put("update_version_code", j2);
                    jSONObject.put("version_name", str);
                    jSONObject.put("manifest_version_code", j3);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.dumper.AppVersion", "gjstr", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            LJIIIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                NativeBridge.LJJJJL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
