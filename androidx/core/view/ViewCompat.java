package androidx.core.view;

import X.AbstractC2291561Eg3;
import X.C1898530zOa;
import X.C1CWG;
import X.C1INP;
import X.C1INQ;
import X.C2233341CMn;
import X.C2235761CVv;
import X.C2263981Dcf;
import X.C2291511Efy;
import X.C2291521Efz;
import X.C2291531Eg0;
import X.C2291541Eg1;
import X.C2291551Eg2;
import X.C2291571Eg4;
import X.C2291581Eg5;
import X.C2291601Eg7;
import X.C2291621Eg9;
import X.C2291631EgA;
import X.C2291671EgE;
import X.C2291691EgG;
import X.C2291721EgJ;
import X.C2291731EgK;
import X.InterfaceC2291711EgI;
import X.ViewTreeObserverOnGlobalLayoutListenerC831470Wco;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.animation.Interpolator;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.util.Preconditions;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.AppCompatSkipInsetOpt;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;

/* loaded from: classes46.dex */
public class ViewCompat {
    public static final int LAYER_TYPE_HARDWARE = 2;
    public static final int LAYER_TYPE_NONE = 0;
    public static final int LAYER_TYPE_SOFTWARE = 1;
    public static final int MEASURED_HEIGHT_STATE_SHIFT = 16;
    public static final int MEASURED_SIZE_MASK = 16777215;
    public static final int MEASURED_STATE_MASK = -16777216;
    public static final int MEASURED_STATE_TOO_SMALL = 16777216;
    public static final int OVER_SCROLL_ALWAYS = 0;
    public static final int OVER_SCROLL_IF_CONTENT_SCROLLS = 1;
    public static final int OVER_SCROLL_NEVER = 2;
    public static Field sAccessibilityDelegateField;
    public static Method sChildrenDrawingOrderMethod;
    public static Method sDispatchFinishTemporaryDetach;
    public static Method sDispatchStartTemporaryDetach;
    public static Field sMinHeightField;
    public static boolean sMinHeightFieldFetched;
    public static Field sMinWidthField;
    public static boolean sMinWidthFieldFetched;
    public static boolean sTempDetachBound;
    public static ThreadLocal<Rect> sThreadLocalRect;
    public static WeakHashMap<View, String> sTransitionNameMap;
    public static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    public static WeakHashMap<View, ViewPropertyAnimatorCompat> sViewPropertyAnimatorMap = null;
    public static boolean sAccessibilityDelegateCheckFailed = false;
    public static final int[] ACCESSIBILITY_ACTIONS_RESOURCE_IDS = {R.id.qu, R.id.qv, R.id.q6, R.id.re, R.id.rh, R.id.ri, R.id.rj, R.id.rk, R.id.rm, R.id.rn, R.id.qw, R.id.qx, R.id.qy, R.id.qz, R.id.q0, R.id.q1, R.id.q2, R.id.q3, R.id.q4, R.id.q5, R.id.q7, R.id.q8, R.id.q9, R.id.q__res_0x7f0a031b, R.id.q_, R.id.q__res_0x7f0a031d, R.id.q__res_0x7f0a031e, R.id.ra, R.id.rc, R.id.rd, R.id.rf, R.id.rg};
    public static final OnReceiveContentViewBehavior NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR = new OnReceiveContentViewBehavior() { // from class: X.1CUD
        @Override // androidx.core.view.OnReceiveContentViewBehavior
        public final ContentInfoCompat onReceiveContent(ContentInfoCompat contentInfoCompat) {
            ViewCompat.LIZ(contentInfoCompat);
            return contentInfoCompat;
        }
    };
    public static final ViewTreeObserverOnGlobalLayoutListenerC831470Wco sAccessibilityPaneVisibilityManager = new ViewTreeObserverOnGlobalLayoutListenerC831470Wco();

    public static /* synthetic */ ContentInfoCompat LIZ(ContentInfoCompat contentInfoCompat) {
        lambda$static$0(contentInfoCompat);
        return contentInfoCompat;
    }

    public static /* synthetic */ ContentInfoCompat lambda$static$0(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }

    public static void requestApplyInsets(View view) {
        androidx_core_view_ViewCompat_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_requestApplyInsets(view);
    }

    public static AbstractC2291561Eg3<Boolean> accessibilityHeadingProperty() {
        final Class<Boolean> cls = Boolean.class;
        return new AbstractC2291561Eg3<Boolean>(cls) { // from class: X.1EgD
            @Override // X.AbstractC2291561Eg3
            public final Boolean LIZIZ(View view) {
                return Boolean.valueOf(C2291551Eg2.LIZJ(view));
            }

            @Override // X.AbstractC2291561Eg3
            public final void LIZJ(View view, Boolean bool) {
                C2291551Eg2.LJII(view, bool.booleanValue());
            }

            @Override // X.AbstractC2291561Eg3
            public final boolean LJFF(Boolean bool, Boolean bool2) {
                return !AbstractC2291561Eg3.LIZ(bool, bool2);
            }
        };
    }

    public static int generateViewId() {
        return C2291571Eg4.LIZ();
    }

