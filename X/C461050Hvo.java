package X;

import O.O;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0Hvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461050Hvo {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/luckydog/");
        sb.append(str);
        sb.append(".dat");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getTokenPath(); token path = ");
        sb2.append(strRelease);
        C461510HwY.LIZIZ("DataUnionFileUtils", StringBuilderCache.release(sb2));
        return strRelease;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r15) {
        /*
            java.lang.String r5 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r4 = 0
            if (r0 == 0) goto La
            return r4
        La:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r7 = 1
            if (r0 != 0) goto L80
            int r3 = android.os.Process.myPid()
            int r2 = android.os.Process.myUid()
            r6 = 102607(0x190cf, float:1.43783E-40)
            r12 = r15
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r12)
            if (r0 != 0) goto L7b
            r0 = 3
            java.lang.Object[] r13 = new java.lang.Object[r0]
            r13[r4] = r5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r13[r7] = r0
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r13[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r12, r13)
            if (r0 != 0) goto L7b
            com.bytedance.helios.statichook.api.HeliosApiHook r8 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r8.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r15 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;II)I"
            r15.<init>(r4, r0)
            r6 = -1532601670(0xffffffffa4a65aba, float:-7.214472E-17)
            java.lang.String r1 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r15.proxyCallerToken = r0
            r15.setHashTokenValue(r6)
            r15.psm = r4
            r9 = 102607(0x190cf, float:1.43783E-40)
            java.lang.String r10 = "android/content/Context"
            java.lang.String r11 = "checkPermission"
            java.lang.String r14 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r8.preInvoke(r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L78:
            if (r0 != 0) goto L80
            return r7
        L7b:
            int r0 = r12.checkPermission(r5, r3, r2)
            goto L78
        L80:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461050Hvo.LIZJ(android.content.Context):boolean");
    }

    public static String LIZIZ(Context context, String str) throws IOException {
        String str2;
        boolean z;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        strLIZ = null;
        String strLIZ = null;
        FileInputStream fileInputStream3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C461510HwY.LIZIZ("DataUnionFileUtils", "readFile(); sdk >= Q return");
            return null;
        }
        try {
            if (!LIZJ(context) || !"mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), LIZ(str));
                if (file.exists() && file.canRead()) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        strLIZ = C461020Hvl.LIZ(bArr);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        C461510HwY.LIZIZ("DataUnionFileUtils", O.C("readFile(); text = ", strLIZ));
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = strLIZ;
                        fileInputStream2 = fileInputStream;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "getUnionValue", "java/lang/Throwable", ProfileManager.VERSION);
                            C461510HwY.LIZ("DataUnionFileUtils", th.getMessage());
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    return str2;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "getUnionValue", "java/io/IOException", ProfileManager.VERSION);
                                    C461510HwY.LIZ("DataUnionFileUtils", e.getMessage());
                                }
                            }
                            return str2;
                        } catch (Throwable th3) {
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    throw th3;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "getUnionValue", "java/io/IOException", ProfileManager.VERSION);
                                    C461510HwY.LIZ("DataUnionFileUtils", e2.getMessage());
                                    throw th3;
                                }
                            }
                            throw th3;
                        }
                    }
                } else {
                    fileInputStream = null;
                }
                if (TextUtils.isEmpty(strLIZ)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                str2 = strLIZ;
                fileInputStream3 = fileInputStream;
            } else {
                str2 = null;
            }
            if (fileInputStream3 != null) {
                try {
                    fileInputStream3.close();
                    return str2;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "getUnionValue", "java/io/IOException", ProfileManager.VERSION);
                    C461510HwY.LIZ("DataUnionFileUtils", e3.getMessage());
                    return str2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            str2 = null;
        }
        return str2;
    }

    public static void LIZLLL(Context context, String str, String str2) throws IOException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (Build.VERSION.SDK_INT >= 29) {
                C461510HwY.LIZIZ("DataUnionFileUtils", "writeFile() sdk >= Q; return ");
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (LIZJ(context) && "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory() + LIZ(str));
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                byte[] bArrLIZIZ = C461020Hvl.LIZIZ(str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArrLIZIZ);
                    C461510HwY.LIZIZ("DataUnionFileUtils", "writeFile(); write finish; fileDir = " + parentFile);
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "setUnionValue", "java/lang/Throwable", ProfileManager.VERSION);
                        C461510HwY.LIZ("DataUnionFileUtils", th.getMessage());
                        if (fileOutputStream == null) {
                            return;
                        }
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                                throw th3;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "setUnionValue", "java/io/IOException", ProfileManager.VERSION);
                                C461510HwY.LIZIZ("DataUnionFileUtils", e.getMessage());
                                throw th3;
                            }
                        }
                        throw th3;
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.tokenunion.dataunion.ut.DataUnionFileUtils", "setUnionValue", "java/io/IOException", ProfileManager.VERSION);
                    C461510HwY.LIZIZ("DataUnionFileUtils", e2.getMessage());
                }
            }
        }
    }
}
