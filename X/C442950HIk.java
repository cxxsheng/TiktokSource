package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.0HIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442950HIk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            String str = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str = line;
            }
            if (str.contains("Hardware")) {
                return str.split(":\\s+", 2)[1];
            }
            return "unknown";
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.ba.ut.sys1", "getCPUModel", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "unknown";
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gre3.ba.ut.sys1", "getCPUModel", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "unknown";
        }
    }
}
