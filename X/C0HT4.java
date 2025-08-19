package X;

import android.app.ActivityManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HT4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HT4 {
    public final boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public double LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public double LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public double LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    public static int LJ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1449803070);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    public static long LJFF(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104013, statFs)) {
            return statFs.getAvailableBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104013, statFs, objArr)) {
            return statFs.getAvailableBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1449803070);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBytes = statFs.getAvailableBytes();
        heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, Long.valueOf(availableBytes), extraInfo, true);
        return availableBytes;
    }

    public static int LJI(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1449803070);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static long LJII(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1449803070);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public C0HT4() {
        if (ThreadUtils.isMainThread()) {
            final Throwable th = new Throwable("Don't use DeviceInfoUtil on main thread.");
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MonitorCoreExceptionManager.getInstance().directReportError(th, "apm_error");
                }
            });
        }
        boolean zIsDeviceInfoOnPerfDataEnabled = ApmContext.isDeviceInfoOnPerfDataEnabled();
        this.LIZ = zIsDeviceInfoOnPerfDataEnabled;
        if (zIsDeviceInfoOnPerfDataEnabled) {
            try {
                LJIIIZ();
                LJIIJ();
                LJIIJJI();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.apm.uti.dev21", "initDeviceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIJ() {
        ActivityManager activityManager = (ActivityManager) ApmContext.getContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i = Build.VERSION.SDK_INT;
        this.LJFF = (int) (memoryInfo.totalMem / 536870912);
        String str = "jemalloc";
        if (i >= 24) {
            this.LJIIJ = "jemalloc";
            return;
        }
        String string = C0HT6.LIZ.LIZ.getString("sp_malloc_impl", null);
        if (string == null) {
            File file = new File("/system/lib/libc.so");
            if (file.exists()) {
                try {
                    if (!C0HTD.LIZ(file)) {
                        str = "dlmalloc";
                    }
                    string = str;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.dev21", "getMallocImpl", "java/io/IOException", ProfileManager.VERSION);
                }
                C0HT6.LIZ.LIZ.edit().putString("sp_malloc_impl", string).apply();
            } else {
                string = "unknown";
                C0HT6.LIZ.LIZ.edit().putString("sp_malloc_impl", string).apply();
            }
        }
        this.LJIIJ = string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HT4.LJIIIZ():void");
    }

    public final void LJIIJJI() {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState;
        this.LJIIJJI = true;
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        if (this.LJIIJJI) {
            this.LJIILIIL = LJFF(statFs);
            this.LJIIL = statFs.getBlockSizeLong() * LJII(statFs);
        } else {
            this.LJIILIIL = statFs.getBlockSize() * LJ(statFs);
            this.LJIIL = statFs.getBlockSize() * LJI(statFs);
        }
        this.LJIILJJIL = LJIIIIZZ(this.LJIILIIL, this.LJIIL);
        try {
            StatFs statFs2 = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApmContext.getContext()).getAbsolutePath());
            if (this.LJIIJJI) {
                this.LJIILLIIL = LJFF(statFs2);
                this.LJIILL = statFs2.getBlockSizeLong() * LJII(statFs2);
            } else {
                this.LJIILLIIL = statFs2.getBlockSize() * LJ(statFs2);
                this.LJIILL = statFs2.getBlockSize() * LJI(statFs2);
            }
            this.LJIIZILJ = LJIIIIZZ(this.LJIILLIIL, this.LJIILL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.dev21", "initStorageInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.dev21", "initStorageInfo", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = null;
        }
        boolean zEquals = TextUtils.equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState, "mounted");
        this.LJIJJLI = zEquals;
        try {
            if (zEquals) {
                StatFs statFs3 = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
                if (this.LJIIJJI) {
                    this.LJIJI = LJFF(statFs3);
                    this.LJIJ = statFs3.getBlockSizeLong() * LJII(statFs3);
                } else {
                    this.LJIJI = statFs3.getBlockSize() * LJ(statFs3);
                    this.LJIJ = statFs3.getBlockSize() * LJI(statFs3);
                }
                this.LJIJJ = LJIIIIZZ(this.LJIJI, this.LJIJ);
            } else {
                this.LJIJ = 0L;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.apm.uti.dev21", "initStorageInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJIL = Environment.isExternalStorageRemovable();
    }

    public final void LIZIZ(JSONObject jSONObject) {
        if (!this.LIZ) {
            return;
        }
        try {
            C0HT5.LIZ.LIZJ(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.dev21", "addRealTimeDeviceInfo", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        if (!this.LIZ) {
            return;
        }
        try {
            C0HT4 c0ht4 = C0HT5.LIZ;
            if (c0ht4.LIZ) {
                jSONObject.put("apm_is_app_64", c0ht4.LIZIZ);
                jSONObject.put("apm_is_device_64", c0ht4.LIZJ);
                jSONObject.put("apm_cpu_model", c0ht4.LIZLLL);
                int i = c0ht4.LJ;
                if (i > 0) {
                    jSONObject.put("apm_cpu_core_num", i);
                }
            }
            if (c0ht4.LIZ) {
                jSONObject.put("apm_physical_mem", c0ht4.LJFF);
                jSONObject.put("apm_malloc_impl", c0ht4.LJIIJ);
            }
            c0ht4.LIZLLL(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.dev21", "addConstantDeviceInfo", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        boolean z;
        if (this.LIZ) {
            this.LJI = Debug.getNativeHeapAllocatedSize() / Config.DEFAULT_MAX_FILE_LENGTH;
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            long jFreeMemory = runtime.freeMemory();
            long j = runtime.totalMemory();
            this.LJIIIIZZ = jMaxMemory / Config.DEFAULT_MAX_FILE_LENGTH;
            long j2 = j - jFreeMemory;
            this.LJIIIZ = j2 / Config.DEFAULT_MAX_FILE_LENGTH;
            if (j2 > jMaxMemory * 0.95f) {
                z = true;
            } else {
                z = false;
            }
            this.LJII = z;
            jSONObject.put("apm_native_heap_size", this.LJI);
            jSONObject.put("apm_java_heap_leak", this.LJII);
            jSONObject.put("apm_java_heap_used", this.LJIIIZ);
            jSONObject.put("apm_java_heap_max", this.LJIIIIZZ);
        }
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
        if (this.LIZ) {
            if (this.LJIIL != 0) {
                jSONObject.put("apm_sys_avail_size", this.LJIILIIL / Config.DEFAULT_MAX_FILE_LENGTH);
                jSONObject.put("apm_sys_avail_ratio", this.LJIILJJIL);
            }
            if (this.LJIILL != 0) {
                jSONObject.put("apm_data_avail_size", this.LJIILLIIL / 1073741824);
                jSONObject.put("apm_data_avail_ratio", this.LJIIZILJ);
            }
            if (this.LJIJ != 0) {
                jSONObject.put("apm_sd_avail_size", this.LJIJI / 1073741824);
                jSONObject.put("apm_sd_avail_ratio", this.LJIJJ);
            }
            if (this.LJIJJLI) {
                jSONObject.put("apm_external_removable", this.LJIL);
            }
        }
    }

    public static double LJIIIIZZ(long j, long j2) {
        if (j2 == 0) {
            return 0.0d;
        }
        return Math.round((j / j2) * 100.0d) / 100.0d;
    }
}
