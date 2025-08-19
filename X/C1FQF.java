package X;

import Y.AConsumerS197S0000000_50;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import io.reactivex.functions.Consumer;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1FQF, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQF implements CountDownTimer.CountDownTimerListener, InterfaceC2310791FQk, InterfaceC2310711FQc {
    public static volatile C1FQF g;
    public static final String h = C1FQF.class.getSimpleName();
    public static final long i = TimeUnit.SECONDS.toMillis(1);
    public long a = -1;
    public long b = -1;
    public boolean c;
    public CountDownTimer d;
    public List<WeakReference<C1FQT>> e;
    public final C1FQH f;

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awe_campagin_k_remain_time_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("millisUntilFinishedRecordTime_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static C1FQF LJFF() {
        if (g == null) {
            synchronized (C1FQF.class) {
                if (g == null) {
                    g = new C1FQF();
                }
            }
        }
        return g;
    }

    public final long LJI() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = this.b;
        if (j < 0) {
            j = 0;
        }
        return timeUnit.toSeconds(j);
    }

    public final synchronized boolean LJII() {
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            return countDownTimer.isPaused();
        }
        return false;
    }

    public final void LJIIJJI() {
        ALog.d(h, "releasePreTimer");
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.d = null;
        }
        this.c = false;
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        String str = h;
        ALog.d(str, "onFinish");
        if (!this.c) {
            ALog.d(str, "onFinish: false");
        } else {
            LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
        String str = h;
        ALog.d(str, "onStart");
        if (!this.c) {
            ALog.d(str, "isTimerInited: false");
        }
    }

    @Override // X.InterfaceC2310791FQk
    public final void LIZ() {
        ALog.d(h, "onAcrossDay");
        List<WeakReference<C1FQT>> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                if (c1fqt != null) {
                    c1fqt.LIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC2310711FQc
    public final void LIZIZ() {
        List<WeakReference<C1FQT>> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                if (c1fqt != null) {
                    c1fqt.LIZIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC2310711FQc
    public final void LIZJ() {
        List<WeakReference<C1FQT>> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                if (c1fqt != null) {
                    c1fqt.LIZJ();
                }
            }
        }
    }

    public final void LJIIIIZZ() {
        LJIIZILJ(true);
        synchronized (this) {
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                boolean zIsRunning = countDownTimer.isRunning();
                if (zIsRunning && !LJII()) {
                    this.d.pause();
                }
            }
        }
        String str = h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause:");
        sb.append(this.b);
        ALog.d(str, StringBuilderCache.release(sb));
    }

    public final void LJIIL() {
        LJIIZILJ(true);
        synchronized (this) {
            CountDownTimer countDownTimer = this.d;
            if (countDownTimer != null) {
                boolean zIsPaused = countDownTimer.isPaused();
                if (zIsPaused) {
                    this.d.resume();
                }
            }
        }
        String str = h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume:");
        sb.append(this.b);
        ALog.d(str, StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL() {
        ALog.d(h, "start");
        LJIIZILJ(true);
        if (this.d != null) {
            synchronized (this) {
                CountDownTimer countDownTimer = this.d;
                if (countDownTimer != null) {
                    boolean zIsRunning = countDownTimer.isRunning();
                    if (zIsRunning) {
                        return;
                    }
                }
            }
            this.d.start();
        }
    }

    public final void LJIILL() {
        LJIIJJI();
        List<WeakReference<C1FQT>> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                if (c1fqt != null) {
                    c1fqt.onFinish();
                }
            }
        }
        this.a = -1L;
        this.b = -1L;
    }

    public C1FQF() {
        C1FQH c1fqh = new C1FQH();
        this.f = c1fqh;
        if (c1fqh.e == null) {
            c1fqh.e = new ArrayList();
        }
        ((ArrayList) c1fqh.e).add(this);
        c1fqh.LIZ();
        LJIIIZ();
        C1FQG c1fqgLIZ = C1FQG.LIZ();
        if (c1fqgLIZ.e == null) {
            c1fqgLIZ.e = new ArrayList();
        }
        ((ArrayList) c1fqgLIZ.e).add(this);
        if (c1fqgLIZ.f) {
            LIZIZ();
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new Consumer<Boolean>() { // from class: X.1FQa
            @Override // io.reactivex.functions.Consumer
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJIILLIIL();
                }
            }
        }, new AConsumerS197S0000000_50(2));
        if (C1FQI.c == null) {
            synchronized (C1FQI.class) {
                if (C1FQI.c == null) {
                    C1FQI.c = new C1FQI();
                }
            }
        }
        LJIIJ(C1FQI.c);
        ALog.d(h, "PendantCountDownTimerManager");
    }

    public final void LJIILIIL() {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        String str = h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeMillinsUntiFinishedWhenDone:");
        sb.append(true);
        ALog.d(str, StringBuilderCache.release(sb));
        String strValueOf = String.valueOf(LJI());
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        c807910Vfu.LIZLLL(LIZLLL(), strValueOf);
        c807910Vfu.LIZJ(Long.valueOf(LJI()), "awe_campagin_k_remain_time");
        c807910Vfu.LIZJ(Long.valueOf(System.currentTimeMillis()), LJ());
    }

    public final void LJIILLIIL() {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        if (TextUtils.equals(c807910Vfu.LIZ(LIZLLL(), String.valueOf(0L)), String.valueOf(-1L))) {
            return;
        }
        ALog.d(h, "storeMillinsUntilFinishedToStorage");
        c807910Vfu.LIZLLL(LIZLLL(), String.valueOf(LJI()));
        c807910Vfu.LIZJ(Long.valueOf(LJI()), "awe_campagin_k_remain_time");
        c807910Vfu.LIZJ(Long.valueOf(System.currentTimeMillis()), LJ());
    }

    public final void LJIIIZ() {
        long j;
        try {
            j = Long.parseLong(C807920Vfv.LIZ.LIZ(LIZLLL(), String.valueOf(-1L)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.tim2.pen6", "refmil2untfin2", "java/lang/Exception", ProfileManager.VERSION);
            j = -1;
        }
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        Long l = -1L;
        long jLongValue = Long.valueOf(c807910Vfu.LIZ.getLong(LJ(), l.longValue())).longValue();
        if (j > 0 && jLongValue != -1) {
            boolean zIsToday = DateUtils.isToday(jLongValue);
            String str = h;
            if (zIsToday) {
                long millis = TimeUnit.SECONDS.toMillis(j);
                ALog.d(str, "recordMillisUntilFinished :" + jLongValue);
                this.b = millis;
            } else {
                ALog.d(str, "clearMillinsUntilFinishedToStorage");
                ALog.d(str, "clearMillinsUntilFinishedToStorage");
                c807910Vfu.LIZLLL(LIZLLL(), String.valueOf(0L));
                c807910Vfu.LIZJ(-1L, "awe_campagin_k_remain_time");
                c807910Vfu.LIZJ(Long.valueOf(System.currentTimeMillis()), LJ());
            }
        }
        if (TextUtils.equals(c807910Vfu.LIZ(LIZLLL(), String.valueOf(0L)), String.valueOf(-1L)) && jLongValue != -1 && !DateUtils.isToday(jLongValue)) {
            LJIILIIL();
        }
    }

    public final void LJIIJ(C1FQT c1fqt) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(new WeakReference<>(c1fqt));
        if (C1FQG.LIZ().f && c1fqt != null) {
            c1fqt.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        String str = h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTick: ");
        sb.append(j);
        ALog.d(str, StringBuilderCache.release(sb));
        if (!this.c) {
            ALog.d(str, "isTimerInited: false");
            return;
        }
        this.b = j;
        List<WeakReference<C1FQT>> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C1FQT c1fqt = (C1FQT) ((Reference) it.next()).get();
                if (c1fqt != null) {
                    c1fqt.onTick(j);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(boolean r13) {
        /*
            r12 = this;
            long r1 = r12.a
            r6 = -1
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 != 0) goto L14
            return
        L14:
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = r12.d
            if (r0 != 0) goto L8d
            java.lang.String r3 = X.C1FQF.h
            java.lang.String r0 = "initTimer: new CountDownTimer"
            com.ss.android.agilelogger.ALog.d(r3, r0)
            if (r13 == 0) goto L91
            X.0Vfu r2 = X.C807920Vfv.LIZ     // Catch: java.lang.Exception -> L34
            java.lang.String r1 = LIZLLL()     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = r2.LIZ(r1, r0)     // Catch: java.lang.Exception -> L34
            long r8 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Exception -> L34
            goto L42
        L34:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.spe.pen1.tim2.pen6"
            java.lang.String r2 = "gcoudow1tista8"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            r8 = -1
        L42:
            X.0Vfu r1 = X.C807920Vfv.LIZ
            java.lang.String r4 = LJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            com.bytedance.keva.Keva r2 = r1.LIZ
            long r0 = r0.longValue()
            long r0 = r2.getLong(r4, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r4 = r0.longValue()
            r1 = 0
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 <= 0) goto L91
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L91
            boolean r0 = android.text.format.DateUtils.isToday(r4)
            if (r0 == 0) goto L91
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getCountDownTimeStamp millisUntilFinished:"
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.d(r3, r0)
            r0 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r0
        L82:
            com.ss.android.ugc.aweme.util.CountDownTimer r7 = new com.ss.android.ugc.aweme.util.CountDownTimer
            long r10 = X.C1FQF.i
            r7.<init>(r8, r10, r12)
            r12.d = r7
            r12.b = r8
        L8d:
            r0 = 1
            r12.c = r0
            return
        L91:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "getCountDownTimeStamp:"
            r2.<init>(r0)
            long r0 = r12.a
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.ss.android.agilelogger.ALog.d(r3, r0)
            long r8 = r12.a
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FQF.LJIIZILJ(boolean):void");
    }
}
