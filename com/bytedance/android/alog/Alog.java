package com.bytedance.android.alog;

import X.C0H7N;
import X.C2322191FoM;
import X.C2322221FoP;
import X.C631102Rm;
import X.InterfaceC2322201FoN;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ab.ALogMainAsyncOptAB;
import com.ss.android.ugc.aweme.lancet.ALogAsyncLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes47.dex */
public class Alog {
    public static final int LJIIIIZZ = Mode.SAFE.getValue();
    public static final int LJIIIZ = TimeFormat.RAW.getValue();
    public static final int LJIIJ = PrefixFormat.DEFAULT.getValue();
    public static final int LJIIJJI = Compress.ZSTD.getValue();
    public static final int LJIIL = SymCrypt.TEA_16.getValue();
    public static final int LJIILIIL = AsymCrypt.EC_SECP256K1.getValue();
    public static volatile List<InterfaceC2322201FoN> LJIILJJIL = null;
    public static final ArrayList<String> LJIILL = new ArrayList<>();
    public static boolean LJIILLIIL = false;
    public static int LJIIZILJ = 0;
    public int LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public String LJFF;
    public final String LJI;
    public long LJII;

    public static native void nativeAsyncFlush(long j);

    public static native long nativeCreate(int i, boolean z, String str, String str2, int i2, int i3, int i4, String str3, int i5, int i6, String str4, int i7, int i8, int i9, int i10, int i11, int i12, String str5, long j, boolean z2, int i13);

    public static native void nativeDestroy(long j);

    public static native long nativeGetLegacyFlushFuncAddr();

    public static native long nativeGetLegacyGetLogFileDirFuncAddr();

    public static native long nativeGetLegacyWriteFuncAddr();

    public static native long nativeGetNativeInitFuncAddr();

    public static native long nativeGetNativeWriteAsyncFuncAddr();

    public static native long nativeGetNativeWriteFuncAddr();

    public static native void nativeSetDefaultInstance(long j);

    public static native void nativeSetEnableWrite(int i);

    public static native void nativeSetLevel(long j, int i);

    public static native void nativeSetSyslog(long j, boolean z);

    public static native void nativeSyncFlush(long j);

    public static native void nativeTimedSyncFlush(long j, int i);

    public static native void nativeUpdateAlogCacheSize(int i);

    public static native void nativeWrite(long j, int i, String str, String str2);

    public static native void nativeWriteAsyncMsg(long j, int i, String str, String str2, long j2, long j3);

    /* loaded from: classes41.dex */
    public enum AsymCrypt {
        NONE(0),
        EC_SECP256K1(1),
        EC_SECP256R1(2);

        public final int value;

        public int getValue() {
            return this.value;
        }

