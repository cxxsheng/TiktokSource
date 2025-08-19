package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0HMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444060HMr {
    public static int LIZIZ;
    public static C444060HMr LIZLLL;
    public SharedPreferences LIZ;
    public static final Object LIZJ = new Object();
    public static boolean LJ = false;

    public static long LIZIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1031603647);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static String LIZLLL(Context context) {
        try {
            return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) + "/enlargeKaBuff").getCanonicalPath();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.enl", "genlfi", "java/io/IOException", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LJFF(int i) {
        int i2 = (LIZIZ * 100) + i;
        C444070HMs c444070HMs = new C444070HMs();
        ((HashMap) c444070HMs.LIZ).put("code", String.valueOf(i2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enlarge_storage", new JSONObject(c444070HMs.LIZ), "com.aweme.storage.EnlargeApp", "com.aweme.storage.EnlargeApp", "report", "(I)V", ProfileManager.VERSION);
    }

    public final void LIZJ(Context context) {
        synchronized (LIZJ) {
            if (LJ) {
                return;
            }
            LJ = true;
            if (LIZIZ == 0) {
                String strLIZLLL = LIZLLL(context);
                if (TextUtils.isEmpty(strLIZLLL)) {
                    return;
                }
                LIZ(context, strLIZLLL);
                return;
            }
            if (context != null) {
                this.LIZ = KevaSpAopHook.getSharedPreferences(context, "box_storage_pref", 0);
                if (!r1.getBoolean("storage_complete", false)) {
                    LJFF(0);
                    long j = LIZIZ;
                    if (ABManager.getInstance().getBooleanValue(true, "enlarge_storage_skip_lowusage", 31744, false)) {
                        if (Environment.getDataDirectory() != null) {
                            try {
                                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                                long blockSizeLong = statFs.getBlockSizeLong() * LIZIZ(statFs);
                                if (blockSizeLong >= 0) {
                                    long j2 = blockSizeLong / Config.DEFAULT_MAX_FILE_LENGTH;
                                    if (j2 < 110) {
                                        this.LIZ.edit().putBoolean("storage_complete", true).apply();
                                        LJFF(2);
                                        return;
                                    } else {
                                        j = j2 - 100;
                                        long j3 = LIZIZ;
                                        if (j > j3) {
                                            j = j3;
                                        }
                                    }
                                }
                            } catch (IllegalArgumentException e) {
                                CatcherTrace.reportThrowable(e, "c.aw.sto1.enl", "gdir2avasi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            }
                        }
                        LJFF(3);
                        return;
                    }
                    if (j >= 0 && j <= 1300) {
                        LJ(((int) j) / 10, LIZLLL(context));
                    } else {
                        LJFF(5);
                    }
                }
            }
        }
    }

    public static void LIZ(Context context, String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                KevaSpAopHook.getSharedPreferences(context, "box_storage_pref", 0).edit().putBoolean("storage_complete", false).apply();
            } else {
                C444080HMt.LIZIZ(file);
            }
        }
    }

    public final void LJ(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            LJFF(6);
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "dd if=/dev/zero of=" + str + " bs=10485760  count=" + i);
            this.LIZ.edit().putBoolean("storage_complete", true).apply();
            LJFF(1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.enl", "makbigsto2", "java/lang/Throwable", ProfileManager.VERSION);
            LJFF(4);
        }
    }
}
