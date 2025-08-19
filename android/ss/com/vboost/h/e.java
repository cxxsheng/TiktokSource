package android.ss.com.vboost.h;

import X.C2371831HmE;
import android.ss.com.vboost.utils.RomUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes37.dex */
public final class e {
    public static a LIZ = a.UNINITED;

    public enum a {
        UNINITED,
        QCOM,
        MTK,
        CHRY,
        SAMSUNG,
        UNKNOWN
    }

    public static a LIZIZ() {
        a aVar;
        if (LIZ != a.UNINITED) {
            return LIZ;
        }
        String strLIZ = RomUtils.LIZ("ro.hardware");
        if (strLIZ == null) {
            aVar = a.UNKNOWN;
        } else if (strLIZ.startsWith("qcom") || strLIZ.startsWith("msm") || strLIZ.startsWith("qsc") || strLIZ.startsWith("sdm")) {
            aVar = a.QCOM;
        } else if (strLIZ.startsWith("mt")) {
            aVar = a.MTK;
        } else if (strLIZ.startsWith("kirin") || strLIZ.startsWith("hi")) {
            aVar = a.CHRY;
        } else {
            String strLIZ2 = RomUtils.LIZ("ro.hardware.egl");
            if (strLIZ2 == null || !strLIZ2.toLowerCase().equals("adreno")) {
                C2371831HmE.LJ("e");
                aVar = a.UNKNOWN;
            }
            aVar = a.QCOM;
        }
        LIZ = aVar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hardware platform type: ");
        sb.append(aVar);
        StringBuilderCache.release(sb);
        C2371831HmE.LIZ("e");
        return aVar;
    }

    public static int LIZ(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/sys/devices/system/cpu/cpu");
        sb.append(i);
        sb.append("/cpufreq/cpuinfo_max_freq");
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease != null) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(strRelease, "r");
                String line = randomAccessFile.readLine();
                randomAccessFile.close();
                return Integer.parseInt(line);
            } catch (IOException | NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1;
            }
        }
        return -1;
    }
}
