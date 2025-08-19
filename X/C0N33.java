package X;

import android.animation.Animator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0N33, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N33 {
    public static Bitmap LIZIZ;
    public static Bitmap LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static String LJII;
    public static boolean LJIIIZ;
    public static long LIZ = 343;
    public static float LJIIIIZZ = 1.0f;

    public static void LIZIZ() {
        LIZIZ = null;
        LIZJ = null;
        LJII = null;
        LIZLLL = 0;
        LJ = 0;
        LJFF = 0;
        LJI = 0;
        LJIIIIZZ = 1.0f;
        LIZ = 343L;
        LJIIIZ = false;
    }

    public static boolean LIZ() {
        if (LIZIZ != null && LIZJ != null && LJII != null && LIZLLL > 0 && LJ > 0 && LJFF > 0 && LJI > 0 && LJIIIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = TransitionAnimationHelper.LIZ;
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(activity, LIZIZ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(activity, LIZJ, false);
        if (TransitionAnimationHelper.LIZ(imageViewLIZLLL2, LIZLLL, LJ, LJFF, LJI) && imageViewLIZLLL != null) {
            TransitionAnimationHelper.LJI(activity, imageViewLIZLLL2, imageViewLIZLLL, LIZLLL, LJ, LJFF, LJI, LIZ, 2.0f, new Animator.AnimatorListener() { // from class: X.0N34
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0N33.LIZIZ();
                    activity.finish();
                    activity.overridePendingTransition(0, R.anim.__res_0x7f010418);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C0N33.LIZIZ();
                    activity.finish();
                    activity.overridePendingTransition(0, R.anim.__res_0x7f010418);
                }
            });
            return true;
        }
        LIZIZ();
        return false;
    }

    public static boolean LIZJ(Activity activity) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!LJIIIZ) {
            return false;
        }
        Lazy lazy = TransitionAnimationHelper.LIZ;
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(activity, LIZIZ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(activity, LIZJ, false);
        if (!TransitionAnimationHelper.LIZ(imageViewLIZLLL2, LIZLLL, LJ, LJFF, LJI) || imageViewLIZLLL == null) {
            return false;
        }
        final FrameLayout frameLayout = new FrameLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        if (LJII != null) {
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(activity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (UIUtils.getScreenWidth(activity) * LJIIIIZZ));
            layoutParams.gravity = 16;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            simpleDraweeView.setImageURI(LJII);
            frameLayout.addView(simpleDraweeView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        final View viewFindViewById = activity.findViewById(android.R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(frameLayout);
        }
        viewFindViewById.setAlpha(0.0f);
        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0BoP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UIToolsKt.LIZIZ(frameLayout);
                if (viewFindViewById.getAlpha() != 1.0f) {
                    viewFindViewById.setAlpha(1.0f);
                }
            }
        }, 1000L);
        TransitionAnimationHelper.LJ(2.0f, LIZLLL, LJ, LJFF, LJI, LIZ, new Animator.AnimatorListener() { // from class: X.0BoO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewFindViewById.setAlpha(1.0f);
                UIToolsKt.LIZIZ(frameLayout);
                TimonTransmit.android_view_View_removeCallbacks(frameLayout, null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewFindViewById.setAlpha(1.0f);
                UIToolsKt.LIZIZ(frameLayout);
                TimonTransmit.android_view_View_removeCallbacks(frameLayout, null);
            }
        }, activity, frameLayout, null, imageViewLIZLLL2, imageViewLIZLLL);
        return true;
    }
}
