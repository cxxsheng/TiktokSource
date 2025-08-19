package X;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.utils.memory.Status;

/* renamed from: X.0Hxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462230Hxi {
    public static String LIZ = null;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;

    public static long LIZIZ() {
        return ((Runtime.getRuntime().maxMemory() - (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory())) / 1024) / 1024;
    }

    public static long LIZJ() {
        long j;
        long jLIZLLL;
        long j2;
        if (LIZLLL() <= 0) {
            return -1L;
        }
        if (LJFF()) {
            if (LJ()) {
                j2 = Long.MAX_VALUE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("free vm memory size:");
                sb.append(j2);
                sb.append("m");
                LuckyDogLogger.i("MemoryUtils", StringBuilderCache.release(sb));
                return j2;
            }
            j = 3788;
            jLIZLLL = LIZLLL();
        } else {
            j = 2764;
            jLIZLLL = LIZLLL();
        }
        j2 = j - jLIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("free vm memory size:");
        sb2.append(j2);
        sb2.append("m");
        LuckyDogLogger.i("MemoryUtils", StringBuilderCache.release(sb2));
        return j2;
    }

    public static long LIZLLL() {
        try {
            String strTrim = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^0-9]").matcher(Status.get(Process.myPid()).getValue("VmSize")).replaceAll("").trim();
            long j = 0;
            if (!TextUtils.isEmpty(strTrim)) {
                try {
                    j = Long.parseLong(strTrim);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.mem8", "palon", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("MemoryUtils", e.toString());
                }
            }
            long j2 = j / 1024;
            LuckyDogLogger.i("MemoryUtils", "vmSize:" + j2 + "M");
            return j2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.ut.mem.mem8", "gvmsi", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("MemoryUtils", th.toString());
            return -1L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJ() {
        int iIs64Bit;
        boolean z;
        if (LIZJ == -1) {
            try {
                iIs64Bit = Process.is64Bit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.mem8", "isAppRun64Bit", "java/lang/Exception", ProfileManager.VERSION);
                LuckyDogLogger.e("MemoryUtils", e.toString());
                iIs64Bit = 0;
            }
            LIZJ = iIs64Bit;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is64BitApp:");
            if (LIZJ == 1) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            LuckyDogLogger.i("MemoryUtils", StringBuilderCache.release(sb));
        }
        if (LIZJ != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        boolean z;
        if (LIZIZ == -1) {
            if (LIZ == null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    if (Build.SUPPORTED_ABIS.length > 0) {
                        int i = 0;
                        while (true) {
                            String[] strArr = Build.SUPPORTED_ABIS;
                            if (i >= strArr.length) {
                                break;
                            }
                            sb.append(strArr[i]);
                            if (i != strArr.length - 1) {
                                sb.append(", ");
                            }
                            i++;
                        }
                    } else {
                        sb = new StringBuilder(Build.CPU_ABI);
                    }
                    if (TextUtils.isEmpty(sb.toString())) {
                        LIZ = "";
                    }
                    LIZ = sb.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ba.ut.mem.mem8", "gcpabi", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("MemoryUtils", e.toString());
                    LIZ = "";
                }
            }
            LIZIZ = LIZ.contains("64") ? 1 : 0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is64BitDevice:");
            if (LIZIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            LuckyDogLogger.i("MemoryUtils", StringBuilderCache.release(sb2));
        }
        if (LIZIZ != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0035, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: NumberFormatException -> 0x003d, IOException -> 0x0044, TryCatch #2 {IOException -> 0x0044, NumberFormatException -> 0x003d, blocks: (B:3:0x000d, B:5:0x0014, B:12:0x0023, B:19:0x0038, B:17:0x0032, B:18:0x0035, B:9:0x001e), top: B:27:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[Catch: NumberFormatException -> 0x003d, IOException -> 0x0044, TryCatch #2 {IOException -> 0x0044, NumberFormatException -> 0x003d, blocks: (B:3:0x000d, B:5:0x0014, B:12:0x0023, B:19:0x0038, B:17:0x0032, B:18:0x0035, B:9:0x001e), top: B:27:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJI(java.io.FileInputStream r11) throws java.io.IOException {
        /*
            java.lang.String r10 = "MemAvailable"
            java.lang.String r7 = "1"
            java.lang.String r6 = "pafifova"
            java.lang.String r5 = "c.b.ug.sd.luc.ba.ut.mem.mem8"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r0]
            int r8 = r11.read(r9)     // Catch: java.lang.NumberFormatException -> L3d java.io.IOException -> L44
            r4 = 0
        L12:
            if (r4 >= r8) goto L4a
            r1 = r9[r4]     // Catch: java.lang.NumberFormatException -> L3d java.io.IOException -> L44
            r0 = 10
            if (r1 == r0) goto L1e
            if (r4 != 0) goto L35
            if (r1 != r0) goto L20
        L1e:
            int r4 = r4 + 1
        L20:
            r3 = r4
        L21:
            if (r3 >= r8) goto L35
            int r2 = r3 - r4
            r1 = r9[r3]     // Catch: java.lang.NumberFormatException -> L3d java.io.IOException -> L44
            char r0 = r10.charAt(r2)     // Catch: java.lang.NumberFormatException -> L3d java.io.IOException -> L44
            if (r1 != r0) goto L35
            r0 = 11
            if (r2 != r0) goto L32
            goto L38
        L32:
            int r3 = r3 + 1
            goto L21
        L35:
            int r4 = r4 + 1
            goto L12
        L38:
            int r0 = LIZ(r9, r3)     // Catch: java.lang.NumberFormatException -> L3d java.io.IOException -> L44
            return r0
        L3d:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            goto L4a
        L44:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
        L4a:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462230Hxi.LJI(java.io.FileInputStream):int");
    }

    public static int LIZ(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (!Character.isDigit(b)) {
                i++;
            } else {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
        }
        return -1;
    }
}
