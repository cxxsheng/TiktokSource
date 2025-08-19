package X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.musicStream.CountDownPreviewUseMusicPlayer;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.CountdownOpt;
import com.ss.android.ugc.aweme.property.CountdownSupportMusicLoop;
import com.ss.android.ugc.aweme.property.FixCountdownAccessibility;
import com.ss.android.ugc.aweme.property.FixCountdownMusicPreviewCantPause;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordFixCountDown;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountDownMusicPlayer;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311311FSk extends AbstractC2274651Dts {
    public final InterfaceC2311341FSn a;
    public final InterfaceC688550Qss b;
    public InterfaceC2311351FSo c;
    public C2311301FSj d;
    public int e;
    public long f;
    public int g;
    public C2349381Gr7 h;
    public final Lazy i;
    public final C2311381FSr j;
    public final C2311361FSp k;
    public final C2311291FSi l;

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        InterfaceC2311351FSo interfaceC2311351FSo = this.c;
        if (interfaceC2311351FSo != null) {
            interfaceC2311351FSo.resume();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) activity).LJJIJIIJIL((C0GR3) this.i.getValue());
        } else {
            InterfaceC688550Qss interfaceC688550Qss = this.b;
            if (interfaceC688550Qss == null) {
                return;
            }
            interfaceC688550Qss.LJJIJIIJIL((C0GR3) this.i.getValue());
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        LottieAnimationView lottieAnimationView;
        super.onPause();
        InterfaceC2311351FSo interfaceC2311351FSo = this.c;
        if (interfaceC2311351FSo != null) {
            interfaceC2311351FSo.pause();
        }
        C2311301FSj c2311301FSj = this.d;
        if (c2311301FSj != null && (lottieAnimationView = c2311301FSj.d) != null && c2311301FSj.c != null && lottieAnimationView.isAnimating()) {
            c2311301FSj.d.cancelAnimation();
            c2311301FSj.d.setVisibility(8);
        }
        C2349381Gr7 c2349381Gr7 = this.h;
        if (c2349381Gr7 != null) {
            c2349381Gr7.release();
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1FSm] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        ?? r4 = new InterfaceC2311391FSs() { // from class: X.1FSm
            @Override // X.InterfaceC2311391FSs
            public final void LLLFF() {
                this.a.a.LJII();
            }

            @Override // X.InterfaceC2311391FSs
            public final void T() {
                this.a.a.LIZ();
            }

            @Override // X.InterfaceC2311391FSs
            public final void LLLLIL() {
                if (StudioCreateCameraSpecificationsRecord.LIZ() && !StudioCreateCameraSpecificationsRecordFixCountDown.LIZ()) {
                    this.a.a.LIZJ(false);
                }
                this.a.a.close(true);
                C2311311FSk c2311311FSk = this.a;
                c2311311FSk.a.LJI(c2311311FSk.g);
                C2311311FSk c2311311FSk2 = this.a;
                c2311311FSk2.a.LJFF(c2311311FSk2.g, c2311311FSk2.e);
            }
        };
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        this.h = new C2349381Gr7(activityRequireActivity);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        C2349381Gr7 c2349381Gr7 = this.h;
        Intrinsics.checkNotNull(c2349381Gr7);
        this.d = new C2311301FSj((FrameLayout) view, r4, c2349381Gr7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04ik
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1217104ik.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1217104ik viewOnClickListenerC1217104ik, View view2) {
                String simpleName;
                viewOnClickListenerC1217104ik.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1217104ik.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.cou5.RecordCountDownScene$onActivityCreated$1", "com_ss_android_ugc_gamora_recorder_countdown_RecordCountDownScene$onActivityCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        final ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZLLL(this, SceneExtensionsKt.LJ(this), null).get(C694390R5m.class)).a;
        this.f = shortVideoContext.LJIILIIL();
        C841800WtT c841800WtT = new C841800WtT(0);
        Activity activityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
        ((VideoRecordPreferences) c841800WtT.LIZ(activityRequireActivity2, VideoRecordPreferences.class)).setShouldShowCountDownNewTag(false);
        AVMusicWaveBean aVMusicWaveBeanLIZIZ = C0SH0.LIZIZ(shortVideoContext.F4);
        InterfaceC1362805Ex interfaceC1362805Ex = new InterfaceC1362805Ex() { // from class: X.1FSl
            @Override // X.InterfaceC1362805Ex
            public final void close() {
                this.LIZ.a.close(false);
                onDismiss();
            }

            @Override // X.InterfaceC1362805Ex
            public final void onDismiss() {
                C2311311FSk c2311311FSk;
                C2311301FSj c2311301FSj;
                if (this.LIZ.getActivity() != null && (c2311301FSj = (c2311311FSk = this.LIZ).d) != null && !c2311301FSj.f) {
                    c2311311FSk.a.LIZJ(false);
                }
            }
        };
        C2311451FSy c2311451FSy = CountdownScene.Companion;
        String str = shortVideoContext.b.D;
        UrlModel urlModel = shortVideoContext.c;
        long jLJII = shortVideoContext.LJII();
        long j = shortVideoContext.e;
        long jLJ = shortVideoContext.b.LJ();
        long jLJIILIIL = shortVideoContext.LJIILIIL();
        boolean zLIZIZ = this.a.LIZIZ();
        CountdownShootMode countdownShootModeLJ = this.a.LJ();
        c2311451FSy.getClass();
        final CountdownScene countdownSceneLIZ = C2311451FSy.LIZ(str, aVMusicWaveBeanLIZIZ, urlModel, jLJII, j, jLJ, jLJIILIIL, zLIZIZ, countdownShootModeLJ);
        countdownSceneLIZ.setOnClickRecordListener(this.l);
        countdownSceneLIZ.setOnVisibilityListener(interfaceC1362805Ex);
        countdownSceneLIZ.setOnSwitchCountdownListener(this.j);
        countdownSceneLIZ.setOnSwitchCountdownShootModeListener(this.k);
        countdownSceneLIZ.show(this, R.id.vn0, "count_down");
        C0SH0.LIZLLL(shortVideoContext.b.D, new C0SH3() { // from class: X.0RFw
            @Override // X.C0SH3
            public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                shortVideoContext.F4 = C0SH0.LIZIZ(aVMusicWaveBean);
                countdownSceneLIZ.getUiStates().getState().getWaveInfo().setValue(shortVideoContext.F4);
            }
        });
        this.a.LIZJ(true);
        if (getActivity() instanceof C0GX3) {
            ComponentCallbacks2 activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) activity).LJJLIL((C0GR3) this.i.getValue());
        } else {
            InterfaceC688550Qss interfaceC688550Qss = this.b;
            if (interfaceC688550Qss == null) {
                return;
            }
            interfaceC688550Qss.LJJLIL((C0GR3) this.i.getValue());
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FSr] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1FSp] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FSi] */
    public C2311311FSk(C690720QwN listener, InterfaceC688550Qss interfaceC688550Qss) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = interfaceC688550Qss;
        this.f = 15000L;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 265));
        this.j = new InterfaceC2311421FSv() { // from class: X.1FSr
            @Override // X.InterfaceC2311421FSv
            public final void onSwitch(int i) {
                this.LIZ.a.LJI(i);
            }
        };
        this.k = new InterfaceC2311401FSt() { // from class: X.1FSp
            @Override // X.InterfaceC2311401FSt
            public final void LIZ(CountdownShootMode countDownShootMode) {
                Intrinsics.checkNotNullParameter(countDownShootMode, "countDownShootMode");
                this.LIZ.a.LIZLLL(countDownShootMode);
            }
        };
        this.l = new C1FT3() { // from class: X.1FSi
            @Override // X.C1FT3
            public final void stopPreview() {
                boolean zBooleanValue = ((Boolean) FixCountdownMusicPreviewCantPause.LIZ.getValue()).booleanValue();
                InterfaceC2311351FSo interfaceC2311351FSo = this.LIZ.c;
                if (interfaceC2311351FSo != null) {
                    interfaceC2311351FSo.release(zBooleanValue);
                }
            }

            @Override // X.C1FT3
            public final void LIZIZ(int i, int i2) {
                String str;
                C2311311FSk c2311311FSk = this.LIZ;
                c2311311FSk.g = i2;
                c2311311FSk.e = (int) Math.min(c2311311FSk.f, i);
                C2311301FSj c2311301FSj = this.LIZ.d;
                if (c2311301FSj != null) {
                    c2311301FSj.e = i2;
                    c2311301FSj.f = true;
                    c2311301FSj.a.LLLFF();
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c2311301FSj.c.getContext()), R.layout.__res_0x7f0d3741, c2311301FSj.c, false);
                    c2311301FSj.d = lottieAnimationView;
                    c2311301FSj.c.addView(lottieAnimationView);
                    c2311301FSj.d.removeAllAnimatorListeners();
                    c2311301FSj.d.addAnimatorListener(c2311301FSj);
                    ValueAnimator.AnimatorUpdateListener animatorUpdateListener = c2311301FSj.g;
                    if (animatorUpdateListener != null) {
                        c2311301FSj.d.addAnimatorUpdateListener(animatorUpdateListener);
                    }
                    LottieAnimationView lottieAnimationView2 = c2311301FSj.d;
                    if (i2 == 3) {
                        str = "countdown_3_lottie.json";
                    } else {
                        str = "countdown_10_lottie.json";
                    }
                    lottieAnimationView2.setAnimation(str);
                    c2311301FSj.d.playAnimation();
                    c2311301FSj.d.setVisibility(0);
                    ContentResolver contentResolver = c2311301FSj.c.getContext().getContentResolver();
                    if (contentResolver != null) {
                        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
                        float f2 = Settings.Global.getFloat(contentResolver, "transition_animation_scale", 1.0f);
                        float f3 = Settings.Global.getFloat(contentResolver, "window_animation_scale", 1.0f);
                        InterfaceC699930RQu interfaceC699930RQu = c2311301FSj.i;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("anim_duration_scale =");
                        sb.append(f);
                        interfaceC699930RQu.d(StringBuilderCache.release(sb));
                        InterfaceC699930RQu interfaceC699930RQu2 = c2311301FSj.i;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("transition_anim_scale =");
                        sb2.append(f2);
                        interfaceC699930RQu2.d(StringBuilderCache.release(sb2));
                        InterfaceC699930RQu interfaceC699930RQu3 = c2311301FSj.i;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("window_anim_scale =");
                        sb3.append(f3);
                        interfaceC699930RQu3.d(StringBuilderCache.release(sb3));
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v20, types: [X.1FSq] */
            @Override // X.C1FT3
            public final void LIZ(int i, int i2, String str) {
                InterfaceC2311351FSo countDownMusicPlayer;
                if (str != null && this.LIZ.getActivity() != null) {
                    InterfaceC2311351FSo interfaceC2311351FSo = this.LIZ.c;
                    if (interfaceC2311351FSo != null) {
                        interfaceC2311351FSo.release(false);
                    }
                    C2311311FSk c2311311FSk = this.LIZ;
                    if (!((Boolean) CountDownPreviewUseMusicPlayer.LIZ.getValue()).booleanValue() && !CountdownOpt.LIZ()) {
                        countDownMusicPlayer = new C1FRW(this.LIZ.requireActivity(), Uri.parse(str));
                    } else {
                        AVMusic aVMusic = C701690RXo.LJ().LIZ;
                        if (((Boolean) CountdownSupportMusicLoop.LIZ.getValue()).booleanValue()) {
                            C2311311FSk c2311311FSk2 = this.LIZ;
                            ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZLLL(c2311311FSk2, SceneExtensionsKt.LJ(c2311311FSk2), null).get(C694390R5m.class)).a;
                            countDownMusicPlayer = new CountDownMusicPlayer(aVMusic, shortVideoContext.LJIILIIL(), shortVideoContext.LJII(), str, shortVideoContext.b.E);
                        } else {
                            countDownMusicPlayer = new CountDownMusicPlayer(aVMusic, 0L, 0L, str, false);
                        }
                    }
                    c2311311FSk.c = countDownMusicPlayer;
                    final C2311311FSk c2311311FSk3 = this.LIZ;
                    InterfaceC2311351FSo interfaceC2311351FSo2 = c2311311FSk3.c;
                    if (interfaceC2311351FSo2 != 0) {
                        interfaceC2311351FSo2.LIZ(new C1DRC() { // from class: X.1FSq
                            @Override // X.C1DRC
                            public final void LIZ(int i3) {
                                CountdownScene countdownScene = (CountdownScene) c2311311FSk3.findSceneByTag("count_down");
                                if (countdownScene != null) {
                                    countdownScene.setProgress(i3);
                                }
                            }
                        });
                    }
                    InterfaceC2311351FSo interfaceC2311351FSo3 = this.LIZ.c;
                    if (interfaceC2311351FSo3 != null) {
                        interfaceC2311351FSo3.LIZIZ(i, i2);
                    }
                }
            }
        };
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4441, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (((Boolean) FixCountdownAccessibility.LIZ.getValue()).booleanValue()) {
            viewGroup.setImportantForAccessibility(2);
        }
        return viewGroup;
    }
}
