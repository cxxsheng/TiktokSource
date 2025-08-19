package X;

import Y.AUListenerS0S0202000_1;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0umn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721340umn {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        String hexString = Integer.toHexString(i);
        if (hexString.length() < 8) {
            int length = 8 - hexString.length();
            for (int i2 = 0; i2 < length; i2++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('0');
                sb.append(hexString);
                hexString = StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(hexString);
        return StringBuilderCache.release(sb2);
    }

    public static Animator LIZJ(final View view, boolean z) {
        final int i;
        if (view == null) {
            return null;
        }
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060f1a);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060eb8);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        }
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0202000_1(i, argbEvaluator, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, view, 1));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07xG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                view.setBackgroundColor(i);
            }
        });
        return valueAnimatorOfFloat;
    }

    public static void LIZLLL(Activity activity, String str) {
        if (activity instanceof ChatRoomActivity) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.statusBarColor(str);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
            return;
        }
        if (activity == null) {
            return;
        }
        try {
            C579310Mh4.LIZJ().getClass();
            if (!(C1736950vBy.LIZJ(activity) instanceof C1738310vEA)) {
                return;
            }
            ImmersionBar immersionBarWith2 = ImmersionBar.with(activity);
            immersionBarWith2.statusBarColor(str);
            immersionBarWith2.autoStatusBarDarkModeEnable(true);
            immersionBarWith2.init();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.uti.TitleBarHelper", "sestabarcol", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("the exception msg " + e);
        }
    }

    public static void LJ(int i, View view, Drawable drawable) {
        Drawable background = view.getBackground();
        if (background == null) {
            if (drawable == null) {
                return;
            }
        } else {
            drawable = background;
        }
        Drawable drawableMutate = drawable.mutate();
        if (drawableMutate != null) {
            if (drawableMutate instanceof GradientDrawable) {
                ((GradientDrawable) drawableMutate).setColor(i);
            } else {
                if (!(drawableMutate instanceof ColorDrawable)) {
                    return;
                }
                ((ColorDrawable) drawableMutate).setColor(i);
            }
        }
    }

    public static Animator LIZIZ(final boolean z, final View view, final Drawable drawable) {
        final Activity activity;
        int i;
        final String str;
        Context context = view.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        int i2 = 255;
        if (z) {
            i = 255;
            i2 = 0;
        } else {
            i = 0;
        }
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            str = "161616";
        } else {
            str = "F3F3F4";
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0umm
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Integer num;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() >= 0 && num.intValue() <= 255) {
                    String hexString = Integer.toHexString(num.intValue());
                    if (hexString.length() < 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(hexString);
                        hexString = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('#');
                    sb2.append(hexString);
                    sb2.append(str);
                    String strRelease = StringBuilderCache.release(sb2);
                    C1721340umn.LIZLLL(activity, strRelease);
                    C1721340umn.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease), view, drawable);
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        final String str2 = str;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0umo
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                String str3;
                Intrinsics.checkNotNullParameter(animator, "animator");
                StringBuilder sb = StringBuilderCache.get();
                if (z) {
                    str3 = "#00";
                } else {
                    str3 = "#FF";
                }
                sb.append(str3);
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                C1721340umn.LIZLLL(activity, strRelease);
                C1721340umn.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease), view, drawable);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                String str3;
                Intrinsics.checkNotNullParameter(animator, "animator");
                StringBuilder sb = StringBuilderCache.get();
                if (z) {
                    str3 = "#FF";
                } else {
                    str3 = "#00";
                }
                sb.append(str3);
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                C1721340umn.LIZLLL(activity, strRelease);
                C1721340umn.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease), view, drawable);
            }
        });
        return valueAnimatorOfInt;
    }
}
