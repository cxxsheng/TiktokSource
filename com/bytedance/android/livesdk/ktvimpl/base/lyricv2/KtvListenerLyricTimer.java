package com.bytedance.android.livesdk.ktvimpl.base.lyricv2;

import X.C1631590sS2;
import X.C269880Ab9;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;

/* loaded from: classes8.dex */
public final class KtvListenerLyricTimer {
    public Disposable LIZ;
    public Function1<? super Long, Unit> LIZIZ;
    public long LIZJ;
    public final long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public String LJI;
    public final int LJII;
    public final long LJIIIIZZ;

    public KtvListenerLyricTimer() {
        SystemClock.elapsedRealtime();
        this.LIZLLL = C668970Q5s.LJIJI();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "KtvListenerLyricTimer_<init>_mainHandler");
        this.LJI = "";
        this.LJII = 25;
        this.LJIIIIZZ = ((Number) C668970Q5s.LLLLLLLLLL.getValue(null, C668970Q5s.LIZ[198])).intValue();
    }

    public final void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("_KtvListenerLyricTimer");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric-");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("stop");
        sb3.append(", invoke class :");
        sb3.append(KtvListenerLyricTimer.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        ALogger.i("歌词排查", "stop");
        Disposable disposable = this.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.LJ = false;
        this.LJFF = 0L;
        this.LIZJ = 0L;
    }

    public static void LIZJ(KtvListenerLyricTimer ktvListenerLyricTimer) {
        ktvListenerLyricTimer.LIZLLL(ktvListenerLyricTimer.LIZJ);
        ktvListenerLyricTimer.LJ = true;
        ktvListenerLyricTimer.LJFF(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(long r9) {
        /*
            r8 = this;
            android.os.SystemClock.elapsedRealtime()
            boolean r0 = r8.LJ
            if (r0 == 0) goto L24
            long r2 = r8.LIZJ
            long r0 = r9 - r2
            long r1 = java.lang.Math.abs(r0)
            long r4 = r8.LIZLLL
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L2c
            long r2 = r8.LIZJ
            long r6 = r9 - r2
            r0 = 5
            long r0 = (long) r0
            long r4 = r4 / r0
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L2c
            long r0 = r9 - r2
            r8.LJFF = r0
        L24:
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r8.LJFF(r0)
            return
        L2c:
            r8.LIZLLL(r9)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer.LIZ(long):void");
    }

    public static void LIZIZ(KtvListenerLyricTimer ktvListenerLyricTimer) {
        ktvListenerLyricTimer.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ktvListenerLyricTimer.LJI);
        sb.append("_KtvListenerLyricTimer");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pause:");
        sb2.append((Object) null);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C269880Ab9.LIZIZ());
        sb3.append("-lyric-");
        sb3.append(strRelease);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(KtvListenerLyricTimer.class.getSimpleName());
        ALogger.i(strRelease3, StringBuilderCache.release(sb4));
        ktvListenerLyricTimer.LJ = false;
        Disposable disposable = ktvListenerLyricTimer.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    public final void LIZLLL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("_KtvListenerLyricTimer");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("seek:");
        sb2.append(j);
        sb2.append("---");
        sb2.append(this.LIZJ);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C269880Ab9.LIZIZ());
        sb3.append("-lyric-");
        sb3.append(strRelease);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(KtvListenerLyricTimer.class.getSimpleName());
        ALogger.i(strRelease3, StringBuilderCache.release(sb4));
        SystemClock.elapsedRealtime();
        this.LJFF = 0L;
        this.LIZJ = j;
        Function1<? super Long, Unit> function1 = this.LIZIZ;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public final void LJFF(Long l) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("_KtvListenerLyricTimer");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("StartTimer isStart ");
        sb2.append(this.LJ);
        sb2.append(" isDisposed ");
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            boolValueOf = Boolean.valueOf(disposable.isDisposed());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C269880Ab9.LIZIZ());
        sb3.append("-lyric-");
        sb3.append(strRelease);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(KtvListenerLyricTimer.class.getSimpleName());
        ALogger.i(strRelease3, StringBuilderCache.release(sb4));
        if (this.LJ) {
            Disposable disposable2 = this.LIZ;
            if (disposable2 != null && !disposable2.isDisposed()) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(this.LJI);
            sb5.append("_KtvListenerLyricTimer");
            String strRelease4 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(C269880Ab9.LIZIZ());
            sb6.append("-lyric-");
            sb6.append(strRelease4);
            String strRelease5 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("StartTimer");
            sb7.append(", invoke class :");
            sb7.append(KtvListenerLyricTimer.class.getSimpleName());
            ALogger.i(strRelease5, StringBuilderCache.release(sb7));
            ALogger.i("歌词排查", "StartTimer");
            SystemClock.elapsedRealtime();
            if (l != null) {
                l.longValue();
            }
            Disposable disposable3 = this.LIZ;
            if (disposable3 != null && !disposable3.isDisposed()) {
                disposable3.dispose();
            }
            this.LIZ = C1631590sS2.LIZIZ(0L, this.LJIIIIZZ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(new WeakReference(this), (WeakReference<KtvListenerLyricTimer>) this, (KtvListenerLyricTimer) 89), 201));
        }
    }
}
