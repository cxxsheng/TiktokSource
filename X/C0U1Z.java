package X;

import Y.ACListenerS55S0100000_18;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Rect;
import android.util.Property;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer.ImagePublishScrollView;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0U1Z, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U1Z extends LogicComponent<InterfaceC769800U1n> implements InterfaceC769800U1n, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC1749906mU {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final Scene a;
    public final ObjectContainer b;
    public final C680160QfL c;
    public final C680150QfK d;
    public ImagePublishScrollView e;
    public ViewGroup f;
    public FrameLayout g;
    public FrameLayout h;
    public FrameLayout i;
    public View j;
    public FrameLayout k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2305m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f2305m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC1749906mU
    public final void LJIJI() {
        C0TMB c0tmbS0 = s0();
        if (c0tmbS0 != null) {
            c0tmbS0.GX0(C759010TjE.LIZ);
        }
    }

    @Override // X.InterfaceC1749906mU
    public final void LJJIJIIJI() {
        C0TMB c0tmbS0 = s0();
        if (c0tmbS0 != null) {
            c0tmbS0.GX0(C759010TjE.LIZ);
        }
    }

    public final C0TMB s0() {
        return (C0TMB) this.c.getValue(this, n[0]);
    }

    @Override // X.InterfaceC758850Tiy
    public final void Ma0() {
        ImagePublishScrollView imagePublishScrollView;
        ImagePublishScrollView imagePublishScrollView2 = this.e;
        if (imagePublishScrollView2 != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(imagePublishScrollView2) > 0 && (imagePublishScrollView = this.e) != null) {
            imagePublishScrollView.smoothScrollTo(0, 0);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.onDestroy();
        FrameLayout frameLayout = this.k;
        if (frameLayout != null && (viewGroup = this.f) != null && viewGroup.indexOfChild(frameLayout) != -1 && (viewGroup2 = this.f) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, frameLayout);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0U1Z.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0U1Z.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0U1Z.class, "baseCoverApi", "getBaseCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/BaseCoverApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.e = (ImagePublishScrollView) this.a.findViewById(R.id.i5j);
        this.f = (ViewGroup) this.a.findViewById(R.id.i5h);
        this.g = (FrameLayout) this.a.findViewById(R.id.i0g);
        this.h = (FrameLayout) this.a.findViewById(R.id.ivn);
        this.i = (FrameLayout) this.a.findViewById(R.id.i8i);
        FrameLayout frameLayout = new FrameLayout(C2274291DtI.LJ(this));
        frameLayout.setId(R.id.u5w);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishcontainer.ImagePublishContainerComponent.onCreate()");
        this.k = frameLayout;
        ImagePublishScrollView imagePublishScrollView = this.e;
        if (imagePublishScrollView != null) {
            imagePublishScrollView.setOnScrollListener(this);
        }
        if (((InterfaceC748890TJc) this.d.getValue(this, n[2])).wh1() && PublishNewPreviewOptimizeExperiment.LIZ()) {
            View viewFindViewById = this.a.findViewById(R.id.i8j);
            this.j = viewFindViewById;
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS55S0100000_18(this, 15));
            }
            ImagePublishScrollView imagePublishScrollView2 = this.e;
            if (imagePublishScrollView2 != null) {
                imagePublishScrollView2.setGestureDetector(new GestureDetectorCompat(C2274291DtI.LJFF(this), new GestureDetector.SimpleOnGestureListener() { // from class: X.0U1D
                    public final Rect a = new Rect();

                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                        CharSequence text;
                        Intrinsics.checkNotNullParameter(e2, "e2");
                        C0TMB c0tmbS0 = this.b.s0();
                        if (c0tmbS0 == null) {
                            return false;
                        }
                        c0tmbS0.C21().LIZ.getGlobalVisibleRect(this.a);
                        if (Intrinsics.areEqual(c0tmbS0.i01().getValue(), Boolean.TRUE) && Math.abs(f2) > Math.abs(f) * 2) {
                            CharSequence text2 = c0tmbS0.N40().LIZ.getText();
                            if ((text2 == null || text2.length() == 0) && ((text = c0tmbS0.C21().LIZ.getText()) == null || text.length() == 0)) {
                                c0tmbS0.GX0(C759010TjE.LIZ);
                            } else {
                                int i = c0tmbS0.cB0()[1];
                                int i2 = this.a.bottom;
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(e2.getRawY());
                                if (i > iRoundToInt || iRoundToInt > i2) {
                                    c0tmbS0.GX0(C759010TjE.LIZ);
                                }
                            }
                        }
                        return super.onScroll(motionEvent, e2, f, f2);
                    }
                }));
            }
        }
    }

    @Override // X.InterfaceC758850Tiy
    public final void wq(boolean z) {
        ImagePublishScrollView imagePublishScrollView = this.e;
        if (imagePublishScrollView != null) {
            imagePublishScrollView.g = z;
        }
    }

    @Override // X.InterfaceC758850Tiy
    public final Animator FP0(int i) {
        final ImagePublishScrollView imagePublishScrollView = this.e;
        if (imagePublishScrollView != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imagePublishScrollView, PropertyValuesHolder.ofInt("scrollY", i));
            if (i > 0) {
                Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener(this) { // from class: X.0U1a
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ C0U1Z c;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        ImagePublishScrollView imagePublishScrollView2 = imagePublishScrollView;
                        long scrollBarDefaultDelayBeforeFade = imagePublishScrollView2.getScrollBarDefaultDelayBeforeFade() + imagePublishScrollView.getScrollBarFadeDuration();
                        final ImagePublishScrollView imagePublishScrollView3 = imagePublishScrollView;
                        TimonTransmit.android_view_View_postDelayed(imagePublishScrollView2, new Runnable() { // from class: X.0U1f
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                imagePublishScrollView3.setVerticalScrollBarEnabled(true);
                            }
                        }, scrollBarDefaultDelayBeforeFade);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Boolean boolValueOf;
                        boolean z = false;
                        imagePublishScrollView.setVerticalScrollBarEnabled(false);
                        C0U1Z c0u1z = this.c;
                        FrameLayout frameLayout = c0u1z.k;
                        if (frameLayout != null) {
                            ViewGroup viewGroup = c0u1z.f;
                            if (viewGroup != null) {
                                if (viewGroup.indexOfChild(frameLayout) != -1) {
                                    z = true;
                                }
                                boolValueOf = Boolean.valueOf(z);
                            } else {
                                boolValueOf = null;
                            }
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                FrameLayout frameLayout2 = this.c.k;
                                Intrinsics.checkNotNull(frameLayout2);
                                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = this.c.a.getView().getHeight();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                                    return;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        }
                        C0U1Z c0u1z2 = this.c;
                        ViewGroup viewGroup2 = c0u1z2.f;
                        if (viewGroup2 == null) {
                            return;
                        }
                        FrameLayout frameLayout3 = c0u1z2.k;
                        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, this.c.a.getView().getHeight());
                        layoutParams2.topToBottom = R.id.i6u;
                        viewGroup2.addView(frameLayout3, layoutParams2);
                    }

                    {
                        this.c = this;
                    }
                });
                return objectAnimatorOfPropertyValuesHolder;
            }
            Intrinsics.checkNotNull(objectAnimatorOfPropertyValuesHolder);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new Animator.AnimatorListener() { // from class: X.0U1b
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    imagePublishScrollView.setVerticalScrollBarEnabled(false);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    C0U1Z c0u1z = this.a;
                    ViewGroup viewGroup = c0u1z.f;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0u1z.k);
                    }
                    ImagePublishScrollView imagePublishScrollView2 = imagePublishScrollView;
                    long scrollBarDefaultDelayBeforeFade = imagePublishScrollView2.getScrollBarDefaultDelayBeforeFade() + imagePublishScrollView.getScrollBarFadeDuration();
                    final ImagePublishScrollView imagePublishScrollView3 = imagePublishScrollView;
                    TimonTransmit.android_view_View_postDelayed(imagePublishScrollView2, new Runnable() { // from class: X.0U1e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            imagePublishScrollView3.setVerticalScrollBarEnabled(true);
                        }
                    }, scrollBarDefaultDelayBeforeFade);
                }
            });
            return objectAnimatorOfPropertyValuesHolder;
        }
        return null;
    }

    @Override // X.InterfaceC758850Tiy
    public final Animator UK(boolean z) {
        if (z) {
            final View view = this.j;
            if (view == null) {
                return null;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0U1d
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    view.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.setAutoCancel(true);
            objectAnimatorOfFloat.setDuration(250L);
            return objectAnimatorOfFloat;
        }
        final View view2 = this.j;
        if (view2 == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, 0.0f);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0U1c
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
                view2.setVisibility(8);
            }
        });
        objectAnimatorOfFloat2.setAutoCancel(true);
        objectAnimatorOfFloat2.setDuration(250L);
        return objectAnimatorOfFloat2;
    }

    public C0U1Z(ObjectContainer diContainer, BasePublishRootScene rootScene) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = rootScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        C680170QfM.LIZIZ(diContainer, C0T62.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC748890TJc.class);
        UIUtils.dip2Px(16.0f);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 205));
        this.f2305m = "ImagePublishContainerComponent";
    }
}
