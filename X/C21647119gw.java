package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.arch.core.util.Function;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.19gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21647119gw {
    public static void LIZIZ(Activity activity, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (activity instanceof ComponentActivity) {
            ((androidx.core.app.ComponentActivity) activity).getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.16WU
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        if (source instanceof Activity) {
                            C21647319gy.LIZIZ((Activity) source);
                            return;
                        }
                        if (!(source instanceof Fragment)) {
                            return;
                        }
                        Fragment fragment = (Fragment) source;
                        Intrinsics.checkNotNullParameter(fragment, "<this>");
                        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
                        C21647319gy.LIZIZ(fragmentActivityRequireActivity);
                    }
                }
            });
        }
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        LIZ(window, null, null, null, 0, false, function1);
    }

    public static final void LIZ(final Window window, final View view, final View view2, final View view3, final int i, final boolean z, final Function1<? super Boolean, Unit> function1) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        ViewTreeObserverOnGlobalLayoutListenerC1785200wRn viewTreeObserverOnGlobalLayoutListenerC1785200wRn;
        Intrinsics.checkNotNullParameter(window, "<this>");
        View decorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(decorView, "decorView");
        WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(decorView);
        if (windowInsetsController != null && windowInsetsController.LIZ.LIZ() != 0) {
            window.setSoftInputMode(48);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            ViewCompat.setWindowInsetsAnimationCallback(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new WindowInsetsAnimationCompat.Callback() { // from class: X.0FVl
                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public final void onEnd(WindowInsetsAnimationCompat animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onEnd(animation);
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.valueOf(booleanRef2.element));
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public final WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat animation, WindowInsetsAnimationCompat.BoundsCompat bounds) {
                    boolean zIsVisible;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Intrinsics.checkNotNullParameter(bounds, "bounds");
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                    boolean z2 = false;
                    if (rootWindowInsets != null) {
                        zIsVisible = rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime());
                    } else {
                        zIsVisible = false;
                    }
                    booleanRef3.element = zIsVisible;
                    if (view != null && view2 != null) {
                        objectRef.element = animation;
                        if (booleanRef2.element) {
                            Ref.BooleanRef booleanRef4 = booleanRef;
                            View view4 = view3;
                            if (view4 == null || view4.hasFocus()) {
                                z2 = true;
                            }
                            booleanRef4.element = z2;
                        }
                        if (booleanRef2.element) {
                            Ref.IntRef intRef2 = intRef;
                            View view5 = view;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view5, iArr);
                            intRef2.element = iArr[1] + view5.getHeight();
                        }
                    }
                    return bounds;
                }

                @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                public final WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
                    Float fValueOf;
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                    WindowInsetsAnimationCompat windowInsetsAnimationCompat = objectRef.element;
                    if (windowInsetsAnimationCompat != null && (fValueOf = Float.valueOf(windowInsetsAnimationCompat.LIZ.LIZIZ())) != null && view != null && view2 != null && booleanRef.element) {
                        int bottom = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getBottom() - insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
                        if (booleanRef2.element) {
                            int i2 = intRef.element;
                            if (bottom < i2) {
                                float f = (bottom - i2) - i;
                                if (z) {
                                    view2.setPadding(0, 0, 0, -((int) f));
                                    floatRef.element = -f;
                                } else {
                                    view2.setTranslationY(f);
                                    floatRef.element = f;
                                    return insets;
                                }
                            }
                        } else {
                            if (z) {
                                View view4 = view2;
                                float f2 = floatRef.element;
                                view4.setPadding(0, 0, 0, (int) Math.max(f2 - ((fValueOf.floatValue() + 0.5f) * f2), 0.0f));
                                return insets;
                            }
                            View view5 = view2;
                            float f3 = floatRef.element;
                            view5.setTranslationY(Math.min(f3 - ((fValueOf.floatValue() + 0.5f) * f3), 0.0f));
                            return insets;
                        }
                    }
                    return insets;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
            return;
        }
        window.setSoftInputMode(16);
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
        int bridgeContainerLeakValue = IConditionCallKt.getBridgeContainerLeakValue();
        if (bridgeContainerLeakValue == 2) {
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getTag(R.id.b_p_res_0x7f0a12b7);
            if (!(tag instanceof ViewTreeObserverOnGlobalLayoutListenerC1785200wRn) || (viewTreeObserverOnGlobalLayoutListenerC1785200wRn = (ViewTreeObserverOnGlobalLayoutListenerC1785200wRn) tag) == null) {
                viewTreeObserverOnGlobalLayoutListenerC1785200wRn = new ViewTreeObserverOnGlobalLayoutListenerC1785200wRn(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setTag(R.id.b_p_res_0x7f0a12b7, viewTreeObserverOnGlobalLayoutListenerC1785200wRn);
            }
            viewTreeObserverOnGlobalLayoutListenerC1785200wRn.a = new WeakReference<>(new Function<Unit, Unit>() { // from class: X.19gx
                @Override // androidx.arch.core.util.Function
                public final Unit apply(Unit unit) {
                    Function1<Boolean, Unit> function12;
                    Function1<Boolean, Unit> function13;
                    WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                    if (rootWindowInsets != null) {
                        boolean z2 = false;
                        if (rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime())) {
                            Ref.BooleanRef booleanRef5 = booleanRef4;
                            View view4 = view3;
                            if (view4 == null || view4.hasFocus()) {
                                z2 = true;
                            }
                            booleanRef5.element = z2;
                            if (!booleanRef3.element && booleanRef4.element && (function13 = function1) != null) {
                                function13.invoke(Boolean.TRUE);
                            }
                            booleanRef3.element = true;
                        } else {
                            if (booleanRef3.element && booleanRef4.element && (function12 = function1) != null) {
                                function12.invoke(Boolean.FALSE);
                            }
                            booleanRef3.element = false;
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1785200wRn);
            return;
        }
        ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0FVm
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Function1<Boolean, Unit> function12;
                Function1<Boolean, Unit> function13;
                WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
                if (rootWindowInsets == null) {
                    return;
                }
                boolean z2 = false;
                if (rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime())) {
                    Ref.BooleanRef booleanRef5 = booleanRef4;
                    View view4 = view3;
                    if (view4 == null || view4.hasFocus()) {
                        z2 = true;
                    }
                    booleanRef5.element = z2;
                    if (!booleanRef3.element && booleanRef4.element && (function13 = function1) != null) {
                        function13.invoke(Boolean.TRUE);
                    }
                    booleanRef3.element = true;
                    return;
                }
                if (booleanRef3.element && booleanRef4.element && (function12 = function1) != null) {
                    function12.invoke(Boolean.FALSE);
                }
                booleanRef3.element = false;
            }
        };
        if (bridgeContainerLeakValue == 1) {
            Object tag2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getTag(R.id.b_p_res_0x7f0a12b7);
            if ((tag2 instanceof ViewTreeObserver.OnGlobalLayoutListener) && (onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) tag2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), onGlobalLayoutListener);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setTag(R.id.b_p_res_0x7f0a12b7, onGlobalLayoutListener2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener2);
    }
}
