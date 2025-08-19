package com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton;

import X.C0WS4;
import X.C19630611kT;
import X.C19725011zh;
import X.C1EWE;
import X.C826890WPc;
import X.C826900WPd;
import Y.AUListenerS223S0100000_39;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.component.GameCpViewWrapper;
import com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS71S0200100_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class DownloadButtonAnimation {
    public final String LIZ;
    public final boolean LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final GameCpViewWrapper LJ;
    public final GameCpViewWrapper LJFF;
    public final DetailDownLoadViewV2 LJI;
    public final LinearLayout LJII;
    public final LinearLayout LJIIIIZZ;
    public final TextView LJIIIZ;
    public final TextView LJIIJ;
    public final C19630611kT LJIIJJI;
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);
    public final TransmitHandler LJIILIIL;
    public C19725011zh LJIILJJIL;
    public C19725011zh LJIILL;
    public C19725011zh LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;

    public final void LJ() {
        int i = this.LJIIZILJ;
        if (i != 2 && i != 6 && i != 10) {
            return;
        }
        View view = this.LIZLLL;
        if ((view != null && view.getVisibility() == 0) || this.LJIIL.get()) {
            return;
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.LIZLLL;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        GameCpViewWrapper gameCpViewWrapper = this.LJ;
        if (gameCpViewWrapper != null) {
            gameCpViewWrapper.setTrueWeight(8.0f);
        }
        GameCpViewWrapper gameCpViewWrapper2 = this.LJFF;
        if (gameCpViewWrapper2 != null) {
            gameCpViewWrapper2.setTrueWeight(3.0f);
        }
        DetailDownLoadViewV2 detailDownLoadViewV2 = this.LJI;
        if (detailDownLoadViewV2 == null) {
            return;
        }
        detailDownLoadViewV2.setDownloadPauseText(R.string.__res_0x7f11344c);
    }

    public final void LIZ(boolean z, boolean z2) {
        TextView textView;
        String strLJI;
        if (this.LJIJ) {
            return;
        }
        int i = this.LJIIZILJ;
        String strLJIIJ = null;
        if (i != 6) {
            if (i == 10 || i == 18) {
                if (z) {
                    LinearLayout linearLayout = this.LJII;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(0);
                    }
                    LinearLayout linearLayout2 = this.LJIIIIZZ;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(4);
                    }
                    this.LJIILL = null;
                } else {
                    LinearLayout linearLayout3 = this.LJII;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(4);
                    }
                    LinearLayout linearLayout4 = this.LJIIIIZZ;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    C19725011zh c19725011zh = this.LJIILL;
                    LinearLayout linearLayout5 = this.LJIIIIZZ;
                    if (linearLayout5 != null && this.LJII != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout5, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(300L);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJII, (Property<LinearLayout, Float>) View.TRANSLATION_X, -20.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJII, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                        objectAnimatorOfFloat2.setDuration(500L);
                        objectAnimatorOfFloat3.setDuration(500L);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.11zk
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
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LinearLayout linearLayout6 = this.a.LJII;
                                if (linearLayout6 != null) {
                                    linearLayout6.setAlpha(1.0f);
                                }
                                LinearLayout linearLayout7 = this.a.LJII;
                                if (linearLayout7 != null) {
                                    linearLayout7.setVisibility(0);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LinearLayout linearLayout6 = this.a.LJII;
                                if (linearLayout6 != null) {
                                    linearLayout6.setAlpha(0.0f);
                                }
                                LinearLayout linearLayout7 = this.a.LJII;
                                if (linearLayout7 != null) {
                                    linearLayout7.setVisibility(0);
                                }
                            }
                        });
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(objectAnimatorOfFloat).before(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                        if (c19725011zh != null) {
                            C19725011zh.LIZIZ(c19725011zh, null, animatorSet, new ALambdaS71S0200100_39(this, 1000L, animatorSet, 1));
                        }
                    }
                }
            }
        } else {
            LinearLayout linearLayout6 = this.LJII;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            LinearLayout linearLayout7 = this.LJIIIIZZ;
            if (linearLayout7 != null) {
                linearLayout7.setVisibility(4);
            }
            if (!z2 && (textView = this.LJIIJ) != null) {
                C19630611kT c19630611kT = this.LJIIJJI;
                if (c19630611kT != null) {
                    strLJI = c19630611kT.LJI();
                } else {
                    strLJI = null;
                }
                if (!TextUtils.isEmpty(strLJI)) {
                    C19630611kT c19630611kT2 = this.LJIIJJI;
                    if (c19630611kT2 != null) {
                        strLJIIJ = c19630611kT2.LJI();
                    }
                } else {
                    strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1135be);
                }
                textView.setText(strLJIIJ);
            }
            TextView textView2 = this.LJIIJ;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        this.LJIJ = true;
    }

    public final void LIZLLL(C19725011zh c19725011zh, long j) {
        int length;
        int length2;
        int length3;
        String strLIZ;
        String strLIZLLL;
        String strLIZLLL2;
        String strLIZ2;
        String strLIZ3;
        String strLIZLLL3;
        C19630611kT c19630611kT = this.LJIIJJI;
        int length4 = 0;
        if (c19630611kT != null && (strLIZ3 = c19630611kT.LIZ()) != null) {
            C19630611kT c19630611kT2 = this.LJIIJJI;
            if (c19630611kT2 != null) {
                strLIZLLL3 = c19630611kT2.LIZLLL();
            } else {
                strLIZLLL3 = null;
            }
            if (strLIZ3.equals(strLIZLLL3)) {
                return;
            }
        }
        C19630611kT c19630611kT3 = this.LJIIJJI;
        if (c19630611kT3 != null && (strLIZ2 = c19630611kT3.LIZ()) != null) {
            length = strLIZ2.length();
        } else {
            length = 0;
        }
        C19630611kT c19630611kT4 = this.LJIIJJI;
        if (c19630611kT4 != null && (strLIZLLL2 = c19630611kT4.LIZLLL()) != null) {
            length2 = strLIZLLL2.length();
        } else {
            length2 = 0;
        }
        int iMax = Math.max(length - length2, 0);
        int[] iArr = new int[2];
        C19630611kT c19630611kT5 = this.LJIIJJI;
        if (c19630611kT5 != null && (strLIZLLL = c19630611kT5.LIZLLL()) != null) {
            length3 = strLIZLLL.length();
        } else {
            length3 = 0;
        }
        iArr[0] = length3;
        C19630611kT c19630611kT6 = this.LJIIJJI;
        if (c19630611kT6 != null && (strLIZ = c19630611kT6.LIZ()) != null) {
            length4 = strLIZ.length();
        }
        iArr[1] = length4;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setStartDelay(200L);
        valueAnimatorOfInt.setDuration(iMax * ((long) C0WS4.LIZ.getValue().LIZIZ()));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS223S0100000_39(this, 3));
        if (c19725011zh != null) {
            ALambdaS71S0200100_39 aLambdaS71S0200100_39 = new ALambdaS71S0200100_39(this, j, valueAnimatorOfInt, 0);
            c19725011zh.LIZJ.add(null);
            c19725011zh.LIZLLL.add(null);
            ((ArrayList) c19725011zh.LJ).add(valueAnimatorOfInt);
            c19725011zh.LIZIZ.add(aLambdaS71S0200100_39);
        }
    }

    public final void LIZIZ(C19725011zh c19725011zh, final boolean z, final long j) {
        final Set linkedHashSet;
        Set<String> stringSet = C826890WPc.LIZIZ().getStringSet("live.key.SP_CLOUD_BUTTON_HAS_EXECUTE_ANIMATION", SetsKt__SetsKt.emptySet());
        if (stringSet == null || (linkedHashSet = CollectionsKt___CollectionsKt.toMutableSet(stringSet)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (linkedHashSet.contains(this.LIZ) && z) {
            return;
        }
        try {
            View view = this.LIZJ;
            Intrinsics.checkNotNull(view);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            if (objectAnimatorOfFloat != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.11zn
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
                        View view2 = this.a.LIZJ;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                    }
                });
                objectAnimatorOfFloat.setDuration(600L);
            }
            View view2 = this.LIZLLL;
            Intrinsics.checkNotNull(view2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 1.0f, 1.0f);
            GameCpViewWrapper gameCpViewWrapper = this.LJFF;
            Intrinsics.checkNotNull(gameCpViewWrapper);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gameCpViewWrapper, "trueWeight", 3.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
            GameCpViewWrapper gameCpViewWrapper2 = this.LJ;
            Intrinsics.checkNotNull(gameCpViewWrapper2);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(gameCpViewWrapper2, "trueWeight", 8.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
            final AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat4, objectAnimatorOfFloat3);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.11zm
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
                    this.a.LJIIL.set(false);
                }
            });
            animatorSet.setDuration((long) C0WS4.LIZ.getValue().LIZJ());
            if (c19725011zh != null) {
                C19725011zh.LIZIZ(c19725011zh, objectAnimatorOfFloat, animatorSet, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonAnimation$setLeftButtonAnimation$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        final DownloadButtonAnimation downloadButtonAnimation = this.this$0;
                        if (downloadButtonAnimation.LIZJ != null && downloadButtonAnimation.LIZLLL != null && downloadButtonAnimation.LJ != null && downloadButtonAnimation.LJFF != null) {
                            try {
                                TransmitHandler transmitHandler = downloadButtonAnimation.LJIILIIL;
                                final AnimatorSet animatorSet2 = animatorSet;
                                transmitHandler.postDelayed(new Runnable() { // from class: X.11zi
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        downloadButtonAnimation.LJIIL.set(true);
                                        View view3 = downloadButtonAnimation.LIZLLL;
                                        if (view3 != null) {
                                            view3.setVisibility(0);
                                        }
                                        View view4 = downloadButtonAnimation.LIZJ;
                                        if (view4 != null) {
                                            view4.setVisibility(8);
                                        }
                                        DetailDownLoadViewV2 detailDownLoadViewV2 = downloadButtonAnimation.LJI;
                                        if (detailDownLoadViewV2 != null) {
                                            detailDownLoadViewV2.setDownloadPauseText(R.string.__res_0x7f11344c);
                                        }
                                        animatorSet2.start();
                                    }
                                }, j);
                                if (z) {
                                    linkedHashSet.add(this.this$0.LIZ);
                                    C826890WPc.LIZIZ().edit().putStringSet("live.key.SP_CLOUD_BUTTON_HAS_EXECUTE_ANIMATION", linkedHashSet).apply();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.dow51.DownloadButtonAnimation$setLeftButtonAnimation$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.dow51.dow52", "selefbutani", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public DownloadButtonAnimation(String str, boolean z, boolean z2, View view, View view2, GameCpViewWrapper gameCpViewWrapper, GameCpViewWrapper gameCpViewWrapper2, DetailDownLoadViewV2 detailDownLoadViewV2, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, C19630611kT c19630611kT) {
        List<Function0<Unit>> list;
        String strLIZLLL;
        String strLIZIZ;
        String strLJIIJ;
        Integer value;
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = view;
        this.LIZLLL = view2;
        this.LJ = gameCpViewWrapper;
        this.LJFF = gameCpViewWrapper2;
        this.LJI = detailDownLoadViewV2;
        this.LJII = linearLayout;
        this.LJIIIIZZ = linearLayout2;
        this.LJIIIZ = textView;
        this.LJIIJ = textView2;
        this.LJIIJJI = c19630611kT;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DownloadButtonAnimation_<init>_playWithDownloadAnimatorHandler");
        this.LJIILIIL = transmitHandler;
        this.LJIIZILJ = 1;
        C1EWE.LIZIZ(3, "DownloadButtonAnimation", "init");
        if (z) {
            this.LJIIZILJ = 2;
        } else {
            this.LJIIZILJ = 1;
        }
        if (z2 && (value = new SettingKey<Integer>() { // from class: X.0Fq6
        }.getValue()) != null) {
            if (value.intValue() == 1) {
                C1EWE.LIZIZ(3, "DownloadButtonAnimation", "同款实验1");
                this.LJIIZILJ |= 4;
            } else if (value.intValue() == 2) {
                C1EWE.LIZIZ(3, "DownloadButtonAnimation", "同款实验2");
                this.LJIIZILJ |= 8;
            } else if (value.intValue() == 3) {
                C1EWE.LIZIZ(3, "DownloadButtonAnimation", "同款实验3");
                this.LJIIZILJ |= 16;
            }
        }
        String strLJIIJ2 = null;
        if (z && textView3 != null) {
            if (c19630611kT != null) {
                strLIZIZ = c19630611kT.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                if (c19630611kT != null) {
                    strLJIIJ = c19630611kT.LIZIZ();
                } else {
                    strLJIIJ = null;
                }
            } else {
                strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1135c0);
            }
            textView3.setText(strLJIIJ);
        }
        if (z2) {
            if (detailDownLoadViewV2 != null) {
                detailDownLoadViewV2.setDownloadedTxt(R.string.__res_0x7f11ac39);
            }
            if (textView != null) {
                if (c19630611kT != null) {
                    strLIZLLL = c19630611kT.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (!TextUtils.isEmpty(strLIZLLL)) {
                    if (c19630611kT != null) {
                        strLJIIJ2 = c19630611kT.LIZLLL();
                    }
                } else {
                    strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1135a1);
                }
                textView.setText(strLJIIJ2);
            }
        }
        int i = this.LJIIZILJ;
        if (i != 2) {
            if (i != 6) {
                if (i != 10) {
                    if (i == 18) {
                        C19725011zh c19725011zh = new C19725011zh(0);
                        this.LJIILJJIL = c19725011zh;
                        C0WS4 c0ws4 = C0WS4.LIZ;
                        LIZLLL(c19725011zh, (long) c0ws4.getValue().LIZ());
                        LIZIZ(this.LJIILJJIL, false, (long) c0ws4.getValue().LIZ());
                        this.LJIILL = new C19725011zh(0);
                        return;
                    }
                    return;
                }
                C19725011zh c19725011zh2 = new C19725011zh(0);
                this.LJIILJJIL = c19725011zh2;
                LIZIZ(c19725011zh2, true, 0L);
                this.LJIILL = new C19725011zh(0);
                C19725011zh c19725011zh3 = this.LJIILJJIL;
                if (c19725011zh3 != null && (list = c19725011zh3.LIZIZ) != null && !list.isEmpty()) {
                    return;
                }
                LIZIZ(this.LJIILL, false, 0L);
                LIZLLL(this.LJIILL, 0L);
                return;
            }
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
            C19725011zh c19725011zh4 = new C19725011zh(0);
            this.LJIILL = c19725011zh4;
            LIZIZ(c19725011zh4, false, 0L);
            return;
        }
        C19725011zh c19725011zh5 = new C19725011zh(0);
        this.LJIILL = c19725011zh5;
        LIZIZ(c19725011zh5, false, 0L);
    }
}
