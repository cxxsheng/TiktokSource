package com.alibaba.wireless.security.framework;

import O.O;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.framework.utils.f;
import com.alibaba.wireless.security.open.SecException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes41.dex */
public class d implements ISGPluginManager {
    public static String o;
    public Context c;
    public static String[] n = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};
    public static volatile boolean p = true;
    public final HashMap<String, c> d = new HashMap<>();
    public HashMap<Class, Object> a = new HashMap<>();
    public IRouterComponent e = null;
    public com.alibaba.wireless.security.framework.utils.c b = null;
    public boolean f = true;
    public String g = null;
    public String h = null;
    public b i = null;
    public boolean j = false;
    public File k = null;
    public File l = null;

    /* renamed from: m, reason: collision with root package name */
    public File f5134m = null;

    public static class a {
        public File a;
        public File b;
        public File c;
        public boolean d;

        public a(File file, File file2, File file3, boolean z) {
            this.a = file;
            this.b = file2;
            this.c = file3;
            this.d = z;
        }
    }

    private int a(String str, String str2) throws NumberFormatException {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        for (int i = 0; i < length; i++) {
            int i2 = Integer.parseInt(strArrSplit[i]);
            int i3 = Integer.parseInt(strArrSplit2[i]);
            if (i2 > i3) {
                return 1;
            }
            if (i2 < i3) {
                return -1;
            }
        }
        return 0;
    }

    private PackageInfo a(String str, a aVar, String str2) throws SecException {
        PackageInfo packageArchiveInfo;
        try {
            packageArchiveInfo = this.c.getPackageManager().getPackageArchiveInfo(aVar.a.getAbsolutePath(), 133);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(th);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aVar.a.getAbsolutePath());
            sb2.append("");
            String strC = c(StringBuilderCache.release(sb2));
            File file = aVar.c;
            a(100043, 199, "getPackageArchiveInfo failed", strRelease, strC, file != null ? c(file.getAbsolutePath()) : "", str2);
            if (aVar.a.exists() && !b(aVar.a)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(aVar.a);
            }
            packageArchiveInfo = null;
        }
        if (packageArchiveInfo != null) {
            return packageArchiveInfo;
        }
        String str3 = str + "[" + str2 + "]";
        String strC2 = c(aVar.a.getAbsolutePath());
        File file2 = aVar.c;
        a(100043, 199, "packageInfo == null", str3, strC2, file2 != null ? c(file2.getAbsolutePath()) : "", c());
        throw new SecException(199);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00f0 A[Catch: all -> 0x056d, TRY_ENTER, TryCatch #9 {all -> 0x056d, blocks: (B:3:0x004a, B:6:0x0060, B:8:0x0068, B:10:0x00c4, B:16:0x0102, B:20:0x0113, B:22:0x011b, B:23:0x012c, B:25:0x0130, B:26:0x0144, B:27:0x015a, B:28:0x015b, B:29:0x0170, B:30:0x0173, B:33:0x017b, B:35:0x01c2, B:37:0x01cf, B:38:0x01e0, B:40:0x01e4, B:41:0x01f8, B:42:0x020b, B:43:0x020c, B:46:0x0227, B:48:0x0234, B:49:0x0245, B:51:0x0249, B:52:0x025d, B:53:0x0270, B:54:0x0271, B:55:0x0286, B:57:0x02b2, B:59:0x02d9, B:60:0x02ea, B:62:0x02ee, B:63:0x0302, B:64:0x0315, B:65:0x0316, B:66:0x032b, B:67:0x0333, B:68:0x0342, B:70:0x0351, B:72:0x0357, B:73:0x0359, B:75:0x035d, B:77:0x0363, B:78:0x0365, B:80:0x036d, B:81:0x036f, B:83:0x0377, B:84:0x0379, B:86:0x037d, B:92:0x03a1, B:93:0x03d1, B:95:0x03d7, B:97:0x03dd, B:91:0x038e, B:136:0x0508, B:107:0x040e, B:109:0x0432, B:111:0x0443, B:112:0x0454, B:114:0x0458, B:115:0x046c, B:123:0x04a6, B:125:0x04aa, B:132:0x0504, B:127:0x04b1, B:129:0x04b5, B:130:0x04ba, B:116:0x047f, B:131:0x04bb, B:141:0x0518, B:143:0x0520, B:144:0x0531, B:146:0x0535, B:147:0x0549, B:148:0x0557, B:149:0x0558, B:15:0x00f0, B:9:0x008f, B:117:0x0494, B:119:0x0498, B:120:0x049d, B:122:0x04a3), top: B:166:0x004a, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.alibaba.wireless.security.framework.c a(java.lang.String r39, com.alibaba.wireless.security.framework.d.a r40, android.content.Context r41, java.lang.String r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(java.lang.String, com.alibaba.wireless.security.framework.d$a, android.content.Context, java.lang.String):com.alibaba.wireless.security.framework.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.io.File a(android.content.Context r15) throws com.alibaba.wireless.security.open.SecException {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(android.content.Context):java.io.File");
    }

    private File a(Context context, b bVar) {
        if (!f.a(context) && bVar != null && bVar.b() != 0 && bVar.c() != null && bVar.c().length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.k.getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("libs");
            sb.append(str);
            sb.append(bVar.b());
            sb.append(str);
            sb.append(bVar.c());
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    private File a(String str) {
        if (this.g != null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sg");
        sb.append(str);
        String strA = f.a(d.class.getClassLoader(), StringBuilderCache.release(sb));
        if (strA == null || strA.length() <= 0) {
            return null;
        }
        return new File(strA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        com.alibaba.wireless.security.framework.d.o = r3;
        r9 = a(r19, r20, r2, r1);
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0072: MOVE (r9 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0072 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.io.File a(java.lang.String r19, java.io.File r20) throws java.lang.Throwable {
        /*
            r18 = this;
            r9 = 0
            r10 = r18
            android.content.Context r0 = r10.c     // Catch: java.lang.Exception -> Lc
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()     // Catch: java.lang.Exception -> Lc
            java.lang.String r5 = r0.sourceDir     // Catch: java.lang.Exception -> Lc
            goto Ld
        Lc:
            r5 = r9
        Ld:
            if (r5 != 0) goto L10
            return r9
        L10:
            java.lang.String r1 = "libsg"
            java.lang.String r0 = ".so"
            r14 = r19
            java.lang.String r8 = O.O.C(r1, r14, r0)
            java.lang.String r0 = "Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed"
            com.alibaba.wireless.security.framework.utils.a.b(r0)     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L74
            java.util.zip.ZipFile r2 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L74
            r2.<init>(r5)     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L74
            java.lang.String[] r7 = com.alibaba.wireless.security.framework.d.n     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            int r6 = r7.length     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            r4 = 0
        L28:
            if (r4 >= r6) goto L4b
            r3 = r7[r4]     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            java.lang.String r1 = "lib"
            java.lang.String r0 = java.io.File.separator     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            java.lang.String r1 = O.O.C(r1, r0, r3, r0, r8)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            java.util.zip.ZipEntry r0 = r2.getEntry(r1)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            if (r0 == 0) goto L48
            com.alibaba.wireless.security.framework.d.o = r3     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            r0 = r20
            java.io.File r9 = r10.a(r14, r0, r2, r1)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> L71
            goto L4b
        L48:
            int r4 = r4 + 1
            goto L28
        L4b:
            r2.close()     // Catch: java.lang.Exception -> L4e
        L4e:
            return r9
        L4f:
            r1 = move-exception
            goto L53
        L51:
            r1 = move-exception
            r2 = r9
        L53:
            java.lang.String r0 = "getPluginFile throws exception"
            com.alibaba.wireless.security.framework.utils.a.a(r0, r1)     // Catch: java.lang.Throwable -> L71
            r11 = 100047(0x186cf, float:1.40196E-40)
            r12 = 3
            java.lang.String r13 = r1.toString()     // Catch: java.lang.Throwable -> L71
            java.lang.String r15 = r10.c(r5)     // Catch: java.lang.Throwable -> L71
            java.lang.String r16 = ""
            java.lang.String r17 = ""
            r10.a(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L71
            if (r2 == 0) goto L70
            r2.close()     // Catch: java.lang.Exception -> L70
        L70:
            return r9
        L71:
            r0 = move-exception
            r9 = r2
            goto L75
        L74:
            r0 = move-exception
        L75:
            if (r9 == 0) goto L7a
            r9.close()     // Catch: java.lang.Exception -> L7a
        L7a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(java.lang.String, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.io.File a(java.lang.String r13, java.io.File r14, java.lang.String r15, java.lang.String r16) throws java.lang.Throwable {
        /*
            r12 = this;
            r3 = 0
            if (r15 == 0) goto L44
            r1 = r16
            if (r1 == 0) goto L44
            r8 = r13
            r4 = r12
            java.lang.String r0 = "Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed"
            com.alibaba.wireless.security.framework.utils.a.b(r0)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1c
            java.util.zip.ZipFile r2 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1c
            r2.<init>(r15)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1c
            java.io.File r3 = r4.a(r8, r14, r2, r1)     // Catch: java.io.IOException -> L18 java.lang.Throwable -> L3c
            goto L38
        L18:
            r1 = move-exception
            goto L1e
        L1a:
            r0 = move-exception
            goto L3e
        L1c:
            r1 = move-exception
            r2 = r3
        L1e:
            java.lang.String r0 = "getPluginFile throws exception"
            com.alibaba.wireless.security.framework.utils.a.a(r0, r1)     // Catch: java.lang.Throwable -> L3c
            r5 = 100047(0x186cf, float:1.40196E-40)
            r6 = 3
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = r4.c(r15)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r4.a(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3b
        L38:
            r2.close()     // Catch: java.lang.Exception -> L3b
        L3b:
            return r3
        L3c:
            r0 = move-exception
            r3 = r2
        L3e:
            if (r3 == 0) goto L43
            r3.close()     // Catch: java.lang.Exception -> L43
        L43:
            throw r0
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(java.lang.String, java.io.File, java.lang.String, java.lang.String):java.io.File");
    }

    private File a(String str, File file, ZipFile zipFile, String str2) {
        ZipEntry entry;
        if (zipFile == null || str2 == null || (entry = zipFile.getEntry(str2)) == null || !com.alibaba.wireless.security.framework.utils.b.a(entry.getName())) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Plugin existed  in ");
        sb.append(entry.getName());
        com.alibaba.wireless.security.framework.utils.a.b(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("libsg");
        sb2.append(str);
        sb2.append("_inner");
        sb2.append(entry.getTime());
        sb2.append(".zip");
        File file2 = new File(file, StringBuilderCache.release(sb2));
        if ((file2.exists() && file2.length() == entry.getSize()) || f.a(zipFile, entry, file2)) {
            com.alibaba.wireless.security.framework.utils.a.b("Extract success");
            return file2;
        }
        com.alibaba.wireless.security.framework.utils.a.b("Extract failed!!");
        return null;
    }

    private Class<?> a(ClassLoader classLoader, String str) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, true, classLoader);
        } catch (Throwable th) {
            a(100042, 199, "Class.forName failed", "" + th, str, classLoader.toString(), "");
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        com.alibaba.wireless.security.framework.utils.a.b("    loadClassFromClassLoader( " + str + " ) used time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
    }

    private String a(Class<?> cls) {
        InterfacePluginInfo interfacePluginInfo = (InterfacePluginInfo) cls.getAnnotation(InterfacePluginInfo.class);
        if (interfacePluginInfo == null) {
            return null;
        }
        return interfacePluginInfo.pluginName();
    }

    private void a() throws Throwable {
        File fileA = a(this.c);
        this.k = fileA;
        if (fileA != null) {
            Context context = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.k);
            sb.append(File.separator);
            sb.append("lock.lock");
            this.b = new com.alibaba.wireless.security.framework.utils.c(context, StringBuilderCache.release(sb));
            b bVarB = b();
            this.i = bVarB;
            this.f5134m = a(this.c, bVarB);
        }
    }

    private void a(int i, int i2, String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        UserTrackMethodJniBridge.addUtRecord(StringBuilderCache.release(sb), i2, 0, com.alibaba.wireless.security.open.initialize.c.a(), 0L, str, str2, str3, str4, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                a(new File(file, str));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    private void a(final File file, final String str) {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.alibaba.wireless.security.framework.d.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
                File[] fileArrListFiles;
                File[] fileArrListFiles2;
                try {
                    File file2 = file;
                    if (file2 != null && file2.isDirectory() && (fileArrListFiles2 = file.listFiles()) != null && fileArrListFiles2.length > 0) {
                        for (File file3 : fileArrListFiles2) {
                            if (file3.isDirectory() && file3.getName().startsWith("app_") && !file3.getName().equals(str)) {
                                d.this.a(file3);
                            } else if (file3.getName().startsWith("libsg")) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                            }
                        }
                    }
                    if (d.this.c == null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(d.this.c)) == null || !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.isDirectory() || (fileArrListFiles = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.listFiles()) == null || fileArrListFiles.length <= 0) {
                        return;
                    }
                    for (File file4 : fileArrListFiles) {
                        if (file4.getName().startsWith("libsecuritysdk")) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.io.File r26, java.io.File r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(java.io.File, java.io.File):boolean");
    }

    private synchronized boolean a(String str, String str2, File file, String str3, boolean z) {
        com.alibaba.wireless.security.framework.utils.c cVar;
        File file2;
        if (f.a(this.c)) {
            return true;
        }
        if (this.g != null) {
            return true;
        }
        if (file != null) {
            if (new File(file.getParent(), str3).exists()) {
                return true;
            }
            str = file.getAbsolutePath();
        }
        if (!z) {
            this.b.a();
        }
        File file3 = null;
        try {
            try {
                file2 = new File(str2, str3);
            } finally {
                if (!z) {
                    this.b.b();
                }
            }
        } catch (Exception e) {
            e = e;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            file3 = file2;
            a(100039, 107, e.toString(), c(), c(str), file3 != null ? c(file3.getAbsolutePath()) : "", file != null ? c(file.getAbsolutePath()) : "");
            com.alibaba.wireless.security.framework.utils.a.a("", e);
            if (!z) {
                cVar = this.b;
                cVar.b();
            }
            return false;
        }
        if (file2.exists()) {
            return true;
        }
        if (f.a(str, str3, file2)) {
            if (!z) {
                this.b.b();
            }
            return true;
        }
        if (f.a(this.c.getApplicationInfo().sourceDir, str3, file2)) {
            if (!z) {
                this.b.b();
            }
            return true;
        }
        if (!z) {
            cVar = this.b;
            cVar.b();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0158 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r24, java.lang.String r25, boolean r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.a(java.lang.String, java.lang.String, boolean):boolean");
    }

    private b b() throws Throwable {
        b bVarA;
        File file = new File(this.k, "update.config");
        File file2 = new File(this.k, "init.config");
        if (this.j) {
            bVarA = b.a(file);
            if (bVarA == null) {
                return b.a(file2);
            }
            try {
                this.b.a();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                file.renameTo(file2);
            } finally {
            }
        } else {
            try {
                this.b.a();
                bVarA = b.a(file2);
            } finally {
            }
        }
        return bVarA;
    }

    private File b(String str) {
        String str2 = this.g;
        if (str2 == null) {
            try {
                str2 = this.c.getApplicationInfo().nativeLibraryDir;
            } catch (Exception unused) {
            }
        }
        if (str2 == null || str2.length() <= 0) {
            return null;
        }
        new StringBuilder();
        File file = new File(O.C(str2, File.separator, "libsg", str, ".so"));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    private ClassLoader b(String str, String str2, boolean z) throws IOException {
        if (!z) {
            try {
                this.b.a();
            } finally {
                if (!z) {
                    this.b.b();
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c.getApplicationInfo().nativeLibraryDir);
        String str3 = File.pathSeparator;
        sb.append(str3);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.g != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str3);
            sb2.append(this.g);
            strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("add path to native classloader ");
            sb3.append(strRelease);
            com.alibaba.wireless.security.framework.utils.a.b(StringBuilderCache.release(sb3));
        }
        if (o != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(str3);
            sb4.append(this.c.getApplicationInfo().sourceDir);
            sb4.append("!/lib/");
            sb4.append(o);
            strRelease = StringBuilderCache.release(sb4);
        }
        return !"6.0.1".equalsIgnoreCase(Build.VERSION.RELEASE) ? new PathClassLoader(str, strRelease, d.class.getClassLoader()) : new DexClassLoader(str, str2, strRelease, d.class.getClassLoader());
    }

    private boolean b(File file) {
        try {
            if (file.getParentFile().getCanonicalPath().equals(file.getCanonicalFile().getParentFile().getCanonicalPath())) {
                if (file.getName().equals(file.getCanonicalFile().getName())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            com.alibaba.wireless.security.framework.utils.a.a("", e);
            a(100047, 0, e.toString(), file.getAbsolutePath(), "", "", "");
            return false;
        }
    }

    private boolean b(File file, File file2) {
        boolean z = false;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.system.Os").getDeclaredMethod("symlink", String.class, String.class), null, new Object[]{file.getAbsolutePath(), file2.getAbsolutePath()});
            z = true;
            return true;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create symbolic link( ");
            sb.append(file2.getAbsolutePath());
            sb.append(" -> ");
            sb.append(file.getAbsolutePath());
            sb.append(" ) failed");
            com.alibaba.wireless.security.framework.utils.a.a(StringBuilderCache.release(sb), e);
            String string = e.toString();
            String absolutePath = file.getAbsolutePath();
            String absolutePath2 = file2.getAbsolutePath();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(Build.VERSION.SDK_INT);
            a(100047, 1, string, absolutePath, absolutePath2, StringBuilderCache.release(sb2), "");
            return z;
        }
    }

    private boolean b(String str, String str2) throws SecException {
        for (Map.Entry<String, c> entry : this.d.entrySet()) {
            String key = entry.getKey();
            c value = entry.getValue();
            String strA = value.a("reversedependencies");
            if (strA != null) {
                String[] strArrSplit = strA.split(";");
                for (int i = 0; i < strArrSplit.length; i++) {
                    String strTrim = strArrSplit[i].trim();
                    if (strTrim.length() != 0) {
                        String[] strArrSplit2 = strTrim.split(Constants.COLON_SEPARATOR);
                        if (strArrSplit2.length != 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append("(");
                            sb.append(str2);
                            sb.append(")");
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(key);
                            sb2.append("(");
                            sb2.append(value.getVersion());
                            sb2.append(")");
                            a(100041, 199, "nameVersionPair.length != 2", strRelease, StringBuilderCache.release(sb2), c(value.getPluginPath()), strA);
                            throw new SecException(199);
                        }
                        if (strArrSplit2[0].equalsIgnoreCase(str) && a(str2, strArrSplit2[1]) < 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("plugin ");
                            sb3.append(str);
                            sb3.append("(");
                            sb3.append(str2);
                            sb3.append(") is not meet the reverse dependency of ");
                            sb3.append(key);
                            sb3.append("(");
                            sb3.append(value.getVersion());
                            sb3.append("): ");
                            sb3.append(strArrSplit2[0]);
                            sb3.append("(");
                            sb3.append(strArrSplit2[1]);
                            sb3.append(")");
                            String strRelease2 = StringBuilderCache.release(sb3);
                            String string = d.class.getClassLoader().toString();
                            String strC = c(value.getPluginPath());
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("");
                            sb4.append(i);
                            a(100041, 117, strRelease2, string, strC, strA, StringBuilderCache.release(sb4));
                            throw new SecException(strRelease2, 117);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[Catch: all -> 0x0178, PHI: r7
      0x0060: PHI (r7v7 java.io.File) = (r7v2 java.io.File), (r7v3 java.io.File) binds: [B:12:0x0040, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0178, blocks: (B:23:0x0060, B:25:0x0066, B:27:0x006c, B:29:0x007a, B:31:0x00a3, B:34:0x00af, B:37:0x00b7, B:32:0x00aa, B:44:0x00c7, B:46:0x00d1, B:47:0x00d8, B:49:0x00de, B:50:0x00e5, B:52:0x010d, B:54:0x0113, B:56:0x0119, B:57:0x011f, B:59:0x0128, B:60:0x012e, B:62:0x0156, B:67:0x0169, B:64:0x0162, B:20:0x0054), top: B:76:0x0054 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.alibaba.wireless.security.framework.d.a c(java.lang.String r15, java.lang.String r16, boolean r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.d.c(java.lang.String, java.lang.String, boolean):com.alibaba.wireless.security.framework.d$a");
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        File file = this.k;
        if (file != null && file.exists() && file.isDirectory()) {
            try {
                sb.append("[");
                File[] fileArrListFiles = file.listFiles();
                for (int i = 0; fileArrListFiles != null && i < fileArrListFiles.length; i++) {
                    File file2 = fileArrListFiles[i];
                    if (file2.getName().startsWith("libsg") && (file2.getName().endsWith("zip") || file2.getName().endsWith(".so"))) {
                        sb.append(file2.getName());
                        sb.append("(");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(b(file2));
                        sb2.append(" , ");
                        sb.append(StringBuilderCache.release(sb2));
                        sb.append(file2.length());
                        sb.append(") , ");
                    }
                }
                sb.append("]");
            } catch (Throwable unused) {
            }
        } else {
            sb.append("not exists!");
        }
        return sb.toString();
    }

    private String c(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (b(file)) {
            sb.append("->");
            try {
                sb.append(file.getCanonicalPath());
            } catch (Exception unused) {
            }
        }
        sb.append('[');
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exists:");
        sb2.append(file.exists());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("size:");
        sb3.append(file.length());
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("canRead:");
        sb4.append(file.canRead());
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("canWrite:");
        sb5.append(file.canWrite());
        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("totalSpace:");
        sb6.append(file.getTotalSpace());
        sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("freeSpace:");
        sb7.append(file.getFreeSpace());
        sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(StringBuilderCache.release(sb7));
        sb.append(']');
        return sb.toString();
    }

    private boolean c(File file) {
        if (file == null) {
            return false;
        }
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath == null || absolutePath.length() <= 0) {
                return false;
            }
            if (f.a(this.c)) {
                return true;
            }
            return !absolutePath.startsWith("/system/");
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean c(File file, File file2) {
        try {
            return file.getCanonicalPath().equals(file2.getCanonicalPath());
        } catch (Exception e) {
            com.alibaba.wireless.security.framework.utils.a.a("", e);
            a(100046, 0, e.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), "", "");
            return false;
        }
    }

    private synchronized ISGPluginInfo d(String str, String str2, boolean z) {
        File file;
        StringBuilder sb;
        String strA = com.alibaba.wireless.security.framework.utils.a.a();
        long jB = com.alibaba.wireless.security.framework.utils.a.b();
        c cVar = this.d.get(str);
        if (cVar != null) {
            return cVar;
        }
        File file2 = this.k;
        if (file2 == null || !file2.exists()) {
            a();
        }
        a aVarC = c(str, str2, z);
        if (aVarC == null || (file = aVarC.a) == null || !file.exists()) {
            if (!z) {
                return null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin ");
            sb2.append(str);
            sb2.append(" not existed");
            String strRelease = StringBuilderCache.release(sb2);
            if (str2.length() != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(", depended by ");
                sb3.append(str2);
                strRelease = StringBuilderCache.release(sb3);
            }
            a(100044, 110, "", str, str2, "", "");
            throw new SecException(strRelease, 110);
        }
        com.alibaba.wireless.security.framework.utils.a.a(str, strA, "getPluginFile", jB);
        long jB2 = com.alibaba.wireless.security.framework.utils.a.b();
        c cVarA = a(str, aVarC, this.c, str2);
        if (cVarA == null) {
            if (aVarC.c != null) {
                sb = StringBuilderCache.get();
                sb.append("src:");
                sb.append(c(aVarC.c.getAbsolutePath()));
            } else {
                sb = StringBuilderCache.get();
                sb.append("zipfile:");
                sb.append(c(aVarC.a.getAbsolutePath()));
            }
            a(100044, 110, "", str, str2, StringBuilderCache.release(sb), "");
            throw new SecException(str, 111);
        }
        com.alibaba.wireless.security.framework.utils.a.a(str, strA, "loadApk", jB2);
        this.d.put(str, cVarA);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("(");
        sb4.append(cVarA.getVersion());
        sb4.append(")");
        final String strRelease2 = StringBuilderCache.release(sb4);
        final String strA2 = cVarA.a("weakdependencies");
        if (str2.length() != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str2);
            sb5.append("->");
            sb5.append(strRelease2);
            strRelease2 = StringBuilderCache.release(sb5);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null || looperMyLooper == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            com.alibaba.wireless.security.framework.utils.a.a("looper of current thread is null, try to create a new thread with a looper");
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SGBackgroud");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            looperMyLooper = pthreadHandlerThreadV2.getLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "d_d");
        transmitHandler.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.framework.d.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                try {
                    d.this.a(strA2, strRelease2, true);
                } catch (SecException e) {
                    com.alibaba.wireless.security.framework.utils.a.a("load weak dependency", e);
                }
            }
        }, 60000L);
        return cVarA;
    }

    private File d(File file) {
        if (file.exists() && file.isDirectory() && this.j) {
            File file2 = new File(file, "main");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file2.exists()) {
                return file2;
            }
        }
        return file;
    }

    public void a(Context context, String str, String str2, boolean z, Object... objArr) throws Throwable {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.c = context;
        this.h = str;
        this.j = f.c(context);
        this.f = z;
        UserTrackMethodJniBridge.init(this.c);
        if (str2 != null && !str2.isEmpty()) {
            this.g = str2;
        }
        try {
            a();
        } catch (SecException unused) {
        }
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public synchronized <T> T getInterface(Class<T> cls) {
        String strA;
        Object obj = this.a.get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        b bVar = this.i;
        if (bVar != null) {
            strA = bVar.d();
            if (strA == null || strA.length() == 0) {
                strA = this.i.a(cls.getName());
            }
        } else {
            strA = null;
        }
        if (strA == null || strA.length() == 0) {
            strA = a((Class<?>) cls);
        }
        if (strA == null || strA.length() == 0) {
            throw new SecException(150);
        }
        ISGPluginInfo pluginInfo = getPluginInfo(strA);
        if (pluginInfo == null) {
            throw new SecException(110);
        }
        Object obj2 = pluginInfo.getSGPluginEntry().getInterface(cls);
        if (obj2 != null) {
            this.a.put(cls, obj2);
            return cls.cast(obj2);
        }
        String name = cls.getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strA);
        sb.append("(");
        sb.append(pluginInfo.getVersion());
        sb.append(")");
        a(100045, 112, "", name, StringBuilderCache.release(sb), c(pluginInfo.getPluginPath()), "");
        throw new SecException(112);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public String getMainPluginName() {
        return "main";
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public ISGPluginInfo getPluginInfo(String str) {
        return d(str, "", true);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public IRouterComponent getRouter() {
        return this.e;
    }
}
