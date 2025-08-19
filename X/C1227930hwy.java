package X;

import android.app.Activity;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.0hwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227930hwy extends FrameLayout implements InterfaceC1227810hwm {
    public static final /* synthetic */ int p = 0;
    public boolean a;
    public boolean b;
    public FragmentActivity c;
    public WeakReference<Activity> d;
    public String e;
    public boolean f;
    public String g;
    public final boolean h;
    public View i;
    public final C1227950hx0 j;
    public final List<ISwipeBackListener> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public View f3090m;
    public ImageView n;
    public Pair<Float, Float> o;

    public final FragmentActivity getCurrentActivity() {
        return this.c;
    }

    public final View getDecorChildView() {
        return this.i;
    }

    public final boolean getEnableSwipe() {
        return this.a;
    }

    public final boolean getEnableSwipeFreeWithShrink() {
        return this.b;
    }

    public final String getEnterFrom() {
        return this.g;
    }

    public final WeakReference<Activity> getPreviousActivity() {
        return this.d;
    }

    public final ISwipeBackListener getSwipeBackListener() {
        return this.j;
    }

    @Override // X.InterfaceC1227810hwm
    public Pair<Float, Float> getTouchPair() {
        return this.o;
    }

    public final float getDismissMinDragWidthRatio() {
        return getZoomSwipeBackController().LJIJJ;
    }

    @Override // X.InterfaceC1227810hwm
    public final boolean DZ0() {
        return getZoomSwipeBackController().LJIJ.LIZIZ;
    }

    public final C1227940hwz getZoomSwipeBackController() {
        return (C1227940hwz) this.l.getValue();
    }

    public final boolean LIZIZ() throws JSONException {
        Activity activity;
        WeakReference<Activity> weakReference = this.d;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (activity != null && !activity.isDestroyed()) {
            return true;
        }
        if (this.f) {
            return false;
        }
        this.f = true;
        C1227650hwW.LIZIZ(this.c, this.e, this.g);
        C1AS4.LIZIZ.LIZ("ZoomSwipeBackLayout", "previousActivityExists: previousActivity is null or destroyed");
        return false;
    }

    @Override // X.InterfaceC1227810hwm
    public final void s5(boolean z) {
        this.a = z;
    }

    public final void setCurrentActivity(FragmentActivity fragmentActivity) {
        this.c = fragmentActivity;
    }

    public final void setDecorChildView(View view) {
        this.i = view;
    }

    public final void setEnableSwipe(boolean z) {
        this.a = z;
    }

    public final void setEnableSwipeFreeWithShrink(boolean z) {
        this.b = z;
    }

    public final void setPreviousActivity(WeakReference<Activity> weakReference) {
        this.d = weakReference;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        getZoomSwipeBackController().LJFF(z);
    }

    public final void setDismissMinDragWidthRatio(float f) {
        getZoomSwipeBackController().LJIJJ = f;
    }

    @Override // X.InterfaceC1227810hwm
    public final void lD(ISwipeBackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.k).add(listener);
    }

    @Override // X.InterfaceC1227810hwm
    public void setAnimModelGroupId(String str) {
        C1227940hwz zoomSwipeBackController = getZoomSwipeBackController();
        if (str == null) {
            str = "";
        }
        zoomSwipeBackController.getClass();
        zoomSwipeBackController.LJJ = str;
    }

    public final boolean LIZ(MotionEvent motionEvent) throws JSONException {
        boolean zLIZIZ = LIZIZ();
        if (this.a && zLIZIZ) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            C1AS4 c1as4 = C1AS4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTouchEvent disable: enableGesture=");
            sb.append(this.a);
            sb.append(", previousActivityExists = ");
            sb.append(zLIZIZ);
            c1as4.LIZ("ZoomSwipeBackLayout", StringBuilderCache.release(sb));
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1227930hwy(FragmentActivity context) {
        super(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        this.e = "";
        this.g = "default_zoom";
        this.h = true;
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(context, this, 67));
        Float fValueOf = Float.valueOf(-1.0f);
        this.o = new Pair<>(fValueOf, fValueOf);
        this.j = new C1227950hx0(this);
    }

    @Override // X.InterfaceC1227810hwm
    public final void Ud1(boolean z) {
        Float fValueOf = Float.valueOf(-1.0f);
        this.o = new Pair<>(fValueOf, fValueOf);
        if (LIZIZ() && z) {
            C1AS4.LIZIZ.LIZLLL("ZoomSwipeBackLayout", "tryDismiss tryManuallyDismiss");
            C1227940hwz zoomSwipeBackController = getZoomSwipeBackController();
            if (!zoomSwipeBackController.LJIL) {
                zoomSwipeBackController.LJIL = true;
                zoomSwipeBackController.LIZ.getSwipeBackListener().LIZ(ISwipeBackListener.SwipeState.START);
                C1228010hx6 c1228010hx6 = zoomSwipeBackController.LJIJ;
                if (!c1228010hx6.LIZIZ && !c1228010hx6.LIZ) {
                    FragmentActivity currentActivity = zoomSwipeBackController.LIZ.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    c1228010hx6.LIZ(currentActivity, zoomSwipeBackController.LIZ.getEnterFrom(), zoomSwipeBackController);
                    return;
                }
                zoomSwipeBackController.LIZ();
                return;
            }
            return;
        }
        C1AS4.LIZIZ.LIZLLL("ZoomSwipeBackLayout", "tryDismiss downGradeToRightSwipe");
        this.j.LIZ(ISwipeBackListener.SwipeState.FINISHED);
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity == null) {
            return;
        }
        fragmentActivity.overridePendingTransition(0, R.anim.__res_0x7f01047c);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1227930hwy.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        boolean z;
        float width;
        float f;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (LIZ(ev)) {
            zOnTouchEvent = super.onTouchEvent(ev);
        } else {
            C1227940hwz zoomSwipeBackController = getZoomSwipeBackController();
            zoomSwipeBackController.getClass();
            ev.offsetLocation(zoomSwipeBackController.LJIIJ, zoomSwipeBackController.LJIIJJI);
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                float width2 = 1.0f;
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            zoomSwipeBackController.LIZLLL();
                        }
                    } else {
                        float rawY = ev.getRawY();
                        float rawX = ev.getRawX();
                        zoomSwipeBackController.LJIIL = rawX;
                        float f2 = rawY - zoomSwipeBackController.LJI;
                        float f3 = rawX - zoomSwipeBackController.LJFF;
                        VelocityTracker velocityTracker = zoomSwipeBackController.LJIIIIZZ;
                        if (velocityTracker != null) {
                            velocityTracker.addMovement(ev);
                        }
                        if (zoomSwipeBackController.LJIJI && zoomSwipeBackController.LJIJ.LIZIZ) {
                            if (!zoomSwipeBackController.LJIILLIIL) {
                                zoomSwipeBackController.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                zoomSwipeBackController.LIZ.getSwipeBackListener().LIZ(ISwipeBackListener.SwipeState.DRAGGING);
                            }
                            zoomSwipeBackController.LJIILLIIL = true;
                            try {
                                Intrinsics.checkNotNull(zoomSwipeBackController.LIZIZ);
                                width = f3 / r0.getWidth();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.swi.ZoomSwipeBackController", "sepro2", "java/lang/Exception", ProfileManager.VERSION);
                                width = 1.0f;
                            }
                            zoomSwipeBackController.LJIILIIL = width;
                            if (zoomSwipeBackController.LIZ.getEnableSwipeFreeWithShrink()) {
                                Float fEvaluate = C1227940hwz.LJJIFFI.evaluate(zoomSwipeBackController.LJIILIIL, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(0.45f));
                                Intrinsics.checkNotNull(fEvaluate);
                                float fFloatValue = fEvaluate.floatValue();
                                if (fFloatValue > 0.45f) {
                                    f = fFloatValue * f3;
                                } else {
                                    f = f3;
                                }
                                zoomSwipeBackController.LJIIJ = f;
                                View view = zoomSwipeBackController.LIZIZ;
                                Intrinsics.checkNotNull(view);
                                view.setTranslationX(f);
                                float fFloatValue2 = fEvaluate.floatValue();
                                float fFloatValue3 = fEvaluate.floatValue();
                                if (fFloatValue3 > 0.45f) {
                                    f2 *= fFloatValue3;
                                }
                                View view2 = zoomSwipeBackController.LIZIZ;
                                Intrinsics.checkNotNull(view2);
                                view2.setScaleX(fFloatValue2);
                                View view3 = zoomSwipeBackController.LIZIZ;
                                Intrinsics.checkNotNull(view3);
                                view3.setScaleY(fFloatValue2);
                                zoomSwipeBackController.LJIIJJI = f2;
                                View view4 = zoomSwipeBackController.LIZIZ;
                                Intrinsics.checkNotNull(view4);
                                view4.setTranslationY(f2);
                            } else {
                                zoomSwipeBackController.LJIIJ = RangesKt___RangesKt.coerceAtLeast(f3, 0.0f);
                                View view5 = zoomSwipeBackController.LIZIZ;
                                Intrinsics.checkNotNull(view5);
                                view5.setTranslationX(RangesKt___RangesKt.coerceAtLeast(f3, 0.0f));
                            }
                            if (f3 > 0.0f) {
                                zoomSwipeBackController.LIZ.getSwipeBackListener().LIZJ(zoomSwipeBackController.LJIILIIL);
                            }
                        }
                    }
                } else {
                    float rawX2 = ev.getRawX() - zoomSwipeBackController.LJFF;
                    VelocityTracker velocityTracker2 = zoomSwipeBackController.LJIIIIZZ;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(ev);
                        velocityTracker2.computeCurrentVelocity(1000);
                        if (!zoomSwipeBackController.LJIILJJIL) {
                            if ((rawX2 > zoomSwipeBackController.LJIIIZ * zoomSwipeBackController.LIZ.getDismissMinDragWidthRatio() && ev.getRawX() >= zoomSwipeBackController.LJIIL) || (rawX2 > 0.0f && velocityTracker2.getXVelocity() >= zoomSwipeBackController.LIZLLL)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zoomSwipeBackController.LJIILJJIL = z;
                        }
                        if (zoomSwipeBackController.LJIILJJIL && zoomSwipeBackController.LJIJI && velocityTracker2.getXVelocity() < (-zoomSwipeBackController.LIZLLL)) {
                            zoomSwipeBackController.LJIILJJIL = false;
                        }
                    }
                    if (zoomSwipeBackController.LJIILJJIL && zoomSwipeBackController.LJIJI) {
                        if (zoomSwipeBackController.LJIJ.LIZIZ) {
                            try {
                                float rawX3 = ev.getRawX() - zoomSwipeBackController.LJFF;
                                Intrinsics.checkNotNull(zoomSwipeBackController.LIZIZ);
                                width2 = rawX3 / r0.getWidth();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.swi.ZoomSwipeBackController", "otoe", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            zoomSwipeBackController.LJIILIIL = width2;
                            zoomSwipeBackController.LJ(width2);
                        }
                    } else if (zoomSwipeBackController.LJIJI) {
                        zoomSwipeBackController.LIZLLL();
                    }
                }
            } else {
                float rawY2 = ev.getRawY();
                float rawX4 = ev.getRawX();
                zoomSwipeBackController.LJI = rawY2;
                zoomSwipeBackController.LJFF = rawX4;
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.swi.ZoomSwipeBackLayout", "com_ss_android_ugc_aweme_swipe_ZoomSwipeBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1227810hwm
    public final View oD0(FragmentActivity activity, String enterFrom, View rootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (getChildCount() > 0) {
            C1AS4.LIZIZ.LIZ("ZoomSwipeBackLayout", "wrap: childCount > 0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.addView(rootView, new ViewGroup.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(getContext());
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ImageView imageView2 = this.n;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = this.n;
        Intrinsics.checkNotNull(imageView3);
        frameLayout.addView(imageView3, new ViewGroup.LayoutParams(-1, -1));
        View view = new View(getContext());
        this.f3090m = view;
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000"));
        View view2 = this.f3090m;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f3090m;
        Intrinsics.checkNotNull(view3);
        addView(view3, new ViewGroup.LayoutParams(-1, -1));
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        this.i = rootView;
        this.c = activity;
        this.g = enterFrom;
        WeakReference<Activity> weakReference = new WeakReference<>(C1212030hXK.LIZ(activity));
        this.d = weakReference;
        Activity activity2 = weakReference.get();
        if (activity2 != null) {
            String simpleName = activity2.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            this.e = simpleName;
        }
        getZoomSwipeBackController().LIZIZ = frameLayout;
        getZoomSwipeBackController().LJIJ.LIZJ = true;
        return this;
    }
}
