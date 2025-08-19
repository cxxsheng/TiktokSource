package X;

import Y.ACListenerS258S0000000_2;
import Y.ACListenerS48S0100000_11;
import Y.ARunnableS7S0210000_11;
import Y.AUListenerS39S0110000_11;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioManager;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.0J50, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J50 extends C0J3X {
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1613m;
    public int n;
    public int o;
    public int p;
    public int q;
    public float r;
    public BdpTitleBarService s;

    /* renamed from: t, reason: collision with root package name */
    public C0J51 f1614t;
    public MiniAppLaunchConfig u;
    public BdpAppContext v;
    public C0J5D w;
    public boolean x;
    public AudioManager y;

    public int getContainerInitHeight() {
        return this.k;
    }

    public final boolean LJFF() {
        if (this.k == this.j || this.h == 3) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        if (!this.u.isLaunchWithFloatStyle()) {
            if (this.u.isShowLiveWindow()) {
                LIZLLL(true);
                return;
            } else {
                ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).destroyLiveWindowView();
                return;
            }
        }
        if (this.i) {
            LIZLLL(true);
        } else {
            LIZJ(true);
        }
    }

    public final void LJIIIZ() {
        this.d = true;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, (Property<C0J50, Float>) View.Y, this.j, r2 - this.k).setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J5C
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.d = false;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J57
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C0J50 c0j50 = this.a;
                c0j50.LJIIJJI(c0j50.u.getCloseOnTouchOutside());
            }
        });
        duration.start();
    }

    public final void LIZIZ() {
        boolean zIsLaunchWithFloatStyle = this.u.isLaunchWithFloatStyle();
        boolean zIsShowLiveWindow = this.u.isShowLiveWindow();
        if (!zIsLaunchWithFloatStyle && !zIsShowLiveWindow) {
            return;
        }
        if (this.y == null) {
            this.y = (AudioManager) ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication().getSystemService("audio");
        }
        if (this.h == 1 && !LJFF()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.y, null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.y, null, 3, 3);
        }
    }

    public void setCallback(C0J5D c0j5d) {
        this.w = c0j5d;
    }

    public C0J50(Context context) {
        super(context);
        this.g = true;
        this.h = 3;
        this.i = true;
        this.f1613m = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public final void LJIIJJI(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) getParent(), new ACListenerS48S0100000_11(this, 28));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS258S0000000_2(6));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) getParent(), null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        }
    }

    @Override // X.C0J3X, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.MiniAppContainerView", "com_minigame_merge_miniapp_view_MiniAppContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        if (this.u.isOutsideColorAlphaGradient() && this.l != 0 && this.k != 0) {
            int outsideColorInitAlpha = this.u.getOutsideColorInitAlpha();
            if (z) {
                outsideColorInitAlpha = (outsideColorInitAlpha * getLayoutParams().height) / this.l;
            } else if (getLayoutParams().height < this.k) {
                outsideColorInitAlpha = (outsideColorInitAlpha * getLayoutParams().height) / this.k;
            }
            ((View) getParent()).setBackgroundColor(Color.argb(outsideColorInitAlpha, this.o, this.p, this.q));
        }
    }

    public final int LJIIIIZZ(boolean z) {
        ObjectAnimator duration;
        if (!this.u.isLaunchWithFloatStyle()) {
            return 0;
        }
        if (z) {
            if (LJFF()) {
                return -1;
            }
            duration = ObjectAnimator.ofFloat(this, (Property<C0J50, Float>) View.Y, getY(), this.j - this.l).setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J54
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ((MiniGameViewService) this.a.v.getService(MiniGameViewService.class)).setCurrentXScreen(false);
                    this.a.LIZLLL(true);
                    ((JscCoreService) this.a.v.getService(JscCoreService.class)).sendOnXScreenSizeChange("enlargeEnd");
                }
            });
        } else {
            if (!LJFF()) {
                return -2;
            }
            duration = ObjectAnimator.ofFloat(this, (Property<C0J50, Float>) View.Y, getY(), this.j - this.k).setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J55
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ((MiniGameViewService) this.a.v.getService(MiniGameViewService.class)).setCurrentXScreen(true);
                    this.a.LIZJ(true);
                    ((JscCoreService) this.a.v.getService(JscCoreService.class)).sendOnXScreenSizeChange("reduceEnd");
                }
            });
        }
        boolean z2 = this.i;
        this.d = true;
        duration.addUpdateListener(new AUListenerS39S0110000_11(this, z2, 0));
        TimonTransmit.android_view_View_post(this, new ARunnableS7S0210000_11(this, duration, z, 0));
        return 1;
    }

    public final void LJIIJ(final int i) {
        this.d = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showExitAnimation autoClose: ");
        sb.append(true);
        sb.append(" originExitType: ");
        sb.append(i);
        BdpLogger.i("MiniAppContainerView", StringBuilderCache.release(sb));
        final ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, (Property<C0J50, Float>) View.Y, getY(), this.j).setDuration(350L);
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0J56
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ boolean a = true;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.c.d = false;
                if (this.a) {
                    boolean zLIZJ = C0J1Y.LIZJ(i);
                    boolean zLIZLLL = C0J1Y.LIZLLL(i);
                    C0J5D c0j5d = this.c.w;
                    if (c0j5d != null) {
                        if (zLIZJ) {
                            if (zLIZLLL) {
                                c0j5d.finish(203, i);
                                return;
                            } else {
                                c0j5d.finish(201, i);
                                return;
                            }
                        }
                        c0j5d.finish(101, i);
                    }
                }
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0J52
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IAppInfo appInfo = this.b.v.getAppInfo();
                if (appInfo != null && !appInfo.isGame()) {
                    layoutParams.height = (int) (this.b.j - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
                }
                C0J50 c0j50 = this.b;
                c0j50.LIZ(c0j50.i);
            }
        });
        duration.start();
    }

    public final void LIZJ(boolean z) {
        String schema;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (!z && this.h == 1 && this.j - getY() == this.k) {
            return;
        }
        BdpLogger.i("MiniAppContainerView", "changeToInitFloatState lastState:", Integer.valueOf(this.h), "layoutParams.height", Integer.valueOf(layoutParams.height), "mInitHeight:", Integer.valueOf(this.k));
        this.h = 1;
        LIZIZ();
        this.i = false;
        setY(this.j - this.k);
        LJI(true, false);
        LJIIJJI(this.u.getCloseOnTouchOutside());
        BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
        ((View) getParent()).setBackgroundColor(Color.argb(this.u.getOutsideColorInitAlpha(), this.o, this.p, this.q));
        if (this.v.getCurrentActivity() == null) {
            C0JTV.LIZJ("MiniAppContainerView", "activity is null when dismissLiveWindowView");
            return;
        }
        if (bdpMiniAppService == null || C0J5F.LIZIZ(this.v.getAppInfo().getAppId())) {
            return;
        }
        SchemaInfo schemeInfo = this.v.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schema = schemeInfo.toSchema();
        } else {
            schema = "";
        }
        bdpMiniAppService.dismissLiveWindowView(schema, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r8) {
        /*
            r7 = this;
            android.view.ViewGroup$LayoutParams r3 = r7.getLayoutParams()
            r2 = 3
            if (r8 != 0) goto L1b
            int r0 = r7.h
            if (r0 != r2) goto L1b
            int r0 = r7.j
            float r1 = (float) r0
            float r0 = r7.getY()
            float r1 = r1 - r0
            int r0 = r7.l
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L1b
            return
        L1b:
            r0 = 6
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r4 = 0
            java.lang.String r0 = "changeToMaxHeightState lastState:"
            r6[r4] = r0
            int r0 = r7.h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5 = 1
            r6[r5] = r0
            r1 = 2
            java.lang.String r0 = "layoutParams.height"
            r6[r1] = r0
            int r0 = r3.height
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6[r2] = r0
            r1 = 4
            java.lang.String r0 = "mMaxHeight:"
            r6[r1] = r0
            int r0 = r7.l
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 5
            r6[r0] = r1
            java.lang.String r3 = "MiniAppContainerView"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r6)
            r7.h = r2
            r7.LIZIZ()
            r7.i = r5
            int r1 = r7.l
            int r0 = r7.j
            int r0 = r0 - r1
            float r0 = (float) r0
            r7.setY(r0)
            r7.LJI(r4, r5)
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService> r0 = com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r2 = r1.getService(r0)
            com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService r2 = (com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService) r2
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 != 0) goto L7d
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r0 = "activity is null when showLiveWindowView"
            r1[r4] = r0
            X.C0JTV.LIZJ(r3, r1)
        L7c:
            return
        L7d:
            if (r2 == 0) goto L7c
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = X.C0J5F.LIZIZ(r0)
            if (r0 != 0) goto L7c
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            boolean r0 = r0.isSCGame()
            if (r0 != 0) goto Lad
            kotlin.Lazy<org.json.JSONObject> r0 = com.minigame.merge.miniapp.MiniGameCloudSettings.LIZ
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            java.lang.String r0 = r0.getAppId()
            boolean r0 = X.C481170InA.LIZIZ(r0)
            if (r0 == 0) goto Lb1
        Lad:
            boolean r0 = r7.x
            if (r0 == 0) goto L7c
        Lb1:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r0 = r0.getSchemeInfo()
            if (r0 == 0) goto Lc7
            java.lang.String r1 = r0.toSchema()
        Lc1:
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.v
            r2.showLiveWindowView(r0, r1)
            return
        Lc7:
            java.lang.String r1 = ""
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J50.LIZLLL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J50.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final boolean r7, boolean r8) {
        /*
            r6 = this;
            r4 = 1
            r3 = 0
            if (r7 == 0) goto L48
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r6.u
            boolean r0 = r0.getCloseOnTouchOutside()
            r6.LJIIJJI(r0)
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r6.u
            int r0 = r0.getOutsideColorInitAlpha()
            if (r0 == 0) goto L62
        L15:
            r5 = 1
        L16:
            com.minigame.merge.miniapp.business.ui.BdpTitleBarService r0 = r6.s
            com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar r1 = r0.getAbsGameTitleBar()
            if (r1 == 0) goto L26
            X.0J59 r0 = new X.0J59
            r0.<init>()
            r1.addOnLayoutChangeListener(r0)
        L26:
            com.minigame.merge.miniapp.business.ui.BdpTitleBarService r2 = r6.s
            X.0J5S r1 = new X.0J5S
            if (r7 == 0) goto L46
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r6.u
            boolean r0 = r0.getHideStatusBarWhenFloat()
            if (r0 == 0) goto L46
            r0 = 0
        L35:
            r1.<init>(r0, r4, r5, r7)
            r2.setState(r1)
            if (r8 == 0) goto L45
            r6.n = r3
            r6.d = r3
            r6.e = r3
            r6.f = r3
        L45:
            return
        L46:
            r0 = 1
            goto L35
        L48:
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r6.u
            boolean r0 = r0.isContainerViewEnableFullScreen()
            if (r0 == 0) goto L53
            r6.LJIIJJI(r3)
        L53:
            int r1 = r6.l
            int r0 = r6.j
            if (r1 == r0) goto L62
            com.tt.miniapp.launch.MiniAppLaunchConfig r0 = r6.u
            int r0 = r0.getOutsideColorInitAlpha()
            if (r0 == 0) goto L62
            goto L15
        L62:
            r5 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J50.LJI(boolean, boolean):void");
    }

    public final void LJ(BdpAppContext bdpAppContext, MiniAppLaunchConfig miniAppLaunchConfig) {
        this.v = bdpAppContext;
        this.s = (BdpTitleBarService) bdpAppContext.getService(BdpTitleBarService.class);
        MiniAppLaunchConfig miniAppLaunchConfig2 = this.u;
        this.u = miniAppLaunchConfig;
        C0J51 c0j51 = this.f1614t;
        if (c0j51 != null) {
            c0j51.a.removeOnLayoutChangeListener(c0j51);
            this.f1614t = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configStyle is launch with float style: ");
        sb.append(miniAppLaunchConfig.isLaunchWithFloatStyle());
        BdpLogger.i("MiniAppContainerView", StringBuilderCache.release(sb));
        if (!miniAppLaunchConfig.isLaunchWithFloatStyle()) {
            int i = this.j;
            this.k = i;
            this.l = i;
            this.c = false;
            if (miniAppLaunchConfig2 != null && miniAppLaunchConfig2.isLaunchWithFloatStyle()) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                setY(0.0f);
                LJI(false, true);
                return;
            }
            return;
        }
        this.c = miniAppLaunchConfig.getEnableContainerViewScrollInContainer();
        int outsideColor = miniAppLaunchConfig.getOutsideColor();
        this.o = Color.red(outsideColor);
        this.p = Color.green(outsideColor);
        this.q = Color.blue(outsideColor);
        if (this.f1614t == null) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            C0J51 c0j512 = new C0J51(this, viewGroup, miniAppLaunchConfig.getContainerViewInitHeightRate(), miniAppLaunchConfig.getContainerViewMaxHeightRate());
            this.f1614t = c0j512;
            viewGroup.addOnLayoutChangeListener(c0j512);
        }
        LIZJ(true);
    }

    @Override // X.C0J3X, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        MiniAppLaunchConfig miniAppLaunchConfig = this.u;
        if (miniAppLaunchConfig != null && miniAppLaunchConfig.isLaunchWithFloatStyle() && this.l != 0 && this.g) {
            this.g = false;
            BdpLogger.i("MiniAppContainerView", "onSizeChanged mContainerHeight:", Integer.valueOf(this.j), "mInitHeight:", Integer.valueOf(this.k), "mMaxHeight:", Integer.valueOf(this.l));
            Activity currentActivity = this.v.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.getWindow().setWindowAnimations(0);
            }
            LJIIIZ();
        }
    }
}
