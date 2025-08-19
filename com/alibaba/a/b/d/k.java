package com.alibaba.a.b.d;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes3.dex */
public class k {
    public static File a;
    public static FileChannel b;
    public static FileLock c;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0016 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void a() {
        /*
            java.lang.Class<com.alibaba.a.b.d.k> r2 = com.alibaba.a.b.d.k.class
            monitor-enter(r2)
            java.nio.channels.FileLock r0 = com.alibaba.a.b.d.k.c     // Catch: java.lang.Throwable -> L22
            r1 = 0
            if (r0 == 0) goto L12
            r0.release()     // Catch: java.lang.Throwable -> Lc java.io.IOException -> L10
            goto L10
        Lc:
            r0 = move-exception
            com.alibaba.a.b.d.k.c = r1     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L10:
            com.alibaba.a.b.d.k.c = r1     // Catch: java.lang.Throwable -> L22
        L12:
            java.nio.channels.FileChannel r0 = com.alibaba.a.b.d.k.b     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L20
            r0.close()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1e
            goto L1e
        L1a:
            r0 = move-exception
            com.alibaba.a.b.d.k.b = r1     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L1e:
            com.alibaba.a.b.d.k.b = r1     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r2)
            return
        L22:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.d.k.a():void");
    }

    public static synchronized boolean a(Context context) {
        if (a == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context));
            sb.append(File.separator);
            sb.append("ap.Lock");
            a = new File(StringBuilderCache.release(sb));
        }
        boolean zExists = a.exists();
        if (!zExists) {
            try {
                zExists = a.createNewFile();
            } catch (IOException unused) {
            }
        }
        if (!zExists) {
            return true;
        }
        if (b == null) {
            try {
                b = new RandomAccessFile(a, "rw").getChannel();
            } catch (Exception unused2) {
                return false;
            }
        }
        try {
            FileLock fileLockTryLock = b.tryLock();
            if (fileLockTryLock != null) {
                c = fileLockTryLock;
                return true;
            }
        } catch (Throwable unused3) {
        }
        return false;
    }
}
