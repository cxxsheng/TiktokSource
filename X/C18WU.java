package X;

import android.content.Context;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.core.SplashAdGradeRepertory;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.18WU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WU implements InterfaceC21335718Uu {
    public C18ZQ a;
    public C18X7 b;
    public C18ZD c;
    public boolean d;

    @Override // X.InterfaceC21336818Vf
    public final void onAppBackground() {
        C18ZD c18zd = this.c;
        if (c18zd != null) {
            c18zd.onAppBackground();
        }
    }

    @Override // X.InterfaceC21336818Vf
    public final void onAppForeground() {
        C18ZD c18zd = this.c;
        if (c18zd != null) {
            c18zd.onAppForeground();
        }
    }

    @Override // X.InterfaceC21335718Uu
    public final void LJFF() {
        C18YD c18yd = C18WS.LIZJ().LIZIZ(false).LIZ;
        if (c18yd == null) {
            C18WV.LIZJ().LIZLLL();
            SplashAdLogger.SHOW.aLogI("SplashAdNativeImpl", "此次开屏没有挑选出广告", 0L);
            return;
        }
        if (c18yd.LJJJJI()) {
            SplashAdLogger.SHOW.aLogI("SplashAdNativeImpl", "挑选出了原生开屏广告，剩下的看端上你们的了", c18yd.k);
            if (this.b == null) {
                this.b = new C18X7();
            }
            this.b.getClass();
            if (c18yd.L != -101 && C18WZ.LJIIZILJ) {
                C18WI.LIZIZ(c18yd);
                this.d = true;
            }
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.LIZ.LIZ(c18wrLJII.LJIIL() + 1, "splash_ad_show_count");
            c18wrLJII.LIZJ();
            C18WQ.LJIIJ().getClass();
            C18WS.LIZJ().LIZ = System.currentTimeMillis();
        }
    }

    public final C18ZD LIZ(Context context) {
        boolean z;
        C18WI.LIZ = false;
        if (context != null) {
            if ("ContextImpl".equals(context.getClass().getSimpleName())) {
                SplashAdLogger.SHOW.e("SplashAdNativeImpl", "传入不符合预期的 Context, 请确认是否使用了不推荐的 Context.getBaseContext()");
            }
            C18WQ.LJIIJ().getClass();
            C18ZD c18zd = null;
            if (!C18WQ.LJIJJLI()) {
                return null;
            }
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
            splashMonitorEventManagerLIZ.getClass();
            splashMonitorEventManagerLIZ.LIZLLL = System.currentTimeMillis();
            final C18YD c18ydLIZ = C21340018Wl.LIZIZ().LIZ();
            if (c18ydLIZ != null && c18ydLIZ.H1) {
                z = true;
            } else {
                z = false;
            }
            if (this.a != null) {
                C18WS c18wsLIZJ = C18WS.LIZJ();
                if (!SplashAdRealtimeManager.LJI) {
                    c18ydLIZ = c18wsLIZJ.LIZIZ(false).LIZ;
                }
                if (c18ydLIZ == null) {
                    C18WV.LIZJ().LIZLLL();
                    SplashAdLogger.SHOW.aLogI("SplashAdNativeImpl", "此次开屏没有挑选出广告", 0L);
                    return null;
                }
                C18W1.LIZIZ().LIZ(1006, c18ydLIZ.k);
                if (c18ydLIZ.LJJJJI() && C18WZ.LJIILLIIL != null) {
                    SplashAdLogger.SHOW.aLogI("SplashAdNativeImpl", "挑选出了原生开屏广告，剩下的看端上你们的了", c18ydLIZ.k);
                    if (this.b == null) {
                        this.b = new C18X7();
                    }
                    this.b.getClass();
                    C18XD.LIZ("service_splash_origin_operation", "duration_is_origin_splash_ad_play_ready", new Function<Object, Boolean>(c18ydLIZ) { // from class: X.18W0
                        @Override // androidx.arch.core.util.Function
                        public final Boolean apply(Object obj) {
                            C18WZ.LJIILLIIL.getClass();
                            return Boolean.FALSE;
                        }
                    });
                    if (c18ydLIZ.L != -101 && C18WZ.LJIIZILJ) {
                        C18WI.LIZIZ(c18ydLIZ);
                        this.d = true;
                    }
                    C18WR c18wrLJII = C18WR.LJII();
                    c18wrLJII.LIZ.LIZ(c18wrLJII.LJIIL() + 1, "splash_ad_show_count");
                    c18wrLJII.LIZJ();
                    C18WQ.LJIIJ().getClass();
                } else {
                    SplashAdLogger.SHOW.aLogI("SplashAdNativeImpl", "开始绑定广告数据，生成广告布局，新样式", c18ydLIZ.k);
                    C18ZD c18zd2 = new C18ZD(context);
                    c18zd2.setSplashAdInteraction(new C18YN(c18zd2, this.a));
                    if (!c18zd2.LJIIJ(c18ydLIZ)) {
                        C18WV.LIZJ().LIZLLL();
                    } else {
                        this.c = c18zd2;
                        if (c18ydLIZ.L == -101) {
                            Lazy<SplashAdGradeRepertory> lazy2 = SplashAdGradeRepertory.LIZIZ;
                            SplashAdGradeRepertory splashAdGradeRepertoryLIZ = C21324818Qp.LIZ();
                            splashAdGradeRepertoryLIZ.LIZIZ().storeInt("marketing_today_show_count", splashAdGradeRepertoryLIZ.LIZJ() + 1);
                            splashAdGradeRepertoryLIZ.LIZIZ().storeLong("marketing_last_show_time", System.currentTimeMillis());
                        }
                        C18WQ.LJIIJ().getClass();
                        C18WR c18wrLJII2 = C18WR.LJII();
                        c18wrLJII2.LIZ.LIZ(c18wrLJII2.LJIIL() + 1, "splash_ad_show_count");
                        c18wrLJII2.LIZJ();
                        c18zd = c18zd2;
                    }
                }
                if (!this.d && !z) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SplashAdNativeImpl_getSplashAdView");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.18Wr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!C18WI.LIZ) {
                                C18WI.LIZJ();
                            }
                        }
                    }, C18WZ.LIZLLL().LIZJ);
                }
                return c18zd;
            }
            throw new IllegalStateException("SplashAdActionListener为空! 请在SplashAdNative中设置！");
        }
        throw new IllegalArgumentException("context is null");
    }
}
