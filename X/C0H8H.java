package X;

import Y.AComparatorS64S0000000_10;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0H8H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8H {
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(C0H7P.LIZ);
        sb.append("/time_in_state");
        StringBuilderCache.release(sb);
    }

    public static List<Pair<String, String>> LIZ() {
        try {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/cpufreq/").listFiles(new FilenameFilter() { // from class: X.0H8I
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return Pattern.matches("policy[0-9]", str);
                }
            });
            if (fileArrListFiles != null) {
                Arrays.sort(fileArrListFiles, new AComparatorS64S0000000_10(28));
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    String strLIZ = C0H8G.LIZ(new File(file, "affected_cpus"));
                    if (name != null && strLIZ != null) {
                        arrayList.add(new Pair(name, strLIZ));
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.proc.CpuFreqPolicyParser", "getAllPolicyAffectedCpus", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read file failed! error=");
            sb.append(e.getMessage());
            C1261240ioh.LIZIZ(StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r10 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
    
        r9.add(new android.util.Pair(r10, java.lang.Long.valueOf(r15 * 10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        r10 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<android.util.Pair<java.lang.String, java.lang.Long>> LIZIZ(int r16) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H8H.LIZIZ(int):java.util.List");
    }
}
