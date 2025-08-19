package X;

import O.O;
import Y.AComparatorS64S0000000_10;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.DebugLog;
import com.bytedance.watson.assist.utils.FileUtils;
import com.bytedance.watson.assist.utils.SystemProperties;
import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0jLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281850jLw {
    public static int LIZ = -1;
    public static String LIZIZ;
    public static List<C1275200jBD> LIZJ;
    public static List<Integer> LIZLLL;
    public static List<Long> LJ;
    public static List<Integer> LJFF;

    public static String LJ() {
        String str = LIZIZ;
        if (str != null) {
            return str;
        }
        String str2 = SystemProperties.get("ro.board.platform", "");
        LIZIZ = str2;
        return str2;
    }

    public static int LIZLLL() {
        int length;
        if (LIZ == -1) {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu").listFiles(new FilenameFilter() { // from class: X.0H8T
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
        }
        return LIZ;
    }

    public static synchronized List<Integer> LIZ() {
        List<Integer> list = LIZLLL;
        if (list != null) {
            return list;
        }
        List<C1275200jBD> listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        Iterator<C1275200jBD> it = listLIZJ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().LIZIZ.size()));
        }
        LIZLLL = arrayList;
        return arrayList;
    }

    public static synchronized List<C1275200jBD> LIZJ() {
        List<C1275200jBD> list = LIZJ;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File("/sys/devices/system/cpu/cpufreq").listFiles(new FilenameFilter() { // from class: X.0H8J
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return Pattern.matches("policy[0-9]", str);
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            Arrays.sort(fileArrListFiles, new AComparatorS64S0000000_10(10));
            for (File file : fileArrListFiles) {
                C1275200jBD c1275200jBD = new C1275200jBD(file.getName());
                final ArrayList arrayList2 = new ArrayList();
                final ArrayList arrayList3 = new ArrayList();
                new StringBuilder();
                try {
                    FileUtils.LIZJ(O.C(file.getAbsolutePath(), "/scaling_available_frequencies"), new InterfaceC1281860jLx() { // from class: X.0Ffr
                        @Override // X.InterfaceC1281860jLx
                        public final void LIZ(String str) {
                            if (!str.isEmpty()) {
                                for (String str2 : str.split(" ")) {
                                    arrayList2.add(Long.valueOf(Long.parseLong(str2)));
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.cpu", "getCpuClusterInfoList", "java/lang/Exception", ProfileManager.VERSION);
                    DebugLog.LIZ(Log.getStackTraceString(e));
                }
                new StringBuilder();
                try {
                    FileUtils.LIZJ(O.C(file.getAbsolutePath(), "/affected_cpus"), new InterfaceC1281860jLx() { // from class: X.0Ffs
                        @Override // X.InterfaceC1281860jLx
                        public final void LIZ(String str) {
                            if (!str.isEmpty()) {
                                for (String str2 : str.split(" ")) {
                                    arrayList3.add(Integer.valueOf(Integer.parseInt(str2)));
                                }
                            }
                        }
                    });
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.watson.ass36.ut.cpu", "getCpuClusterInfoList", "java/lang/Exception", ProfileManager.VERSION);
                    DebugLog.LIZ(Log.getStackTraceString(e2));
                }
                c1275200jBD.LIZJ = arrayList2;
                c1275200jBD.LIZIZ = arrayList3;
                arrayList.add(c1275200jBD);
            }
            LIZJ = arrayList;
            return arrayList;
        }
        LIZJ = arrayList;
        return arrayList;
    }

    public static long LIZIZ(int i, String str) {
        Long lValueOf = -1L;
        if (i >= 0) {
            List<C1275200jBD> listLIZJ = LIZJ();
            String strC = "/";
            if (listLIZJ != null && listLIZJ.size() > i) {
                strC = O.C("/", listLIZJ.get(i).LIZ);
            }
            BufferedReader bufferedReaderLIZIZ = FileUtils.LIZIZ(new File(O.C("/sys/devices/system/cpu/cpufreq", strC, str)));
            if (bufferedReaderLIZIZ == null) {
                return lValueOf.longValue();
            }
            try {
                try {
                    String line = bufferedReaderLIZIZ.readLine();
                    if (line != null) {
                        lValueOf = Long.valueOf(Long.parseLong(line));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.cpu", "getClusterFreq", "java/lang/Exception", ProfileManager.VERSION);
                    DebugLog.LJ(O.C("get cluster freq error : ", str, Log.getStackTraceString(e)));
                }
                FileUtils.LIZ(bufferedReaderLIZIZ);
                return lValueOf.longValue();
            } catch (Throwable th) {
                FileUtils.LIZ(bufferedReaderLIZIZ);
                throw th;
            }
        }
        return lValueOf.longValue();
    }

    public static int LJFF(int i, long j) {
        List<C1275200jBD> listLIZJ;
        C1275200jBD c1275200jBD;
        List<Long> list;
        if (i >= 0 && j > 0 && (listLIZJ = LIZJ()) != null && listLIZJ.size() >= i + 1 && (c1275200jBD = listLIZJ.get(i)) != null && (list = c1275200jBD.LIZJ) != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (c1275200jBD.LIZJ.get(i2).longValue() == j) {
                    if (size < 4) {
                        return i2;
                    }
                    int i3 = i2 / (size / 4);
                    if (i3 > 3) {
                        return 3;
                    }
                    return i3;
                }
            }
        }
        return -1;
    }
}
