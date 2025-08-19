package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.eb;
import com.amap.api.mapcore2d.ee;
import com.amap.api.mapcore2d.eg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dalvik.system.DexFile;
import java.io.File;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* loaded from: classes41.dex */
public class ek extends ei {
    public PublicKey i;

    private void a(dt dtVar, File file) {
        ee eeVarA = eb.a.a(dtVar, file.getName());
        if (eeVarA != null) {
            this.f = eeVarA.e();
        }
    }

    private void c() {
        if (this.i != null) {
            return;
        }
        this.i = eh.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x002a A[Catch: all -> 0x0071, ClassNotFoundException -> 0x007f, TRY_ENTER, TryCatch #2 {all -> 0x0071, blocks: (B:3:0x0001, B:26:0x002a, B:28:0x002e, B:29:0x0039, B:32:0x0040, B:46:0x005c, B:47:0x0061, B:43:0x0052, B:50:0x0064, B:51:0x0065, B:52:0x006a, B:22:0x001e, B:53:0x006b, B:54:0x0070), top: B:63:0x0001, outer: #0 }] */
    @Override // java.lang.ClassLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Class<?> findClass(java.lang.String r7) {
        /*
            r6 = this;
            r3 = 0
            dalvik.system.DexFile r0 = r6.c     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            if (r0 == 0) goto L6b
            r5 = 0
            java.util.Map<java.lang.String, java.lang.Class<?>> r1 = r6.b     // Catch: java.lang.Throwable -> L1c
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L1c
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r6.b     // Catch: java.lang.Throwable -> L13
            java.lang.Object r4 = r0.get(r7)     // Catch: java.lang.Throwable -> L13
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            goto L25
        L13:
            r0 = move-exception
            r4 = r5
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L15
        L19:
            throw r0     // Catch: java.lang.Throwable -> L1a
        L1a:
            r2 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            r4 = r5
        L1e:
            java.lang.String r1 = "dLoader"
            java.lang.String r0 = "findCl"
            com.amap.api.mapcore2d.eh.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L25:
            if (r4 == 0) goto L2a
            r6.h = r3
            return r4
        L2a:
            boolean r0 = r6.g     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            if (r0 != 0) goto L65
            r0 = 1
            r6.h = r0     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            dalvik.system.DexFile r0 = r6.c     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            java.lang.Class r4 = r0.loadClass(r7, r6)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            dalvik.system.DexFile r1 = r6.c     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            dalvik.system.DexFile r0 = r6.c     // Catch: java.lang.Throwable -> L62
            r0.notify()     // Catch: java.lang.Throwable -> L62
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L62
            r6.h = r3     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            if (r4 == 0) goto L5c
            java.util.Map<java.lang.String, java.lang.Class<?>> r1 = r6.b     // Catch: java.lang.Throwable -> L51
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L51
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r6.b     // Catch: java.lang.Throwable -> L4e
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4e
            goto L59
        L4e:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4e
            throw r0     // Catch: java.lang.Throwable -> L51
        L51:
            r2 = move-exception
            java.lang.String r1 = "dLoader"
            java.lang.String r0 = "findCl"
            com.amap.api.mapcore2d.eh.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L59:
            r6.h = r3
            return r4
        L5c:
            java.lang.ClassNotFoundException r0 = new java.lang.ClassNotFoundException     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            throw r0     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L62:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L62
            throw r0     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L65:
            java.lang.ClassNotFoundException r0 = new java.lang.ClassNotFoundException     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            throw r0     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L6b:
            java.lang.ClassNotFoundException r0 = new java.lang.ClassNotFoundException     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
            throw r0     // Catch: java.lang.Throwable -> L71 java.lang.ClassNotFoundException -> L7f
        L71:
            r2 = move-exception
            java.lang.String r1 = "dLoader"
            java.lang.String r0 = "findCl"
            com.amap.api.mapcore2d.eh.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L81
            java.lang.ClassNotFoundException r0 = new java.lang.ClassNotFoundException     // Catch: java.lang.Throwable -> L81
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L81
            throw r0     // Catch: java.lang.Throwable -> L81
        L7f:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L81
        L81:
            r0 = move-exception
            r6.h = r3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.ek.findClass(java.lang.String):java.lang.Class");
    }

    private boolean a(File file) {
        JarFile jarFile = null;
        try {
            c();
            JarFile jarFile2 = new JarFile(file);
            try {
                JarEntry jarEntry = jarFile2.getJarEntry("classes.dex");
                if (jarEntry == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused) {
                    }
                    return false;
                }
                a(jarFile2, jarEntry);
                Certificate[] certificates = jarEntry.getCertificates();
                if (certificates == null) {
                    try {
                        jarFile2.close();
                    } catch (Throwable unused2) {
                    }
                    return false;
                }
                boolean zA = a(file, certificates);
                try {
                    jarFile2.close();
                } catch (Throwable unused3) {
                }
                return zA;
            } catch (Throwable th) {
                th = th;
                jarFile = jarFile2;
                try {
                    eh.a(th, "DyLoader", "verify");
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void b(String str, String str2) throws Exception {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
        } else {
            throw new Exception("dexPath or dexOutputDir is null.");
        }
    }

    private void a(JarFile jarFile, JarEntry jarEntry) {
        InputStream inputStream;
        try {
            try {
                inputStream = jarFile.getInputStream(jarEntry);
                try {
                    do {
                    } while (inputStream.read(new byte[8192]) > 0);
                    eh.a(inputStream);
                } catch (Throwable th) {
                    th = th;
                    try {
                        eh.a(th, "DyLoader", "loadJa");
                        eh.a(inputStream);
                    } catch (Throwable th2) {
                        try {
                            eh.a(inputStream);
                            throw th2;
                        } finally {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
            } catch (Throwable th3) {
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    private void b(dt dtVar, File file) {
        this.d = false;
        eb.a(this.a, dtVar, file.getName());
        String strA = eb.a(this.a, dtVar, this.e);
        if (!TextUtils.isEmpty(strA)) {
            this.f = strA;
            eb.a(this.a, this.e);
        }
    }

    public void a(String str, String str2) {
        eg.a aVar = null;
        try {
            if (this.c != null) {
                return;
            }
            eg.a aVarA = eg.b().a(this.e);
            if (aVarA != null) {
                aVarA.a = true;
            }
            b();
            if (!aVarA.b) {
                this.c = DexFile.loadDex(str, str2, 0);
                try {
                    aVarA.a = false;
                    synchronized (aVarA) {
                        aVarA.notify();
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            throw new Exception("file is downloading");
        } catch (Throwable th) {
            try {
                eh.a(th, "dLoader", "loadFile");
                throw new Exception("load file fail");
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        aVar.a = false;
                        synchronized (aVar) {
                            aVar.notify();
                            throw th2;
                        }
                    } catch (Throwable unused2) {
                        throw th2;
                    }
                }
                throw th2;
            }
        }
    }

    private boolean a(File file, Certificate[] certificateArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        int length;
        try {
            if (certificateArr.length > 0 && (length = certificateArr.length - 1) >= 0) {
                certificateArr[length].verify(this.i);
                return true;
            }
            return false;
        } catch (Exception e) {
            eh.a(e, "DyLoader", "check");
            return false;
        }
    }

    private boolean a(dt dtVar, da daVar, String str) {
        if (a(new File(str))) {
            return eh.a(dtVar, eb.a(this.a, daVar.a(), daVar.b()), str, daVar);
        }
        return false;
    }

    private void b(final Context context, final String str, final String str2) {
        try {
            eg.b().a().submit(new Runnable() { // from class: com.amap.api.mapcore2d.ek.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ek.this.a(context, str, str2);
                    } catch (Throwable th) {
                        eh.a(th, "dLoader", "run()");
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public ek(Context context, da daVar, boolean z) throws Exception {
        super(context, daVar, z);
        String strB = eb.b(context, daVar.a(), daVar.b());
        String strA = eb.a(context);
        b(strB, strA);
        File file = new File(strB);
        if (!eg.b().a(this.e).b) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strA);
                sb.append(File.separator);
                sb.append(eb.a(file.getName()));
                a(strB, StringBuilderCache.release(sb));
                b(context, strB, strA);
                return;
            }
            return;
        }
        throw new Exception("file is downloading");
    }

    private boolean a(dt dtVar, String str, String str2) {
        String strA = eb.a(this.a, str);
        if (eh.a(dtVar, str, strA, this.e)) {
            return true;
        }
        if (eb.a.a(dtVar, str) != null) {
            return false;
        }
        if (!TextUtils.isEmpty(this.f)) {
            ee.a aVar = new ee.a(str, cx.a(strA), this.e.a(), this.e.b(), str2);
            aVar.a("useod");
            eb.a.a(dtVar, aVar.a(), ee.b(str));
        }
        return true;
    }

    public void a(Context context, String str, String str2) {
        dt dtVar;
        File file;
        new Date().getTime();
        try {
            dtVar = new dt(context, ed.c());
            file = new File(str);
            a(dtVar, file);
            if (!a(dtVar, this.e, file.getAbsolutePath())) {
                b(dtVar, file);
            }
        } catch (Throwable th) {
            eh.a(th, "dLoader", "verifyD()");
        }
        if (!file.exists()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(File.separator);
        sb.append(eb.a(file.getName()));
        if (new File(StringBuilderCache.release(sb)).exists() && !a(dtVar, eb.a(file.getName()), this.f)) {
            eb.a(this.a, this.e);
        }
        new Date().getTime();
    }
}
