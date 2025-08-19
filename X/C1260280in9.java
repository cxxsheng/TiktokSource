package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: X.0in9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260280in9 {
    public static boolean LIZLLL;
    public static int LJ = 100;
    public static int LJFF = 2;
    public static int LJI = 5;
    public static C1260280in9 LJII;
    public static volatile boolean LJIIIIZZ;
    public long LIZ;
    public final HashMap<String, Long> LIZIZ;
    public final File LIZJ;

    public static C1260280in9 LIZIZ() {
        if (LJII == null) {
            synchronized (C1260280in9.class) {
                if (LJII == null) {
                    LJII = new C1260280in9();
                }
            }
        }
        return LJII;
    }

    public final void LIZLLL() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.LIZ);
            sb.append('\n');
            for (Map.Entry<String, Long> entry : this.LIZIZ.entrySet()) {
                sb.append(entry.getKey());
                sb.append(' ');
                sb.append(entry.getValue());
                sb.append('\n');
            }
            FileUtils.LJI(this.LIZJ, sb.toString(), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.up.UploadLimits", "writeUploadTimesFile", "java/lang/Exception", ProfileManager.VERSION);
            C1263980it7.LIZJ("NPTH_ANR_ERROR_AppMonitor", e);
        }
    }

    public C1260280in9() {
        Long lDecode;
        String strLIZJ = C442860HIb.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ.replace(".", "_").replace(Constants.COLON_SEPARATOR, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
        sb.append(".times");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(C1264990iuk.LJFF(), "uploadLimits");
        C1265480ivX.LIZJ(file);
        File file2 = new File(file, strRelease);
        this.LIZJ = file2;
        HashMap<String, Long> map = new HashMap<>();
        if (!file2.exists()) {
            this.LIZ = System.currentTimeMillis();
        } else {
            try {
                JSONArray jSONArrayLIZLLL = FileUtils.LIZLLL(file2);
                if (!C1265410ivQ.LJI(jSONArrayLIZLLL)) {
                    try {
                        lDecode = Long.decode(jSONArrayLIZLLL.optString(0, null));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.up.UploadLimits", "safpa", "java/lang/Exception", ProfileManager.VERSION);
                        lDecode = 0L;
                    }
                    if (System.currentTimeMillis() - lDecode.longValue() >= 86400000) {
                        this.LIZ = System.currentTimeMillis();
                        FileUtils.deleteFile(this.LIZJ);
                    } else {
                        this.LIZ = lDecode.longValue();
                        for (int i = 1; i < jSONArrayLIZLLL.length(); i++) {
                            String[] strArrSplit = jSONArrayLIZLLL.optString(i, "").split(" ");
                            if (strArrSplit.length == 2) {
                                map.put(strArrSplit[0], Long.decode(strArrSplit[1]));
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.up.UploadLimits", "readUploadTimesFile", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZ = System.currentTimeMillis();
                FileUtils.deleteFile(this.LIZJ);
            }
        }
        this.LIZIZ = map;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("upload_times:");
        sb2.append(map);
        StringBuilderCache.release(sb2);
        LJIIIIZZ = true;
    }

    public final synchronized void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTimes:");
        sb.append(str);
        StringBuilderCache.release(sb);
        Long l = this.LIZIZ.get(str);
        long jLongValue = 1;
        if (l != null) {
            jLongValue = 1 + l.longValue();
        }
        this.LIZIZ.put(str, Long.valueOf(jLongValue));
    }

    public final synchronized boolean LIZ(long j, String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Long l = this.LIZIZ.get(str);
        if (l == null) {
            l = 0L;
        }
        if (l.longValue() >= j) {
            z = true;
        }
        return z;
    }
}
