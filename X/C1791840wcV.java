package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.util.LinkedHashMap;
import java.util.zip.Adler32;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791840wcV {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int value = 0;
        try {
            Adler32 adler32 = new Adler32();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(path));
            Throwable th = null;
            try {
                byte[] bArr = new byte[102400];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    adler32.update(bArr, 0, i);
                }
                CloseableKt.closeFinally(bufferedInputStream, null);
                value = (int) adler32.getValue();
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.uti.che5", "gchsum", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(bufferedInputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.a.g.bu.uti.che5", "gchsum", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCheckSum exception = ");
            sb.append(th5.getMessage());
            sb.append(", stack = ");
            sb.append(GameCPLogger.getStack(th5));
            GameCPLogger.LIZIZ("CheckSumUtils", StringBuilderCache.release(sb));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AirCompressReport airCompressReport = AirCompressReport.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis2));
        linkedHashMap.put("file_path", path);
        HostProxy.getHostService().getLogService().logV3("check_sum_duration", linkedHashMap);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCheckSum checkSumValue = ");
        sb2.append(value);
        sb2.append(", duration = ");
        sb2.append(jCurrentTimeMillis2);
        GameCPLogger.LIZ("CheckSumUtils", StringBuilderCache.release(sb2));
        return value;
    }

    public static int LIZIZ(RandomAccessFile file, long j) {
        int i;
        Intrinsics.checkNotNullParameter(file, "file");
        Adler32 adler32 = new Adler32();
        byte[] bArr = new byte[102400];
        long j2 = 0;
        while (j2 < j && (i = file.read(bArr, 0, (int) Math.min(102400, j - j2))) > 0) {
            adler32.update(bArr, 0, i);
            j2 += i;
        }
        byte[] bArr2 = new byte[102400];
        ArraysKt___ArraysJvmKt.fill$default(bArr2, (byte) 32, 0, 0, 6, (Object) null);
        long j3 = 4096;
        long j4 = 4096;
        do {
            int iMin = (int) Math.min(102400, j4);
            adler32.update(bArr2, 0, iMin);
            j4 -= iMin;
        } while (j4 > 0);
        do {
            int iSkipBytes = file.skipBytes((int) j3);
            if (iSkipBytes <= 0) {
                break;
            }
            j3 -= iSkipBytes;
        } while (j3 > 0);
        while (true) {
            int i2 = file.read(bArr);
            if (i2 > 0) {
                adler32.update(bArr, 0, i2);
            } else {
                return (int) adler32.getValue();
            }
        }
    }
}
