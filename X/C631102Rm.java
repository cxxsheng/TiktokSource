package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.02Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C631102Rm {
    public static long LIZ;
    public static long LIZIZ;
    public static ArrayList<String> LIZJ;
    public static String LIZLLL;

    public static File[] LIZ(final long j, final long j2, String str, String str2, String str3) {
        String strQuote;
        LIZ = j;
        LIZIZ = j2;
        LIZLLL = null;
        LIZJ = null;
        if (j > j2) {
            LIZLLL = "time interval is invalid";
            return new File[0];
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            if (!TextUtils.isEmpty(str2)) {
                str2 = str2.replace(':', '-');
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("^\\d{4}_\\d{2}_\\d{2}_(\\d+)__");
            String strQuote2 = "\\S+";
            if (TextUtils.isEmpty(str2)) {
                strQuote = "\\S+";
            } else {
                strQuote = Pattern.quote(str2);
            }
            sb.append(strQuote);
            sb.append("__");
            if (!TextUtils.isEmpty(str3)) {
                strQuote2 = Pattern.quote(str3);
            }
            sb.append(strQuote2);
            sb.append("\\.alog\\.hot$");
            final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
            final ArrayList<String> arrayList = new ArrayList<>();
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.02RV
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str4) throws NumberFormatException {
                    String strGroup;
                    arrayList.add(str4);
                    try {
                        Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str4);
                        if (!matcher.find() || matcher.groupCount() != 1 || (strGroup = matcher.group(1)) == null) {
                            return false;
                        }
                        long j3 = Long.parseLong(strGroup);
                        if (j3 > 0 && j3 <= j2) {
                            long jLastModified = new File(file2, str4).lastModified();
                            if (jLastModified > 0) {
                                if (jLastModified >= j) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.alo.FileManager$1", "accept", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                LIZLLL = "log file not found";
                LIZJ = arrayList;
                if (fileArrListFiles == null) {
                    return new File[0];
                }
                return fileArrListFiles;
            }
            return fileArrListFiles;
        }
        LIZLLL = "log dir not exists";
        return new File[0];
    }
}
