package X;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0wRJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784900wRJ {
    public static final String LIZ;
    public static final ArrayList<MediaCodecInfo> LIZIZ;
    public static final Object LIZJ;
    public static boolean LIZLLL;
    public static C1784930wRM LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JAJMediaCodec_");
        sb.append(C1784900wRJ.class.getSimpleName());
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = new ArrayList<>();
        LIZJ = new Object();
        LIZLLL = false;
        LJ = null;
    }

    public static synchronized ArrayList<MediaCodecInfo> LIZJ() {
        ArrayList<MediaCodecInfo> arrayList;
        synchronized (LIZJ) {
            ArrayList<MediaCodecInfo> arrayList2 = LIZIZ;
            arrayList2.size();
            if (LIZLLL) {
                return arrayList2;
            }
            try {
                int codecCount = MediaCodecList.getCodecCount();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < codecCount; i++) {
                    arrayList3.add(MediaCodecList.getCodecInfoAt(i));
                }
                synchronized (LIZJ) {
                    arrayList = LIZIZ;
                    arrayList.addAll(arrayList3);
                    LIZLLL = true;
                }
                arrayList.size();
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.MediacodecBlockManager", "getCodecsMayBlock", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(null, LIZ, "mediaserver died");
                return null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0wRM] */
    public static ArrayList<MediaCodecInfo> LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCodecs async : ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (!z) {
            return LIZJ();
        }
        if (LJ == null) {
            synchronized (C1784930wRM.class) {
                if (LJ == null) {
                    LJ = new Object() { // from class: X.0wRM
                        {
                            C1A16.LIZ(new Runnable() { // from class: X.0wRN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1784900wRJ.LIZJ();
                                }
                            });
                        }
                    };
                }
            }
        }
        synchronized (LIZJ) {
            if (LIZLLL) {
                return LIZIZ;
            }
            return null;
        }
    }

    public static void LIZLLL(MediaCodec mediaCodec) {
        if (mediaCodec != null) {
            try {
                mediaCodec.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.MediacodecBlockManager", "releaseCodecSync", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(null, LIZ, mediaCodec + " release failed : " + e.getMessage());
            }
        }
    }

    public static void LJ(final MediaCodec mediaCodec, boolean z) {
        if (z) {
            LIZLLL(mediaCodec);
            return;
        }
        try {
            C1A16.LIZ(new Runnable() { // from class: X.0wRL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str = C1784900wRJ.LIZ;
                    C1784900wRJ.LIZLLL(mediaCodec);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.MediacodecBlockManager", "releaseMediaCodec", "java/lang/Throwable", ProfileManager.VERSION);
            C0IQJ.LIZLLL(null, LIZ, "new thread failed");
            LIZLLL(mediaCodec);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0wRK, java.util.concurrent.Callable] */
    public static MediaCodec LIZ(long j, final String str, final boolean z) throws IOException {
        MediaCodec mediaCodecCreateByCodecName = null;
        if (j <= 0) {
            try {
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                return mediaCodecCreateByCodecName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.MediacodecBlockManager", "createByCodecNameMayBlock", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(mediaCodecCreateByCodecName, LIZ, e.toString());
                return mediaCodecCreateByCodecName;
            }
        }
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        ?? r4 = new Callable<MediaCodec>(str, z) { // from class: X.0wRK
            public static final List<CallableC1784910wRK> f = new ArrayList();
            public final String a;
            public final boolean b;
            public boolean c;
            public final Object d = new Object();
            public MediaCodec e = null;

            @Override // java.util.concurrent.Callable
            public final MediaCodec call() throws IOException {
                MediaCodec mediaCodecCreateByCodecName2;
                MediaCodec mediaCodec;
                try {
                    mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(this.a);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.MediacodecBlockManager", "createByCodecNameMayBlock", "java/lang/Exception", ProfileManager.VERSION);
                    C0IQJ.LIZLLL(null, C1784900wRJ.LIZ, e2.toString());
                    mediaCodecCreateByCodecName2 = null;
                }
                synchronized (this.d) {
                    this.e = mediaCodecCreateByCodecName2;
                    if (this.c) {
                        C1784900wRJ.LJ(mediaCodecCreateByCodecName2, this.b);
                        this.e = null;
                    }
                    ((ArrayList) f).remove(this);
                    mediaCodec = this.e;
                }
                return mediaCodec;
            }

            public final void LIZ(boolean z2) {
                synchronized (this.d) {
                    this.c = z2;
                    if (z2) {
                        C1784900wRJ.LJ(this.e, this.b);
                        this.e = null;
                    }
                }
            }

            {
                this.a = str;
                this.b = z;
                ((ArrayList) f).add(this);
            }
        };
        try {
            try {
                return (MediaCodec) executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.submit((Callable) r4).get(j, TimeUnit.MILLISECONDS);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.MediacodecBlockManager", "createByCodecName", "java/lang/Exception", ProfileManager.VERSION);
                C0IQJ.LIZLLL(null, LIZ, e2.toString());
                r4.LIZ(true);
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.shutdown();
                return null;
            }
        } finally {
            r4.LIZ(false);
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.shutdown();
        }
    }
}
