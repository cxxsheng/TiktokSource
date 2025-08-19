package com.bytedance.android.alog;

import X.C0H7N;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* loaded from: classes47.dex */
public class Log {
    public static volatile Alog LIZ;

    public static void LIZ() {
        if (LIZ != null) {
            LIZ.LIZ();
        }
    }

    public static String LIZIZ() {
        if (LIZ != null) {
            final Alog alog = LIZ;
            if (!Alog.LJIILLIIL) {
                alog.getClass();
                return "not inited";
            }
            if (alog.LJFF == null) {
                alog.LJFF = C0H7N.LIZ();
            }
            String str = alog.LJFF;
            if (str == null) {
                return "get process name failed";
            }
            String strReplace = str.replace(':', '-');
            File file = new File(alog.LIZJ);
            if (!file.exists()) {
                return "cache dir not exists";
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return "cache dir is empty";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strReplace);
            sb.append("__");
            sb.append(alog.LJI);
            sb.append(".alog.cache.guard");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("^");
            sb2.append(Pattern.quote(strReplace));
            sb2.append("__");
            sb2.append(Pattern.quote(alog.LJI));
            sb2.append("__\\d{5}\\.alog\\.cache$");
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb2));
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (File file2 : fileArrListFiles) {
                if (file2.getName().equals(strRelease)) {
                    i++;
                    if (file2.length() >= 24576) {
                        i2++;
                    }
                } else {
                    String name = file2.getName();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strReplace);
                    sb3.append("__");
                    sb3.append(alog.LJI);
                    sb3.append("__");
                    if (name.startsWith(StringBuilderCache.release(sb3))) {
                        try {
                            if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(file2.getName()).find()) {
                                i3++;
                                if (file2.length() >= alog.LIZLLL) {
                                    i4++;
                                }
                            }
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.alo.Alog", "gsta", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
            if (i < 1) {
                return "cache guard not exists";
            }
            if (i2 < 1) {
                return "cache guard size insufficiently";
            }
            int i5 = alog.LJ;
            if (i3 < i5) {
                return "cache block count insufficiently";
            }
            if (i4 < i5) {
                return "cache block size insufficiently";
            }
            File file3 = new File(alog.LIZIZ);
            if (!file3.exists()) {
                return "log dir not exists";
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("^\\d{4}_\\d{2}_\\d{2}_\\d+__");
            sb4.append(Pattern.quote(strReplace));
            sb4.append("__");
            sb4.append(Pattern.quote(alog.LJI));
            sb4.append("\\.alog\\.hot$");
            final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb4));
            File[] fileArrListFiles2 = file3.listFiles(new FilenameFilter() { // from class: X.02Rg
                @Override // java.io.FilenameFilter
                public final boolean accept(File file4, String str2) {
                    try {
                        return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2.matcher(str2).find();
                    } catch (IllegalArgumentException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.alo.Alog$1", "accept", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return false;
                    }
                }
            });
            if (fileArrListFiles2 != null && fileArrListFiles2.length != 0) {
                return "OK";
            }
            return "no log file for current process and instance";
        }
        return "default log instance is null";
    }

    public static void d(String str, String str2) {
        ALog.d(str, str2);
    }

    public static void e(String str, String str2) {
        ALog.e(str, str2);
    }

    public static void i(String str, String str2) {
        ALog.i(str, str2);
    }

    public static void LIZJ(int i, String str, String str2) {
        if (LIZ != null) {
            LIZ.LJIIZILJ(i, str, str2);
        }
    }

    public static void LIZLLL(int i, String str, String str2) {
        if (LIZ != null) {
            LIZ.LJIIZILJ(i, str, str2);
        }
    }
}
