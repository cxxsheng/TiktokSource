package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: X.0H8Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8Q {
    public static volatile int LIZ = -1;

    public static int LIZ() {
        int length;
        if (LIZ == -1) {
            try {
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: X.0H8R
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str) {
                        return Pattern.matches("cpu[0-9]", str);
                    }
                });
                if (fileArrListFiles == null) {
                    length = 1;
                } else {
                    length = fileArrListFiles.length;
                }
                LIZ = length;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.proc.CpuTopologyParser", "getCpuCoreNum", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZ;
    }
}
