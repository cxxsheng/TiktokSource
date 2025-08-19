package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;

/* renamed from: X.02Rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C630202Rd {
    public static int LIZ = -1;

    public static ArrayList<Long> LIZ() {
        ArrayList<Long> arrayList = new ArrayList<>();
        for (File file : new File("/proc/self/task/").listFiles(new FilenameFilter() { // from class: X.02Rc
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) throws NumberFormatException {
                try {
                    Long.parseLong(str);
                    return true;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.ProcessUtils$1", "accept", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return false;
                }
            }
        })) {
            arrayList.add(Long.valueOf(Long.parseLong(file.getName())));
        }
        return arrayList;
    }
}
