package X;

import Y.AObserverS251S0100000_21;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS60S0400000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Z9Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9Z extends C0OBJ {
    public C1182040gkx a;
    public FrameLayout b;
    public FrameLayout c;
    public SmartImageView d;
    public boolean e;
    public ECSearchParam f;
    public AnimatorSet g;
    public final C0X7L h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestory();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LLJJL();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestory() {
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void LLJJL() {
        if (this.e) {
            this.e = false;
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJJIJIL();
                C899150Z9a.LIZ.LIZIZ(this.h);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LLJJL();
        this.e = true;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJIJIL();
            C899150Z9a.LIZ.LIZ(this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0X7L] */
    public C0Z9Z(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = new InterfaceC899170Z9c() { // from class: X.0X7L
            @Override // X.InterfaceC899170Z9c
            public final void LIZIZ(String str) {
                Context context = fragment.getContext();
                if (str.length() == 0) {
                    str = fragment.getString(R.string.__res_0x7f117860);
                }
                DmtToast.makeNeutralToast(context, str).show();
            }

            @Override // X.InterfaceC899170Z9c
            public final void LIZ(String coverImageUrl) {
                final WindowManager windowManager;
                Intrinsics.checkNotNullParameter(coverImageUrl, "coverImageUrl");
                C0Z9Z c0z9z = this.LIZ;
                Context context = c0z9z.getFragment().getContext();
                final SmartImageView smartImageView = c0z9z.d;
                FrameLayout frameLayout = c0z9z.b;
                if (context != null && smartImageView != null && frameLayout != null) {
                    Object systemService = context.getSystemService("window");
                    if (systemService instanceof WindowManager) {
                        windowManager = (WindowManager) systemService;
                    } else {
                        windowManager = null;
                    }
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout, iArr);
                    int[] iArr2 = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(smartImageView, iArr2);
                    int width = frameLayout.getWidth() / 2;
                    final SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                    RoundingParams roundingParams = new RoundingParams();
                    roundingParams.setCornersRadius(width / 2);
                    GenericDraweeHierarchy genericDraweeHierarchyBuild = new GenericDraweeHierarchyBuilder(simpleDraweeView.getResources()).build();
                    genericDraweeHierarchyBuild.setRoundingParams(roundingParams);
                    simpleDraweeView.setHierarchy(genericDraweeHierarchyBuild);
                    simpleDraweeView.setImageURI(coverImageUrl);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new ViewGroup.LayoutParams(width, width));
                    int i = width / 2;
                    iArr[0] = iArr[0] + ((frameLayout.getWidth() / 2) - i);
                    iArr[1] = iArr[1] + (((int) (frameLayout.getHeight() * 0.27d)) - i);
                    iArr2[0] = iArr2[0] + (smartImageView.getWidth() / 2);
                    iArr2[1] = iArr2[1] + (smartImageView.getHeight() / 2);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.width = width;
                    layoutParams.height = width;
                    layoutParams.flags = 664;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.x = iArr[0];
                    layoutParams.y = iArr[1];
                    layoutParams.gravity = 8388659;
                    if (windowManager != null) {
                        WindowViewHook.onWindowViewAdded(new Object[]{simpleDraweeView, layoutParams});
                        windowManager.addView(simpleDraweeView, layoutParams);
                    }
                    Float[] fArr = {Float.valueOf(0.4f), Float.valueOf(0.27f), Float.valueOf(0.14f), Float.valueOf(0.18f)};
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<PointF>() { // from class: X.0X7N
                        @Override // android.animation.TypeEvaluator
                        public final PointF evaluate(float f, PointF pointF, PointF pointF2) {
                            PointF pointF3 = pointF;
                            PointF pointF4 = pointF2;
                            if (pointF3 != null && pointF4 != null) {
                                float f2 = pointF3.x;
                                float f3 = f2 + ((pointF4.x - f2) * f);
                                float f4 = pointF3.y;
                                return new PointF(f3, f4 + ((pointF4.y - f4) * f));
                            }
                            return new PointF(0.0f, 0.0f);
                        }
                    }, new PointF(fArr[0].floatValue(), 0.0f), new PointF(fArr[1].floatValue(), 1.0f), new PointF(fArr[2].floatValue(), 1.0f), new PointF(fArr[3].floatValue(), 1.0f));
                    valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((Object) simpleDraweeView, 237));
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(layoutParams.x), Integer.valueOf(layoutParams.y)});
                    List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iArr2[0] - (layoutParams.width / 2)), Integer.valueOf((iArr2[1] - (layoutParams.height / 2)) - C0IJA.LIZ(context))});
                    final Point point = new Point(((Number) listListOf2.get(0)).intValue(), (((Number) listListOf.get(1)).intValue() + ((Number) listListOf2.get(1)).intValue()) / 2);
                    ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new TypeEvaluator<Point>(point) { // from class: X.0X7M
                        public final Point LIZ;

                        {
                            Intrinsics.checkNotNullParameter(point, "controlPoint");
                            this.LIZ = point;
                        }

                        @Override // android.animation.TypeEvaluator
                        public final Point evaluate(float f, Point point2, Point point3) {
                            Point point4 = point3;
                            if (point2 != null && point4 != null) {
                                float f2 = 1 - f;
                                float f3 = f2 * f2;
                                float f4 = r7.x * f3;
                                float f5 = 2 * f * f2;
                                Point point5 = this.LIZ;
                                float f6 = f * f;
                                return new Point((int) (f4 + (point5.x * f5) + (point4.x * f6)), (int) ((f3 * r7.y) + (f5 * point5.y) + (f6 * point4.y)));
                            }
                            return new Point(0, 0);
                        }
                    }, new Point(((Number) listListOf.get(0)).intValue(), ((Number) listListOf.get(1)).intValue()), new Point(((Number) listListOf2.get(0)).intValue(), ((Number) listListOf2.get(1)).intValue()));
                    valueAnimatorOfObject2.addUpdateListener(new AUListenerS60S0400000_6(valueAnimatorOfObject2, windowManager, simpleDraweeView, layoutParams, 5));
                    valueAnimatorOfObject2.setDuration(500L);
                    valueAnimatorOfObject2.setStartDelay(200L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(valueAnimatorOfObject, valueAnimatorOfObject2);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xTE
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
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            try {
                                simpleDraweeView.setVisibility(4);
                                WindowManager windowManager2 = windowManager;
                                if (windowManager2 != null) {
                                    SimpleDraweeView simpleDraweeView2 = simpleDraweeView;
                                    WindowViewHook.onWindowViewRemoved(new Object[]{simpleDraweeView2});
                                    windowManager2.removeView(simpleDraweeView2);
                                }
                                SpringAnimation springAnimation = new SpringAnimation(smartImageView, (FloatPropertyCompat<SmartImageView>) new FloatPropertyCompat<View>() { // from class: X.0xTG
                                    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                                    public final float getValue(View view) {
                                        View view2 = view;
                                        if (view2 != null) {
                                            return view2.getScaleX();
                                        }
                                        return 1.0f;
                                    }

                                    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
                                    public final void setValue(View view, float f) {
                                        View view2 = view;
                                        if (view2 != null) {
                                            view2.setScaleX(f);
                                            view2.setScaleY(f);
                                        }
                                    }
                                });
                                SpringForce springForce = new SpringForce();
                                springForce.setDampingRatio(0.353f);
                                springForce.setStiffness(425.47f);
                                springForce.setFinalPosition(1.0f);
                                springAnimation.setSpring(springForce);
                                springAnimation.setStartVelocity(0.0f);
                                springAnimation.setMinimumVisibleChange(0.01f);
                                springAnimation.setStartValue(1.3f);
                                springAnimation.start();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.rib.ECSearchShoppingCartPresenter$addCartSuccessAnim$lambda$7$lambda$6$$inlined$doOnEnd$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                                simpleDraweeView.setVisibility(4);
                                EnsureManager.ensureNotReachHere(th);
                            }
                        }
                    });
                    c0z9z.g = animatorSet;
                    animatorSet.start();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ECSearchParam eCSearchParam;
        QLiveData<Pair<Integer, SearchCommodityAggregateResponse>> qLiveData;
        C1182040gkx c1182040gkx = (C1182040gkx) getQContext().vmOfFragment(C1182040gkx.class);
        this.a = c1182040gkx;
        FrameLayout frameLayout = null;
        if (c1182040gkx != null) {
            eCSearchParam = c1182040gkx.d;
        } else {
            eCSearchParam = null;
        }
        this.f = eCSearchParam;
        View view = getFragment().getView();
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfj);
        }
        this.b = frameLayout;
        FrameLayout frameLayout2 = (FrameLayout) getQuery().find(R.id.c6q).view();
        this.c = frameLayout2;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        this.d = (SmartImageView) getQuery().find(R.id.bw2).view();
        C1182040gkx c1182040gkx2 = this.a;
        if (c1182040gkx2 != null && (qLiveData = c1182040gkx2.o) != null) {
            qLiveData.observe(getFragment(), new AObserverS251S0100000_21(this, 17));
        }
    }
}
