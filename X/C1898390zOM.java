package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS1S0102000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.common.utils.UExKt;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zOM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898390zOM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, AnimatorSet animatorSet) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.85f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.33f, 0.0f, 0.67f, 1.0f));
        valueAnimatorOfFloat.setDuration(266L);
        valueAnimatorOfFloat.setStartDelay(450L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 178));
        AnimatorSet animatorSet2 = new AnimatorSet();
        if (animatorSet != null) {
            animatorSet2.playTogether(animatorSet, valueAnimatorOfFloat);
        } else {
            animatorSet2.playTogether(valueAnimatorOfFloat);
        }
        animatorSet2.start();
    }

    public static void LIZIZ(Bitmap bitmap, View view, View view2, C1737590vD0 c1737590vD0) {
        boolean z;
        int width;
        int i;
        C1898400zON c1898400zON;
        char c;
        List listListOf;
        IMLog.i("start anim");
        final ImageView imageView = new ImageView(view.getContext());
        imageView.setImageBitmap(bitmap);
        int iLIZIZ = UExKt.LIZIZ(60);
        int iLIZIZ2 = UExKt.LIZIZ(60);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ2));
        View rootView = view.getRootView();
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) rootView;
        viewGroup.addView(imageView);
        imageView.setPivotX(iLIZIZ / 2);
        imageView.setPivotY(iLIZIZ2 / 2);
        if (c1737590vD0 != null) {
            z = c1737590vD0.LIZJ;
            width = c1737590vD0.LIZLLL;
        } else {
            z = false;
            width = 0;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
        if (!z) {
            float width2 = iArr2[0] + (view2.getWidth() / 2);
            float height = iArr2[1] + (view2.getHeight() / 2);
            c1898400zON = new C1898400zON(new PointF(DuxUnitExtensionKt.LJI(BuildConfig.VERSION_CODE) + width2, height - DuxUnitExtensionKt.LJI(6)), new PointF(DuxUnitExtensionKt.LJI(5) + width2, height - DuxUnitExtensionKt.LJI(6)), new C659350Pms(new PointF(DuxUnitExtensionKt.LJI(155) + width2, height - DuxUnitExtensionKt.LJI(40)), new PointF(width2 + DuxUnitExtensionKt.LJI(37), height - DuxUnitExtensionKt.LJI(35))));
        } else {
            float f = iArr[0];
            if (width > 0) {
                i = 2;
            } else {
                i = 2;
                width = view.getWidth() / 2;
            }
            PointF pointF = new PointF(f + width, iArr[1] + (view.getHeight() / i));
            PointF pointF2 = new PointF(iArr2[0] + (view2.getWidth() / i), iArr2[1] + (view2.getHeight() / i));
            float f2 = pointF.x;
            float f3 = f2 + ((pointF2.x - f2) * 0.2f);
            float f4 = pointF.y;
            PointF pointF3 = new PointF(f3, f4 + ((pointF2.y - f4) * 0.58f));
            float f5 = pointF.x;
            float f6 = f5 + ((pointF2.x - f5) * 0.53f);
            float f7 = pointF.y;
            c1898400zON = new C1898400zON(pointF, pointF2, new C659350Pms(pointF3, new PointF(f6, f7 + ((pointF2.y - f7) * 0.92f))));
        }
        C659350Pms c659350Pms = c1898400zON.LIZJ;
        PointF pointF4 = c1898400zON.LIZ;
        PointF pointF5 = c1898400zON.LIZIZ;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(c659350Pms, new PointF(pointF4.x, pointF4.y), new PointF(pointF5.x, pointF5.y));
        valueAnimatorOfObject.setDuration(566L);
        valueAnimatorOfObject.setInterpolator(new InterpolatorC827910WTa(0.0f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS1S0102000_1(iLIZIZ, iLIZIZ2, (Object) imageView, 14));
        imageView.setRotation(10.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(10.0f, -8.0f);
        valueAnimatorOfFloat.setStartDelay(66L);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC827910WTa(0.33f, 0.0f, 0.67f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(imageView, 179));
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[1];
        if (z) {
            c = 2;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.16666667f, 1.0f), Keyframe.ofFloat(0.8333333f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f)});
        } else {
            c = 2;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Keyframe[]{Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.16666667f, 1.0f), Keyframe.ofFloat(0.8333333f, 1.0f), Keyframe.ofFloat(1.0f, 0.0f)});
        }
        Keyframe[] keyframeArr = (Keyframe[]) listListOf.toArray(new Keyframe[0]);
        propertyValuesHolderArr[0] = PropertyValuesHolder.ofKeyframe("alpha", (Keyframe[]) Arrays.copyOf(keyframeArr, keyframeArr.length));
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imageView, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC827910WTa(0.33f, 0.0f, 0.67f, 1.0f));
        objectAnimatorOfPropertyValuesHolder.setDuration(600L);
        Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener() { // from class: X.08Vv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                C1707880uR5.LIZLLL(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, imageView);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                C1707880uR5.LIZLLL(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, imageView);
            }
        });
        Keyframe[] keyframeArr2 = new Keyframe[3];
        keyframeArr2[0] = Keyframe.ofFloat(0.0f, 0.3f);
        keyframeArr2[1] = Keyframe.ofFloat(0.7067138f, 1.0f);
        keyframeArr2[c] = Keyframe.ofFloat(1.0f, 0.7f);
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("", keyframeArr2));
        valueAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC827910WTa(0.33f, 0.0f, 0.67f, 1.0f));
        valueAnimatorOfPropertyValuesHolder.setDuration(566L);
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS189S0100000_1(imageView, 180));
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[4];
        animatorArr[0] = valueAnimatorOfObject;
        animatorArr[1] = valueAnimatorOfFloat;
        animatorArr[c] = objectAnimatorOfPropertyValuesHolder;
        animatorArr[3] = valueAnimatorOfPropertyValuesHolder;
        animatorSet.playTogether(animatorArr);
        LIZ(view2, animatorSet);
    }
}
