package X;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: X.19pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21699319pM {
    public static JSONObject LIZ;

    public static void LIZJ() {
        File[] fileArrListFiles = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(TTWebContext.getInstance().LIZ).listFiles(new FilenameFilter() { // from class: X.0wxf
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                if (!TextUtils.isEmpty(str) && str.startsWith("webviewbytedance_")) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Delete] Delete ttwebview cache dir: ");
                sb.append(file.getName());
                C21704019q7.LIZLLL(StringBuilderCache.release(sb));
                LIZIZ(file, true);
            }
        }
    }

    public static long LJ() {
        long j;
        try {
            j = Long.parseLong(((C21708319qo) TTWebContext.LJ()).LIZ().getDeviceId()) % 1000000;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.uti.FileUtils", "generateLastModified", "java/lang/Throwable", ProfileManager.VERSION);
            C21704019q7.LIZIZ("[File] Can't read the device id, use the default value");
            j = 202048;
        }
        return (j * 1000) + 1577836800000L;
    }

    public static JSONObject LJFF() throws Throwable {
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            return jSONObject;
        }
        AssetManager assets = TTWebContext.getInstance().LIZ.getAssets();
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(assets.open("ttwebview.json")));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.FileUtils", "getJsonFromAssetsFile", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getJsonFromAssetsFile error:");
                        sb2.append(e.toString());
                        C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
                        LIZ = new JSONObject();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.FileUtils", "getJsonFromAssetsFile", "java/io/IOException", ProfileManager.VERSION);
                                C21704119q8.LIZIZ(e2.toString());
                            }
                        }
                        return LIZ;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ly.we.uti.FileUtils", "getJsonFromAssetsFile", "java/io/IOException", ProfileManager.VERSION);
                                C21704119q8.LIZIZ(e3.toString());
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
                LIZ = new JSONObject(sb.toString());
                LIZ.putOpt("process_feature", LIZ.optString("process_feature", "").replaceAll("com\\.bytedance\\.shell", TTWebContext.getInstance().LIZ.getPackageName()));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getJsonFromAssetsFile ret: ");
                sb3.append(LIZ);
                C21704119q8.LIZLLL(StringBuilderCache.release(sb3));
                try {
                    bufferedReader2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.ly.we.uti.FileUtils", "getJsonFromAssetsFile", "java/io/IOException", ProfileManager.VERSION);
                    C21704119q8.LIZIZ(e4.toString());
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
        return LIZ;
    }

    public static String LIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
        }
        return sb.toString().toLowerCase(Locale.getDefault());
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0075: MOVE (r0 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17170549), block:B:31:0x0075 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJII(java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "md5_file"
            java.lang.String r4 = "c.b.ly.we.uti.FileUtils"
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            java.lang.String r10 = ""
            if (r0 == 0) goto L11
            return r10
        L11:
            r9 = 0
            r0 = 0
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L77
            r8.<init>(r11)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L77
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            r1 = 0
        L23:
            r0 = -1
            if (r1 == r0) goto L30
            int r1 = r8.read(r3)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            if (r1 <= 0) goto L23
            r2.update(r3, r9, r1)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            goto L23
        L30:
            byte[] r0 = r2.digest()     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            java.lang.String r1 = LIZ(r0)     // Catch: java.lang.Exception -> L42 java.lang.Throwable -> L74
            r8.close()     // Catch: java.lang.Exception -> L3c
            goto L41
        L3c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            return r1
        L41:
            return r1
        L42:
            r3 = move-exception
            goto L46
        L44:
            r3 = move-exception
            r8 = r0
        L46:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L74
            r0 = 1
            java.lang.String[] r2 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = "calculate md5 error: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L74
            r1.append(r3)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = " path: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L74
            r1.append(r11)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L74
            r2[r9] = r0     // Catch: java.lang.Throwable -> L74
            X.C21704119q8.LIZLLL(r2)     // Catch: java.lang.Throwable -> L74
            if (r8 == 0) goto L73
            r8.close()     // Catch: java.lang.Exception -> L6f
            return r10
        L6f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L73:
            return r10
        L74:
            r1 = move-exception
            r0 = r8
            goto L78
        L77:
            r1 = move-exception
        L78:
            if (r0 == 0) goto L82
            r0.close()     // Catch: java.lang.Exception -> L7e
            throw r1
        L7e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L82:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21699319pM.LJII(java.lang.String):java.lang.String");
    }

    public static boolean LIZLLL(HashSet<String> hashSet) {
        final HashSet hashSet2 = new HashSet();
        if (hashSet != null) {
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(next)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append("_md5");
                    hashSet2.add(StringBuilderCache.release(sb));
                }
            }
        }
        File file = new File(C21702719pu.LIZ());
        if (!file.isDirectory()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.19pN
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                if (!TextUtils.isEmpty(str) && str.endsWith("_md5")) {
                    if (hashSet2.size() <= 0) {
                        return true;
                    }
                    return !hashSet2.contains(str);
                }
                return false;
            }
        });
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (!fileArrListFiles[i].isDirectory()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(fileArrListFiles[i].getName());
                    sb2.append(" is not a directory");
                    C21704119q8.LIZIZ(StringBuilderCache.release(sb2));
                } else if (!fileArrListFiles[i].getName().startsWith("deleted_")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[Delete] Delete fileDir: ");
                    sb3.append(fileArrListFiles[i].getName());
                    sb3.append(" stack:");
                    sb3.append(Log.getStackTraceString(new Throwable()));
                    C21704019q7.LIZLLL(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("deleted_");
                    sb4.append(fileArrListFiles[i].getName());
                    String strRelease = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(fileArrListFiles[i].getParent());
                    sb5.append("/");
                    sb5.append(strRelease);
                    File file2 = new File(StringBuilderCache.release(sb5));
                    if (!fileArrListFiles[i].renameTo(file2)) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("rename folder ");
                        sb6.append(fileArrListFiles[i].getName());
                        sb6.append(" failed");
                        C21704119q8.LIZLLL(StringBuilderCache.release(sb6));
                    } else {
                        fileArrListFiles[i] = file2;
                    }
                }
            }
            if (fileArrListFiles.length <= 0) {
                C21704119q8.LIZLLL("no need to delete files");
            } else {
                int length = fileArrListFiles.length;
                for (int i2 = 0; i2 < length; i2++) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("delete files=");
                    sb7.append(fileArrListFiles[i2]);
                    C21704119q8.LIZLLL(StringBuilderCache.release(sb7));
                    LIZIZ(fileArrListFiles[i2], true);
                }
            }
        }
        if (fileArrListFiles.length == 0) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
                return true;
            }
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.FileUtils", "isAssetFile", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZIZ(File file, boolean z) {
        if (file == null) {
            return;
        }
        try {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    LIZIZ(file2, true);
                }
            }
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.FileUtils", "deleteRecursive", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("deleteRecursive File list error", e.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(java.lang.String r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21699319pM.LJIIIZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21699319pM.LJIIIIZZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
