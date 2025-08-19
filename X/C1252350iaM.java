package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252350iaM {
    public static String LIZIZ(int i) {
        C1252370iaO c1252370iaO = new C1252370iaO("");
        c1252370iaO.LIZJ(new Long[]{0L, 1L, 5L, 10L, 20L});
        return c1252370iaO.LIZ(i);
    }

    public static boolean LIZLLL(File file) {
        try {
            File file2 = new File(file, "logcat.txt");
            if (file2.exists() && !file2.isDirectory()) {
                if (file2.length() < 50) {
                    return false;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Logcat", "isLogcatExists", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public static String LIZ(long j) {
        C1252370iaO c1252370iaO = new C1252370iaO("ms");
        c1252370iaO.LIZJ(new Long[]{0L, 1000L, 2000L, Long.valueOf(PageSessionHandleDelay.DEFAULT), 5000L, 7000L, Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT)});
        return c1252370iaO.LIZ(j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0090, code lost:
    
        return 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:16:0x002b, B:24:0x004d, B:41:0x007e, B:43:0x0080, B:27:0x0057, B:29:0x005f, B:31:0x0064, B:34:0x006d), top: B:51:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJII(java.lang.String r8) {
        /*
            r7 = 0
            if (r8 == 0) goto L91
            int r0 = r8.length()
            r5 = 2
            if (r0 < r5) goto L91
            r4 = 0
            r3 = 0
        Lc:
            int r0 = r8.length()
            r2 = -1
            if (r3 >= r0) goto L90
            char r0 = r8.charAt(r3)
            boolean r0 = java.lang.Character.isDigit(r0)
            if (r0 != 0) goto L28
            char r1 = r8.charAt(r3)
            r0 = 46
            if (r1 == r0) goto L28
            if (r3 == r2) goto L90
            goto L2b
        L28:
            int r3 = r3 + 1
            goto Lc
        L2b:
            java.lang.String r0 = r8.substring(r4, r3)     // Catch: java.lang.Throwable -> L83
            java.lang.String r6 = r8.substring(r3)     // Catch: java.lang.Throwable -> L83
            float r4 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.Throwable -> L83
            int r1 = r6.hashCode()     // Catch: java.lang.Throwable -> L83
            r0 = 115(0x73, float:1.61E-43)
            r3 = 3
            r2 = 1
            if (r1 == r0) goto L6d
            r0 = 3494(0xda6, float:4.896E-42)
            if (r1 == r0) goto L64
            r0 = 3525(0xdc5, float:4.94E-42)
            if (r1 == r0) goto L57
            r0 = 3742(0xe9e, float:5.244E-42)
            if (r1 != r0) goto L82
            java.lang.String r0 = "us"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            r1 = 1
            goto L76
        L57:
            java.lang.String r0 = "ns"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            r0 = 1232348160(0x49742400, float:1000000.0)
            float r4 = r4 / r0
            return r4
        L64:
            java.lang.String r0 = "ms"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            return r4
        L6d:
            java.lang.String r0 = "s"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            r1 = 3
        L76:
            r0 = 1148846080(0x447a0000, float:1000.0)
            if (r1 == r2) goto L80
            if (r1 == r5) goto L7f
            if (r1 != r3) goto L82
            float r4 = r4 * r0
        L7f:
            return r4
        L80:
            float r4 = r4 / r0
            return r4
        L82:
            return r7
        L83:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.cr.dumper.Logcat"
            java.lang.String r0 = "parseRegularTimeFormat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r7
        L90:
            return r7
        L91:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252350iaM.LJII(java.lang.String):float");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static long LJIIIIZZ(String str) throws NumberFormatException {
        long j;
        if (str != null && !str.isEmpty()) {
            boolean zStartsWith = str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (zStartsWith || str.startsWith("+")) {
                str = str.substring(1);
            }
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d+)([dhms]+)").matcher(str);
            long j2 = 0;
            while (matcher.find()) {
                long j3 = Long.parseLong(matcher.group(1));
                String strGroup = matcher.group(2);
                strGroup.getClass();
                switch (strGroup.hashCode()) {
                    case 100:
                        if (!strGroup.equals("d")) {
                            break;
                        } else {
                            j = 86400000;
                            j3 *= j;
                            j2 += j3;
                            break;
                        }
                    case 104:
                        if (!strGroup.equals("h")) {
                            break;
                        } else {
                            j = 3600000;
                            j3 *= j;
                            j2 += j3;
                            break;
                        }
                    case 109:
                        if (!strGroup.equals("m")) {
                            break;
                        } else {
                            j = 60000;
                            j3 *= j;
                            j2 += j3;
                            break;
                        }
                    case 115:
                        if (!strGroup.equals("s")) {
                            break;
                        } else {
                            j = 1000;
                            j3 *= j;
                            j2 += j3;
                            break;
                        }
                    case 3494:
                        if (!strGroup.equals("ms")) {
                            break;
                        } else {
                            j2 += j3;
                            break;
                        }
                }
            }
            if (zStartsWith) {
                return -j2;
            }
            return j2;
        }
        return -1L;
    }

    public static void LJIIJ(JSONObject jSONObject) throws NumberFormatException {
        long j;
        String str;
        int i;
        long j2;
        long j3;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("logcat");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filters");
        long jOptLong = jSONObject.optLong("crash_time");
        int iOptInt = jSONObject.optInt("pid");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0 && jSONObjectOptJSONObject != null) {
            C1234530i7c c1234530i7c = new C1234530i7c();
            C1252360iaN c1252360iaN = new C1252360iaN();
            int i2 = 1;
            int length = jSONArrayOptJSONArray.length() - 1;
            while (true) {
                j = 0;
                if (length > 0) {
                    try {
                        String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, length);
                        if (!TextUtils.isEmpty(string)) {
                            long jLIZJ = LIZJ(jOptLong, string);
                            String strSubstring = string.substring(19);
                            if (strSubstring.contains("ANR_LOG")) {
                                i = 0;
                            } else if (strSubstring.contains("GC freed")) {
                                i = 1;
                            } else if (strSubstring.contains("WaitForGcToComplete blocked")) {
                                i = 2;
                            }
                            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d+)\\s+(\\d+) \\S\\s+[\\s\\S]*:([\\s\\S]*)").matcher(strSubstring);
                            if (matcher.find()) {
                                String strGroup = matcher.group(i2);
                                String strGroup2 = matcher.group(2);
                                try {
                                    String strGroup3 = matcher.group(3);
                                    if (strGroup != null) {
                                        j2 = Long.parseLong(strGroup);
                                    } else {
                                        j2 = 0;
                                    }
                                    if (strGroup2 != null) {
                                        j3 = Long.parseLong(strGroup2);
                                    } else {
                                        j3 = 0;
                                    }
                                    if (j2 != 0 && iOptInt == j2 && strGroup3 != null) {
                                        if (i == 0) {
                                            try {
                                                c1252360iaN = c1252360iaN;
                                                LJFF(c1252360iaN, jOptLong, jLIZJ, strGroup3);
                                            } catch (Exception e) {
                                                e = e;
                                                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.Logcat", "pushToAnrFeature", "java/lang/Exception", ProfileManager.VERSION);
                                                new RuntimeException(e);
                                                length--;
                                                i2 = 1;
                                            }
                                        } else {
                                            try {
                                                LJI(c1234530i7c, jOptLong, i, jLIZJ, j2, j3, strGroup3);
                                            } catch (Exception e2) {
                                                e = e2;
                                                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.Logcat", "pushToAnrFeature", "java/lang/Exception", ProfileManager.VERSION);
                                                new RuntimeException(e);
                                                length--;
                                                i2 = 1;
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                    length--;
                    i2 = 1;
                } else {
                    try {
                        break;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Logcat", "pushToAnrFeature", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
            }
            C1265410ivQ.LJIIIZ(jSONObject, "logcat_gc_info", c1234530i7c.LIZJ());
            String str2 = c1234530i7c.LJII;
            if (str2 != null) {
                jSONObjectOptJSONObject.put("logcat_gc_cause", str2);
                jSONObjectOptJSONObject.put("logcat_gc_cause_cost", LIZ(c1234530i7c.LJIIIIZZ));
                jSONObjectOptJSONObject.put("logcat_gc_count_range", LIZIZ(c1234530i7c.LJ));
                jSONObjectOptJSONObject.put("logcat_gc_total_cost_range", LIZ(c1234530i7c.LIZ));
                int i3 = c1234530i7c.LJ;
                if (i3 != 0) {
                    j = c1234530i7c.LIZ / i3;
                }
                jSONObjectOptJSONObject.put("logcat_gc_avg_cost_range", LIZ(j));
            }
            C1265410ivQ.LJIIIZ(jSONObject, "logcat_anr_info", c1252360iaN.LIZ());
            int i4 = c1252360iaN.LIZJ;
            if (i4 != 0) {
                if (i4 != i2) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                str = "parsed_msg";
                            } else {
                                str = "wrong";
                            }
                        } else {
                            str = "dropped";
                        }
                    } else {
                        str = "parsed_log";
                    }
                } else {
                    str = "found";
                }
            } else {
                str = "none";
            }
            C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject, "anr_log_tag", str);
        }
    }

    public static void LJ(File file, boolean z) {
        try {
            NativeBridge.LJIILIIL(1, file.getAbsolutePath(), z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Logcat", "npthDump", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static long LIZJ(long j, String str) {
        try {
            String strSubstring = str.substring(0, 18);
            String str2 = String.format("%tY", new Date(j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(strSubstring);
            Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").parse(StringBuilderCache.release(sb));
            if (date != null) {
                return date.getTime();
            }
            return -1L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Logcat", "getTimeStampFromLog", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(org.json.JSONObject r11, java.io.File r12) {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "pushTo"
            java.lang.String r2 = "c.b.cr.dumper.Logcat"
            java.io.File r5 = new java.io.File
            java.lang.String r1 = "logcat.txt"
            r5.<init>(r12, r1)
            boolean r0 = r5.exists()
            if (r0 == 0) goto L25
            boolean r0 = r5.isDirectory()
            if (r0 != 0) goto L25
            long r9 = r5.length()
            r7 = 50
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 >= 0) goto L3b
        L25:
            r0 = 0
            LJ(r12, r0)
            java.io.File r5 = new java.io.File
            r5.<init>(r12, r1)
            boolean r0 = r5.exists()
            if (r0 == 0) goto L3a
            boolean r0 = r5.isDirectory()
            if (r0 == 0) goto L3b
        L3a:
            return
        L3b:
            long r0 = r5.length()
            int r9 = (int) r0
            org.json.JSONArray r7 = new org.json.JSONArray
            r7.<init>()
            r8 = 0
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6c
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L6c
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6c
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L6c
        L50:
            java.lang.String r1 = r5.readLine()     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L65
            r0 = 524288(0x80000, float:7.34684E-40)
            if (r9 >= r0) goto L5d
            r7.put(r1)     // Catch: java.lang.Throwable -> L69
        L5d:
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L69
            int r0 = r0 + 1
            int r9 = r9 - r0
            goto L50
        L65:
            r5.close()     // Catch: java.io.IOException -> L78
            goto L7c
        L69:
            r1 = move-exception
            r8 = r5
            goto L6d
        L6c:
            r1 = move-exception
        L6d:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L8f
            if (r8 == 0) goto L7c
            r8.close()     // Catch: java.io.IOException -> L78
            goto L7c
        L78:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
        L7c:
            int r0 = r7.length()
            if (r0 == 0) goto L8e
            java.lang.String r0 = "logcat"
            r11.put(r0, r7)     // Catch: org.json.JSONException -> L88
            return
        L88:
            r1 = move-exception
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
        L8e:
            return
        L8f:
            r1 = move-exception
            if (r8 == 0) goto L9a
            r8.close()     // Catch: java.io.IOException -> L96
            throw r1
        L96:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
        L9a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252350iaM.LJIIIZ(org.json.JSONObject, java.io.File):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C1252360iaN r10, long r11, long r13, java.lang.String r15) {
        /*
            java.lang.String r0 = "Blocked msg"
            boolean r0 = r15.contains(r0)
            if (r0 != 0) goto L9
            return
        L9:
            int r0 = r10.LIZJ
            r6 = 1
            if (r6 <= r0) goto L10
            r10.LIZJ = r6
        L10:
            java.lang.String r0 = ".*?Blocked msg = (\\{.*?\\}) , cost\\s+=\\s+(\\d+)\\s+ms"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Throwable -> Lbd
            java.util.regex.Matcher r1 = r0.matcher(r15)     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r1.find()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lce
            int r0 = r10.LIZJ     // Catch: java.lang.Throwable -> Lbd
            r5 = 2
            if (r5 <= r0) goto L27
            r10.LIZJ = r5     // Catch: java.lang.Throwable -> Lbd
        L27:
            java.lang.String r4 = r1.group(r6)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r1.group(r5)     // Catch: java.lang.Throwable -> Lbd
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> Lbd
            long r2 = (long) r0     // Catch: java.lang.Throwable -> Lbd
            r0 = 20000(0x4e20, double:9.8813E-320)
            long r7 = r11 - r0
            r0 = 10000(0x2710, double:4.9407E-320)
            long r11 = r11 - r0
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r0 < 0) goto L57
            long r0 = r10.LIZ     // Catch: java.lang.Throwable -> Lbd
            r8 = 0
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 > 0) goto L48
            goto L51
        L48:
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 <= 0) goto L57
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 >= 0) goto L5c
            goto L57
        L51:
            r7 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 >= 0) goto L5c
        L57:
            r0 = 1
        L58:
            r1 = 3
            if (r0 == 0) goto L65
            goto L5e
        L5c:
            r0 = 0
            goto L58
        L5e:
            int r0 = r10.LIZJ     // Catch: java.lang.Throwable -> Lbd
            if (r1 <= r0) goto L64
            r10.LIZJ = r1     // Catch: java.lang.Throwable -> Lbd
        L64:
            return
        L65:
            r10.LIZIZ = r13     // Catch: java.lang.Throwable -> Lbd
            r10.LIZ = r2     // Catch: java.lang.Throwable -> Lbd
            r2 = -1
            r10.LIZLLL = r2     // Catch: java.lang.Throwable -> Lbd
            r10.LJ = r2     // Catch: java.lang.Throwable -> Lbd
            r7 = 0
            r10.LJFF = r7     // Catch: java.lang.Throwable -> Lbd
            r10.LJI = r7     // Catch: java.lang.Throwable -> Lbd
            r10.LJII = r7     // Catch: java.lang.Throwable -> Lbd
            if (r4 == 0) goto L79
            goto L7d
        L79:
            r8 = r7
            r6 = -1
            r5 = r7
            goto Lb1
        L7d:
            java.lang.String r0 = ".*?when=(\\S+)\\s+what=(\\d+)\\s+target=(\\S+)\\s+(.*?)=(.*?)\\}$"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Throwable -> Lbd
            java.util.regex.Matcher r4 = r0.matcher(r4)     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r4.find()     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L79
            java.lang.String r0 = r4.group(r6)     // Catch: java.lang.Throwable -> Lbd
            long r2 = LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = r4.group(r5)     // Catch: java.lang.Throwable -> Lbd
            int r6 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r5 = r4.group(r1)     // Catch: java.lang.Throwable -> Lbd
            r1 = 4
            java.lang.String r8 = r4.group(r1)     // Catch: java.lang.Throwable -> Lbd
            r0 = 5
            java.lang.String r7 = r4.group(r0)     // Catch: java.lang.Throwable -> Lbd
            int r0 = r10.LIZJ     // Catch: java.lang.Throwable -> Lbd
            if (r1 <= r0) goto Lb1
            r10.LIZJ = r1     // Catch: java.lang.Throwable -> Lbd
        Lb1:
            r10.LIZLLL = r2     // Catch: java.lang.Throwable -> Lbd
            long r0 = (long) r6     // Catch: java.lang.Throwable -> Lbd
            r10.LJ = r0     // Catch: java.lang.Throwable -> Lbd
            r10.LJFF = r5     // Catch: java.lang.Throwable -> Lbd
            r10.LJI = r8     // Catch: java.lang.Throwable -> Lbd
            r10.LJII = r7     // Catch: java.lang.Throwable -> Lbd
            return
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.dumper.Logcat"
            java.lang.String r2 = "parseAnrLog"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "parseAnrLogException"
            X.C1263980it7.LIZJ(r0, r4)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252350iaM.LJFF(X.0iaN, long, long, java.lang.String):void");
    }

    public static void LJI(C1234530i7c c1234530i7c, long j, int i, long j2, long j3, long j4, String str) {
        if (j2 <= 5000 + j && j2 >= j - 30000) {
            if (i == 1) {
                c1234530i7c.LJFF++;
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\S+)\\s+.*?GC freed.*?paused \\S+ total (\\S+)").matcher(str);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    float fLJII = LJII(matcher.group(2));
                    c1234530i7c.LIZIZ = (long) (c1234530i7c.LIZIZ + fLJII);
                    if (!"Background".equals(strGroup)) {
                        c1234530i7c.LIZ = (long) (c1234530i7c.LIZ + fLJII);
                        c1234530i7c.LJ++;
                    }
                    if (j3 == j4) {
                        c1234530i7c.LIZLLL = (long) (c1234530i7c.LIZLLL + fLJII);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("WaitForGcToComplete blocked \\S+ on (\\S+) for (\\S+)").matcher(str);
            if (!matcher2.find()) {
                return;
            }
            String strGroup2 = matcher2.group(1);
            long jLJII = (long) LJII(matcher2.group(2));
            Long l = (Long) ((HashMap) c1234530i7c.LJIIIZ).get(strGroup2);
            if (l == null) {
                ((HashMap) c1234530i7c.LJIIIZ).put(strGroup2, Long.valueOf(jLJII));
            } else {
                ((HashMap) c1234530i7c.LJIIIZ).put(strGroup2, Long.valueOf(l.longValue() + jLJII));
            }
            if (j3 != j4) {
                return;
            }
            c1234530i7c.LIZJ = c1234530i7c.LIZJ + 1 + jLJII;
        }
    }
}
