package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265270ivC {
    public final File LIZ;
    public boolean LIZIZ;

    public static void LIZJ(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ (\\d+)\\.\\d{2} \\(.*\\)$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            int i = Integer.parseInt(matcher.group(1));
            C1252370iaO c1252370iaO = new C1252370iaO("");
            c1252370iaO.LIZJ(new Long[]{0L, 4L, 10L, 30L, 60L, 100L, 150L, 200L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_loads", c1252370iaO.LIZ(i));
        }
    }

    public static void LJIIIZ(File file, JSONObject jSONObject) throws IOException {
        String strLJFF = C1265480ivX.LJFF(new File(file, "anr_ml_features.json"));
        if (strLJFF != null) {
            try {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrProfiler$Parser", "pushToCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            String strLIZIZ = FileUtils.LIZIZ(new File(file, "/anr_profiler.txt"));
            C1265410ivQ.LJIIIZ(jSONObject, "anr_profiler", strLIZIZ);
            if (!strLIZIZ.isEmpty() && strLIZIZ.length() > 10) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filters");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.put("filters", jSONObjectOptJSONObject);
                }
                C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject, "has_anr_profiler", "true");
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrProfiler$Parser", "pushToCrashBody", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        int i;
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ (\\d{1,2})% (.+)$").matcher(str);
        if (!matcher.find()) {
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_cpu_efficiency", "unavailable");
            return;
        }
        int i2 = Integer.parseInt(matcher.group(1));
        C1252370iaO c1252370iaO = new C1252370iaO("%");
        c1252370iaO.LIZIZ(100L, 10L);
        C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_cpu_efficiency", c1252370iaO.LIZ(i2));
        Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(\\d+\\.\\d+)-\\d+\\.\\d+\\]\\{([\\d-]+)\\}(?:,\\\\s*)?").matcher(matcher.group(2));
        double d = 0.0d;
        while (matcher2.find()) {
            double d2 = Double.parseDouble(matcher2.group(1));
            String strGroup = matcher2.group(2);
            if (strGroup != null && strGroup.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                String[] strArrSplit = strGroup.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                i = (Integer.parseInt(strArrSplit[1]) - Integer.parseInt(strArrSplit[0])) + 1;
            } else {
                i = 1;
            }
            d += d2 * i;
        }
        C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_cpu_total_power", Long.valueOf((long) d));
    }

    public static void LIZIZ(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ Thread \\d+ = (\\d+) \\+ (\\d+), Process \\d+ = (\\d+) \\+ (\\d+)$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 4) {
            int i = Integer.parseInt(matcher.group(1));
            int i2 = Integer.parseInt(matcher.group(2));
            int i3 = Integer.parseInt(matcher.group(3));
            int i4 = Integer.parseInt(matcher.group(4));
            C1252370iaO c1252370iaO = new C1252370iaO("%");
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 10L, 25L, 50L, 75L, 100L});
            int i5 = i4 + i3;
            if (i5 != 0) {
                C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_jiff_thread_ratio", c1252370iaO.LIZ(((i + i2) * 100) / i5));
            }
            if (i2 + i != 0) {
                C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_jiff_thread_user_ratio", c1252370iaO.LIZ((i * 100) / r10));
            }
            if (i5 != 0) {
                C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_jiff_process_user_ratio", c1252370iaO.LIZ((i3 * 100) / i5));
            }
        }
    }

    public static void LJFF(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ Thread (\\d+) (\\d+), Process (\\d+) (\\d+)$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 4) {
            C1252370iaO c1252370iaO = new C1252370iaO("");
            int i = 0;
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 10L, 100L, 1000L, Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), 100000L});
            String[] strArr = {"thread_minor", "thread_major", "process_minor", "process_major"};
            do {
                int i2 = i + 1;
                long j = Long.parseLong(matcher.group(i2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("npth_profiler_fault_");
                sb.append(strArr[i]);
                C1265410ivQ.LJIIIZ(jSONObject, StringBuilderCache.release(sb), c1252370iaO.LIZ(j));
                i = i2;
            } while (i < 4);
        }
    }

    public static void LJI(String str, JSONObject jSONObject) throws JSONException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ VSS \\d+\\([+-]\\d+\\)MB, RSS (\\d+)\\([+-]\\d+\\)MB, SWAP (\\d+)\\([+-]\\d+\\)MB$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 2) {
            long j = Long.parseLong(matcher.group(1)) + Long.parseLong(matcher.group(2));
            C1252370iaO c1252370iaO = new C1252370iaO("MB");
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 64L, 128L, 256L, 512L, 768L, 1024L, 1536L, 2048L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_procram_total", c1252370iaO.LIZ(j));
        }
    }

    public static void LIZLLL(String str, JSONObject jSONObject) throws JSONException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ Exec \\d+\\.\\d+\\((\\d+)%\\), Wait (.*), Sleep (.*), IOWait (.*)$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 4) {
            C1252370iaO c1252370iaO = new C1252370iaO("%");
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 10L, 25L, 50L, 75L, 100L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_exec_ratio", c1252370iaO.LIZ(Integer.parseInt(matcher.group(1))));
            String[] strArr = {"wait_ratio", "sleep_ratio", "iowait_ratio"};
            int i = 0;
            do {
                String strGroup = matcher.group(i + 2);
                String strLIZ = "---";
                if (!"---".equals(strGroup)) {
                    Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\d+\\.\\d+\\((\\d+)%\\)$").matcher(strGroup);
                    if (matcher2.find() && matcher2.groupCount() == 1) {
                        if (i == 2) {
                            c1252370iaO.LIZJ(new Long[]{0L, 1L, 5L, 10L, 25L, 50L, 75L, 100L});
                        }
                        strLIZ = c1252370iaO.LIZ(Integer.parseInt(matcher2.group(1)));
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("npth_profiler_");
                sb.append(strArr[i]);
                C1265410ivQ.LJIIIZ(jSONObject, StringBuilderCache.release(sb), strLIZ);
                i++;
            } while (i < 3);
        }
    }

    public static void LJ(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ JavaHeap \\d+MB, Time (\\d+)\\.(\\d+), BlockTime (\\d+)\\.(\\d+), Count (\\d+), BlockCount (\\d+), MainWaitGcTime (\\d+)\\.(\\d+), MainGcTime (\\d+)\\.(\\d+)$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 10) {
            long j = (Long.parseLong(matcher.group(1)) * 1000) + Long.parseLong(matcher.group(2));
            long j2 = (Long.parseLong(matcher.group(3)) * 1000) + Long.parseLong(matcher.group(4));
            long j3 = Long.parseLong(matcher.group(5));
            long j4 = Long.parseLong(matcher.group(6));
            long j5 = (Long.parseLong(matcher.group(7)) * 1000) + Long.parseLong(matcher.group(8));
            long j6 = (Long.parseLong(matcher.group(9)) * 1000) + Long.parseLong(matcher.group(10));
            C1252370iaO c1252370iaO = new C1252370iaO("ms");
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 500L, 1000L, 1500L, 2000L, Long.valueOf(PageSessionHandleDelay.DEFAULT), 5000L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_gc_time", c1252370iaO.LIZ(j));
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_gc_block_time", c1252370iaO.LIZ(j2));
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_main_wait_gc_time", c1252370iaO.LIZ(j5));
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_main_gc_time", c1252370iaO.LIZ(j6));
            C1252370iaO c1252370iaO2 = new C1252370iaO("");
            c1252370iaO2.LIZJ(new Long[]{0L, 1L, 5L, 10L, 50L, 100L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_gc_count", c1252370iaO2.LIZ(j3));
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_gc_block_count", c1252370iaO2.LIZ(j4));
        }
    }

    public static void LJIIIIZZ(String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^ Total (\\d+)MB, Used \\d+\\([+-]\\d+\\)MB, Free \\d+\\([+-]\\d+\\)MB, Swapped (\\d+)\\(([+-])(\\d+)\\)MB$").matcher(str);
        if (matcher.find() && matcher.groupCount() == 4) {
            long j = Long.parseLong(matcher.group(1));
            long j2 = Long.parseLong(matcher.group(2));
            String strGroup = matcher.group(3);
            long j3 = Long.parseLong(matcher.group(4));
            StringBuilder sb = StringBuilderCache.get();
            sb.append((j / 1024) + 1);
            sb.append("GB");
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_sysram_total_size", StringBuilderCache.release(sb));
            C1252370iaO c1252370iaO = new C1252370iaO("MB");
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 128L, 256L, 512L, 1024L, 1536L, 2048L, 3072L, 4096L});
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_sysram_swapped_size", c1252370iaO.LIZ(j2));
            c1252370iaO.LIZJ(new Long[]{0L, 1L, 16L, 32L, 64L, 128L, 256L, 512L});
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strGroup);
            sb2.append(" ");
            sb2.append(c1252370iaO.LIZ(j3));
            C1265410ivQ.LJIIIZ(jSONObject, "npth_profiler_sysram_swapped_delta", StringBuilderCache.release(sb2));
        }
    }

    public final void LJII(String str, String str2, String str3, JSONObject jSONObject) {
        String str4;
        if (this.LIZIZ) {
            return;
        }
        try {
            String[] strArrSplit = str.trim().split(" ");
            boolean z = false;
            String str5 = strArrSplit[0];
            try {
                jSONObject.put("npth_profiler_main_nice", String.valueOf(strArrSplit[4]));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrProfiler$Parser", "pushSchedStream", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                jSONObject.put("npth_profiler_main_group", strArrSplit[2]);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrProfiler$Parser", "pushSchedStream", "java/lang/Throwable", ProfileManager.VERSION);
            }
            int i = Integer.parseInt(strArrSplit[3]);
            if (jSONObject.has("lifecycle_from_adj")) {
                if (str5.startsWith(str2)) {
                    boolean zOptBoolean = jSONObject.optBoolean("is_background");
                    if (i > 200) {
                        z = true;
                    }
                    StringBuilder sb = new StringBuilder();
                    String str6 = "b";
                    if (z) {
                        str4 = "b";
                    } else {
                        str4 = "f";
                    }
                    sb.append(str4);
                    sb.append("_");
                    if (!zOptBoolean) {
                        str6 = "f";
                    }
                    sb.append(str6);
                    jSONObject.put("anr_process_lifecycle", sb);
                    this.LIZIZ = true;
                    return;
                }
                return;
            }
            if (str5.startsWith(str3)) {
                if (i > 200) {
                    z = true;
                }
                jSONObject.put("is_background", z);
                jSONObject.put("lifecycle_from_adj", 1);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.anr1.AnrProfiler$Parser", "pushSchedStream", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZJ("pushLifecycleFilters", th3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0132, code lost:
    
        r10 = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1265270ivC(java.io.File r14, org.json.JSONObject r15, X.C1265300ivF r16, X.C1265260ivB r17) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265270ivC.<init>(java.io.File, org.json.JSONObject, X.0ivF, X.0ivB):void");
    }
}
