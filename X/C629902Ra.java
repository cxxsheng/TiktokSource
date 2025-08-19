package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.02Ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C629902Ra implements InterfaceC1286650jTg {
    @Override // X.InterfaceC1286650jTg
    public final List LIZ(String str, long j, long j2) {
        final long j3 = j * 1000;
        final long j4 = j2 * 1000;
        if (j3 > j4 || str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\d{4}_\\d{2}_\\d{2}_(\\d+)__\\S+__\\S+\\.alog\\.hot$");
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.02RX
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) throws NumberFormatException {
                String strGroup;
                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str2);
                if (!matcher.find() || matcher.groupCount() != 1 || (strGroup = matcher.group(1)) == null) {
                    return false;
                }
                long j5 = Long.parseLong(strGroup);
                if (j5 <= 0 || j5 > j4) {
                    return false;
                }
                long jLastModified = new File(file2, str2).lastModified();
                if (jLastModified <= 0 || jLastModified < j3) {
                    return false;
                }
                return true;
            }
        });
        ArrayList arrayList = new ArrayList();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            arrayList.add(file2.getAbsolutePath());
        }
        return arrayList;
    }
}
