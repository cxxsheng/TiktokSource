package X;

import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.crash.CrashSummary;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ium, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265010ium {
    public static C1265010ium LJ;
    public final File LIZ;
    public final C1265000iul LIZIZ;
    public final C1264050itE LIZJ;
    public final File LIZLLL;

    public static String LIZ() {
        long jLIZIZ = C1264990iuk.LIZIZ();
        int iMyPid = Process.myPid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jLIZIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(iMyPid);
        return StringBuilderCache.release(sb);
    }

    public C1265010ium(Context context, File file) {
        File fileLIZIZ = C1265480ivX.LIZIZ(file, "crash");
        this.LIZ = fileLIZIZ;
        C1265480ivX.LIZIZ(file, "protector");
        File file2 = new File(fileLIZIZ, LIZ());
        this.LIZLLL = file2;
        C1265230iv8 c1265230iv8 = new C1265230iv8(file2);
        this.LIZJ = new C1264050itE(file);
        new C1265220iv7(c1265230iv8);
        C1264650iuC.LIZIZ("JavaCrash_Init");
        this.LIZIZ = new C1265000iul(context, c1265230iv8);
        C1264650iuC.LIZIZ("NativeCrash_Init");
    }

    public final void LIZJ(final C1265600ivj c1265600ivj, long j) throws JSONException {
        File[] fileArrListFiles = this.LIZ.listFiles();
        if (fileArrListFiles != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadAll:crashDumpDir:");
            sb.append(this.LIZLLL.getName());
            StringBuilderCache.release(sb);
            int i = 0;
            if (j > 0) {
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                int length = fileArrListFiles.length;
                while (i < length) {
                    File file = fileArrListFiles[i];
                    if (!file.getName().equals(this.LIZLLL.getName())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("uploadAll ");
                        sb2.append(file.getAbsolutePath());
                        StringBuilderCache.release(sb2);
                        CrashSummary crashSummaryLoadFromDirectory = CrashSummary.loadFromDirectory(file);
                        if (crashSummaryLoadFromDirectory != null) {
                            C1264180itR.LIZLLL(crashSummaryLoadFromDirectory.mCrashType, crashSummaryLoadFromDirectory.getProcessName(), crashSummaryLoadFromDirectory.getPid(), crashSummaryLoadFromDirectory.getCrashTime());
                            if (crashSummaryLoadFromDirectory.getCrashTime() - crashSummaryLoadFromDirectory.getStartTime() > C1264610iu8.LIZ) {
                                arrayList.add(crashSummaryLoadFromDirectory);
                                arrayList2.add(file);
                            } else {
                                LIZIZ(crashSummaryLoadFromDirectory, c1265600ivj, file);
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("uploadAll delete dir");
                            sb3.append(file.getAbsolutePath());
                            StringBuilderCache.release(sb3);
                            C1265480ivX.LJ(file);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("uploadCrash() summary is null:");
                            sb4.append(file.getAbsolutePath());
                            C1263980it7.LJ("NPTH_CRASH_ERROR", new Exception(StringBuilderCache.release(sb4)));
                        }
                    }
                    i++;
                }
                if (!arrayList.isEmpty()) {
                    HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0iun
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                C1265010ium c1265010ium = this.d;
                                CrashSummary crashSummary = (CrashSummary) arrayList.get(i2);
                                C1265600ivj c1265600ivj2 = c1265600ivj;
                                File file2 = (File) arrayList2.get(i2);
                                c1265010ium.getClass();
                                C1265010ium.LIZIZ(crashSummary, c1265600ivj2, file2);
                            }
                        }
                    }, j);
                }
            } else {
                int length2 = fileArrListFiles.length;
                while (i < length2) {
                    File file2 = fileArrListFiles[i];
                    if (!file2.getName().equals(this.LIZLLL.getName())) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("uploadAll ");
                        sb5.append(file2.getAbsolutePath());
                        StringBuilderCache.release(sb5);
                        CrashSummary crashSummaryLoadFromDirectory2 = CrashSummary.loadFromDirectory(file2);
                        if (crashSummaryLoadFromDirectory2 != null) {
                            C1264180itR.LIZLLL(crashSummaryLoadFromDirectory2.mCrashType, crashSummaryLoadFromDirectory2.getProcessName(), crashSummaryLoadFromDirectory2.getPid(), crashSummaryLoadFromDirectory2.getCrashTime());
                            JSONObject jSONObject = new JSONObject();
                            C1265280ivD.LJI(c1265600ivj, crashSummaryLoadFromDirectory2, file2, jSONObject);
                            crashSummaryLoadFromDirectory2.upload(c1265600ivj, jSONObject);
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("uploadAll delete dir");
                            sb6.append(file2.getAbsolutePath());
                            StringBuilderCache.release(sb6);
                            C1265480ivX.LJ(file2);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("uploadCrash() summary is null:");
                            sb7.append(file2.getAbsolutePath());
                            C1263980it7.LJ("NPTH_CRASH_ERROR", new Exception(StringBuilderCache.release(sb7)));
                        }
                    }
                    i++;
                }
            }
        }
        HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ivE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                File[] fileArrListFiles2;
                final C1265600ivj c1265600ivj2 = c1265600ivj;
                try {
                    final File file3 = C1265900iwD.LJII.LIZ;
                    new AbstractC1265640ivn(c1265600ivj2, file3) { // from class: X.0ivq
                        public static String LJIIIZ(String str) {
                            int iIndexOf = str.indexOf("==/lib/");
                            int iIndexOf2 = str.indexOf(".so");
                            if (iIndexOf < 0 || iIndexOf2 < 0) {
                                return "null";
                            }
                            return str.substring(iIndexOf, iIndexOf2).substring(7);
                        }

                        @Override // X.AbstractC1265640ivn
                        public final void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
                            String str;
                            super.LJI(map, c1265820iw5);
                            if (!c1265820iw5.LIZIZ.isEmpty()) {
                                str = "true";
                            } else {
                                str = "false";
                            }
                            HashMap map2 = (HashMap) map;
                            map2.put("has_gwp_asan", str);
                            map2.put("gwp_asan_app", C1264990iuk.LJ().getPackageName());
                        }

                        @Override // X.AbstractC1265640ivn
                        public final boolean LJII(File file4, C1265820iw5 c1265820iw5) {
                            int iLIZIZ;
                            String[] strArrSplit;
                            String[] strArrSplit2;
                            String[] strArrSplit3;
                            String[] strArrSplit4;
                            String str = "Invalid Free";
                            File file5 = new File(file4, "tombstone.txt");
                            if (!file5.exists()) {
                                return false;
                            }
                            try {
                                JSONArray jSONArrayLJ = FileUtils.LJ(file5.getAbsolutePath());
                                if (jSONArrayLJ == null || (iLIZIZ = AbstractC1265640ivn.LIZIZ(0, jSONArrayLJ, "pid:")) < 0) {
                                    return false;
                                }
                                String[] strArrSplit5 = jSONArrayLJ.optString(iLIZIZ, null).trim().split("\\s");
                                for (int i2 = 0; i2 < strArrSplit5.length; i2++) {
                                    String str2 = strArrSplit5[i2];
                                    if ("pid:".equals(str2)) {
                                        String str3 = strArrSplit5[i2 + 1];
                                        c1265820iw5.LJ = Long.decode(str3.substring(0, str3.length() - 1)).intValue();
                                    } else if ("tid:".equals(str2)) {
                                        String str4 = strArrSplit5[i2 + 1];
                                        c1265820iw5.LJFF = Long.decode(str4.substring(0, str4.length() - 1)).intValue();
                                    } else if ("name:".equals(str2)) {
                                        String str5 = strArrSplit5[i2 + 1];
                                        c1265820iw5.LIZJ = str5.substring(0, str5.length() - 1);
                                    }
                                }
                                StringBuilder sb8 = new StringBuilder();
                                int iLIZIZ2 = AbstractC1265640ivn.LIZIZ(iLIZIZ + 1, jSONArrayLJ, "Signal ");
                                if (iLIZIZ2 < 0) {
                                    return false;
                                }
                                sb8.append(jSONArrayLJ.optString(iLIZIZ2, null));
                                sb8.append('\n');
                                int iLIZIZ3 = AbstractC1265640ivn.LIZIZ(iLIZIZ2 + 1, jSONArrayLJ, "GWP-ASan message:");
                                if (iLIZIZ3 < 0) {
                                    return false;
                                }
                                String strReplace = jSONArrayLJ.optString(iLIZIZ3, null).replace("GWP-ASan message:", "abort message:");
                                sb8.append(strReplace);
                                sb8.append('\n');
                                if (strReplace.contains("Use After Free")) {
                                    str = "Use After Free";
                                } else if (strReplace.contains("Double Free")) {
                                    str = "Double Free";
                                } else if (strReplace.contains("Buffer Overflow")) {
                                    str = "Buffer Overflow";
                                } else if (strReplace.contains("Buffer Underflow")) {
                                    str = "Buffer Underflow";
                                } else if (!strReplace.contains("Invalid Free")) {
                                    str = "Unknown";
                                }
                                int iLIZIZ4 = AbstractC1265640ivn.LIZIZ(iLIZIZ3 + 1, jSONArrayLJ, "backtrace:");
                                if (iLIZIZ4 < 0) {
                                    return false;
                                }
                                String str6 = "    #00";
                                int i3 = iLIZIZ4 + 1;
                                String strSubstring = "None";
                                String strSubstring2 = "None";
                                while (i3 < jSONArrayLJ.length()) {
                                    String strOptString = jSONArrayLJ.optString(i3, null);
                                    if (!strOptString.startsWith("    #")) {
                                        break;
                                    }
                                    sb8.append(strOptString.trim());
                                    sb8.append('\n');
                                    if ("Double Free".equals(str)) {
                                        str6 = "    #03";
                                    }
                                    if (!strOptString.endsWith("libc.so") && !strOptString.endsWith("libc++_shared.so")) {
                                        if (strOptString.startsWith(str6) && (strArrSplit4 = LJIIIZ(strOptString).trim().split("/")) != null && strArrSplit4.length > 1) {
                                            String str7 = strArrSplit4[1];
                                            strSubstring2 = str7.substring(str7.lastIndexOf(47) + 1);
                                        }
                                    } else if (strOptString.startsWith("    #01") && (strArrSplit3 = LJIIIZ(strOptString).trim().split("/")) != null && strArrSplit3.length > 1) {
                                        String str8 = strArrSplit3[1];
                                        strSubstring2 = str8.substring(str8.lastIndexOf(47) + 1);
                                    }
                                    i3++;
                                }
                                c1265820iw5.LIZIZ = sb8.toString();
                                int iLIZIZ5 = AbstractC1265640ivn.LIZIZ(i3, jSONArrayLJ, "deallocated by thread") + 1;
                                String strSubstring3 = "None";
                                while (iLIZIZ5 < jSONArrayLJ.length()) {
                                    String strOptString2 = jSONArrayLJ.optString(iLIZIZ5, null);
                                    if ((strOptString2.startsWith("    #01") || strOptString2.startsWith("    #02")) && !strOptString2.endsWith("libnpth_xasan.so") && !strOptString2.endsWith("libc++_shared.so") && (strArrSplit2 = LJIIIZ(strOptString2).trim().split("/")) != null && strArrSplit2.length > 1) {
                                        String str9 = strArrSplit2[1];
                                        strSubstring3 = str9.substring(str9.lastIndexOf(47) + 1);
                                        if (strSubstring3.length() >= 1 && !strSubstring3.isEmpty()) {
                                            break;
                                        }
                                    }
                                    iLIZIZ5++;
                                }
                                int iLIZIZ6 = AbstractC1265640ivn.LIZIZ(iLIZIZ5, jSONArrayLJ, "allocated by thread") + 1;
                                while (iLIZIZ6 < jSONArrayLJ.length()) {
                                    String strOptString3 = jSONArrayLJ.optString(iLIZIZ6, null);
                                    if ((strOptString3.startsWith("    #01") || strOptString3.startsWith("    #02")) && !strOptString3.endsWith("libnpth_xasan.so") && !strOptString3.endsWith("libc++_shared.so") && (strArrSplit = LJIIIZ(strOptString3).trim().split("/")) != null && strArrSplit.length > 1) {
                                        String str10 = strArrSplit[1];
                                        strSubstring = str10.substring(str10.lastIndexOf(47) + 1);
                                        if (strSubstring.length() >= 1 && !strSubstring.isEmpty()) {
                                            break;
                                        }
                                    }
                                    iLIZIZ6++;
                                }
                                int iLIZIZ7 = AbstractC1265640ivn.LIZIZ(iLIZIZ6, jSONArrayLJ, "build id:");
                                if (iLIZIZ7 > 0) {
                                    for (int i4 = iLIZIZ7 + 1; i4 < jSONArrayLJ.length(); i4++) {
                                        String strOptString4 = jSONArrayLJ.optString(i4, null);
                                        if (strOptString4.startsWith("    /")) {
                                            String[] strArrSplit6 = strOptString4.trim().split("\\s");
                                            if (strArrSplit6.length >= 3) {
                                                String str11 = strArrSplit6[0];
                                                c1265820iw5.LJI.put(new JSONObject().put("lib_name", str11.substring(str11.lastIndexOf(47) + 1)).put("lib_uuid", AbstractC1265640ivn.LIZ(strArrSplit6[strArrSplit6.length - 1].substring(0, strArrSplit6[strArrSplit6.length - 1].length() - 1))));
                                            }
                                        }
                                    }
                                }
                                ((HashMap) c1265820iw5.LJII).put("gwp_asan_type", str);
                                ((HashMap) c1265820iw5.LJII).put("gwp_asan_fatal_lib", strSubstring2);
                                ((HashMap) c1265820iw5.LJII).put("gwp_asan_deallocated_lib", strSubstring3);
                                ((HashMap) c1265820iw5.LJII).put("gwp_asan_allocated_lib", strSubstring);
                                return true;
                            } catch (IOException | JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.cr.res2.gwpasan.GwpAsanAdapter$GwpAsanUploader", "parseReport", "java/io/IOException", ProfileManager.VERSION);
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("parseReport :");
                                sb9.append(e);
                                StringBuilderCache.release(sb9);
                                return false;
                            }
                        }
                    }.LJIIIIZZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.res2.gwpasan.GwpAsanAdapter", "up", "java/lang/Throwable", ProfileManager.VERSION);
                    th.toString();
                }
                try {
                    final File file4 = C1265900iwD.LJII.LIZIZ;
                    new AbstractC1265640ivn(c1265600ivj2, file4) { // from class: X.0ivp
                        @Override // X.AbstractC1265640ivn
                        public final void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
                            Object obj;
                            Object obj2;
                            super.LJI(map, c1265820iw5);
                            HashMap map2 = (HashMap) map;
                            String str = "true";
                            map2.put("has_dump", "true");
                            if (C1265590ivi.LJ()) {
                                obj = "true";
                            } else {
                                obj = "false";
                            }
                            map2.put("is_root", obj);
                            map2.put("sdk_version", C284240AyJ.LIZ);
                            if (NativeBridge.LJJIJIIJI()) {
                                obj2 = "true";
                            } else {
                                obj2 = "false";
                            }
                            map2.put("is_64_runtime", obj2);
                            if (c1265820iw5.LIZIZ.isEmpty()) {
                                str = "false";
                            }
                            map2.put("has_native_oom", str);
                            map2.put("native_oom_app", C1264990iuk.LJ().getPackageName());
                        }

                        /* JADX WARN: Removed duplicated region for block: B:56:0x015a  */
                        /* JADX WARN: Removed duplicated region for block: B:62:0x016d A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:64:0x016f A[Catch: all -> 0x0237, IOException -> 0x0240, TryCatch #1 {all -> 0x0237, blocks: (B:3:0x001e, B:6:0x0029, B:9:0x0030, B:10:0x003e, B:12:0x0044, B:14:0x004c, B:25:0x009f, B:15:0x0066, B:17:0x006e, B:18:0x0078, B:19:0x007c, B:20:0x0087, B:22:0x008f, B:23:0x0099, B:24:0x009d, B:28:0x00a6, B:32:0x00b8, B:40:0x00e6, B:44:0x00f0, B:60:0x0163, B:64:0x016f, B:65:0x0171, B:67:0x0177, B:69:0x0184, B:70:0x0193, B:72:0x01a1, B:73:0x01a3, B:75:0x01a9, B:77:0x01b6, B:80:0x01c3, B:81:0x01c7, B:82:0x0200, B:83:0x0203, B:85:0x020d, B:86:0x0216, B:87:0x022b, B:59:0x015f, B:39:0x00e3), top: B:101:0x001e }] */
                        @Override // X.AbstractC1265640ivn
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final boolean LJII(java.io.File r19, X.C1265820iw5 r20) {
                            /*
                                Method dump skipped, instructions count: 584
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1265660ivp.LJII(java.io.File, X.0iw5):boolean");
                        }
                    }.LJIIIIZZ();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.cr.res2.heaptrack.NativeHeapTrackAdapter", "up", "java/lang/Throwable", ProfileManager.VERSION);
                    th2.toString();
                }
                try {
                    final File file5 = C1265900iwD.LJII.LIZJ;
                    new AbstractC1265640ivn(c1265600ivj2, file5) { // from class: X.0ivs
                        @Override // X.AbstractC1265640ivn
                        public final void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
                            Object obj;
                            super.LJI(map, c1265820iw5);
                            HashMap map2 = (HashMap) map;
                            String str = "true";
                            map2.put("mmap_monitor", "true");
                            map2.put("has_mmap_leak", "true");
                            if (C1265590ivi.LJ()) {
                                obj = "true";
                            } else {
                                obj = "false";
                            }
                            map2.put("is_root", obj);
                            map2.put("sdk_version", C284240AyJ.LIZ);
                            if (!NativeBridge.LJJIJIIJI()) {
                                str = "false";
                            }
                            map2.put("is_64_runtime", str);
                            map2.put("mmap_leak_app", C1264990iuk.LJ().getPackageName());
                        }

                        @Override // X.AbstractC1265640ivn
                        public final boolean LJII(File file6, C1265820iw5 c1265820iw5) {
                            File file7 = new File(file6, "tombstone.txt");
                            File file8 = new File(file6, "javastack.txt");
                            if (!file7.exists()) {
                                return false;
                            }
                            try {
                                if (file8.exists()) {
                                    c1265820iw5.LIZ = FileUtils.LIZJ(file8.getAbsolutePath());
                                }
                                JSONArray jSONArrayLJ = FileUtils.LJ(file7.getAbsolutePath());
                                if (jSONArrayLJ == null) {
                                    return false;
                                }
                                int iLIZIZ = AbstractC1265640ivn.LIZIZ(0, jSONArrayLJ, "pid:");
                                if (iLIZIZ >= 0) {
                                    String[] strArrSplit = jSONArrayLJ.optString(iLIZIZ, null).trim().split("\\s");
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= strArrSplit.length) {
                                            break;
                                        }
                                        if ("name:".equals(strArrSplit[i2])) {
                                            c1265820iw5.LIZJ = strArrSplit[i2 + 1];
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                StringBuilder sb8 = new StringBuilder();
                                int iLIZIZ2 = AbstractC1265640ivn.LIZIZ(iLIZIZ + 1, jSONArrayLJ, "Signal ");
                                if (iLIZIZ2 >= 0) {
                                    sb8.append(jSONArrayLJ.optString(iLIZIZ2, null));
                                    sb8.append('\n');
                                }
                                int iLIZIZ3 = AbstractC1265640ivn.LIZIZ(iLIZIZ2 + 1, jSONArrayLJ, "Abort message:");
                                if (iLIZIZ3 >= 0) {
                                    String strReplace = jSONArrayLJ.optString(iLIZIZ3, null).replace("Abort message:", "abort message:");
                                    c1265820iw5.LIZLLL = strReplace;
                                    sb8.append(strReplace);
                                    sb8.append('\n');
                                    if (c1265820iw5.LIZLLL.startsWith("abort message:")) {
                                        try {
                                            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^.*:\\s+(\\S+):.*,.*,.*:\\s+(\\S+)\\(.*:(\\S+)\\s+(\\S+)\\).*$").matcher(c1265820iw5.LIZLLL);
                                            if (matcher.find()) {
                                                ((HashMap) c1265820iw5.LJII).put("mmap_leak_lib", matcher.group(1));
                                                ((HashMap) c1265820iw5.LJII).put("mmap_leak_reason", matcher.group(2));
                                                ((HashMap) c1265820iw5.LJII).put("mmap_leak_size", AbstractC1265640ivn.LIZJ(matcher.group(3), matcher.group(4)));
                                            }
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.cr.res2.vmmonitor.VmMonitorAdapter$VmMonitorUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }
                                int iLIZIZ4 = AbstractC1265640ivn.LIZIZ(iLIZIZ3 + 1, jSONArrayLJ, "backtrace:");
                                if (iLIZIZ4 >= 0) {
                                    for (int i3 = iLIZIZ4 + 1; i3 < jSONArrayLJ.length(); i3++) {
                                        String strOptString = jSONArrayLJ.optString(i3, null);
                                        if (!strOptString.startsWith("    #")) {
                                            break;
                                        }
                                        sb8.append(strOptString.trim());
                                        sb8.append('\n');
                                    }
                                    c1265820iw5.LIZIZ = sb8.toString();
                                }
                                return true;
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.cr.res2.vmmonitor.VmMonitorAdapter$VmMonitorUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    }.LJIIIIZZ();
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.cr.res2.vmmonitor.VmMonitorAdapter", "up", "java/lang/Throwable", ProfileManager.VERSION);
                    th3.toString();
                }
                try {
                    final File file6 = C1265900iwD.LJII.LIZLLL;
                    new AbstractC1265640ivn(c1265600ivj2, file6) { // from class: X.0ivr
                        @Override // X.AbstractC1265640ivn
                        public final void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
                            Object obj;
                            super.LJI(map, c1265820iw5);
                            String str = "true";
                            if (C1265590ivi.LJ()) {
                                obj = "true";
                            } else {
                                obj = "false";
                            }
                            HashMap map2 = (HashMap) map;
                            map2.put("is_root", obj);
                            map2.put("sdk_version", C284240AyJ.LIZ);
                            if (!NativeBridge.LJJIJIIJI()) {
                                str = "false";
                            }
                            map2.put("is_64_runtime", str);
                            map2.put("fd_leak_app", C1264990iuk.LJ().getPackageName());
                        }

                        @Override // X.AbstractC1265640ivn
                        public final boolean LJII(File file7, C1265820iw5 c1265820iw5) {
                            String strOptString;
                            String str;
                            File file8 = new File(file7, "tombstone.txt");
                            File file9 = new File(file7, "javastack.txt");
                            File file10 = new File(file7, "fd_types.txt");
                            if (!file8.exists()) {
                                return false;
                            }
                            try {
                                if (file9.exists()) {
                                    c1265820iw5.LIZ = FileUtils.LIZJ(file9.getAbsolutePath());
                                }
                                JSONArray jSONArrayLJ = FileUtils.LJ(file8.getAbsolutePath());
                                if (jSONArrayLJ == null) {
                                    return false;
                                }
                                int iLIZIZ = AbstractC1265640ivn.LIZIZ(0, jSONArrayLJ, "pid:");
                                if (iLIZIZ >= 0) {
                                    String[] strArrSplit = jSONArrayLJ.optString(iLIZIZ, null).trim().split("\\s");
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= strArrSplit.length) {
                                            break;
                                        }
                                        if ("name:".equals(strArrSplit[i2])) {
                                            String str2 = strArrSplit[i2 + 1];
                                            c1265820iw5.LIZJ = str2.substring(0, str2.length());
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                                StringBuilder sb8 = new StringBuilder();
                                int iLIZIZ2 = AbstractC1265640ivn.LIZIZ(iLIZIZ + 1, jSONArrayLJ, "Signal ");
                                if (iLIZIZ2 >= 0) {
                                    sb8.append(jSONArrayLJ.optString(iLIZIZ2, null));
                                    sb8.append('\n');
                                }
                                int iLIZIZ3 = AbstractC1265640ivn.LIZIZ(iLIZIZ2 + 1, jSONArrayLJ, "Abort message:");
                                if (iLIZIZ3 >= 0) {
                                    String strReplace = jSONArrayLJ.optString(iLIZIZ3, null).replace("Abort message:", "abort message:");
                                    c1265820iw5.LIZLLL = strReplace;
                                    sb8.append(strReplace);
                                    sb8.append('\n');
                                    if (c1265820iw5.LIZLLL.startsWith("abort message:")) {
                                        try {
                                            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^.*:\\s+(\\S+):.*,.*,\\s+\\S+\\s+(\\S+)\\(.*$").matcher(c1265820iw5.LIZLLL);
                                            if (matcher.find()) {
                                                ((HashMap) c1265820iw5.LJII).put("fd_leak_lib", matcher.group(1));
                                                ((HashMap) c1265820iw5.LJII).put("fd_leak_reason", matcher.group(2));
                                            }
                                        } catch (Throwable th4) {
                                            CatcherTrace.reportThrowable(th4, "c.b.cr.res2.fdtrack.FdTrackAdapter$FdTrackUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }
                                int iLIZIZ4 = AbstractC1265640ivn.LIZIZ(iLIZIZ3 + 1, jSONArrayLJ, "backtrace:");
                                if (iLIZIZ4 >= 0) {
                                    for (int i3 = iLIZIZ4 + 1; i3 < jSONArrayLJ.length(); i3++) {
                                        String strOptString2 = jSONArrayLJ.optString(i3, null);
                                        if (!strOptString2.startsWith("    #")) {
                                            break;
                                        }
                                        sb8.append(strOptString2.trim());
                                        sb8.append('\n');
                                    }
                                    c1265820iw5.LIZIZ = sb8.toString();
                                }
                                try {
                                    JSONArray jSONArrayLJ2 = FileUtils.LJ(file10.getAbsolutePath());
                                    if (jSONArrayLJ2 != null && (strOptString = jSONArrayLJ2.optString(0, null)) != null && !"".equals(strOptString)) {
                                        Map<String, String> map = c1265820iw5.LJII;
                                        int i4 = Integer.parseInt(strOptString.trim().split(" ")[1]);
                                        if (i4 < 300) {
                                            str = "0 ~ 200";
                                        } else if (i4 < 500) {
                                            str = "200 ~ 500";
                                        } else if (i4 < 800) {
                                            str = "500 ~ 800";
                                        } else if (i4 < 1024) {
                                            str = "800 ~ 1000";
                                        } else if (i4 < 1500) {
                                            str = "1000 ~ 1500";
                                        } else {
                                            str = "> 1500";
                                        }
                                        ((HashMap) map).put("fd_leak_count_range", str);
                                    }
                                    ((HashMap) c1265820iw5.LJII).put("has_fd_track", "true");
                                    return true;
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.cr.res2.fdtrack.FdTrackAdapter$FdTrackUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                    return true;
                                }
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.cr.res2.fdtrack.FdTrackAdapter$FdTrackUploader", "parseReport", "java/io/IOException", ProfileManager.VERSION);
                                return false;
                            } catch (Throwable th6) {
                                CatcherTrace.reportThrowable(th6, "c.b.cr.res2.fdtrack.FdTrackAdapter$FdTrackUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    }.LJIIIIZZ();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.cr.res2.fdtrack.FdTrackAdapter", "up", "java/lang/Throwable", ProfileManager.VERSION);
                    th4.toString();
                }
                try {
                    final File file7 = C1265900iwD.LJII.LJ;
                    new AbstractC1265640ivn(c1265600ivj2, file7) { // from class: X.0ivo
                        public static String LJIIJ(String str) {
                            try {
                                int i2 = Integer.parseInt(str);
                                if (i2 <= 100) {
                                    return "[0, 100]";
                                }
                                if (i2 <= 200) {
                                    return "(100, 200]";
                                }
                                if (i2 <= 500) {
                                    return "(200, 500]";
                                }
                                if (i2 <= 1000) {
                                    return "(500, 1000]";
                                }
                                if (i2 <= 5000) {
                                    return "(1000, 5000]";
                                }
                                if (i2 <= 10000) {
                                    return "(5000, 10000]";
                                }
                                int i3 = i2 / 10000;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("(");
                                sb8.append(i3);
                                sb8.append("0000, ");
                                sb8.append(i3 + 1);
                                sb8.append("0000]");
                                return StringBuilderCache.release(sb8);
                            } catch (Throwable th5) {
                                CatcherTrace.reportThrowable(th5, "c.b.cr.res2.refmonitor.RefMonitorAdapter$RefMonitorUploader", "getRefNumRange", "java/lang/Throwable", ProfileManager.VERSION);
                                return "0";
                            }
                        }

                        @Override // X.AbstractC1265640ivn
                        public final void LJI(Map<String, String> map, C1265820iw5 c1265820iw5) {
                            Object obj;
                            super.LJI(map, c1265820iw5);
                            String str = "true";
                            if (C1265590ivi.LJ()) {
                                obj = "true";
                            } else {
                                obj = "false";
                            }
                            HashMap map2 = (HashMap) map;
                            map2.put("is_root", obj);
                            map2.put("sdk_version", C284240AyJ.LIZ);
                            if (!NativeBridge.LJJIJIIJI()) {
                                str = "false";
                            }
                            map2.put("is_64_runtime", str);
                        }

                        @Override // X.AbstractC1265640ivn
                        public final boolean LJII(File file8, C1265820iw5 c1265820iw5) {
                            File file9 = new File(file8, "ref_table.txt");
                            if (!file9.exists()) {
                                return false;
                            }
                            try {
                                if (FileUtils.LJ(file9.getAbsolutePath()) == null) {
                                    return false;
                                }
                                BufferedReader bufferedReader = new BufferedReader(new FileReader(file9));
                                StringBuilder sb8 = new StringBuilder();
                                StringBuilder sb9 = new StringBuilder();
                                String str = null;
                                char c = 0;
                                boolean z = false;
                                String str2 = "";
                                String str3 = "";
                                String str4 = "";
                                String str5 = "";
                                String strGroup = "";
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (!"".equals(line)) {
                                        char cCharAt = line.charAt(0);
                                        String strTrim = line.trim();
                                        if (strTrim.length() == 0) {
                                            continue;
                                        } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                                            if (str == null) {
                                                str = line.split(" ")[0];
                                            } else {
                                                try {
                                                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^.*:\\s+(\\S+),.*:\\s+(.*),.*:\\s+(\\S+).*$").matcher(line);
                                                    if (matcher.find()) {
                                                        strGroup = matcher.group(1);
                                                        String strGroup2 = matcher.group(2);
                                                        Objects.requireNonNull(strGroup2);
                                                        c1265820iw5.LJFF = Long.decode(strGroup2).longValue();
                                                        c1265820iw5.LIZJ = matcher.group(3);
                                                    }
                                                } catch (Throwable th5) {
                                                    CatcherTrace.reportThrowable(th5, "c.b.cr.res2.refmonitor.RefMonitorAdapter$RefMonitorUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                            }
                                            c = 1;
                                        } else if (c == 1) {
                                            if (cCharAt < '0' || cCharAt > '9') {
                                                if (strTrim.startsWith("Summary")) {
                                                }
                                            } else {
                                                try {
                                                    String[] strArrSplit = line.split("\\s+");
                                                    if (strArrSplit.length != 2) {
                                                        C1264610iu8.LIZ();
                                                        break;
                                                    }
                                                    str5 = strArrSplit[0];
                                                    str4 = strArrSplit[1];
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    CatcherTrace.reportThrowable(th, "c.b.cr.res2.refmonitor.RefMonitorAdapter$RefMonitorUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                                    return false;
                                                }
                                            }
                                            c = 2;
                                        } else if (c == 2) {
                                            if (strTrim.startsWith("#")) {
                                                sb8.append(line);
                                                sb8.append("\n");
                                            } else if (strTrim.startsWith("at")) {
                                                sb9.append(line);
                                                sb9.append("\n");
                                                if (!z) {
                                                    z = true;
                                                }
                                            } else {
                                                if (z) {
                                                    break;
                                                }
                                                char cCharAt2 = strTrim.charAt(0);
                                                if (cCharAt2 > '0' && cCharAt2 <= '9') {
                                                    String[] strArrSplit2 = strTrim.split("\\s+");
                                                    if (strArrSplit2.length >= 3) {
                                                        str3 = strArrSplit2[0];
                                                        str2 = strArrSplit2[2];
                                                    }
                                                    c = 0;
                                                }
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                String string = sb8.toString();
                                c1265820iw5.LIZ = sb9.toString();
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("pid: 1234, tid: ");
                                sb10.append(c1265820iw5.LJFF);
                                sb10.append(", ThreadName: ");
                                sb10.append(c1265820iw5.LIZJ);
                                sb10.append("  >>> ");
                                sb10.append(C1264990iuk.LJ().getPackageName());
                                sb10.append(" <<<\n");
                                String strRelease = StringBuilderCache.release(sb10);
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("abort message: ");
                                sb11.append(str);
                                sb11.append(" ref leak type: ");
                                sb11.append(str2);
                                sb11.append("(count: ");
                                sb11.append(str3);
                                sb11.append("), backtrace type: ");
                                sb11.append(str4);
                                sb11.append("(count: ");
                                sb11.append(str5);
                                sb11.append(")\n");
                                String strRelease2 = StringBuilderCache.release(sb11);
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("Signal 6(SIGABRT), Code -12(SI_REF_LEAK)\n");
                                sb12.append(string);
                                c1265820iw5.LIZIZ = StringBuilderCache.release(sb12);
                                StringBuilder sb13 = StringBuilderCache.get();
                                sb13.append(strRelease);
                                sb13.append("Signal 6(SIGABRT), Code -12(SI_REF_LEAK)\n");
                                sb13.append(strRelease2);
                                sb13.append("backtrace: \n");
                                sb13.append(string);
                                LJIIIZ(file8, "tombstone.txt", StringBuilderCache.release(sb13));
                                LJIIIZ(file8, "javastack.txt", c1265820iw5.LIZ);
                                ((HashMap) c1265820iw5.LJII).put("has_ref_leak_log", "true");
                                ((HashMap) c1265820iw5.LJII).put("ref_leak_type", str);
                                Map<String, String> map = c1265820iw5.LJII;
                                StringBuilder sb14 = StringBuilderCache.get();
                                sb14.append(str);
                                sb14.append("_ref_range");
                                ((HashMap) map).put(StringBuilderCache.release(sb14), LJIIJ(strGroup));
                                Map<String, String> map2 = c1265820iw5.LJII;
                                StringBuilder sb15 = StringBuilderCache.get();
                                sb15.append(str);
                                sb15.append("_ref_top_type");
                                ((HashMap) map2).put(StringBuilderCache.release(sb15), str2);
                                return true;
                            } catch (Throwable th7) {
                                th = th7;
                                CatcherTrace.reportThrowable(th, "c.b.cr.res2.refmonitor.RefMonitorAdapter$RefMonitorUploader", "parseReport", "java/lang/Throwable", ProfileManager.VERSION);
                                return false;
                            }
                        }

                        public static void LJIIIZ(File file8, String str, String str2) {
                            if (str2 != null && !"".equals(str2)) {
                                File file9 = new File(file8, str);
                                try {
                                    if (!file9.exists()) {
                                        file9.createNewFile();
                                    }
                                    FileUtils.LJI(file9, str2, false);
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.cr.res2.refmonitor.RefMonitorAdapter$RefMonitorUploader", "createStackFile", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                    }.LJIIIIZZ();
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.cr.res2.refmonitor.RefMonitorAdapter", "up", "java/lang/Throwable", ProfileManager.VERSION);
                    th5.toString();
                }
                File file8 = new File(C1264990iuk.LJFF(), "protector");
                if (file8.exists() && (fileArrListFiles2 = file8.listFiles()) != null) {
                    for (File file9 : fileArrListFiles2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("upload ");
                            sb8.append(file9.getAbsolutePath());
                            StringBuilderCache.release(sb8);
                            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                            if (appMonitor != null) {
                                JSONObject json = Header.createEventHeader(appMonitor, jCurrentTimeMillis, CrashType.NATIVE_CUSTOMIZE, Process.myPid()).getJson();
                                CrashSummary crashSummaryLoadFromDirectory3 = CrashSummary.loadFromDirectory(file9);
                                if (crashSummaryLoadFromDirectory3 == null) {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("upload delete dir");
                                    sb9.append(file9.getAbsolutePath());
                                    StringBuilderCache.release(sb9);
                                    C1265480ivX.LJ(file9);
                                } else {
                                    JSONObject json2 = crashSummaryLoadFromDirectory3.assemblyCrashBody(appMonitor).getJson();
                                    json2.put("event_type", "native_exception");
                                    json2.put("message", "protector");
                                    json2.put("log_type", ProfileManager.VERSION);
                                    try {
                                        json2.put("timestamp", System.currentTimeMillis());
                                        json2.put("exception_type", 1);
                                        String stackTrace = crashSummaryLoadFromDirectory3.getStackTrace();
                                        if (stackTrace != null) {
                                            json2.put("class_ref", "Native");
                                            json2.put("method", "Native");
                                            json2.put("is_core", 1);
                                            json2.put("line_num", -1);
                                            json2.put("ensure_type", "EnsureNotReachHere");
                                            C442930HIi.LIZ().getClass();
                                            json2.put("crash_lib_uuid", C442930HIi.LIZIZ(stackTrace));
                                            json2.put("stack", stackTrace);
                                            json2.put("has_dump", "true");
                                        }
                                        JSONObject jSONObjectOptJSONObject = json2.optJSONObject("filters");
                                        if (jSONObjectOptJSONObject == null) {
                                            jSONObjectOptJSONObject = new JSONObject();
                                            json2.put("filters", jSONObjectOptJSONObject);
                                        }
                                        C1265280ivD.LJI(appMonitor, crashSummaryLoadFromDirectory3, file9, jSONObjectOptJSONObject);
                                        JSONArray jSONArray = new JSONArray();
                                        jSONArray.put(json2);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("data", jSONArray);
                                        jSONObject2.put("header", json);
                                        String strAppendUrlParamsByHeader = UploaderUrl.appendUrlParamsByHeader(NetConfig.getExceptionZipUploadUrl(), json);
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                        ArrayList arrayList3 = new ArrayList();
                                        File[] fileArrListFiles3 = file9.listFiles();
                                        if (fileArrListFiles3 != null) {
                                            for (File file10 : fileArrListFiles3) {
                                                String name = file10.getName();
                                                if (!name.endsWith(".summary") && !name.endsWith(".json") && !name.endsWith(".inf")) {
                                                    arrayList3.add(file10);
                                                }
                                            }
                                        }
                                        if (CrashUploader.uploadCrashLogWithAttachment("ensure_zip", strAppendUrlParamsByHeader, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, arrayList3).LIZ()) {
                                            C1264610iu8.LIZ();
                                            FileUtils.deleteFile(file9);
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.b.cr.ev.ProtectorManager", "uploadOne", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                }
            }
        }, j);
    }

    public static void LIZIZ(CrashSummary crashSummary, C1265600ivj c1265600ivj, File file) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C1265280ivD.LJI(c1265600ivj, crashSummary, file, jSONObject);
        CrashType crashType = crashSummary.mCrashType;
        if (crashType == CrashType.JAVA || crashType == CrashType.LAUNCH) {
            C1265410ivQ.LJIIIZ(jSONObject, "from_custom", Boolean.FALSE);
        }
        crashSummary.upload(c1265600ivj, jSONObject);
    }
}