    public static AbstractC2291561Eg3<CharSequence> paneTitleProperty() {
        final Class<CharSequence> cls = CharSequence.class;
        return new AbstractC2291561Eg3<CharSequence>(cls) { // from class: X.1EgC
            @Override // X.AbstractC2291561Eg3
            public final CharSequence LIZIZ(View view) {
                return C2291551Eg2.LIZIZ(view);
            }

            @Override // X.AbstractC2291561Eg3
            public final void LIZJ(View view, CharSequence charSequence) {
                C2291551Eg2.LJIIIIZZ(view, charSequence);
            }

            @Override // X.AbstractC2291561Eg3
            public final boolean LJFF(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    public static AbstractC2291561Eg3<Boolean> screenReaderFocusableProperty() {
        final Class<Boolean> cls = Boolean.class;
        return new AbstractC2291561Eg3<Boolean>(cls) { // from class: X.1EgB
            @Override // X.AbstractC2291561Eg3
            public final Boolean LIZIZ(View view) {
                return Boolean.valueOf(C2291551Eg2.LIZLLL(view));
            }

            @Override // X.AbstractC2291561Eg3
            public final void LIZJ(View view, Boolean bool) {
                C2291551Eg2.LJIIJ(view, bool.booleanValue());
            }

            @Override // X.AbstractC2291561Eg3
            public final boolean LJFF(Boolean bool, Boolean bool2) {
                return !AbstractC2291561Eg3.LIZ(bool, bool2);
            }
        };
    }

    public static AbstractC2291561Eg3<CharSequence> stateDescriptionProperty() {
        final Class<CharSequence> cls = CharSequence.class;
        return new AbstractC2291561Eg3<CharSequence>(cls) { // from class: X.1EgF
            @Override // X.AbstractC2291561Eg3
            public final CharSequence LIZIZ(View view) {
                return C2291671EgE.LIZIZ(view);
            }

            @Override // X.AbstractC2291561Eg3
            public final void LIZJ(View view, CharSequence charSequence) {
                C2291671EgE.LJFF(view, charSequence);
            }

            @Override // X.AbstractC2291561Eg3
            public final boolean LJFF(CharSequence charSequence, CharSequence charSequence2) {
                return !TextUtils.equals(charSequence, charSequence2);
            }
        };
    }

    public static void bindTempDetach() {
        try {
            sDispatchStartTemporaryDetach = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", new Class[0]);
            sDispatchFinishTemporaryDetach = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", new Class[0]);
        } catch (NoSuchMethodException unused) {
        }
        sTempDetachBound = true;
    }

    public static Rect getEmptyTempRect() {
        if (sThreadLocalRect == null) {
            sThreadLocalRect = new ThreadLocal<>();
        }
        Rect rect = sThreadLocalRect.get();
        if (rect == null) {
            rect = new Rect();
            sThreadLocalRect.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void enableAccessibleClickableSpanSupport(View view) {
        ensureAccessibilityDelegateCompat(view);
    }

    public static void jumpDrawablesToCurrentState(View view) {
        view.jumpDrawablesToCurrentState();
    }

    public static void stopNestedScroll(View view) {
        C2291511Efy.LJJIFFI(view);
    }

    public static int getAccessibilityLiveRegion(View view) {
        return C2291601Eg7.LIZ(view);
    }

    public static float getAlpha(View view) {
        return view.getAlpha();
    }

    public static ColorStateList getBackgroundTintList(View view) {
        return C2291511Efy.LJI(view);
    }

    public static PorterDuff.Mode getBackgroundTintMode(View view) {
        return C2291511Efy.LJII(view);
    }

    public static Rect getClipBounds(View view) {
        return C2263981Dcf.LIZ(view);
    }

    public static Display getDisplay(View view) {
        return C2291571Eg4.LIZIZ(view);
    }

    public static float getElevation(View view) {
        return C2291511Efy.LJIIIIZZ(view);
    }

    public static boolean getFitsSystemWindows(View view) {
        return C2291521Efz.LIZIZ(view);
    }

    public static int getImportantForAccessibility(View view) {
        return C2291521Efz.LIZJ(view);
    }

    public static int getLabelFor(View view) {
        return C2291571Eg4.LIZJ(view);
    }

    public static int getLayerType(View view) {
        return view.getLayerType();
    }

    public static int getLayoutDirection(View view) {
        return C2291571Eg4.LIZLLL(view);
    }

    public static Matrix getMatrix(View view) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
    }

    public static int getMeasuredHeightAndState(View view) {
        return view.getMeasuredHeightAndState();
    }

    public static int getMeasuredState(View view) {
        return view.getMeasuredState();
    }

    public static int getMeasuredWidthAndState(View view) {
        return view.getMeasuredWidthAndState();
    }

    public static int getMinimumHeight(View view) {
        return C2291521Efz.LIZLLL(view);
    }

    public static int getMinimumWidth(View view) {
        return C2291521Efz.LJ(view);
    }

    public static int getOverScrollMode(View view) {
        return view.getOverScrollMode();
    }

    public static int getPaddingEnd(View view) {
        return C2291571Eg4.LJ(view);
    }

    public static int getPaddingStart(View view) {
        return C2291571Eg4.LJFF(view);
    }

    public static ViewParent getParentForAccessibility(View view) {
        return C2291521Efz.LJFF(view);
    }

    public static float getPivotX(View view) {
        return view.getPivotX();
    }

    public static float getPivotY(View view) {
        return view.getPivotY();
    }

    public static WindowInsetsCompat getRootWindowInsets(View view) {
        return C2291621Eg9.LIZ(view);
    }

    public static float getRotation(View view) {
        return view.getRotation();
    }

    public static float getRotationX(View view) {
        return view.getRotationX();
    }

    public static float getRotationY(View view) {
        return view.getRotationY();
    }

    public static float getScaleX(View view) {
        return view.getScaleX();
    }

    public static float getScaleY(View view) {
        return view.getScaleY();
    }

    public static int getScrollIndicators(View view) {
        return C2291621Eg9.LIZIZ(view);
    }

    public static String getTransitionName(View view) {
        return C2291511Efy.LJIIJ(view);
    }

    public static float getTranslationX(View view) {
        return view.getTranslationX();
    }

    public static float getTranslationY(View view) {
        return view.getTranslationY();
    }

    public static float getTranslationZ(View view) {
        return C2291511Efy.LJIIJJI(view);
    }

    public static int getWindowSystemUiVisibility(View view) {
        return C2291521Efz.LJI(view);
    }

    public static float getX(View view) {
        return view.getX();
    }

    public static float getY(View view) {
        return view.getY();
    }

    public static float getZ(View view) {
        return C2291511Efy.LJIIL(view);
    }

    public static boolean hasNestedScrollingParent(View view) {
        return C2291511Efy.LJIILIIL(view);
    }

    public static boolean hasOnClickListeners(View view) {
        return C1898530zOa.LIZ(view);
    }

    public static boolean hasOverlappingRendering(View view) {
        return C2291521Efz.LJII(view);
    }

    public static boolean hasTransientState(View view) {
        return C2291521Efz.LJIIIIZZ(view);
    }

    public static boolean isAttachedToWindow(View view) {
        return C2291601Eg7.LIZIZ(view);
    }

    public static boolean isImportantForAccessibility(View view) {
        return C2291511Efy.LJIILJJIL(view);
    }

    public static boolean isInLayout(View view) {
        return C2263981Dcf.LIZIZ(view);
    }

    public static boolean isLaidOut(View view) {
        return C2291601Eg7.LIZJ(view);
    }

    public static boolean isLayoutDirectionResolved(View view) {
        return C2291601Eg7.LIZLLL(view);
    }

    public static boolean isNestedScrollingEnabled(View view) {
        return C2291511Efy.LJIILL(view);
    }

    public static boolean isOpaque(View view) {
        return view.isOpaque();
    }

    public static boolean isPaddingRelative(View view) {
        return C2291571Eg4.LJI(view);
    }

    public static void postInvalidateOnAnimation(View view) {
        C2291521Efz.LJIIJ(view);
    }

    public static void androidx_core_view_ViewCompat_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_requestApplyInsets(View view) {
        Lazy lazy = AppCompatSkipInsetOpt.LIZ;
        if (!AppCompatSkipInsetOpt.LIZIZ(view.getContext())) {
            C2291691EgG.LIZJ(view);
        }
    }

    public static void cancelDragAndDrop(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C2291631EgA.LIZ(view);
        }
    }

    public static void ensureAccessibilityDelegateCompat(View view) {
        AccessibilityDelegateCompat accessibilityDelegate = getAccessibilityDelegate(view);
        if (accessibilityDelegate == null) {
            accessibilityDelegate = new AccessibilityDelegateCompat();
        }
        setAccessibilityDelegate(view, accessibilityDelegate);
    }

    public static View.AccessibilityDelegate getAccessibilityDelegateInternal(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C2291581Eg5.LIZ(view);
        }
        return getAccessibilityDelegateThroughReflection(view);
    }

    public static C1CWG getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderLIZ = C2291521Efz.LIZ(view);
        if (accessibilityNodeProviderLIZ != null) {
            return new C1CWG(accessibilityNodeProviderLIZ);
        }
        return null;
    }

    public static CharSequence getAccessibilityPaneTitle(View view) {
        return paneTitleProperty().LIZLLL(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnReceiveContentViewBehavior getFallback(View view) {
        if (view instanceof OnReceiveContentViewBehavior) {
            return (OnReceiveContentViewBehavior) view;
        }
        return NO_OP_ON_RECEIVE_CONTENT_VIEW_BEHAVIOR;
    }

    public static int getImportantForAutofill(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LIZJ(view);
        }
        return 0;
    }

    public static int getImportantForContentCapture(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C2291671EgE.LIZ(view);
        }
        return 0;
    }

    public static int getNextClusterForwardId(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LIZLLL(view);
        }
        return -1;
    }

