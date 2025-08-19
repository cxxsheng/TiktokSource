package com.amap.api.mapcore2d;

import android.content.Context;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class u {
    public Context a;
    public ba b;
    public String c;
    public final int d = 128;

    private byte[] a(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & ViewCompat.MEASURED_STATE_MASK) >> 24)};
    }

    public void a(ba baVar) {
        this.b = baVar;
    }

    public static void a(final String str) {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.amap.api.mapcore2d.u.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    u.b(str);
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }));
    }

    private void a(byte[] bArr) {
        if (bArr != null && bArr.length == 4) {
            byte b = bArr[0];
            bArr[0] = bArr[3];
            bArr[3] = b;
            byte b2 = bArr[1];
            bArr[1] = bArr[2];
            bArr[2] = b2;
        }
    }

    public static boolean b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return c(str);
        }
        return d(str);
    }

    public static boolean c(String str) {
        File file = new File(str);
        if (file.isFile() && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return true;
        }
        return false;
    }

    private int b(byte[] bArr) {
        return ((bArr[3] << 24) & ViewCompat.MEASURED_STATE_MASK) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280) | ((bArr[2] << 16) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE);
    }

    public static boolean d(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            str = StringBuilderCache.release(sb);
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile()) {
                    if (!c(fileArrListFiles[i].getAbsolutePath())) {
                        return false;
                    }
                } else if (!d(fileArrListFiles[i].getAbsolutePath())) {
                    return false;
                }
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                return true;
            }
        }
        return false;
    }

    public int a(bs bsVar) {
        String[] strArrA;
        int iA;
        try {
            strArrA = a(bsVar, true);
        } catch (Throwable th) {
            cm.a(th, "CachManager", "getTileFromCach");
            return -1;
        }
        if (strArrA == null || strArrA.length != 2 || strArrA[0].equals("") || Arrays.equals(strArrA, new String[strArrA.length])) {
            return -1;
        }
        File file = new File(strArrA[0]);
        if (!file.exists() || (iA = a(bsVar.b, bsVar.c)) < 0) {
            return -1;
        }
        byte[] bArr = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.seek(iA * 4);
            } catch (IOException e) {
                cm.a(e, "CachManager", "getTileFromCach");
            }
            byte[] bArr2 = new byte[4];
            try {
                randomAccessFile.read(bArr2, 0, 4);
            } catch (IOException e2) {
                cm.a(e2, "CachManager", "getTileFromCach");
            }
            a(bArr2);
            int iB = b(bArr2);
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                cm.a(th2, "CachManager", "getTileFromCach");
            }
            if (iB < 0) {
                return -1;
            }
            File file2 = new File(strArrA[1]);
            if (!file2.exists()) {
                return -1;
            }
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "r");
                try {
                    randomAccessFile2.seek(iB);
                } catch (IOException e3) {
                    cm.a(e3, "CachManager", "getTileFromCach");
                }
                try {
                    randomAccessFile2.read(bArr2, 0, 4);
                } catch (IOException e4) {
                    cm.a(e4, "CachManager", "getTileFromCach");
                }
                a(bArr2);
                int iB2 = b(bArr2);
                if (iB2 > 0 && iB2 <= 204800) {
                    try {
                        bArr = new byte[iB2];
                        randomAccessFile2.read(bArr, 0, iB2);
                    } catch (Throwable th3) {
                        cm.a(th3, "CachManager", "getTileFromCach");
                    }
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e5) {
                        cm.a(e5, "CachManager", "getTileFromCach");
                    }
                    if (this.b == null) {
                        return -1;
                    }
                    return this.b.a(bArr, null, true, null, bsVar.c());
                }
                try {
                    randomAccessFile2.close();
                    return -1;
                } catch (IOException e6) {
                    cm.a(e6, "CachManager", "getTileFromCach");
                    return -1;
                }
            } catch (FileNotFoundException e7) {
                cm.a(e7, "CachManager", "getTileFromCach");
                return -1;
            }
            cm.a(th, "CachManager", "getTileFromCach");
            return -1;
        } catch (FileNotFoundException e8) {
            cm.a(e8, "CachManager", "getTileFromCach");
            return -1;
        }
    }

    private int a(int i, int i2) {
        return ((i % 128) * 128) + (i2 % 128);
    }

    private String[] a(bs bsVar, boolean z) {
        int i = (bsVar.b / 128) / 10;
        int i2 = (bsVar.c / 128) / 10;
        String[] strArr = new String[2];
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.c);
            sb.append("/");
            sb.append(bsVar.d);
            sb.append("/");
            sb.append(i);
            sb.append("/");
            sb.append(i2);
            sb.append("/");
            if (!z) {
                File file = new File(sb.toString());
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            sb.append(bsVar.c());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(sb.toString());
            sb2.append(".idx");
            strArr[0] = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(sb.toString());
            sb3.append(".dat");
            strArr[1] = StringBuilderCache.release(sb3);
            return strArr;
        } catch (Throwable th) {
            cm.a(th, "CachManager", "getCachFileName");
            return strArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        if (r1.createNewFile() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a6, code lost:
    
        if (r6.createNewFile() == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bf, code lost:
    
        if (r5.length() == 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a(byte[] r13, com.amap.api.mapcore2d.bs r14) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.u.a(byte[], com.amap.api.mapcore2d.bs):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u(android.content.Context r4, boolean r5, com.amap.api.mapcore2d.an r6) {
        /*
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "/sdcard/Amap/RMap"
            r3.c = r0
            r0 = 128(0x80, float:1.794E-43)
            r3.d = r0
            r3.a = r4
            if (r6 != 0) goto L10
            return
        L10:
            r0 = 1
            if (r5 != r0) goto L29
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r4)
            java.lang.String r0 = r0.getPath()
            r3.c = r0
        L1d:
            com.amap.api.mapcore2d.bg r2 = com.amap.api.mapcore2d.bg.a()
            java.lang.String r1 = "cache_path"
            java.lang.String r0 = r3.c
            r2.b(r1, r0)
            return
        L29:
            java.lang.String r1 = r6.f5169m
            if (r1 == 0) goto L4c
            java.lang.String r0 = ""
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4c
            java.io.File r2 = new java.io.File
            java.lang.String r0 = r6.f5169m
            r2.<init>(r0)
            boolean r1 = r2.exists()
            if (r1 != 0) goto L46
            boolean r1 = r2.mkdirs()
        L46:
            java.lang.String r0 = r6.f5169m
            r3.c = r0
            if (r1 != 0) goto L1d
        L4c:
            android.content.Context r1 = r3.a
            java.lang.String r0 = r3.c
            java.lang.String r0 = a(r1, r0, r6)
            r3.c = r0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.u.<init>(android.content.Context, boolean, com.amap.api.mapcore2d.an):void");
    }

    public static String a(Context context, String str, an anVar) {
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState().equals("mounted")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
        }
        File file = new File(cm.b(context), anVar.b);
        if (!file.exists()) {
            file.mkdir();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.toString());
        sb.append("/");
        return StringBuilderCache.release(sb);
    }
}