        AsymCrypt(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes41.dex */
    public enum Compress {
        NONE(0),
        ZLIB(1),
        ZSTD(2);

        public final int value;

        public int getValue() {
            return this.value;
        }

        Compress(int i) {
            this.value = i;
        }
    }

    public enum Mode {
        SPEED(0),
        SAFE(1);

        public final int value;

        public int getValue() {
            return this.value;
        }

        Mode(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes41.dex */
    public enum PrefixFormat {
        DEFAULT(0),
        LEGACY(1);

        public final int value;

        public int getValue() {
            return this.value;
        }

        PrefixFormat(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes41.dex */
    public enum SymCrypt {
        NONE(0),
        TEA_16(1),
        TEA_32(2),
        TEA_64(3);

        public final int value;

        public int getValue() {
            return this.value;
        }

        SymCrypt(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes41.dex */
    public enum TimeFormat {
        RAW(0),
        ISO_8601(1);

        public final int value;

        public int getValue() {
            return this.value;
        }

        TimeFormat(int i) {
            this.value = i;
        }
    }

    public final void LIZ() {
        long j = this.LJII;
        if (j != 0) {
            nativeAsyncFlush(j);
        }
    }

    public final long LIZLLL() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetLegacyFlushFuncAddr();
    }

    public final long LJ() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetLegacyGetLogFileDirFuncAddr();
    }

    public final long LJFF() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetLegacyWriteFuncAddr();
    }

    public final long LJII() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetNativeInitFuncAddr();
    }

    public final long LJIIIIZZ() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetNativeWriteAsyncFuncAddr();
    }

    public final long LJIIIZ() {
        if (this.LJII == 0) {
            return 0L;
        }
        return nativeGetNativeWriteFuncAddr();
    }

    public final void LJIILJJIL() {
        long j = this.LJII;
        if (j != 0) {
            nativeSyncFlush(j);
        }
    }

    public final void finalize() {
        try {
            super.finalize();
        } finally {
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        synchronized (this) {
            long j = this.LJII;
            if (j != 0) {
                this.LIZ = 6;
                nativeDestroy(j);
                this.LJII = 0L;
            }
        }
    }

    public static void LJIIJJI(boolean z) {
        nativeSetEnableWrite(z ? 1 : 0);
    }

    public static void LJIILLIIL(int i) {
        nativeUpdateAlogCacheSize(i);
    }

    public final void LJIIL(int i) {
        this.LIZ = i;
        long j = this.LJII;
        if (j != 0) {
            nativeSetLevel(j, i);
        }
    }

    public final void LJIILIIL(boolean z) {
        long j = this.LJII;
        if (j != 0) {
            nativeSetSyslog(j, z);
        }
    }

    public final void LJIILL(int i) {
        long j = this.LJII;
        if (j != 0) {
            nativeTimedSyncFlush(j, i);
        }
    }

    public static synchronized void LJIIJ(C2322221FoP c2322221FoP) {
        if (LJIILLIIL) {
            return;
        }
        try {
            Librarian.LJFF("alog", true, ALog.sConfig.getContext());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.agilelogger.LibLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("alog");
        }
        LJIILLIIL = true;
    }

    public final File[] LJI(long j, long j2) {
        if (this.LJFF == null) {
            String strLIZ = C0H7N.LIZ();
            this.LJFF = strLIZ;
            if (strLIZ == null) {
                return new File[0];
            }
        }
        return C631102Rm.LIZ(j, j2, this.LIZIZ, this.LJFF, this.LJI);
    }

    public final void LIZJ(int i, String str, String str2) {
        if (this.LJII != 0 && i >= this.LIZ && str != null && str2 != null) {
            if (LJIILJJIL != null) {
                C2322191FoM c2322191FoM = new C2322191FoM(i, str, str2);
                Iterator it = ((CopyOnWriteArrayList) LJIILJJIL).iterator();
                while (it.hasNext()) {
                    c2322191FoM = ((InterfaceC2322201FoN) it.next()).LIZ(c2322191FoM);
                }
                if (c2322191FoM == null) {
                    return;
                }
                nativeWrite(this.LJII, c2322191FoM.LIZ, c2322191FoM.LIZIZ, c2322191FoM.LIZJ);
                return;
            }
            nativeWrite(this.LJII, i, str, str2);
        }
    }

    public final void LJIIZILJ(int i, String str, String str2) {
        if (ALogAsyncLancet.enableVal == 0) {
            LIZJ(i, str, str2);
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadCurrentThread == ALogAsyncLancet.mainThread || (((Boolean) ALogMainAsyncOptAB.LIZJ.getValue()).booleanValue() && threadCurrentThread == ALogAsyncLancet.sLegoThread)) {
            ALogAsyncLancet.LogRunnable logRunnable = new ALogAsyncLancet.LogRunnable(this, i, str, str2, ALogAsyncLancet.sMainTid, System.currentTimeMillis());
            if (ALogAsyncLancet.enableVal == 2) {
                ALogAsyncLancet.mainLogCache.add(logRunnable);
                if (ALogAsyncLancet.cacheSize.incrementAndGet() <= 5) {
                    return;
                }
                ALogAsyncLancet.submitTask(ALogAsyncLancet.writeCacheRunnable);
                ALogAsyncLancet.cacheSize.set(0);
                return;
            }
            ALogAsyncLancet.submitTask(logRunnable);
            return;
        }
        if (ALogAsyncLancet.enableVal == 2) {
            ALogAsyncLancet.writeCacheRunnable.run();
        }
        LIZJ(i, str, str2);
    }

    public final void LJIJ(int i, String str, long j, String str2, long j2) {
        if (this.LJII != 0 && i >= this.LIZ && str != null && str2 != null) {
            if (LJIILJJIL != null) {
                C2322191FoM c2322191FoM = new C2322191FoM(i, str, str2);
                Iterator it = ((CopyOnWriteArrayList) LJIILJJIL).iterator();
                while (it.hasNext()) {
                    c2322191FoM = ((InterfaceC2322201FoN) it.next()).LIZ(c2322191FoM);
                }
                if (c2322191FoM == null) {
                    return;
                }
                nativeWriteAsyncMsg(this.LJII, c2322191FoM.LIZ, c2322191FoM.LIZIZ, c2322191FoM.LIZJ, j, j2);
                return;
            }
            nativeWriteAsyncMsg(this.LJII, i, str, str2, j, j2);
        }
    }

    public Alog(Context context, int i, boolean z, String str, String str2, int i2, int i3, int i4, String str3, int i5, int i6, String str4, int i7, int i8, int i9, int i10, int i11, int i12, String str5, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i5;
        this.LJ = i6 / i5;
        this.LJI = str;
        this.LJII = nativeCreate(i, z, str, str2, i2, i3, i4, str3, i5, i6, str4, i7, i8, i9, i10, i11, i12, str5, TimeZone.getDefault().getRawOffset() / 1000, z2, LJIIZILJ);
    }
}
