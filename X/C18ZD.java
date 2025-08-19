package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS135S0000000_44;
import Y.AObjectS522S0100000_44;
import Y.ARunnableS12S0100100_44;
import Y.ARunnableS380S0100000_44;
import Y.ATListenerS256S0000000_44;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.ui.material.notification.SplashViewNotificationCenter;
import com.ss.android.ad.splash.core.ui.material.view.ImageSplashAdMaterialViewHolder;
import com.ss.android.ad.splash.core.ui.material.view.VideoSplashAdMaterialViewHolder;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18ZD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZD extends RelativeLayout implements C0IOF, InterfaceC21336818Vf, InterfaceC21347118Ze, C18YV, C18YX {
    public static final /* synthetic */ int E = 0;
    public ViewTreeObserverOnPreDrawListenerC21345718Yq A;
    public C18ZS B;
    public C21346618Yz C;
    public boolean D;
    public RelativeLayout a;
    public View b;
    public View c;
    public FrameLayout d;
    public Space e;
    public ImageView f;
    public TextView g;
    public View h;
    public LinearLayout i;
    public View j;
    public LinearLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f4464m;
    public C10949049w n;
    public boolean o;
    public long p;
    public int q;
    public long r;
    public C18YD s;

    /* renamed from: t, reason: collision with root package name */
    public C18XA f4465t;
    public final C0IOE u;
    public String v;
    public String w;
    public int x;
    public PthreadTimer y;
    public C18ZF z;

    @Override // X.InterfaceC21336818Vf
    public final void onAppForeground() {
        C18ZF c18zf = this.z;
        if (c18zf != null) {
            c18zf.LIZJ();
        }
    }

    @Override // X.C18YX
    public final void LIZ() {
        View view = this.c;
        if (view != null && view.getVisibility() == 0) {
            this.c.setVisibility(8);
        }
    }

    @Override // X.C18YX
    public final void LJ() {
        C18YN c18yn = (C18YN) this.f4465t;
        if (!c18yn.LIZIZ) {
            c18yn.LIZ();
            c18yn.LIZ.LLIIIL(null);
        }
    }

    @Override // X.C18YX
    public final void LJI() {
        this.c.setBackground(this.b.getBackground());
        this.c.setClickable(true);
        this.c.setVisibility(0);
        addView(this.c);
    }

    @Override // X.InterfaceC21336818Vf
    public final void onAppBackground() {
        AbstractC21344418Yd abstractC21344418Yd;
        SplashAdLogger.SHOW.d("BDASplashView2", "on background");
        C18ZS c18zs = this.B;
        if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
            abstractC21344418Yd.LIZIZ();
        }
        C18ZF c18zf = this.z;
        if (c18zf != null) {
            c18zf.LJ();
        }
    }

    public final void LJIIZILJ() {
        AbstractC21344418Yd abstractC21344418Yd;
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS380S0100000_44(this, 93), 500L);
        if (this.s.LJJJJL()) {
            this.q = 1;
            C18ZS c18zs = this.B;
            if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
                abstractC21344418Yd.stop(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SplashAdLogger.SHOW.d("BDASplashView2", "Detached!");
        LJIIL();
        C18TP c18tp = C18WZ.LJJIIJ;
        if (c18tp != null) {
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.COMMON.d("SplashSDKManager", "onAdViewDetached");
            ((C18TO) c18tp).LIZ.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    @Override // X.C18YX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r7 = this;
            X.18ZF r4 = r7.z
            r3 = 1
            if (r4 == 0) goto L3f
            X.18YD r0 = r4.b
            X.18cL r2 = r0.p
            if (r2 == 0) goto L3f
            int r1 = r2.LIZ
            r0 = 27
            if (r1 == r0) goto L17
            int r1 = r2.LIZ
            r0 = 32
            if (r1 != r0) goto L3f
        L17:
            boolean r0 = r4.h
            if (r0 == 0) goto L3f
            X.18YD r0 = r7.s
            if (r0 == 0) goto L3f
            boolean r0 = r0.LJJJJL()
            if (r0 == 0) goto L3f
            kotlin.Lazy<com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher> r0 = com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher.LIZIZ
            com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher r6 = X.C18XT.LIZ()
            X.18YD r5 = r7.s
            long r0 = r5.LJJIZ()
            int r4 = (int) r0
            X.18YD r0 = r7.s
            long r1 = r0.LJJIZ()
            int r0 = (int) r1
            r6.getClass()
            com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher.LJIIIIZZ(r5, r4, r0, r3)
        L3f:
            boolean r0 = r7.D
            if (r0 != 0) goto L5e
            X.18ZF r2 = r7.z
            if (r2 == 0) goto L79
            Y.AObjectS522S0100000_44 r1 = new Y.AObjectS522S0100000_44
            r0 = 41
            r1.<init>(r7, r0)
            r2.g = r1
            X.18ZZ r0 = r2.f
            if (r0 == 0) goto L74
            X.18Za r0 = r0.LIZJ
            if (r0 == 0) goto L74
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L74
        L5e:
            X.18Wb r0 = X.C18WZ.LIZLLL()
            boolean r0 = r0.LJJIII
            if (r0 == 0) goto L73
            X.18Yz r0 = r7.C
            if (r0 == 0) goto L73
            com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView r0 = r0.LIZ
            r0.j = r3
            X.0IOE r0 = r0.d
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
        L73:
            return
        L74:
            boolean r0 = r2.h
            if (r0 == 0) goto L79
            goto L5e
        L79:
            r7.LJIILIIL()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18ZD.LIZJ():void");
    }

    @Override // X.C18YX
    public final void LIZLLL() {
        if (this.s.LJJJJLI()) {
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            layoutParams.height = C21342318Xi.LJFF();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
            this.e.setVisibility(4);
            this.f.setVisibility(4);
        } else {
            this.e.setVisibility(8);
            this.f.setVisibility(0);
        }
        if (C18WZ.LJIIIIZZ != null && ScreenUtils.getStatusBarHeight() != 0) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.topMargin = ScreenUtils.getStatusBarHeight();
                return;
            }
            return;
        }
        LinearLayout linearLayout = this.i;
        ImageView imageView = this.f;
        if (imageView == null) {
            return;
        }
        imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC19837412cj(linearLayout, imageView));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r8 = this;
            X.18YD r3 = r8.s
            android.content.Context r7 = r8.getContext()
            if (r3 == 0) goto L50
            if (r7 == 0) goto L50
            int r0 = r3.P2
            r6 = 1
            r5 = 0
            if (r0 != r6) goto L67
            int r0 = r3.LJFF()
            if (r0 == 0) goto L51
            int r1 = r3.LJFF()
            r0 = 6
            if (r1 == r0) goto L51
            boolean r0 = r3.LJJJJL()
            if (r0 == 0) goto L64
            X.18Xk r0 = r3.C
            if (r0 == 0) goto L64
            int r2 = r0.LJFF
            int r1 = r0.LJ
        L2b:
            java.lang.String r0 = com.ss.android.ad.splash.utils.ScreenUtils.LIZ
            float r4 = (float) r2
            float r3 = (float) r1
            int r1 = com.ss.android.ad.splash.utils.ScreenUtils.LIZIZ(r7, r5)
            int r0 = com.ss.android.ad.splash.utils.ScreenUtils.LIZIZ(r7, r6)
            float r2 = (float) r1
            float r1 = (float) r0
            float r0 = r2 / r1
            float r4 = r4 / r3
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L50
            float r4 = r4 * r1
            float r2 = r2 - r4
            r0 = 2
            float r0 = (float) r0
            float r2 = r2 / r0
            int r1 = (int) r2
            if (r1 <= 0) goto L50
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r8.setBackgroundColor(r0)
            r8.setPadding(r1, r5, r1, r5)
        L50:
            return
        L51:
            X.18Xh r0 = r3.LJJJIL()
            if (r0 == 0) goto L64
            X.18Xh r0 = r3.LJJJIL()
            int r2 = r0.LIZIZ
            X.18Xh r0 = r3.LJJJIL()
            int r1 = r0.LIZJ
            goto L2b
        L64:
            r1 = 0
            r2 = 0
            goto L2b
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18ZD.LJIIIZ():void");
    }

    public final void LJIIL() {
        boolean z;
        AbstractC21344418Yd abstractC21344418Yd;
        C18ZS c18zs = this.B;
        if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
            abstractC21344418Yd.destroy();
        }
        if ((C18WZ.LIZLLL().LIZIZ & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C18WZ.LJJIJ = null;
        }
        if (!C18WZ.LIZLLL().LJJIII && this.y != null) {
            SplashAdLogger.SHOW.d("BDASplashView2", "splash_count_down. detach: timer canceled");
            this.y.cancel();
            this.y = null;
        }
        ViewTreeObserverOnPreDrawListenerC21345718Yq viewTreeObserverOnPreDrawListenerC21345718Yq = this.A;
        if (viewTreeObserverOnPreDrawListenerC21345718Yq != null) {
            viewTreeObserverOnPreDrawListenerC21345718Yq.LIZJ();
        }
        ((ArrayList) SplashViewNotificationCenter.LIZIZ.getValue().LIZ).clear();
    }

    public final void LJIILIIL() {
        int i;
        AbstractC21344418Yd abstractC21344418Yd;
        if (this.D) {
            return;
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("display timeout: ");
        sb.append(System.currentTimeMillis() - this.r);
        splashAdLogger.d("BDASplashView2", StringBuilderCache.release(sb));
        PthreadTimer pthreadTimer = this.y;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
            this.y = null;
        }
        C18ZS c18zs = this.B;
        if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
            abstractC21344418Yd.LIZ();
        }
        C18ZF c18zf = this.z;
        if (c18zf != null) {
            c18zf.LJFF(0);
        }
        this.D = true;
        QmiHandler.removeMessages2(this.u, 1);
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
        C18YD c18yd = this.s;
        splashAdViewEventDispatcherLIZ.getClass();
        int i2 = 2;
        SplashAdViewEventDispatcher.LJII(c18yd, 2);
        C18XA c18xa = this.f4465t;
        C18YD c18yd2 = this.s;
        C18YN c18yn = (C18YN) c18xa;
        if (!c18yn.LIZIZ) {
            if (!c18yd2.LJJJJI() && c18yd2.LJJJJJ()) {
                SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ2 = C18XT.LIZ();
                splashAdViewEventDispatcherLIZ2.getClass();
                if (c18yd2.L == -101) {
                    Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                    C21331618Tf.LIZ().getClass();
                    SplashMonitorEventManager.LIZLLL(c18yd2, "bdas_show_over");
                } else {
                    HashMap<String, Object> map = new HashMap<>();
                    HashMap<String, Object> map2 = new HashMap<>();
                    if (C18WZ.LJIJ == 1) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    map2.put("awemelaunch", Integer.valueOf(i));
                    map2.put("show_type", "not_real_time");
                    SplashAdViewEventDispatcher.LIZ(map2, c18yd2);
                    map.put("duration", Long.valueOf(System.currentTimeMillis() - splashAdViewEventDispatcherLIZ2.LIZ));
                    map.put("is_ad_event", ProfileManager.VERSION);
                    if (!TextUtils.isEmpty(c18yd2.getLogExtra())) {
                        String logExtra = c18yd2.getLogExtra();
                        Intrinsics.checkNotNullExpressionValue(logExtra, "splashAd.logExtra");
                        map.put("log_extra", logExtra);
                    }
                    map.put("ad_fetch_time", Long.valueOf(c18yd2.c));
                    C18XO.LIZ().LIZLLL(c18yd2, 0L, "show_over", map, map2);
                    SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[show_over]埋点", c18yd2.k);
                }
            }
            c18yn.LIZ();
            C18ZQ c18zq = c18yn.LIZ;
            if (!c18yd2.LJJJJI() || TextUtils.isEmpty(c18yd2.V1)) {
                i2 = 0;
            }
            c18yd2.LJJIJL();
            c18zq.LLIIIL(new C18ZT(i2, false));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Object obj;
        Object obj2;
        String launchModel;
        super.onAttachedToWindow();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SplashAdLogger.SHOW.d("BDASplashView2", "setSplashShowTime: ");
        C18WS.LIZJ().LIZ = jCurrentTimeMillis;
        C18WR c18wrLJII = C18WR.LJII();
        c18wrLJII.LIZ.LIZIZ(jCurrentTimeMillis, "bidding_realtime_show_time");
        c18wrLJII.LIZJ();
        this.r = jCurrentTimeMillis;
        this.f4465t.getClass();
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        C18XT.LIZ().LIZ = jCurrentTimeMillis;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.18ZI
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                C18ZD c18zd = this.a;
                C18XA c18xa = c18zd.f4465t;
                ((C18YN) c18xa).LIZ.Y2(c18zd.s);
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        C18W1.LIZIZ().LIZ(1000, this.s.k);
        C18WI.LIZIZ(this.s);
        C18TP c18tp = C18WZ.LJJIIJ;
        if (c18tp != null) {
            com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger.COMMON.d("SplashSDKManager", "onAdViewAttached");
            ((C18TO) c18tp).LIZ.getClass();
        }
        if (this.s.LJJJJJ()) {
            SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
            C18YD splashAd = this.s;
            splashAdViewEventDispatcherLIZ.getClass();
            Intrinsics.checkNotNullParameter(splashAd, "splashAd");
            if (splashAd.L == -101) {
                Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                SplashMonitorEventManager.LIZLLL(splashAd, "bdas_show");
                return;
            }
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> map2 = new HashMap<>();
            map.put("show_expected", Integer.valueOf(splashAd.j));
            map.put("ad_platform", Integer.valueOf(splashAd.u2));
            C18XO.LIZ().getClass();
            int iLIZIZ = C18XO.LIZIZ(splashAd);
            map.put("compliance_type", Integer.valueOf(iLIZIZ));
            map.put("real_compliance_type", Integer.valueOf(SplashAdViewEventDispatcher.LIZJ(splashAd.p, iLIZIZ)));
            map.put("show_type", "not_real_time");
            boolean z = splashAd.L1;
            String str = ProfileManager.VERSION;
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_rt_creative", obj);
            if (splashAd.P1) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_cache_show", obj2);
            if (!splashAd.T1) {
                str = "0";
            }
            map.put("is_from_realtime_v1", str);
            C1571770qtY c1571770qtY = C1571770qtY.a;
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BaseSdkServiceManager.getService$default(c1571770qtY, IAppContextDepend.class, null, 2, null);
            if (iAppContextDepend == null || (launchModel = iAppContextDepend.getLaunchModel()) == null) {
                launchModel = "";
            }
            map.put("launch_mode", launchModel);
            int i = 1;
            if (C18WZ.LJIJ != 1) {
                i = 2;
            }
            map.put("awemelaunch", Integer.valueOf(i));
            map.put("ad_sequence", Integer.valueOf(C18WR.LJII().LJIIJ()));
            SplashAdViewEventDispatcher.LIZ(map, splashAd);
            C18XO.LIZ().LIZLLL(splashAd, 0L, "show", map2, map);
            IAdTrackerDepend iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(c1571770qtY, IAdTrackerDepend.class, null, 2, null);
            if (iAdTrackerDepend != null) {
                iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("show", splashAd.G, splashAd.k, splashAd.getLogExtra(), null, true, -1L, null));
            }
            SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[show]埋点", splashAd.k);
        }
    }

    public void setSplashAdInteraction(C18XA c18xa) {
        this.f4465t = c18xa;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            LJIIL();
        }
    }

    private void setupWifiPreloadHindLayout(C18YD c18yd) {
        String str = c18yd.T;
        if (!TextUtils.isEmpty(str)) {
            this.g.setVisibility(0);
            this.g.setText(str);
        }
    }

    public final C18ZT LJIILJJIL(boolean z) {
        C18YD c18yd = this.s;
        int i = 0;
        if (c18yd == null) {
            return new C18ZT(0, z);
        }
        C18ZC c18zc = c18yd.S;
        if (c18zc != null) {
            i = c18zc.LJIIJ;
        }
        c18yd.LJJIJL();
        return new C18ZT(i, z);
    }

    private void setupHalfScreenBannerStyle(C18YD c18yd) {
        if (c18yd.LJJJJLI()) {
            View view = this.b;
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            view.setLayerType(2, paint);
        }
    }

    private void setupSkipButtonHitArea(C18YD c18yd) {
        C18ZC c18zc = c18yd.S;
        if (c18zc != null && this.k.getVisibility() == 0 && this.k.getParent() != null) {
            LinearLayout linearLayout = this.k;
            int i = c18zc.LIZIZ;
            int i2 = c18zc.LIZJ;
            AObjectS135S0000000_44 aObjectS135S0000000_44 = new AObjectS135S0000000_44(18);
            if (linearLayout != null) {
                View view = (View) linearLayout.getParent();
                TimonTransmit.android_view_View_post(view, new RunnableC21347718Zk(view, linearLayout, i, i, i2, i2, aObjectS135S0000000_44));
            }
            this.i.setPaddingRelative(0, 0, 0, c18zc.LIZIZ);
        }
    }

    private void setupThemeStyle(C18YD c18yd) {
        int i = c18yd.V0;
        if (i == 2) {
            RelativeLayout relativeLayout = this.a;
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            relativeLayout.setLayerType(2, paint);
            setupHalfScreenBannerStyle(c18yd);
            return;
        }
        if (i != 1) {
            return;
        }
        setupHalfScreenBannerStyle(c18yd);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.bda1", "com_ss_android_ad_splash_core_BDASplashView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setupAdLabelLayout(C18YD c18yd) {
        C18ZO c18zo = c18yd.R;
        if (c18zo == null) {
            return;
        }
        if (!TextUtils.isEmpty(c18zo.LIZLLL)) {
            this.f4464m.setText(c18zo.LIZLLL);
        }
        if (!TextUtils.isEmpty(c18zo.LIZJ)) {
            this.f4464m.setTextColor(C21342318Xi.LJIILIIL(c18zo.LIZJ, "#ffffff"));
        }
        if (!TextUtils.isEmpty(c18zo.LIZ)) {
            GradientDrawable gradientDrawableLIZJ = C2198208cb.LIZJ(2, getContext());
            gradientDrawableLIZJ.setColor(C21342318Xi.LJIILIIL(c18zo.LIZ, "#32222222"));
            this.f4464m.setBackground(gradientDrawableLIZJ);
        }
    }

    private void setupSkipLayout(C18YD c18yd) {
        int i = (int) (this.p / 1000);
        this.x = i;
        this.n.setText(String.valueOf(i));
        this.n.setDuration(this.p);
        C18ZC c18zc = c18yd.S;
        if (c18zc != null && !TextUtils.isEmpty(c18zc.LJII)) {
            this.k.setVisibility(0);
            this.v = c18zc.LJII;
            this.o = c18zc.LJIIIIZZ;
            this.w = c18zc.LIZ;
            this.l.setText(LJIILLIIL(this.x));
            if (!TextUtils.isEmpty(c18zc.LJFF)) {
                this.l.setTextColor(C21342318Xi.LJIILIIL(c18zc.LJFF, "#ffffff"));
                this.n.setTextColor(C21342318Xi.LJIILIIL(c18zc.LJFF, "#ffffff"));
            }
            if (!TextUtils.isEmpty(c18zc.LJI)) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                GradientDrawable gradientDrawableLIZJ = C2198208cb.LIZJ(12, getContext());
                int iLJIILIIL = C21342318Xi.LJIILIIL(c18zc.LJI, "#32222222");
                gradientDrawableLIZJ.setColor(iLJIILIIL);
                gradientDrawable.setColor(iLJIILIIL);
                this.l.setBackground(gradientDrawableLIZJ);
                this.n.setBackground(gradientDrawable);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS41S0100000_3(this, 469));
        } else {
            this.k.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(10, -1);
            int iLIZIZ = (int) C2198208cb.LIZIZ(getContext(), 16.0f);
            layoutParams.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 16.0f), iLIZIZ, 0);
            layoutParams.addRule(21, -1);
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(iLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
        }
        C0X7D.LIZ(this.k, this.l.getText());
        if (C18WZ.LJIIIIZZ != null) {
            getContext();
        }
    }

    public final CharSequence LJIILLIIL(int i) {
        int i2;
        if (i < 0) {
            i = 0;
        }
        C18YD c18yd = this.s;
        C18ZO c18zo = c18yd.R;
        if (c18zo != null) {
            if (c18zo.LIZIZ == 3) {
                if (c18yd.LJJJJ()) {
                    return LJIILL(14, 18, this.v, "#4DFFFFFF", String.format("%02d%s", Integer.valueOf(i), this.w));
                }
                if (this.s.LJJIIZI()) {
                    int i3 = (int) (this.p / 1000);
                    C18ZC c18zc = this.s.S;
                    if (c18zc != null) {
                        i2 = c18zc.LJIIIZ;
                    } else {
                        i2 = 0;
                    }
                    if (i > i3 - i2) {
                        return LJIILL(14, 18, "广告", "#4DFFFFFF", String.format("%02d%s", Integer.valueOf(i), this.w));
                    }
                    return LJIILL(14, 18, this.v, "#4DFFFFFF", String.format("%02d%s", Integer.valueOf(i), this.w));
                }
                return this.v;
            }
            if (c18zo.LIZIZ == 2) {
                if (this.o) {
                    String str = String.format("%d%s", Integer.valueOf(i), this.w);
                    if (this.s.LJJJJLI()) {
                        return LJIILL(13, 16, str, "#66222222", this.v);
                    }
                    return LJIILL(13, 16, str, "#66F8F8F8", this.v);
                }
                return this.v;
            }
        }
        if (this.o) {
            return String.format("%d%s %s", Integer.valueOf(i), this.w, this.v);
        }
        return this.v;
    }

    @Override // X.C0IOF
    public final void handleMsg(Message message) {
        InterfaceC21346718Za interfaceC21346718Za;
        int i = message.what;
        if (i == 1) {
            if (!this.D) {
                C18ZF c18zf = this.z;
                if (c18zf != null) {
                    c18zf.g = new AObjectS522S0100000_44(this, 41);
                    C18ZZ c18zz = c18zf.f;
                    if ((c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null && interfaceC21346718Za.LIZIZ()) || c18zf.h) {
                        return;
                    }
                }
                LJIILIIL();
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        int i2 = this.x - 1;
        this.x = i2;
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash count down. display seconds left: ");
        sb.append(this.x);
        splashAdLogger.d("BDASplashView2", StringBuilderCache.release(sb));
        if (i2 == 0) {
            PthreadTimer pthreadTimer = this.y;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
                this.y = null;
                return;
            }
            return;
        }
        if (this.l.getVisibility() == 0 && this.o) {
            this.l.setText(LJIILLIIL(i2));
        }
        if (this.n.getVisibility() != 0) {
            return;
        }
        C10949049w c10949049w = this.n;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(i2);
        c10949049w.setText(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJ(C18YD splashAd) {
        boolean zLIZJ;
        VideoSplashAdMaterialViewHolder videoSplashAdMaterialViewHolder;
        int iIntValue;
        this.s = splashAd;
        ColorDrawable colorDrawable = null;
        try {
            LJIIIZ();
            if (C18WZ.LJIIIIZZ != null && !splashAd.LJJJJLI()) {
                new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
                View view = this.b;
                C18X5 c18x5 = C18WZ.LJIIIIZZ;
                boolean zLJJJJLI = splashAd.LJJJJLI();
                ((C21341418Wz) c18x5).getClass();
                if (!zLJJJJLI) {
                    colorDrawable = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
                }
                view.setBackgroundDrawable(colorDrawable);
            } else if ((C18WZ.LIZLLL().LIZIZ & 1) != 0 && C18WZ.LJJIJ != null) {
                this.b.setBackgroundDrawable(C18WZ.LJJIJ);
            } else if (C18WZ.LJIIIZ != 0) {
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(getContext(), C18WZ.LJIIIZ).getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
                this.b.setBackgroundDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.bda1", "bispad", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!C18WZ.LIZLLL().LJJIII && C18WZ.LJIIIIZZ != null) {
            int i = splashAd.P0;
            if (i == 4) {
                this.f.setVisibility(4);
            } else {
                ImageView imageView = this.f;
                if (i != 4) {
                    iIntValue = ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(0))).intValue();
                } else {
                    iIntValue = com.ss.android.ugc.aweme.R.drawable.__res_0x7f080d8a;
                }
                C21346118Yu.LIZJ(iIntValue, imageView, new Function2() { // from class: X.0jkg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((ImageView) obj).setImageDrawable((Drawable) obj2);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        setClickable(true);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS256S0000000_44(1));
        C18ZS c18zs = this.B;
        if (c18zs != null) {
            if (c18zs.LIZ.getParent() == null) {
                SplashAdLogger.SHOW.d("SplashAdMaterialViewManager", "素材层root view未添加到父view");
            } else {
                FrameLayout rootView = c18zs.LIZ;
                Intrinsics.checkNotNullParameter(splashAd, "splashAd");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                ViewStub viewStub = new ViewStub(rootView.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new ViewGroup.LayoutParams(-1, -1));
                if (splashAd.s != null) {
                    rootView.addView(viewStub);
                }
                if (splashAd.LJJJJJ()) {
                    Context context = rootView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "parent.context");
                    ImageSplashAdMaterialViewHolder imageSplashAdMaterialViewHolder = new ImageSplashAdMaterialViewHolder(context, this);
                    View view2 = (View) imageSplashAdMaterialViewHolder.LJII.getValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, -1));
                    rootView.addView(view2);
                    videoSplashAdMaterialViewHolder = imageSplashAdMaterialViewHolder;
                } else if (splashAd.LJJJJL()) {
                    C0ZRH c0zrh = new C0ZRH(rootView.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0zrh, new ViewGroup.LayoutParams(-1, -1));
                    rootView.addView(c0zrh);
                    videoSplashAdMaterialViewHolder = new VideoSplashAdMaterialViewHolder(c0zrh, this);
                }
                videoSplashAdMaterialViewHolder.LIZIZ = viewStub;
                c18zs.LIZIZ = videoSplashAdMaterialViewHolder;
                zLIZJ = videoSplashAdMaterialViewHolder.LIZJ(splashAd);
            }
            zLIZJ = false;
        } else {
            zLIZJ = false;
        }
        if (zLIZJ) {
            this.p = splashAd.LJJIZ();
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("数据绑定成功，广告展示时长为 ");
            sb.append(this.p);
            sb.append(" ms");
            splashAdLogger.aLogI("BDASplashView2", StringBuilderCache.release(sb), splashAd.k);
            setupUIWidgets(splashAd);
            setupThemeStyle(splashAd);
            return true;
        }
        SplashAdLogger.SHOW.aLogI("BDASplashView2", "数据绑定失败，检查广告数据是否有问题", splashAd.k);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(long r13) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18ZD.LJIJ(long):void");
    }

    public final void LJIJI(C18ZT c18zt) {
        Object obj;
        Object obj2;
        AbstractC21344418Yd abstractC21344418Yd;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.k, iArr);
        c18zt.LIZJ = new Point(iArr[0] + (this.k.getWidth() / 2), iArr[1] + (this.k.getHeight() / 2));
        SplashAdLogger.SHOW.aLogI("BDASplashView2", "跳过了广告", this.s.k);
        QmiHandler.removeMessages2(this.u, 1);
        C18ZF c18zf = this.z;
        if (c18zf != null) {
            c18zf.LJFF(1);
        }
        this.q = 2;
        C18ZS c18zs = this.B;
        if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
            abstractC21344418Yd.stop(2);
        }
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
        C18YD c18yd = this.s;
        splashAdViewEventDispatcherLIZ.getClass();
        SplashAdViewEventDispatcher.LJII(c18yd, 1);
        C18XA c18xa = this.f4465t;
        C18YD splashAd = this.s;
        C18YN c18yn = (C18YN) c18xa;
        if (!c18yn.LIZIZ) {
            SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ2 = C18XT.LIZ();
            splashAdViewEventDispatcherLIZ2.getClass();
            Intrinsics.checkNotNullParameter(splashAd, "splashAd");
            if (splashAd.L == -101) {
                Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                SplashMonitorEventManager.LIZLLL(splashAd, "bdas_skip");
            } else {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("ad_platform", Integer.valueOf(splashAd.u2));
                    C18XO.LIZ().getClass();
                    int iLIZIZ = C18XO.LIZIZ(splashAd);
                    jSONObject2.putOpt("compliance_type", Integer.valueOf(iLIZIZ));
                    jSONObject2.putOpt("real_compliance_type", Integer.valueOf(SplashAdViewEventDispatcher.LIZJ(splashAd.p, iLIZIZ)));
                    jSONObject2.putOpt("load_type", Integer.valueOf(splashAd.F));
                    String str = "0";
                    if (!splashAd.LJJJJI()) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    jSONObject2.putOpt("is_topview", obj);
                    if (!splashAd.T1) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    jSONObject2.putOpt("is_from_realtime_v1", obj2);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = splashAdViewEventDispatcherLIZ2.LIZ;
                    long j2 = jCurrentTimeMillis - j;
                    if (j != 0 && splashAd.LJFF() == 2) {
                        jSONObject2.putOpt("duration", Long.valueOf(j2));
                    }
                    if (splashAd.LJJJJI()) {
                        str = ProfileManager.VERSION;
                    }
                    jSONObject2.putOpt("is_topview", str);
                    if (splashAd.LJJJJI() && !TextUtils.isEmpty(splashAd.V1)) {
                        jSONObject2.putOpt("section", "splash");
                    }
                    Point point = c18zt.LIZJ;
                    if (point != null) {
                        jSONObject2.putOpt("click_x", Integer.valueOf(point.x));
                        jSONObject2.putOpt("click_y", Integer.valueOf(point.y));
                    }
                    jSONObject2.putOpt("show_time", Long.valueOf(System.currentTimeMillis() - splashAdViewEventDispatcherLIZ2.LIZ));
                    SplashAdViewEventDispatcher.LIZIZ(jSONObject2, splashAd);
                    jSONObject.putOpt("ad_extra_data", jSONObject2);
                    if (splashAd.LJFF() == 0) {
                        jSONObject.putOpt("show_time", Long.valueOf(j2));
                    }
                    if (!C20464714vi.LIZIZ(splashAd.getLogExtra())) {
                        jSONObject.putOpt("log_extra", splashAd.getLogExtra());
                    }
                    if (c18zt.LIZ == 1) {
                        jSONObject.putOpt("refer", "slide_up");
                    }
                    jSONObject.putOpt("is_ad_event", ProfileManager.VERSION);
                    jSONObject.put("ad_fetch_time", splashAd.c);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ev.SplashAdViewEventDispatcher", "adSendSkipEvent", "java/lang/Exception", ProfileManager.VERSION);
                    SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendSkipEvent: ");
                    sb.append(e.getMessage());
                    splashAdLogger.e("SplashAdViewEventDispatcher", StringBuilderCache.release(sb));
                }
                C18XO.LIZ().onEvent(splashAd.k, "splash_ad", FreeSpaceBox.TYPE, jSONObject);
                SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[skip]埋点", splashAd.k);
            }
            c18yn.LIZ();
            c18yn.LIZ.LLIIIL(c18zt);
        }
    }

    public C18ZD(Context context) {
        super(context);
        this.q = -1;
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "BDASplashView2_<init>_mHandler");
        this.u = c0ioe;
        this.x = 0;
        this.D = false;
        ((ArrayList) SplashViewNotificationCenter.LIZIZ.getValue().LIZ).clear();
        View view = new View(context);
        this.b = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RelativeLayout.LayoutParams(-1, -1));
        addView(this.b);
        View view2 = new View(context);
        this.c = view2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new RelativeLayout.LayoutParams(-1, -1));
        this.c.setVisibility(8);
        this.a = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new RelativeLayout.LayoutParams(-1, -1));
        Space space = new Space(context);
        this.e = space;
        space.setId(com.ss.android.ugc.aweme.R.id.ys4);
        SceneContextHookUtil.setViewInvokePoint(space, "com.ss.android.ad.splash.core.BDASplashView2.initViews()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
        this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f061a95));
        this.e.setVisibility(4);
        this.d = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(2, this.e.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
        FrameLayout frameLayout = this.d;
        frameLayout.setId(com.ss.android.ugc.aweme.R.id.ys1);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ad.splash.core.BDASplashView2.initViews()");
        this.f = new ImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        int iLIZIZ = (int) C2198208cb.LIZIZ(context, 14.0f);
        layoutParams3.setMargins(iLIZIZ, (int) C2198208cb.LIZIZ(context, 14.0f), 0, 0);
        layoutParams3.setMarginStart(iLIZIZ);
        layoutParams3.setMarginEnd(0);
        this.f.setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams3);
        this.i = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        this.i.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams4);
        View view3 = new View(context);
        this.j = view3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, new RelativeLayout.LayoutParams(-1, -1));
        Space space2 = new Space(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, 1);
        layoutParams5.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space2, layoutParams5);
        this.k = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(context, 36.0f));
        int iLIZIZ2 = (int) C2198208cb.LIZIZ(context, 10.0f);
        layoutParams6.setMargins(0, (int) C2198208cb.LIZIZ(context, 8.0f), iLIZIZ2, 0);
        layoutParams6.setMarginStart(0);
        layoutParams6.setMarginEnd(iLIZIZ2);
        this.k.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams6);
        this.k.setVisibility(8);
        LinearLayout linearLayout = this.k;
        linearLayout.setId(com.ss.android.ugc.aweme.R.id.ytk);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ad.splash.core.BDASplashView2.initViews()");
        this.l = new TextView(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(context, 24.0f));
        try {
            this.l.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f085c78);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.bda1", "invie", "java/lang/RuntimeException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.l.setPaddingRelative((int) C2198208cb.LIZIZ(context, 10.0f), 0, (int) C2198208cb.LIZIZ(context, 10.0f), 0);
        layoutParams7.gravity = 17;
        this.l.setGravity(17);
        this.l.setTextSize(1, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams7);
        this.k.addView(this.l);
        this.g = new TextView(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        int iLIZIZ3 = (int) C2198208cb.LIZIZ(context, 11.0f);
        layoutParams8.setMargins(0, (int) C2198208cb.LIZIZ(context, 17.0f), iLIZIZ3, 0);
        layoutParams8.setMarginStart(0);
        layoutParams8.setMarginEnd(iLIZIZ3);
        this.g.setPaddingRelative(3, 3, 3, 3);
        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        this.g.setShadowLayer(12.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7f000000"));
        this.g.setTextSize(1, 12.0f);
        this.g.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams8);
        TextView textView = this.g;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setImportantForAccessibility(2);
        this.n = new C10949049w(context);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams((int) C2198208cb.LIZIZ(context, 40.0f), (int) C2198208cb.LIZIZ(context, 40.0f));
        int iLIZIZ4 = (int) C2198208cb.LIZIZ(context, 44.0f);
        layoutParams9.setMargins(0, (int) C2198208cb.LIZIZ(context, 30.0f), iLIZIZ4, 0);
        layoutParams9.setMarginStart(0);
        layoutParams9.setMarginEnd(iLIZIZ4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, layoutParams9);
        this.n.setGravity(17);
        this.n.setTextSize(1, 18.0f);
        this.n.setVisibility(8);
        TextView textView2 = new TextView(context);
        this.f4464m = textView2;
        textView2.setPaddingRelative((int) C2198208cb.LIZIZ(context, 4.0f), (int) C2198208cb.LIZIZ(context, 2.0f), (int) C2198208cb.LIZIZ(context, 4.0f), (int) C2198208cb.LIZIZ(context, 2.0f));
        this.f4464m.setTextSize(1, 10.0f);
        TextView textView3 = this.f4464m;
        textView3.setId(com.ss.android.ugc.aweme.R.id.ysv);
        SceneContextHookUtil.setViewInvokePoint(textView3, "com.ss.android.ad.splash.core.BDASplashView2.initViews()");
        this.f4464m.setVisibility(8);
        addView(this.a);
        this.a.addView(this.d);
        FrameLayout frameLayout2 = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.d.addView(frameLayout2);
        this.B = new C18ZS(frameLayout2);
        this.h = new View(context);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams10.addRule(2, this.e.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams10);
        this.a.addView(this.h);
        this.a.addView(this.e);
        if (!C18WZ.LIZLLL().LJJIII) {
            this.i.addView(this.f);
            this.i.addView(space2);
            this.a.addView(this.i);
            this.g.setText(com.ss.android.ugc.aweme.R.string.__res_0x7f118503);
            this.l.setText(com.ss.android.ugc.aweme.R.string.__res_0x7f118501);
        } else {
            this.a.addView(this.j);
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    private void setupUIWidgets(C18YD c18yd) {
        if (!C18WZ.LIZLLL().LJJIII) {
            setupSkipLayout(c18yd);
            setupWifiPreloadHindLayout(c18yd);
            setupAdLabelLayout(c18yd);
            C18ZO c18zo = c18yd.R;
            if (c18zo != null) {
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开屏新样式，position:");
                sb.append(c18zo.LIZIZ);
                splashAdLogger.aLogI("BDASplashView2", StringBuilderCache.release(sb), 0L);
                C2198208cb.LJ(this.g);
                C2198208cb.LJ(this.f4464m);
                C2198208cb.LJ(this.k);
                int i = c18zo.LIZIZ;
                if (i != 1) {
                    if (i != 3) {
                        C2198208cb.LIZ(this.g, this.i);
                        C2198208cb.LIZ(this.k, this.i);
                        if (c18zo.LIZIZ != 0) {
                            this.f4464m.setVisibility(8);
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("西瓜 TV 样式，是否可点击: ");
                        sb2.append(c18yd.LJJJJ());
                        sb2.append(", 是否可跳过: ");
                        sb2.append(c18yd.LJJIIZI());
                        splashAdLogger.aLogI("BDASplashView2", StringBuilderCache.release(sb2), 0L);
                        if (!c18yd.LJJJJ() && !c18yd.LJJIIZI()) {
                            this.n.setVisibility(0);
                            C2198208cb.LIZ(this.n, this.i);
                        } else {
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(getContext(), 40.0f));
                            int iLIZIZ = (int) C2198208cb.LIZIZ(getContext(), 44.0f);
                            layoutParams.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 30.0f), iLIZIZ, 0);
                            layoutParams.setMarginStart(0);
                            layoutParams.setMarginEnd(iLIZIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, new LinearLayout.LayoutParams(-2, -1));
                            GradientDrawable gradientDrawableLIZJ = C2198208cb.LIZJ(20, getContext());
                            C18ZC c18zc = c18yd.S;
                            if (c18zc != null && !TextUtils.isEmpty(c18zc.LJI)) {
                                gradientDrawableLIZJ.setColor(C21342318Xi.LJIILIIL(c18zc.LJI, "#32222222"));
                            } else {
                                gradientDrawableLIZJ.setAlpha(153);
                                gradientDrawableLIZJ.setColor(ViewCompat.MEASURED_STATE_MASK);
                            }
                            this.l.setPaddingRelative((int) C2198208cb.LIZIZ(getContext(), 14.0f), (int) C2198208cb.LIZIZ(getContext(), 8.0f), (int) C2198208cb.LIZIZ(getContext(), 14.0f), (int) C2198208cb.LIZIZ(getContext(), 7.0f));
                            this.l.setBackground(gradientDrawableLIZJ);
                            this.l.setTextSize(1, 18.0f);
                            C2198208cb.LIZ(this.k, this.i);
                        }
                        if (!TextUtils.isEmpty(c18zo.LIZLLL) && (c18yd.LJJJJ() || !c18yd.LJJIIZI())) {
                            this.f4464m.setVisibility(0);
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C2198208cb.LIZIZ(getContext(), 40.0f), (int) C2198208cb.LIZIZ(getContext(), 22.0f));
                            layoutParams2.gravity = 8388691;
                            int iLIZIZ2 = (int) C2198208cb.LIZIZ(getContext(), 8.0f);
                            layoutParams2.setMargins(iLIZIZ2, 0, 0, (int) C2198208cb.LIZIZ(getContext(), 8.0f));
                            layoutParams2.setMarginStart(iLIZIZ2);
                            layoutParams2.setMarginEnd(0);
                            this.f4464m.setGravity(17);
                            GradientDrawable gradientDrawableLIZJ2 = C2198208cb.LIZJ(4, getContext());
                            if (!TextUtils.isEmpty(c18zo.LIZ)) {
                                gradientDrawableLIZJ2.setColor(C21342318Xi.LJIILIIL(c18zo.LIZ, "#32222222"));
                            } else {
                                gradientDrawableLIZJ2.setColor(ViewCompat.MEASURED_STATE_MASK);
                                gradientDrawableLIZJ2.setAlpha(153);
                            }
                            this.f4464m.setBackground(gradientDrawableLIZJ2);
                            if (!TextUtils.isEmpty(c18zo.LIZJ)) {
                                this.f4464m.setTextColor(C21342318Xi.LJIILIIL(c18zo.LIZJ, "#ffffff"));
                            } else {
                                this.f4464m.setTextColor(-1);
                            }
                            this.f4464m.setTextSize(1, 12.0f);
                            this.f4464m.setText(c18zo.LIZLLL);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f4464m, layoutParams2);
                            C2198208cb.LIZ(this.f4464m, this.d);
                        }
                    }
                } else {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams3.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 14.0f), 0, 0);
                    layoutParams3.setMarginStart(0);
                    layoutParams3.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams3);
                    C2198208cb.LIZ(this.g, this.i);
                    C2198208cb.LIZ(this.k, this.i);
                    if (this.f.getVisibility() == 0) {
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                        int iLIZIZ3 = (int) C2198208cb.LIZIZ(getContext(), 15.0f);
                        layoutParams4.setMargins(iLIZIZ3, (int) C2198208cb.LIZIZ(getContext(), 6.0f), 0, 0);
                        layoutParams4.setMarginStart(iLIZIZ3);
                        layoutParams4.setMarginEnd(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams4);
                    }
                    if (this.g.getVisibility() == 0) {
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                        this.g.setTextSize(1, 13.0f);
                        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
                        int iLIZIZ4 = (int) C2198208cb.LIZIZ(getContext(), 9.0f);
                        layoutParams5.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 8.5f), iLIZIZ4, 0);
                        layoutParams5.setMarginStart(0);
                        layoutParams5.setMarginEnd(iLIZIZ4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams5);
                        this.g.setPaddingRelative(3, 3, 3, 3);
                        this.g.setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a6000000"));
                    }
                    if (this.k.getVisibility() == 0) {
                        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(getContext(), 36.0f));
                        int iLIZIZ5 = (int) C2198208cb.LIZIZ(getContext(), 15.0f);
                        layoutParams6.setMargins(0, 0, iLIZIZ5, 0);
                        layoutParams6.setMarginStart(0);
                        layoutParams6.setMarginEnd(iLIZIZ5);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams6);
                        this.l.setTextSize(1, 13.0f);
                    }
                }
            }
            setupSkipButtonHitArea(c18yd);
            return;
        }
        C18ZP c18zp = new C18ZP(c18yd.S, c18yd.R, c18yd.LJJIZ());
        c18zp.LIZLLL = c18yd.T;
        c18zp.LJ = c18yd.P0;
        c18zp.LJFF = c18yd.LJJJJLI();
        c18zp.LJI = c18yd.LJJJJ();
        c18zp.LJII = c18yd.LJJIIZI();
        c18yd.LJJIJL();
        C21346618Yz c21346618Yz = new C21346618Yz(getContext(), c18zp, new C18ZJ(this));
        this.C = c21346618Yz;
        View interactStub = this.j;
        Intrinsics.checkNotNullParameter(interactStub, "interactStub");
        c21346618Yz.LIZ.LIZ();
        C0X7D.LJIIIZ(interactStub, c21346618Yz.LIZ);
    }

    @Override // X.C18YV
    public final void LJIIIIZZ(C18YQ c18yq, int i) throws JSONException {
        C18YT c18yt = new C18YT();
        c18yt.LJ = i;
        if (c18yq != null) {
            c18yt.LJIIIZ = c18yq;
        }
        LJIIJJI(this.s, c18yt, false);
    }

    @Override // X.C18YX
    public final void LJII(long j, boolean z) {
        ViewTreeObserverOnPreDrawListenerC21345718Yq viewTreeObserverOnPreDrawListenerC21345718Yq;
        ViewGroup viewGroupLIZ;
        ((C18YN) this.f4465t).LIZ.LLZZJLIL();
        C18YD c18yd = this.s;
        if (c18yd != null && c18yd.q != null) {
            Context context = getContext();
            if (context != null) {
                viewTreeObserverOnPreDrawListenerC21345718Yq = new ViewTreeObserverOnPreDrawListenerC21345718Yq(context, c18yd);
            } else {
                viewTreeObserverOnPreDrawListenerC21345718Yq = null;
            }
            this.A = viewTreeObserverOnPreDrawListenerC21345718Yq;
            if (this.d != null && (viewGroupLIZ = viewTreeObserverOnPreDrawListenerC21345718Yq.LIZ()) != null) {
                this.d.addView(viewGroupLIZ);
            }
        }
        if (z) {
            TimonTransmit.android_view_View_post(this, new ARunnableS12S0100100_44(this, j, 0));
        } else {
            LJIJ(j);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) throws JSONException {
        int iLJFF;
        int i2;
        if (!C18WZ.LIZLLL().LJJIII && i == 4) {
            if (this.s.LJJIIZI()) {
                long j = this.x * 1000;
                long j2 = this.p;
                C18ZC c18zc = this.s.S;
                if (c18zc != null) {
                    i2 = c18zc.LJIIIZ;
                } else {
                    i2 = 0;
                }
                if (j <= j2 - (i2 * 1000)) {
                    LJIJI(LJIILJJIL(false));
                }
            }
        } else if ((i == 23 || i == 66) && this.s.LJJJJ() && ((iLJFF = this.s.LJFF()) == 0 || iLJFF == 1 || iLJFF == 2 || iLJFF == 6)) {
            C18YD c18yd = this.s;
            SplashAdLogger.SHOW.aLogI("BDASplashView2", "点击了广告", c18yd.k);
            C18YT c18yt = new C18YT();
            int i3 = (int) 0.0f;
            c18yt.LIZ(i3, i3);
            c18yt.LIZIZ = true;
            c18yt.LIZ = "click_normal_area";
            C18ZG.LIZ(c18yd, this.k, i3, i3, c18yt);
            ((C18YN) this.f4465t).LIZIZ(c18yd, new C18YS(c18yt), new AObjectS522S0100000_44(this, 42));
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void LJIIJJI(C18YD c18yd, C18YT c18yt, boolean z) throws JSONException {
        SplashAdLogger.SHOW.aLogI("BDASplashView2", "点击了广告", c18yd.k);
        c18yt.LJFF = z;
        c18yt.LIZ = "click_normal_area";
        ((C18YN) this.f4465t).LIZIZ(c18yd, new C18YS(c18yt), new AObjectS522S0100000_44(this, 43));
    }

    @Override // X.C18YV
    public final void LIZIZ(C18YQ c18yq, int i, PointF pointF, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        C18YT c18yt = new C18YT();
        c18yt.LJ = i;
        if (c18yq != null) {
            c18yt.LJIIIZ = c18yq;
        }
        int i2 = (int) pointF.x;
        int i3 = (int) pointF.y;
        C18ZG.LIZ(this.s, this.k, i2, i3, c18yt);
        c18yt.LJIIIIZZ = jSONObject;
        c18yt.LJII = jSONObject2;
        c18yt.LIZIZ = true;
        c18yt.LIZ(i2, i3);
        LJIIJJI(this.s, c18yt, true);
    }

    public final SpannableString LJIILL(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("丨");
        sb.append(str3);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(18, true), 0, str.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(i, true), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(i2, true), str.length() + 1, spannableString.length(), 33);
        int iMax = Math.max(18, Math.max(i, i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - 18)) / 2)), 0, str.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - i)) / 2)), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - i2)) / 2)), str.length() + 1, spannableString.length(), 33);
        return spannableString;
    }
}
