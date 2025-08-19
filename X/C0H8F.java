package X;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.0H8F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8F {
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        int i = C0H7P.LIZ;
        sb.append(i);
        sb.append("/cgroup");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/proc/self/task/");
        sb2.append(i);
        sb2.append("/cpuset");
        StringBuilderCache.release(sb2);
    }

    public static Map<String, String> LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/cgroup");
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(strRelease)) {
            try {
                File file = new File(strRelease);
                if (file.exists() && file.canRead()) {
                    ArrayMap arrayMap = new ArrayMap();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    int iLastIndexOf = line.lastIndexOf(Constants.COLON_SEPARATOR);
                                    if (iLastIndexOf > 0 && iLastIndexOf < line.length() - 1) {
                                        String strTrim = line.substring(0, iLastIndexOf).trim();
                                        if (strTrim.length() > 2) {
                                            String strSubstring = strTrim.substring(2);
                                            String strTrim2 = line.substring(iLastIndexOf + 1).trim();
                                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strTrim2)) {
                                                arrayMap.put(strSubstring, strTrim2);
                                            }
                                        }
                                    }
                                } else {
                                    bufferedReader.close();
                                    return arrayMap;
                                }
                            } finally {
                                th = th;
                            }
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ut.FileUtils", "readCGroupFileToMap", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("read file=");
                        sb2.append(strRelease);
                        sb2.append(" failed! error=");
                        sb2.append(e.getMessage());
                        C1261240ioh.LIZIZ(StringBuilderCache.release(sb2), new Object[0]);
                        return arrayMap;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ja.exp2.met5.ut.FileUtils", "readCGroupFileToMap", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("read file=");
                sb3.append(strRelease);
                sb3.append(" failed! error=");
                sb3.append(e2.getMessage());
                C1261240ioh.LIZIZ(StringBuilderCache.release(sb3), new Object[0]);
            }
        }
        return null;
    }
}
