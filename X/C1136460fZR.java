package X;

import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136460fZR implements InterfaceC1134950fX0 {
    public final View a;
    public AnimatorSet b;
    public AnimatorSet c;
    public TextView d;
    public TextView e;
    public DuxImageView f;

    public static boolean LIZLLL() {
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

    @Override // X.InterfaceC1134950fX0
    public final void LJIIIIZZ() {
        ALog.i("RedPacketForLoginBlock", "hideAlienationPendantStyle");
        ALog.i("RedPacketForLoginBlock", "cancelSwitchAnim");
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.b = null;
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.c = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.wcy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final void LJJJZ() {
        ALog.i("RedPacketForLoginBlock", "startSwitchTextAnim");
        TextView textView = this.d;
        if (textView == null || this.e == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.e, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(150L);
        objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.e, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(150L);
        objectAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0fZU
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
                AnimatorSet animatorSet2 = this.a.c;
                if (animatorSet2 != null) {
                    animatorSet2.setStartDelay(5000L);
                }
                AnimatorSet animatorSet3 = this.a.c;
                if (animatorSet3 != null) {
                    animatorSet3.start();
                }
            }
        });
        animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        this.b = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0fZV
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
                AnimatorSet animatorSet3 = this.a.b;
                if (animatorSet3 != null) {
                    animatorSet3.setStartDelay(5000L);
                }
                AnimatorSet animatorSet4 = this.a.b;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }
        });
        animatorSet2.playSequentially(objectAnimatorOfFloat4, objectAnimatorOfFloat);
        this.c = animatorSet2;
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null) {
            animatorSet3.setStartDelay(1877L);
        }
        AnimatorSet animatorSet4 = this.b;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    public C1136460fZR(View pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
    }

    @Override // X.InterfaceC1134950fX0
    public final void LJ(String remindTime) {
        Intrinsics.checkNotNullParameter(remindTime, "remindTime");
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(remindTime);
        }
    }

    @Override // X.InterfaceC1134950fX0
    public final void LLLZIIL(Function1<? super Context, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pp8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(callback, this, 1209));
        }
    }

    public final void LJJIJL(String str) {
        int i;
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
            if (Intrinsics.areEqual(str, "最高可得")) {
                if (LIZLLL()) {
                    i = 11;
                } else {
                    i = 10;
                }
            } else if (LIZLLL()) {
                i = 14;
            } else {
                i = 12;
            }
            textView.setTextSize(1, i);
            textView.setText(str);
        }
    }

    @Override // X.InterfaceC1134950fX0
    public final void LJIIIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSwitchPendantBottomTextAnim, shouldStart=");
        sb.append(z);
        ALog.i("RedPacketForLoginBlock", StringBuilderCache.release(sb));
        if (z) {
            LJJJZ();
            return;
        }
        ALog.i("RedPacketForLoginBlock", "cancelSwitchAnim");
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.b = null;
        AnimatorSet animatorSet2 = this.c;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.c = null;
        TextView textView = this.d;
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        TextView textView2 = this.e;
        if (textView2 == null) {
            return;
        }
        textView2.setAlpha(0.0f);
    }

    @Override // X.InterfaceC1134950fX0
    public final void LJI(C1137910fbm data) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(data, "data");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.wcy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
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
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._241_res_0x7f0abced);
        if (textView != null) {
            DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(fontSync);
        } else {
            textView = null;
        }
        this.d = textView;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._240_res_0x7f0abcec);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nfj);
        this.f = duxImageView;
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    LJJIJL("登录领");
                    DuxImageView duxImageView2 = this.f;
                    if (duxImageView2 != null) {
                        duxImageView2.setImageResource(R.drawable.__res_0x7f085225);
                    }
                    TextView textView2 = this.e;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                } else {
                    LJJIJL("最高可得");
                    DuxImageView duxImageView3 = this.f;
                    if (duxImageView3 != null) {
                        duxImageView3.setImageResource(R.drawable.__res_0x7f085226);
                    }
                    TextView textView3 = this.e;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                }
            } else {
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f085225);
                }
                LJJIJL("限时领");
                TextView textView4 = this.e;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{30, 0}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView4.setText(str);
                    textView4.setAlpha(0.0f);
                }
                LJJJZ();
            }
        } else {
            LJJIJL("登录领");
            DuxImageView duxImageView4 = this.f;
            if (duxImageView4 != null) {
                duxImageView4.setImageResource(R.drawable.__res_0x7f085225);
            }
            TextView textView5 = this.e;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        DuxImageView duxImageView5 = this.f;
        if (duxImageView5 != null) {
            duxImageView5.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView5, (Property<DuxImageView, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(330L);
            objectAnimatorOfFloat.setStartDelay(167L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
        }
        TextView textView6 = this.d;
        if (textView6 != null) {
            textView6.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView6, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(330L);
            objectAnimatorOfFloat2.setStartDelay(167L);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nfi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.SCALE_X, 0.8f, 1.05f);
            objectAnimatorOfFloat3.setDuration(83L);
            objectAnimatorOfFloat3.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat3.start();
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.05f);
            objectAnimatorOfFloat4.setDuration(83L);
            objectAnimatorOfFloat4.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat4.start();
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.SCALE_X, 1.05f, 1.0f);
            objectAnimatorOfFloat5.setDuration(83L);
            objectAnimatorOfFloat5.setStartDelay(83L);
            objectAnimatorOfFloat5.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat5.start();
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.SCALE_Y, 1.05f, 1.0f);
            objectAnimatorOfFloat6.setDuration(83L);
            objectAnimatorOfFloat6.setStartDelay(83L);
            objectAnimatorOfFloat6.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            objectAnimatorOfFloat6.start();
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat7.setDuration(100L);
            objectAnimatorOfFloat7.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat7.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pp8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat8.setDuration(100L);
            objectAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat8.start();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i5t);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, 0.0f, -10.0f);
            objectAnimatorOfFloat9.setDuration(330L);
            objectAnimatorOfFloat9.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, -10.0f, 7.0f);
            objectAnimatorOfFloat10.setDuration(170L);
            objectAnimatorOfFloat10.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, 7.0f, -5.0f);
            objectAnimatorOfFloat11.setDuration(170L);
            objectAnimatorOfFloat11.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, -5.0f, 3.0f);
            objectAnimatorOfFloat12.setDuration(170L);
            objectAnimatorOfFloat12.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, 3.0f, -1.0f);
            objectAnimatorOfFloat13.setDuration(170L);
            objectAnimatorOfFloat13.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Property<View, Float>) View.ROTATION, -1.0f, 0.0f);
            objectAnimatorOfFloat14.setDuration(170L);
            objectAnimatorOfFloat14.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            animatorSet.playSequentially(objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12, objectAnimatorOfFloat13, objectAnimatorOfFloat14);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0fSf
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