    public static CharSequence getStateDescription(View view) {
        return stateDescriptionProperty().LIZLLL(view);
    }

    public static List<Rect> getSystemGestureExclusionRects(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C2291581Eg5.LIZJ(view);
        }
        return Collections.emptyList();
    }

    public static boolean hasAccessibilityDelegate(View view) {
        if (getAccessibilityDelegateInternal(view) != null) {
            return true;
        }
        return false;
    }

    public static boolean hasExplicitFocusable(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJ(view);
        }
        return view.hasFocusable();
    }

    public static boolean isFocusedByDefault(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJFF(view);
        }
        return false;
    }

    public static boolean isImportantForAutofill(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJI(view);
        }
        return true;
    }

    public static boolean isImportantForContentCapture(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C2291671EgE.LIZLLL(view);
        }
        return false;
    }

    public static boolean isKeyboardNavigationCluster(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJII(view);
        }
        return false;
    }

    public static boolean restoreDefaultFocus(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJIIIZ(view);
        }
        return view.requestFocus();
    }

    public static void setImportantForAccessibilityIfNeeded(View view) {
        if (getImportantForAccessibility(view) == 0) {
            setImportantForAccessibility(view, 1);
        }
    }

    public static void tickleInvalidationFlag(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static ViewPropertyAnimatorCompat animate(View view) {
        if (sViewPropertyAnimatorMap == null) {
            sViewPropertyAnimatorMap = new WeakHashMap<>();
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = sViewPropertyAnimatorMap.get(view);
        if (viewPropertyAnimatorCompat == null) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2 = new ViewPropertyAnimatorCompat(view);
            sViewPropertyAnimatorMap.put(view, viewPropertyAnimatorCompat2);
            return viewPropertyAnimatorCompat2;
        }
        return viewPropertyAnimatorCompat;
    }

    public static void dispatchFinishTemporaryDetach(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C2291631EgA.LIZIZ(view);
            return;
        }
        if (!sTempDetachBound) {
            bindTempDetach();
        }
        Method method = sDispatchFinishTemporaryDetach;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0]);
            } catch (Exception unused) {
            }
        } else {
            view.onFinishTemporaryDetach();
        }
    }

    public static void dispatchStartTemporaryDetach(View view) {
        if (Build.VERSION.SDK_INT >= 24) {
            C2291631EgA.LIZJ(view);
            return;
        }
        if (!sTempDetachBound) {
            bindTempDetach();
        }
        Method method = sDispatchStartTemporaryDetach;
        if (method != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, view, new Object[0]);
            } catch (Exception unused) {
            }
        } else {
            view.onStartTemporaryDetach();
        }
    }

    public static AccessibilityDelegateCompat getAccessibilityDelegate(View view) {
        View.AccessibilityDelegate accessibilityDelegateInternal = getAccessibilityDelegateInternal(view);
        if (accessibilityDelegateInternal == null) {
            return null;
        }
        if (accessibilityDelegateInternal instanceof C2235761CVv) {
            return ((C2235761CVv) accessibilityDelegateInternal).LIZ;
        }
        return new AccessibilityDelegateCompat(accessibilityDelegateInternal);
    }

    public static List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> getActionList(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.zw3);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(R.id.zw3, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static C2291721EgJ getAutofillId(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new C2291721EgJ(C2291541Eg1.LIZIZ(view));
        }
        return null;
    }

    public static C2291731EgK getContentCaptureSession(View view) {
        ContentCaptureSession contentCaptureSessionLIZIZ;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionLIZIZ = C2291581Eg5.LIZIZ(view)) == null) {
            return null;
        }
        return new C2291731EgK(contentCaptureSessionLIZIZ, view);
    }

    public static String[] getOnReceiveContentMimeTypes(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C2233341CMn.LIZ(view);
        }
        return (String[]) view.getTag(R.id.zy_);
    }

    public static boolean isAccessibilityHeading(View view) {
        Boolean boolLIZLLL = accessibilityHeadingProperty().LIZLLL(view);
        if (boolLIZLLL != null && boolLIZLLL.booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean isScreenReaderFocusable(View view) {
        Boolean boolLIZLLL = screenReaderFocusableProperty().LIZLLL(view);
        if (boolLIZLLL != null && boolLIZLLL.booleanValue()) {
            return true;
        }
        return false;
    }

    public static View.AccessibilityDelegate getAccessibilityDelegateThroughReflection(View view) {
        if (sAccessibilityDelegateCheckFailed) {
            return null;
        }
        if (sAccessibilityDelegateField == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                sAccessibilityDelegateField = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                sAccessibilityDelegateCheckFailed = true;
                return null;
            }
        }
        try {
            Object obj = sAccessibilityDelegateField.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            sAccessibilityDelegateCheckFailed = true;
            return null;
        }
    }

    public static WindowInsetsControllerCompat getWindowInsetsController(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return C2291671EgE.LIZJ(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window == null) {
                    return null;
                }
                return WindowCompat.getInsetsController(window, view);
            }
        }
        return null;
    }

    public static void offsetLeftAndRight(View view, int i) {
        view.offsetLeftAndRight(i);
    }

    public static void offsetTopAndBottom(View view, int i) {
        view.offsetTopAndBottom(i);
    }

    public static void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public static void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    public static void postOnAnimation(View view, Runnable runnable) {
        C2291521Efz.LJIIL(view, runnable);
    }

    public static void setAccessibilityLiveRegion(View view, int i) {
        C2291601Eg7.LJFF(view, i);
    }

    public static void setActivated(View view, boolean z) {
        view.setActivated(z);
    }

    public static void setAlpha(View view, float f) {
        view.setAlpha(f);
    }

    public static void setBackground(View view, Drawable drawable) {
        C2291521Efz.LJIILLIIL(view, drawable);
    }

    public static void setBackgroundTintList(View view, ColorStateList colorStateList) {
        C2291511Efy.LJIILLIIL(view, colorStateList);
    }

    public static void setBackgroundTintMode(View view, PorterDuff.Mode mode) {
        C2291511Efy.LJIIZILJ(view, mode);
    }

    public static void setClipBounds(View view, Rect rect) {
        C2263981Dcf.LIZJ(view, rect);
    }

    public static void setElevation(View view, float f) {
        C2291511Efy.LJIJ(view, f);
    }

    public static void setFitsSystemWindows(View view, boolean z) {
        view.setFitsSystemWindows(z);
    }

    public static void setHasTransientState(View view, boolean z) {
        C2291521Efz.LJIIZILJ(view, z);
    }

    public static void setImportantForAccessibility(View view, int i) {
        C2291521Efz.LJIJ(view, i);
    }

    public static void setLabelFor(View view, int i) {
        C2291571Eg4.LJII(view, i);
    }

    public static void setLayerPaint(View view, Paint paint) {
        C2291571Eg4.LJIIIIZZ(view, paint);
    }

    public static void setLayoutDirection(View view, int i) {
        C2291571Eg4.LJIIIZ(view, i);
    }

    public static void setNestedScrollingEnabled(View view, boolean z) {
        C2291511Efy.LJIJI(view, z);
    }

    public static void setOnApplyWindowInsetsListener(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        C2291511Efy.LJIJJ(view, onApplyWindowInsetsListener);
    }

    public static void setOverScrollMode(View view, int i) {
        view.setOverScrollMode(i);
    }

    public static void setPivotX(View view, float f) {
        view.setPivotX(f);
    }

    public static void setPivotY(View view, float f) {
        view.setPivotY(f);
    }

    public static void setRotation(View view, float f) {
        view.setRotation(f);
    }

    public static void setRotationX(View view, float f) {
        view.setRotationX(f);
    }

    public static void setRotationY(View view, float f) {
        view.setRotationY(f);
    }

    public static void setSaveFromParentEnabled(View view, boolean z) {
        view.setSaveFromParentEnabled(z);
    }

    public static void setScaleX(View view, float f) {
        view.setScaleX(f);
    }

    public static void setScaleY(View view, float f) {
        view.setScaleY(f);
    }

    public static void setTransitionName(View view, String str) {
        C2291511Efy.LJIJJLI(view, str);
    }

    public static void setTranslationX(View view, float f) {
        view.setTranslationX(f);
    }

    public static void setTranslationY(View view, float f) {
        view.setTranslationY(f);
    }

    public static void setTranslationZ(View view, float f) {
        C2291511Efy.LJIL(view, f);
    }

    public static void setX(View view, float f) {
        view.setX(f);
    }

    public static void setY(View view, float f) {
        view.setY(f);
    }

    public static void setZ(View view, float f) {
        C2291511Efy.LJJ(view, f);
    }

    public static boolean canScrollHorizontally(View view, int i) {
        return view.canScrollHorizontally(i);
    }

    public static boolean canScrollVertically(View view, int i) {
        return view.canScrollVertically(i);
    }

    public static int combineMeasuredStates(int i, int i2) {
        return View.combineMeasuredStates(i, i2);
    }

    public static void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat.unwrap());
    }

    public static void removeAccessibilityAction(View view, int i) {
        removeActionWithId(i, view);
        notifyViewAccessibilityStateChangedIfNeeded(view, 0);
    }

    public static void setScrollIndicators(View view, int i) {
        C2291621Eg9.LIZJ(view, i);
    }

    public static void setStateDescription(View view, CharSequence charSequence) {
        stateDescriptionProperty().LJ(view, charSequence);
    }

    public static boolean startNestedScroll(View view, int i) {
        return C2291511Efy.LJJI(view, i);
    }

    public static void setAccessibilityHeading(View view, boolean z) {
        accessibilityHeadingProperty().LJ(view, Boolean.valueOf(z));
    }

    public static void setAutofillHints(View view, String... strArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIIJ(view, strArr);
        }
    }

    public static void setAutofillId(View view, C2291721EgJ c2291721EgJ) {
        if (Build.VERSION.SDK_INT >= 28) {
            C2291551Eg2.LJIIIZ(view, (AutofillId) c2291721EgJ.LIZ);
        }
    }

    public static void setContentCaptureSession(View view, C2291731EgK c2291731EgK) {
        if (Build.VERSION.SDK_INT >= 29) {
            C2291581Eg5.LJ(view, (ContentCaptureSession) c2291731EgK.LIZ);
        }
    }

    public static void setFocusedByDefault(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIIJJI(view, z);
        }
    }

    public static void setImportantForAutofill(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIIL(view, i);
        }
    }

    public static void setImportantForContentCapture(View view, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            C2291671EgE.LJ(view, i);
        }
    }

    public static void setKeyboardNavigationCluster(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIILIIL(view, z);
        }
    }

    public static void setNextClusterForwardId(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIILJJIL(view, i);
        }
    }

    public static void setPointerIcon(View view, PointerIconCompat pointerIconCompat) {
        PointerIcon pointerIcon;
        if (Build.VERSION.SDK_INT >= 24) {
            if (pointerIconCompat != null) {
                pointerIcon = pointerIconCompat.LIZ;
            } else {
                pointerIcon = null;
            }
            C2291631EgA.LIZLLL(view, pointerIcon);
        }
    }

    public static void setScreenReaderFocusable(View view, boolean z) {
        screenReaderFocusableProperty().LJ(view, Boolean.valueOf(z));
    }

    public static void setSystemGestureExclusionRects(View view, List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            C2291581Eg5.LJFF(view, list);
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LJIILL(view, charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void stopNestedScroll(View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).stopNestedScroll(i);
        } else {
            if (i != 0) {
                return;
            }
            stopNestedScroll(view);
        }
    }

    public static void updateDragShadow(View view, View.DragShadowBuilder dragShadowBuilder) {
        if (Build.VERSION.SDK_INT >= 24) {
            C2291631EgA.LJFF(view, dragShadowBuilder);
        }
    }

    public static void addAccessibilityAction(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        ensureAccessibilityDelegateCompat(view);
        removeActionWithId(accessibilityActionCompat.getId(), view);
        getActionList(view).add(accessibilityActionCompat);
        notifyViewAccessibilityStateChangedIfNeeded(view, 0);
    }

    public static void compatOffsetLeftAndRight(View view, int i) {
        view.offsetLeftAndRight(i);
        if (view.getVisibility() == 0) {
            tickleInvalidationFlag(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                tickleInvalidationFlag((View) parent);
            }
        }
    }

    public static void compatOffsetTopAndBottom(View view, int i) {
        view.offsetTopAndBottom(i);
        if (view.getVisibility() == 0) {
            tickleInvalidationFlag(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                tickleInvalidationFlag((View) parent);
            }
        }
    }

    public static WindowInsetsCompat dispatchApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsLIZ = C2291691EgG.LIZ(view, windowInsets);
            if (!windowInsetsLIZ.equals(windowInsets)) {
                return WindowInsetsCompat.toWindowInsetsCompat(windowInsetsLIZ, view);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean hasNestedScrollingParent(View view, int i) {
        if (view instanceof NestedScrollingChild2) {
            ((NestedScrollingChild2) view).hasNestedScrollingParent(i);
            return false;
        }
        if (i != 0) {
            return false;
        }
        return hasNestedScrollingParent(view);
    }

    public static WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsLIZIZ = C2291691EgG.LIZIZ(view, windowInsets);
            if (!windowInsetsLIZIZ.equals(windowInsets)) {
                return WindowInsetsCompat.toWindowInsetsCompat(windowInsetsLIZIZ, view);
            }
        }
        return windowInsetsCompat;
    }

    public static boolean performHapticFeedback(View view, int i) {
        int iLIZ = HapticFeedbackConstantsCompat.LIZ(i);
        if (iLIZ == -1) {
            return false;
        }
        return view.performHapticFeedback(iLIZ);
    }

    public static void removeActionWithId(int i, View view) {
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> actionList = getActionList(view);
        for (int i2 = 0; i2 < actionList.size(); i2++) {
            if (actionList.get(i2).getId() == i) {
                actionList.remove(i2);
                return;
            }
        }
    }

    public static <T extends View> T requireViewById(View view, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) C2291551Eg2.LJI(view, i);
        }
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    public static void setAccessibilityDelegate(View view, AccessibilityDelegateCompat accessibilityDelegateCompat) {
        View.AccessibilityDelegate bridge;
        if (accessibilityDelegateCompat == null && (getAccessibilityDelegateInternal(view) instanceof C2235761CVv)) {
            accessibilityDelegateCompat = new AccessibilityDelegateCompat();
        }
        setImportantForAccessibilityIfNeeded(view);
        if (accessibilityDelegateCompat == null) {
            bridge = null;
        } else {
            bridge = accessibilityDelegateCompat.getBridge();
        }
        view.setAccessibilityDelegate(bridge);
    }

    public static ContentInfoCompat performReceiveContent(View view, ContentInfoCompat contentInfoCompat) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C2233341CMn.LIZIZ(view, contentInfoCompat);
        }
        OnReceiveContentListener onReceiveContentListener = (OnReceiveContentListener) view.getTag(R.id.zy__res_0x7f0aa90e);
        if (onReceiveContentListener != null) {
            ContentInfoCompat contentInfoCompatLIZ = onReceiveContentListener.LIZ(view, contentInfoCompat);
            if (contentInfoCompatLIZ == null) {
                return null;
            }
            return getFallback(view).onReceiveContent(contentInfoCompatLIZ);
        }
        return getFallback(view).onReceiveContent(contentInfoCompat);
    }

    public static void setChildrenDrawingOrderEnabled(ViewGroup viewGroup, boolean z) throws SecurityException {
        if (sChildrenDrawingOrderMethod == null) {
            try {
                sChildrenDrawingOrderMethod = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            sChildrenDrawingOrderMethod.setAccessible(true);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(sChildrenDrawingOrderMethod, viewGroup, new Object[]{Boolean.valueOf(z)});
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
        }
    }

    public static void setWindowInsetsAnimationCallback(View view, final WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsAnimation.Callback callback2 = null;
        if (Build.VERSION.SDK_INT >= 30) {
            if (callback != null) {
                callback2 = new WindowInsetsAnimation.Callback(callback) { // from class: X.1INO
                    public final WindowInsetsAnimationCompat.Callback LIZ;
                    public List<WindowInsetsAnimationCompat> LIZIZ;
                    public ArrayList<WindowInsetsAnimationCompat> LIZJ;
                    public final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> LIZLLL;

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                        this.LIZ.onEnd(LIZ(windowInsetsAnimation));
                        this.LIZLLL.remove(windowInsetsAnimation);
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                        this.LIZ.onPrepare(LIZ(windowInsetsAnimation));
                    }

                    {
                        super(callback.getDispatchMode());
                        this.LIZLLL = new HashMap<>();
                        this.LIZ = callback;
                    }

                    public final WindowInsetsAnimationCompat LIZ(WindowInsetsAnimation windowInsetsAnimation) {
                        WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.LIZLLL.get(windowInsetsAnimation);
                        if (windowInsetsAnimationCompat == null) {
                            WindowInsetsAnimationCompat windowInsetsAnimationCompat2 = new WindowInsetsAnimationCompat(windowInsetsAnimation);
                            this.LIZLLL.put(windowInsetsAnimation, windowInsetsAnimationCompat2);
                            return windowInsetsAnimationCompat2;
                        }
                        return windowInsetsAnimationCompat;
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                        WindowInsetsAnimationCompat.Callback callback3 = this.LIZ;
                        WindowInsetsAnimationCompat windowInsetsAnimationCompatLIZ = LIZ(windowInsetsAnimation);
                        WindowInsetsAnimationCompat.BoundsCompat boundsCompat = new WindowInsetsAnimationCompat.BoundsCompat(bounds);
                        callback3.onStart(windowInsetsAnimationCompatLIZ, boundsCompat);
                        boundsCompat.getClass();
                        return new WindowInsetsAnimation.Bounds(boundsCompat.getLowerBound().LIZLLL(), boundsCompat.getUpperBound().LIZLLL());
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                        ArrayList<WindowInsetsAnimationCompat> arrayList = this.LIZJ;
                        if (arrayList == null) {
                            ArrayList<WindowInsetsAnimationCompat> arrayList2 = new ArrayList<>(list.size());
                            this.LIZJ = arrayList2;
                            this.LIZIZ = Collections.unmodifiableList(arrayList2);
                        } else {
                            arrayList.clear();
                        }
                        int size = list.size();
                        while (true) {
                            size--;
                            if (size >= 0) {
                                WindowInsetsAnimation windowInsetsAnimation = list.get(size);
                                WindowInsetsAnimationCompat windowInsetsAnimationCompatLIZ = LIZ(windowInsetsAnimation);
                                windowInsetsAnimationCompatLIZ.LIZ.LIZLLL(windowInsetsAnimation.getFraction());
                                this.LIZJ.add(windowInsetsAnimationCompatLIZ);
                            } else {
                                return this.LIZ.onProgress(WindowInsetsCompat.toWindowInsetsCompat(windowInsets), this.LIZIZ).toWindowInsets();
                            }
                        }
                    }
                };
            }
            view.setWindowInsetsAnimationCallback(callback2);
            return;
        }
        Interpolator interpolator = C1INP.LIZLLL;
        Object tag = view.getTag(R.id.zy9);
        if (callback == null) {
            view.setTag(R.id.zzz, null);
            if (tag != null) {
                return;
            }
            view.setOnApplyWindowInsetsListener(null);
            return;
        }
        View.OnApplyWindowInsetsListener c1inq = new C1INQ(view, callback);
        view.setTag(R.id.zzz, c1inq);
        if (tag != null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(c1inq);
    }

    public static void addOnUnhandledKeyEventListener(View view, InterfaceC2291711EgI interfaceC2291711EgI) {
        if (Build.VERSION.SDK_INT >= 28) {
            C2291551Eg2.LIZ(view, interfaceC2291711EgI);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.zzu);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.zzu, arrayList);
        }
        arrayList.add(interfaceC2291711EgI);
        if (arrayList.size() == 1) {
            ArrayList<WeakReference<View>> arrayList2 = C2291531Eg0.LIZLLL;
            synchronized (arrayList2) {
                Iterator<WeakReference<View>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (it.next().get() == view) {
                        return;
                    }
                }
                C2291531Eg0.LIZLLL.add(new WeakReference<>(view));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (r0 != null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean dispatchUnhandledKeyEventBeforeHierarchy(android.view.View r4, android.view.KeyEvent r5) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            r3 = 0
            if (r1 < r0) goto L8
            return r3
        L8:
            r0 = 2131405094(0x7f0aa926, float:1.8431173E38)
            java.lang.Object r1 = r4.getTag(r0)
            X.1Eg0 r1 = (X.C2291531Eg0) r1
            if (r1 != 0) goto L1b
            X.1Eg0 r1 = new X.1Eg0
            r1.<init>()
            r4.setTag(r0, r1)
        L1b:
            java.lang.ref.WeakReference<android.view.KeyEvent> r0 = r1.LIZJ
            if (r0 == 0) goto L26
            java.lang.Object r0 = r0.get()
            if (r0 != r5) goto L26
        L25:
            return r3
        L26:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r5)
            r1.LIZJ = r0
            android.util.SparseArray<java.lang.ref.WeakReference<android.view.View>> r0 = r1.LIZIZ
            if (r0 != 0) goto L38
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.LIZIZ = r0
        L38:
            android.util.SparseArray<java.lang.ref.WeakReference<android.view.View>> r2 = r1.LIZIZ
            int r1 = r5.getAction()
            r0 = 1
            if (r1 != r0) goto L56
            int r0 = r5.getKeyCode()
            int r1 = r2.indexOfKey(r0)
            if (r1 < 0) goto L56
            java.lang.Object r0 = r2.valueAt(r1)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            r2.removeAt(r1)
            if (r0 != 0) goto L62
        L56:
            int r0 = r5.getKeyCode()
            java.lang.Object r0 = r2.get(r0)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L25
        L62:
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L73
            boolean r0 = isAttachedToWindow(r1)
            if (r0 == 0) goto L73
            X.C2291531Eg0.LIZIZ(r1, r5)
        L73:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeHierarchy(android.view.View, android.view.KeyEvent):boolean");
    }

    public static int getAvailableActionIdFromResources(View view, CharSequence charSequence) {
        boolean z;
        List<AccessibilityNodeInfoCompat.AccessibilityActionCompat> actionList = getActionList(view);
        for (int i = 0; i < actionList.size(); i++) {
            if (TextUtils.equals(charSequence, actionList.get(i).getLabel())) {
                return actionList.get(i).getId();
            }
        }
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[] iArr = ACCESSIBILITY_ACTIONS_RESOURCE_IDS;
            if (i3 >= iArr.length || i2 != -1) {
                break;
            }
            int i4 = iArr[i3];
            boolean z2 = true;
            for (int i5 = 0; i5 < actionList.size(); i5++) {
                if (actionList.get(i5).getId() != i4) {
                    z = true;
                } else {
                    z = false;
                }
                z2 &= z;
            }
            if (z2) {
                i2 = i4;
            }
            i3++;
        }
        return i2;
    }

    public static void removeOnUnhandledKeyEventListener(View view, InterfaceC2291711EgI interfaceC2291711EgI) {
        if (Build.VERSION.SDK_INT >= 28) {
            C2291551Eg2.LJFF(view, interfaceC2291711EgI);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.zzu);
        if (arrayList != null) {
            arrayList.remove(interfaceC2291711EgI);
            if (arrayList.size() == 0) {
                synchronized (C2291531Eg0.LIZLLL) {
                    int i = 0;
                    while (true) {
                        ArrayList<WeakReference<View>> arrayList2 = C2291531Eg0.LIZLLL;
                        if (i < arrayList2.size()) {
                            if (arrayList2.get(i).get() == view) {
                                arrayList2.remove(i);
                                return;
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public static void setAccessibilityPaneTitle(View view, CharSequence charSequence) {
        boolean z;
        paneTitleProperty().LJ(view, charSequence);
        if (charSequence != null) {
            ViewTreeObserverOnGlobalLayoutListenerC831470Wco viewTreeObserverOnGlobalLayoutListenerC831470Wco = sAccessibilityPaneVisibilityManager;
            WeakHashMap<View, Boolean> weakHashMap = viewTreeObserverOnGlobalLayoutListenerC831470Wco.a;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC831470Wco);
            if (C2291601Eg7.LIZIZ(view)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC831470Wco);
                return;
            }
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC831470Wco viewTreeObserverOnGlobalLayoutListenerC831470Wco2 = sAccessibilityPaneVisibilityManager;
        viewTreeObserverOnGlobalLayoutListenerC831470Wco2.a.remove(view);
        view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC831470Wco2);
        C2291521Efz.LJIILJJIL(view.getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC831470Wco2);
    }

    public static boolean dispatchUnhandledKeyEventBeforeCallback(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        C2291531Eg0 c2291531Eg0 = (C2291531Eg0) view.getTag(R.id.zzt);
        if (c2291531Eg0 == null) {
            c2291531Eg0 = new C2291531Eg0();
            view.setTag(R.id.zzt, c2291531Eg0);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = c2291531Eg0.LIZ;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = C2291531Eg0.LIZLLL;
            if (!arrayList.isEmpty()) {
                synchronized (arrayList) {
                    if (c2291531Eg0.LIZ == null) {
                        c2291531Eg0.LIZ = new WeakHashMap<>();
                    }
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList2 = C2291531Eg0.LIZLLL;
                        View view2 = arrayList2.get(size).get();
                        if (view2 == null) {
                            arrayList2.remove(size);
                        } else {
                            c2291531Eg0.LIZ.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                c2291531Eg0.LIZ.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View viewLIZ = c2291531Eg0.LIZ(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewLIZ == null) {
                return false;
            }
            if (!KeyEvent.isModifierKey(keyCode)) {
                if (c2291531Eg0.LIZIZ == null) {
                    c2291531Eg0.LIZIZ = new SparseArray<>();
                }
                c2291531Eg0.LIZIZ.put(keyCode, new WeakReference<>(viewLIZ));
            }
        } else if (viewLIZ == null) {
            return false;
        }
        return true;
    }

    public static void notifyViewAccessibilityStateChangedIfNeeded(View view, int i) {
        boolean z;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (!accessibilityManager.isEnabled()) {
            return;
        }
        if (getAccessibilityPaneTitle(view) != null && view.isShown() && view.getWindowVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = 32;
        if (getAccessibilityLiveRegion(view) == 0 && !z) {
            if (i == 32) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.setEventType(32);
                C2291601Eg7.LJI(accessibilityEventObtain, i);
                accessibilityEventObtain.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain);
                accessibilityEventObtain.getText().add(getAccessibilityPaneTitle(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                return;
            }
            if (view.getParent() == null) {
                return;
            }
            try {
                C2291601Eg7.LJ(view.getParent(), view, view, i);
                return;
            } catch (AbstractMethodError unused) {
                return;
            }
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
        if (!z) {
            i2 = 2048;
        }
        accessibilityEventObtain2.setEventType(i2);
        C2291601Eg7.LJI(accessibilityEventObtain2, i);
        if (z) {
            accessibilityEventObtain2.getText().add(getAccessibilityPaneTitle(view));
            setImportantForAccessibilityIfNeeded(view);
        }
        view.sendAccessibilityEventUnchecked(accessibilityEventObtain2);
    }

    public static void postOnAnimationDelayed(View view, Runnable runnable, long j) {
        C2291521Efz.LJIILIIL(view, runnable, j);
    }

    public static void setLayerType(View view, int i, Paint paint) {
        view.setLayerType(i, paint);
    }

    public static void setScrollIndicators(View view, int i, int i2) {
        C2291621Eg9.LIZLLL(view, i, i2);
    }

    public static WindowInsetsCompat computeSystemWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return C2291511Efy.LIZIZ(view, windowInsetsCompat, rect);
    }

    public static boolean dispatchNestedPreFling(View view, float f, float f2) {
        return C2291511Efy.LIZLLL(view, f, f2);
    }

    public static boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return C2291521Efz.LJIIIZ(view, i, bundle);
    }

    public static int resolveSizeAndState(int i, int i2, int i3) {
        return View.resolveSizeAndState(i, i2, i3);
    }

    public static int addAccessibilityAction(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int availableActionIdFromResources = getAvailableActionIdFromResources(view, charSequence);
        if (availableActionIdFromResources != -1) {
            addAccessibilityAction(view, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(availableActionIdFromResources, charSequence, accessibilityViewCommand));
        }
        return availableActionIdFromResources;
    }

    public static void addKeyboardNavigationClusters(View view, Collection<View> collection, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            C2291541Eg1.LIZ(view, collection, i);
        }
    }

    public static View keyboardNavigationClusterSearch(View view, View view2, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C2291541Eg1.LJIIIIZZ(view, view2, i);
        }
        return null;
    }

    public static boolean performHapticFeedback(View view, int i, int i2) {
        int iLIZ = HapticFeedbackConstantsCompat.LIZ(i);
        if (iLIZ == -1) {
            return false;
        }
        return view.performHapticFeedback(iLIZ, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean startNestedScroll(View view, int i, int i2) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).startNestedScroll(i, i2);
        }
        if (i2 == 0) {
            return startNestedScroll(view, i);
        }
        return false;
    }

    public static void setOnReceiveContentListener(View view, String[] strArr, OnReceiveContentListener onReceiveContentListener) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 31) {
            C2233341CMn.LIZJ(view, strArr, onReceiveContentListener);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z2 = false;
        if (onReceiveContentListener != null) {
            if (strArr != null) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.LIZ(z, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArr[i].startsWith("*")) {
                    z2 = true;
                    break;
                }
                i++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("A MIME type set here must not start with *: ");
            sb.append(Arrays.toString(strArr));
            Preconditions.LIZ(!z2, StringBuilderCache.release(sb));
        }
        view.setTag(R.id.zy_, strArr);
        view.setTag(R.id.zy__res_0x7f0aa90e, onReceiveContentListener);
    }

    public static boolean dispatchNestedFling(View view, float f, float f2, boolean z) {
        return C2291511Efy.LIZJ(view, f, f2, z);
    }

    public static void replaceAccessibilityAction(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            removeAccessibilityAction(view, accessibilityActionCompat.getId());
        } else {
            addAccessibilityAction(view, accessibilityActionCompat.createReplacementAction(charSequence, accessibilityViewCommand));
        }
    }

    public static void postInvalidateOnAnimation(View view, int i, int i2, int i3, int i4) {
        C2291521Efz.LJIIJJI(view, i, i2, i3, i4);
    }

    public static void setPaddingRelative(View view, int i, int i2, int i3, int i4) {
        C2291571Eg4.LJIIJ(view, i, i2, i3, i4);
    }

    public static boolean dispatchNestedPreScroll(View view, int i, int i2, int[] iArr, int[] iArr2) {
        return C2291511Efy.LJ(view, i, i2, iArr, iArr2);
    }

    public static boolean startDragAndDrop(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return C2291631EgA.LJ(view, clipData, dragShadowBuilder, obj, i);
        }
        return view.startDrag(clipData, dragShadowBuilder, obj, i);
    }

    public static boolean dispatchNestedScroll(View view, int i, int i2, int i3, int i4, int[] iArr) {
        return C2291511Efy.LJFF(view, i, i2, i3, i4, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedPreScroll(View view, int i, int i2, int[] iArr, int[] iArr2, int i3) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
        }
        if (i3 == 0) {
            return dispatchNestedPreScroll(view, i, i2, iArr, iArr2);
        }
        return false;
    }

    public static void saveAttributeDataForStyleable(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 29) {
            C2291581Eg5.LIZLLL(view, context, iArr, attributeSet, typedArray, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedScroll(View view, int i, int i2, int i3, int i4, int[] iArr, int i5) {
        if (view instanceof NestedScrollingChild2) {
            return ((NestedScrollingChild2) view).dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
        }
        if (i5 == 0) {
            return dispatchNestedScroll(view, i, i2, i3, i4, iArr);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void dispatchNestedScroll(View view, int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        if (view instanceof NestedScrollingChild3) {
            ((NestedScrollingChild3) view).dispatchNestedScroll(i, i2, i3, i4, iArr, i5, iArr2);
        } else {
            dispatchNestedScroll(view, i, i2, i3, i4, iArr, i5);
        }
    }
}
