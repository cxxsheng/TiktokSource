package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.interpolator.EaseOutInterpolator;
import com.bytedance.dux.interpolator.SpringInterpolator;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.settings.CommentImageChallengeInputBarFlipExitSetting;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0Wtq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842030Wtq {
    public static final C842030Wtq LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C0XHY LIZJ;
    public static final Set<Function0<Unit>> LIZLLL;

    public static Keva LIZIZ() {
        return LIZJ.LIZ(LIZIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C842030Wtq.class, "mKeva", "getMKeva()Lcom/bytedance/keva/Keva;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        LIZ = new C842030Wtq();
        LIZJ = new C0XHY("comment_image_challenge");
        LIZLLL = new LinkedHashSet();
    }

    public static void LIZJ() {
        LIZIZ().storeLong("key_input_bar_image_last_click_time", System.currentTimeMillis());
        Iterator<Function0<Unit>> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        LIZLLL.clear();
    }

    public static boolean LIZLLL() {
        AhaUtil.Companion.getClass();
        if (DateUtils.isSameDay(LIZIZ().getLong("key_input_bar_image_last_click_time", 0L)) || LIZIZ().getInt("key_input_bar_image_cover_show_count", 0) >= ((Number) CommentImageChallengeInputBarFlipExitSetting.LIZ.getValue()).intValue()) {
            return false;
        }
        return true;
    }

    public static AnimatorSet LIZ(final ImageView targetImageView, final UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(targetImageView, "targetImageView");
        Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap();
        int height = targetImageView.getHeight();
        targetImageView.setPivotX(targetImageView.getWidth() / 2.0f);
        targetImageView.setPivotY(height / 2.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(targetImageView, "scaleX", 1.0f, 0.0f);
        animatorSet.play(objectAnimatorOfFloat).with(ObjectAnimator.ofFloat(targetImageView, "scaleY", 1.0f, 0.0f)).with(ObjectAnimator.ofFloat(targetImageView, "alpha", 1.0f, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new EaseOutInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.05M6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                targetImageView.setAlpha(1.0f);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.intoImageView(targetImageView);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                float f = 24;
                lightenImageRequestBuilderLoad.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float fApplyDimension = TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                builderNewBuilder.LIZJ = -1;
                builderNewBuilder.LIZIZ = fApplyDimension;
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.display();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(ObjectAnimator.ofFloat(targetImageView, "scaleX", 0.0f, 1.0f)).with(ObjectAnimator.ofFloat(targetImageView, "scaleY", 0.0f, 1.0f));
        animatorSet2.setDuration(800L);
        animatorSet2.setInterpolator(new SpringInterpolator(0.5f));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.play(animatorSet2).after(animatorSet);
        return animatorSet3;
    }
}
