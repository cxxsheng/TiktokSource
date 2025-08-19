package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0HLW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLW extends AbstractC465820I8j {
    public static volatile Pair<byte[], String> LJIIIZ;
    public static volatile Pair<String, byte[]> LJIIJ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public volatile Map<String, String> LJI;
    public final String LJIIIIZZ;
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final String LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();

    @Override // X.AbstractC465820I8j
    public final String[] LJFF() throws IOException {
        String strLJIIJJI = LJIIJJI("sim_serial_number");
        if (TextUtils.isEmpty(strLJIIJJI)) {
            return null;
        }
        return strLJIIJJI.split("\n");
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final String LIZ(String str) {
        return LJIIJJI(str);
    }

    @Override // X.AbstractC465820I8j
    public final void LIZLLL(String[] strArr) throws IOException {
        if (strArr != null) {
            LJIIL("sim_serial_number", TextUtils.join("\n", strArr));
        }
    }

    @Override // X.AbstractC465820I8j
    public final void LJ(List<String> list) throws IOException {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (this.LJI != null) {
                this.LJI.remove(str);
            }
            LJIIL(str, null);
        }
        super.LJ(list);
    }

    public final String LJIIIZ(byte[] bArr) {
        String strLIZIZ;
        if (LJIIIZ != null && Arrays.equals(bArr, (byte[]) LJIIIZ.first)) {
            return (String) LJIIIZ.second;
        }
        if (LJIIJ != null && Arrays.equals(bArr, (byte[]) LJIIJ.second)) {
            return (String) LJIIJ.first;
        }
        try {
            strLIZIZ = C443650HLc.LIZIZ(this.LJ, bArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.ExternalCache", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            strLIZIZ = null;
        }
        if (strLIZIZ != null) {
            LJIIIZ = new Pair<>(bArr, strLIZIZ);
        }
        return strLIZIZ;
    }

    public final byte[] LJIIJ(String str) {
        byte[] bArrLIZJ;
        if (LJIIJ != null && C440250H8a.LJFF(str, (String) LJIIJ.first)) {
            return (byte[]) LJIIJ.second;
        }
        if (LJIIIZ != null && C440250H8a.LJFF(str, (String) LJIIIZ.second)) {
            return (byte[]) LJIIIZ.first;
        }
        try {
            bArrLIZJ = C443650HLc.LIZJ(str, this.LJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.ExternalCache", "enc1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            bArrLIZJ = null;
        }
        if (bArrLIZJ != null) {
            LJIIJ = new Pair<>(str, bArrLIZJ);
        }
        return bArrLIZJ;
    }

    public final String LJIIJJI(String str) throws IOException {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        byte[] bArr;
        int i;
        ConcurrentHashMap concurrentHashMap;
        if (!TextUtils.isEmpty(str) && this.LJI != null) {
            return this.LJI.get(str);
        }
        if (!"mounted".equals(this.LIZIZ)) {
            return null;
        }
        try {
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
            fileLockLock = null;
        }
        if (!new File(this.LJFF).exists()) {
            if (this.LJI == null) {
                this.LJI = new ConcurrentHashMap();
            }
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append("/");
        sb.append(this.LIZLLL);
        File file = new File(StringBuilderCache.release(sb));
        randomAccessFile = new RandomAccessFile(file, "rwd");
        try {
            fileLockLock = randomAccessFile.getChannel().lock();
            try {
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Throwable", ProfileManager.VERSION);
                    if (!(th instanceof IOException)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (this.LJI == null) {
                        this.LJI = new ConcurrentHashMap();
                    }
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                            return null;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (this.LJI == null) {
                        this.LJI = new ConcurrentHashMap();
                    }
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                            throw th3;
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileLockLock = null;
        }
        if (file.isFile() && (i = randomAccessFile.read((bArr = new byte[2049]), 0, 2049)) > 0 && i < 2049) {
            String strLJIIIZ = LJIIIZ(Arrays.copyOf(bArr, i));
            if (TextUtils.isEmpty(strLJIIIZ)) {
                concurrentHashMap = new ConcurrentHashMap();
            } else {
                JSONObject jSONObject = new JSONObject(strLJIIIZ);
                Iterator<String> itKeys = jSONObject.keys();
                concurrentHashMap = new ConcurrentHashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    concurrentHashMap.put(next, (String) jSONObject.get(next));
                }
            }
            this.LJI = concurrentHashMap;
            if (TextUtils.isEmpty(str)) {
                if (this.LJI == null) {
                    this.LJI = new ConcurrentHashMap();
                }
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                try {
                    randomAccessFile.close();
                    return null;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            String str2 = this.LJI.get(str);
            if (this.LJI == null) {
                this.LJI = new ConcurrentHashMap();
            }
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            try {
                randomAccessFile.close();
                return str2;
            } catch (Exception e8) {
                CatcherTrace.reportThrowable(e8, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
                return str2;
            }
        }
        if (this.LJI == null) {
            this.LJI = new ConcurrentHashMap();
        }
        if (fileLockLock != null) {
            try {
                fileLockLock.release();
            } catch (Exception e9) {
                CatcherTrace.reportThrowable(e9, "c.b.bdinstall.sto1.ExternalCache", "getStorageValue", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        randomAccessFile.close();
        return null;
    }

    @Override // X.AbstractC465820I8j, X.C0I9F
    public final void LIZIZ(String str, String str2) throws IOException {
        LJIIL(str, str2);
    }

    public final void LJIIL(String str, String str2) throws IOException {
        if (this.LJI == null) {
            LJIIJJI(null);
            if (this.LJI == null) {
                this.LJI = new ConcurrentHashMap();
            }
        }
        if (C440250H8a.LJFF(this.LJI.get(str), str2)) {
            return;
        }
        if (TextUtils.isEmpty(str2) && this.LJI.containsKey(str)) {
            this.LJI.remove(str);
        } else if (!TextUtils.isEmpty(str2)) {
            this.LJI.put(str, str2);
        }
        if (this.LIZJ && this.LJII.compareAndSet(false, true)) {
            C442550HGw.LIZIZ(this.LJIIIIZZ).postDelayed(new Runnable() { // from class: X.0HLV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C0HLW c0hlw = this.a;
                    String str3 = c0hlw.LJIIIIZZ;
                    C442550HGw.LIZJ(str3).execute(new Runnable() { // from class: X.0HLU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            RandomAccessFile randomAccessFile;
                            File file;
                            Map<String, String> map;
                            c0hlw.LJII.set(false);
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.ExternalCache$WriteRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                            if (c0hlw.LJI != null && (map = c0hlw.LJI) != null) {
                                JSONObject jSONObject = new JSONObject();
                                for (Map.Entry<String, String> entry : map.entrySet()) {
                                    jSONObject.put(entry.getKey(), entry.getValue());
                                }
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                            }
                            C0HLW c0hlw2 = c0hlw;
                            if ("mounted".equals(c0hlw2.LIZIZ)) {
                                FileLock fileLockLock = null;
                                try {
                                    file = new File(c0hlw2.LJFF);
                                } catch (Throwable th2) {
                                    th = th2;
                                    randomAccessFile = null;
                                }
                                if (!file.exists() && !file.mkdirs()) {
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(c0hlw2.LJFF);
                                sb.append("/");
                                sb.append(c0hlw2.LIZLLL);
                                randomAccessFile = new RandomAccessFile(new File(StringBuilderCache.release(sb)), "rwd");
                                try {
                                    try {
                                        fileLockLock = randomAccessFile.getChannel().lock();
                                        byte[] bArrLJIIJ = c0hlw2.LJIIJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        randomAccessFile.setLength(0L);
                                        randomAccessFile.write(bArrLJIIJ);
                                        if (fileLockLock != null) {
                                            try {
                                                fileLockLock.release();
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            CatcherTrace.reportThrowable(th, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Throwable", ProfileManager.VERSION);
                                            if (!(th instanceof IOException)) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                            if (fileLockLock != null) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (Exception e2) {
                                                    CatcherTrace.reportThrowable(e2, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                            if (randomAccessFile == null) {
                                                return;
                                            }
                                            randomAccessFile.close();
                                        } catch (Throwable th4) {
                                            if (fileLockLock != null) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (Exception e3) {
                                                    CatcherTrace.reportThrowable(e3, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                    throw th4;
                                                } catch (Exception e4) {
                                                    CatcherTrace.reportThrowable(e4, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                                    throw th4;
                                                }
                                            }
                                            throw th4;
                                        }
                                    }
                                    randomAccessFile.close();
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.b.bdinstall.sto1.ExternalCache", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    });
                }
            }, 1000L);
        }
    }

    public C0HLW(String str, String str2, String str3, String str4, boolean z) {
        this.LJFF = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJIIIIZZ = str4;
    }
}
