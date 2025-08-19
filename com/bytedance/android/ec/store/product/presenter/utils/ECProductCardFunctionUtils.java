package com.bytedance.android.ec.store.product.presenter.utils;

import X.C1886380z4z;
import X.C600670NaQ;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ECProductCardFunctionUtils {
    public static final int LIZ = ExtensionsKt.LIZ(106);
    public static final int LIZIZ = ExtensionsKt.LIZ(106);
    public static final int LIZJ = ExtensionsKt.LIZ(2);
    public static final int LIZLLL = -52412;
    public static final int LJ = ExtensionsKt.LIZ(12);
    public static final float LJFF = ExtensionsKt.LIZ(100);
    public static final long LJI = 200;
    public static final long LJII = 550;
    public static final long LJIIIIZZ = 500;
    public static final long LJIIIZ = 50;
    public static final long LJIIJ = 400;

    public static void LIZIZ(StoreV2ProductItemVO item, QContext context, HashMap params) {
        String strLJIIIIZZ;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C600670NaQ c600670NaQ = item.v;
        if (c600670NaQ != null && (strLJIIIIZZ = c600670NaQ.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0 && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context.context());
            if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                fragmentActivityFindFragmentActivity = context.activity();
            }
            FloatExtra floatExtra = new FloatExtra();
            floatExtra.setRequestPage("window");
            floatExtra.setEnterRoomId(Long.valueOf(Long.parseLong(strLJIIIIZZ)));
            floatExtra.setMobParams(params);
            liveWindowService.startShowFloat(fragmentActivityFindFragmentActivity, floatExtra);
            liveWindowService.toggleLiveAudio(false);
        }
    }

    public static void LIZ(Context context, String str, View view, final LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount) {
        final WindowManager windowManager;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!StringsKt__StringsKt.isBlank(str) && view != null) {
            Object systemService = context.getSystemService("window");
            if (systemService instanceof WindowManager) {
                windowManager = (WindowManager) systemService;
            } else {
                windowManager = null;
            }
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(context);
            final ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
            C1886380z4z c1886380z4z = new C1886380z4z("ec_shop", "ec_shop_home_product_card");
            int i2 = LIZ;
            Integer numValueOf = Integer.valueOf(i2);
            int i3 = LIZIZ;
            ImageHelper.LJ(eCDraweeView, str, c1886380z4z, numValueOf, Integer.valueOf(i3), 96);
            eCDraweeView.setBorderWidth(LIZJ);
            eCDraweeView.setBorderColor(LIZLLL);
            eCDraweeView.setCornerRadius(LJ);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            iArr[1] = iArr[1] - statusBarHeight;
            int width = (iArr[0] + (view.getWidth() / 2)) - (i2 / 2);
            int height = (iArr[1] + (view.getHeight() / 2)) - (i3 / 2);
            final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
            layoutParams.flags = 664;
            layoutParams.format = -3;
            layoutParams.type = 99;
            layoutParams.x = width;
            layoutParams.y = height;
            layoutParams.gravity = 8388659;
            if (windowManager != null) {
                WindowViewHook.onWindowViewAdded(new Object[]{eCDraweeView, layoutParams});
                windowManager.addView(eCDraweeView, layoutParams);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 14));
            valueAnimatorOfFloat.setDuration(LJI);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(lottieAnimationViewWithPlayCount, iArr2);
            iArr2[1] = iArr2[1] - statusBarHeight;
            iArr2[0] = iArr2[0] + (lottieAnimationViewWithPlayCount.getWidth() / 2);
            iArr2[1] = iArr2[1] + (lottieAnimationViewWithPlayCount.getHeight() / 2);
            Point point = new Point(layoutParams.x, layoutParams.y);
            Point point2 = new Point(iArr2[0] - (layoutParams.width / 10), iArr2[1] - (layoutParams.height / 10));
            final int i4 = layoutParams.height;
            final int i5 = layoutParams.width;
            int i6 = (point.x + point2.x) / 2;
            int iCoerceAtLeast = (int) RangesKt___RangesKt.coerceAtLeast(Math.abs(point2.y - point.y) * 0.3f, LJFF);
            int i7 = point.y;
            int i8 = point2.y;
            if (i7 > i8) {
                i = i8 + iCoerceAtLeast;
            } else {
                i = i7 - iCoerceAtLeast;
            }
            final Point point3 = new Point(i6, i);
            final ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<Point>(point3) { // from class: X.0DYY
                public final Point LIZ;

                {
                    Intrinsics.checkNotNullParameter(point3, "controlPoint");
                    this.LIZ = point3;
                }

                @Override // android.animation.TypeEvaluator
                public final Point evaluate(float f, Point point4, Point point5) {
                    Point point6 = point5;
                    if (point4 != null && point6 != null) {
                        float f2 = 1 - f;
                        float f3 = f2 * f2;
                        float f4 = r7.x * f3;
                        float f5 = 2 * f * f2;
                        Point point7 = this.LIZ;
                        float f6 = f * f;
                        return new Point((int) (f4 + (point7.x * f5) + (point6.x * f6)), (int) ((f3 * r7.y) + (f5 * point7.y) + (f6 * point6.y)));
                    }
                    return new Point(0, 0);
                }
            }, point, point2);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0BgS
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        Object animatedValue = valueAnimatorOfObject.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
                        Point point4 = (Point) animatedValue;
                        float animatedFraction = 1.0f - (valueAnimatorOfObject.getAnimatedFraction() * 0.8f);
                        WindowManager windowManager2 = windowManager;
                        if (windowManager2 != null) {
                            ECDraweeView eCDraweeView2 = eCDraweeView;
                            WindowManager.LayoutParams layoutParams2 = layoutParams;
                            int i9 = i5;
                            int i10 = i4;
                            float f = i9;
                            layoutParams2.x = point4.x - ((int) ((f - (animatedFraction * f)) * 0.5d));
                            float f2 = i10;
                            layoutParams2.y = point4.y - ((int) ((f2 - (animatedFraction * f2)) * 0.5d));
                            windowManager2.updateViewLayout(eCDraweeView2, layoutParams2);
                        }
                        eCDraweeView.setScaleX(animatedFraction);
                        eCDraweeView.setScaleY(animatedFraction);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.sto.pro14.pre.ut.ECProductCardFunctionUtils$getThrowAnimator$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                        eCDraweeView.setVisibility(4);
                    }
                }
            });
            valueAnimatorOfObject.setDuration(LJII);
            Intrinsics.checkNotNull(valueAnimatorOfObject);
            if (lottieAnimationViewWithPlayCount.getPlayCount() >= 1) {
                lottieAnimationViewWithPlayCount.setAnimation("shop_cart_animation_all_red.json");
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(LJIIJ);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0DYZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    lottieAnimationViewWithPlayCount.playAnimation();
                }
            });
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(LJIIIIZZ);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1((Object) eCDraweeView, 15));
            valueAnimatorOfFloat4.setDuration(LJIIIZ);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(valueAnimatorOfFloat, animatorSet2);
            AnimatorUtilsKt.doOnEnd(animatorSet3, new ALambdaS480S0200000_7(eCDraweeView, windowManager, 6));
            animatorSet3.start();
        }
    }
}
