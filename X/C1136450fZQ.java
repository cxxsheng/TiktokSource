package X;

import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.PendantStatus;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136450fZQ implements InterfaceC1141750fhy {
    public final View LIZ;
    public AnimatorSet LIZIZ;
    public AnimatorSet LIZJ;
    public boolean LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public DuxImageView LJI;

    @Override // X.InterfaceC1141750fhy
    public final void LJIIJ() {
        GoldBoosterDowngradeImpl.LIZ().openLoginPage();
    }

    public static boolean LIZ() {
        if (!Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            IUgLargeFontService.LIZ.getClass();
            IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
            if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.pendantScale() > 1.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1141750fhy
    public final void LJIIIIZZ() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        ALog.i("RedPacketForLoginBlock", "hideAlienationPendantStyle");
        ALog.i("RedPacketForLoginBlock", "cancelSwitchAnim");
        AnimatorSet animatorSet = this.LIZIZ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LIZIZ = null;
        AnimatorSet animatorSet2 = this.LIZJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LIZJ = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.wcy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View view = this.LIZ;
        if ((view instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, 0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(0);
        }
        View view2 = this.LIZ;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 1)) != null) {
            C1137170faa.LIZ(4, "RedPacketForLoginBlock", "remove alienation pendant");
            View view3 = this.LIZ;
            if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public final void LIZJ() {
        ALog.i("RedPacketForLoginBlock", "startSwitchTextAnim");
        TextView textView = this.LJ;
        if (textView == null || this.LJFF == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJ, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJFF, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(150L);
        objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJFF, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(150L);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0fZS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet2 = this.a.LIZJ;
                if (animatorSet2 != null) {
                    animatorSet2.setStartDelay(5000L);
                }
                AnimatorSet animatorSet3 = this.a.LIZJ;
                if (animatorSet3 != null) {
                    animatorSet3.start();
                }
            }
        });
        animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        this.LIZIZ = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0fZT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet3 = this.a.LIZIZ;
                if (animatorSet3 != null) {
                    animatorSet3.setStartDelay(5000L);
                }
                AnimatorSet animatorSet4 = this.a.LIZIZ;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }
        });
        animatorSet2.playSequentially(objectAnimatorOfFloat4, objectAnimatorOfFloat);
        this.LIZJ = animatorSet2;
        AnimatorSet animatorSet3 = this.LIZIZ;
        if (animatorSet3 != null) {
            animatorSet3.setStartDelay(1877L);
        }
        AnimatorSet animatorSet4 = this.LIZIZ;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    public C1136450fZQ(View pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.LIZ = pendantView;
    }

    @Override // X.InterfaceC1141750fhy
    public final void LJ(String remindTime) {
        Intrinsics.checkNotNullParameter(remindTime, "remindTime");
        TextView textView = this.LJFF;
        if (textView != null) {
            textView.setText(remindTime);
        }
    }

    public final void LIZIZ(String str) {
        int i;
        TextView textView = this.LJ;
        if (textView != null) {
            textView.setVisibility(0);
            if (Intrinsics.areEqual(str, "最高可得")) {
                if (LIZ()) {
                    i = 11;
                } else {
                    i = 10;
                }
            } else if (LIZ()) {
                i = 14;
            } else {
                i = 12;
            }
            textView.setTextSize(1, i);
            textView.setText(str);
        }
    }

    @Override // X.InterfaceC1141750fhy
    public final void LJIIIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSwitchPendantBottomTextAnim, shouldStart=");
        sb.append(z);
        ALog.i("RedPacketForLoginBlock", StringBuilderCache.release(sb));
        if (z) {
            LIZJ();
            return;
        }
        ALog.i("RedPacketForLoginBlock", "cancelSwitchAnim");
        AnimatorSet animatorSet = this.LIZIZ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.LIZIZ = null;
        AnimatorSet animatorSet2 = this.LIZJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LIZJ = null;
        TextView textView = this.LJ;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        TextView textView2 = this.LJFF;
        if (textView2 == null) {
            return;
        }
        textView2.setAlpha(0.0f);
    }

    @Override // X.InterfaceC1141750fhy
    public final void LJI(C1137910fbm data) throws Throwable {
        PendantStatus pendantStatus;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        int iIntValue;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        MainPendantView mainPendantView;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(data, "data");
        TextView textView = null;
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LIZ.getContext());
            View view = this.LIZ;
            if (view instanceof ViewGroup) {
                viewGroup3 = (ViewGroup) view;
            } else {
                viewGroup3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d278e, viewGroup3, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.wcy);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0WDA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C0WDA.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(C0WDA c0wda, View view2) {
                        String simpleName;
                        c0wda.getClass();
                        InterfaceC1141750fhy interfaceC1141750fhy = (InterfaceC1141750fhy) LuckyBirdServiceImpl.LIZ().LJFF(InterfaceC1141750fhy.class, false);
                        if (interfaceC1141750fhy != null) {
                            interfaceC1141750fhy.LJIIJ();
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0wda.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.leg.RedPacketForLoginAbility$initView$1", "com_ss_android_ugc_luckybird_pendant_legacy_RedPacketForLoginAbility$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            AFLambdaS383S0000000_25 callback = AFLambdaS383S0000000_25.get$arr$(625);
            Intrinsics.checkNotNullParameter(callback, "callback");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.pp8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(callback, this, 1312));
            }
        }
        View view2 = this.LIZ;
        if ((view2 instanceof MainPendantView) && (mainPendantView = (MainPendantView) view2) != null) {
            pendantStatus = mainPendantView.getPendantStatus();
        } else {
            pendantStatus = null;
        }
        if (pendantStatus == PendantStatus.NORMAL) {
            View view3 = this.LIZ;
            if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.wcy);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
        } else {
            View view4 = this.LIZ;
            if ((view4 instanceof ViewGroup) && (viewGroup = (ViewGroup) view4) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.wcy);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
        }
        Integer numLIZJ = data.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAlienationPendantView, style=");
        sb.append(iIntValue);
        ALog.i("RedPacketForLoginBlock", StringBuilderCache.release(sb));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._241_res_0x7f0abced);
        if (textView2 != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT_BOLD;
            }
            textView2.setTypeface(fontSync);
            textView = textView2;
        }
        this.LJ = textView;
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._240_res_0x7f0abcec);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.nfj);
        this.LJI = duxImageView;
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    LIZIZ("登录领");
                    DuxImageView duxImageView2 = this.LJI;
                    if (duxImageView2 != null) {
                        duxImageView2.setImageResource(R.drawable.__res_0x7f085225);
                    }
                    TextView textView3 = this.LJFF;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                } else {
                    LIZIZ("最高可得");
                    DuxImageView duxImageView3 = this.LJI;
                    if (duxImageView3 != null) {
                        duxImageView3.setImageResource(R.drawable.__res_0x7f085226);
                    }
                    TextView textView4 = this.LJFF;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                }
            } else {
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f085225);
                }
                LIZIZ("限时领");
                TextView textView5 = this.LJFF;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                    String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{30, 0}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView5.setText(str);
                    textView5.setAlpha(0.0f);
                }
                LIZJ();
            }
        } else {
            LIZIZ("登录领");
            DuxImageView duxImageView4 = this.LJI;
            if (duxImageView4 != null) {
                duxImageView4.setImageResource(R.drawable.__res_0x7f085225);
            }
            TextView textView6 = this.LJFF;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        DuxImageView duxImageView5 = this.LJI;
        if (duxImageView5 != null) {
            duxImageView5.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView5, (Property<DuxImageView, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(330L);
            objectAnimatorOfFloat.setStartDelay(167L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
        }
        TextView textView7 = this.LJ;
        if (textView7 != null) {
            textView7.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView7, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(330L);
            objectAnimatorOfFloat2.setStartDelay(167L);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.nfi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Property<View, Float>) View.SCALE_X, 0.8f, 1.05f);
            objectAnimatorOfFloat3.setDuration(83L);
            objectAnimatorOfFloat3.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat3.start();
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.05f);
            objectAnimatorOfFloat4.setDuration(83L);
            objectAnimatorOfFloat4.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat4.start();
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Property<View, Float>) View.SCALE_X, 1.05f, 1.0f);
            objectAnimatorOfFloat5.setDuration(83L);
            objectAnimatorOfFloat5.setStartDelay(83L);
            objectAnimatorOfFloat5.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat5.start();
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Property<View, Float>) View.SCALE_Y, 1.05f, 1.0f);
            objectAnimatorOfFloat6.setDuration(83L);
            objectAnimatorOfFloat6.setStartDelay(83L);
            objectAnimatorOfFloat6.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat6.start();
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat7.setDuration(100L);
            objectAnimatorOfFloat7.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat7.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.pp8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat8.setDuration(100L);
            objectAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat8.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.i5t);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, 0.0f, -10.0f);
            objectAnimatorOfFloat9.setDuration(330L);
            objectAnimatorOfFloat9.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, -10.0f, 7.0f);
            objectAnimatorOfFloat10.setDuration(170L);
            objectAnimatorOfFloat10.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, 7.0f, -5.0f);
            objectAnimatorOfFloat11.setDuration(170L);
            objectAnimatorOfFloat11.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, -5.0f, 3.0f);
            objectAnimatorOfFloat12.setDuration(170L);
            objectAnimatorOfFloat12.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, 3.0f, -1.0f);
            objectAnimatorOfFloat13.setDuration(170L);
            objectAnimatorOfFloat13.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (Property<View, Float>) View.ROTATION, -1.0f, 0.0f);
            objectAnimatorOfFloat14.setDuration(170L);
            objectAnimatorOfFloat14.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            animatorSet.playSequentially(objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0fSg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        interfaceC1132230fSc.LJJIIZ();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        interfaceC1132230fSc.LJJIIZ();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
                    if (interfaceC1132230fSc != null) {
                        interfaceC1132230fSc.LJJIIJ();
                    }
                }
            });
            animatorSet.setStartDelay(697L);
            animatorSet.start();
        }
    }
}
