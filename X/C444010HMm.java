package X;

import android.os.StatFs;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.0HMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444010HMm {
    public static void LIZ(File file) {
        if (file != null && file.exists()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.uti.FileUtils", "delfi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static long LIZIZ(String str) {
        StatFs statFs = new StatFs(str);
        if (!HeliosOptimize.shouldSkip(104021, statFs)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()J");
                extraInfo.setHashTokenValue(-160953362);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, "long", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return ((Long) resultPreInvoke.getReturnValue()).longValue();
                }
                long totalBytes = statFs.getTotalBytes();
                heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, Long.valueOf(totalBytes), extraInfo, true);
                return totalBytes;
            }
        }
        return statFs.getTotalBytes();
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x004c: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:17104972), block:B:26:0x004c */
    public static byte[] LIZJ(File file) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Closeable closeable;
        Closeable closeable2 = null;
        if (file == null || !file.exists()) {
            return null;
        }
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    bufferedInputStream.read(bArr, 0, length);
                    bufferedInputStream.close();
                    IOUtils.closeQuietly(bufferedInputStream);
                    return bArr;
                } catch (FileNotFoundException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.apm6.uti.FileUtils", "reafitbytar", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IOUtils.closeQuietly(bufferedInputStream);
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.apm6.uti.FileUtils", "reafitbytar", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IOUtils.closeQuietly(bufferedInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.closeQuietly(closeable2);
                throw th;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            bufferedInputStream = null;
        } catch (IOException e4) {
            e = e4;
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.closeQuietly(closeable2);
            throw th;
        }
    }
}
