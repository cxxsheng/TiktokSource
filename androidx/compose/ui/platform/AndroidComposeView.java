package androidx.compose.ui.platform;

import X.C0EUY;
import X.C0EX3;
import X.C0EYM;
import X.C0F03;
import X.C0F0A;
import X.C0F42;
import X.C0F43;
import X.C0F45;
import X.C0F7U;
import X.C0FC2;
import X.C0FCB;
import X.C0FH4;
import X.C0FK2;
import X.C0FK4;
import X.C0FK5;
import X.C0FK7;
import X.C0FK8;
import X.C0FKB;
import X.C0FKH;
import X.C0FKN;
import X.C0FKR;
import X.C0FL1;
import X.C0FL3;
import X.C0FLL;
import X.C0FLU;
import X.C0FLX;
import X.C0FM0;
import X.C0FM1;
import X.C0FM3;
import X.C0FM8;
import X.C0FMB;
import X.C0FMH;
import X.C0FMI;
import X.C0FMJ;
import X.C0FMK;
import X.C0FMN;
import X.C0FMP;
import X.C0FMS;
import X.C0FMZ;
import X.C0FN0;
import X.C0FN1;
import X.C0FN2;
import X.C0FN4;
import X.C0FN7;
import X.C0FNF;
import X.C0FNG;
import X.C0FNH;
import X.C0FNI;
import X.C0FNN;
import X.C0FNS;
import X.C0FOC;
import X.C0FQP;
import X.C0XNL;
import X.C2077607yF;
import X.C2215208fL;
import X.C370530EXw;
import X.C371070EZy;
import X.C371730Eb2;
import X.C373250EdU;
import X.C373480Edr;
import X.C373540Edx;
import X.C385960Exz;
import X.C387180Ezx;
import X.C387380F0r;
import X.C388910F6o;
import X.C389460F8r;
import X.C389970FAq;
import X.C390290FBw;
import X.C390360FCd;
import X.C392280FJn;
import X.C392700FLd;
import X.C392820FLp;
import X.C392910FLy;
import X.C392950FMc;
import X.C392970FMe;
import X.C392980FMf;
import X.C393020FMj;
import X.C393040FMl;
import X.C393050FMm;
import X.C393070FMo;
import X.InterfaceC371120Ea3;
import X.InterfaceC371430EaY;
import X.InterfaceC372280Ebv;
import X.InterfaceC373550Edy;
import X.InterfaceC376370EiW;
import X.InterfaceC387190Ezy;
import X.InterfaceC389360F8h;
import X.InterfaceC390380FCf;
import X.InterfaceC392340FJt;
import X.InterfaceC392570FKq;
import X.InterfaceC392590FKs;
import X.InterfaceC392600FKt;
import X.InterfaceC392620FKv;
import X.InterfaceC392630FKw;
import X.InterfaceC392640FKx;
import X.InterfaceC393260FNh;
import X.InterfaceC393270FNi;
import X.ViewTreeObserverOnGlobalLayoutListenerC393180FMz;
import Y.ARunnableS345S0100000_8;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView_androidKt;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceLancet;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceTask;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS122S0110000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class AndroidComposeView extends ViewGroup implements C0FK8, C0FN7, InterfaceC373550Edy, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public static Class<?> x2;
    public static Method y2;
    public final OwnerSnapshotObserver A;
    public boolean B;
    public C2215208fL C;
    public MotionEvent C1;
    public C0FM1 D;
    public C0F43 E;
    public boolean F;
    public final C0FK4 G;
    public final C393020FMj H;
    public final C0FN1 H0;
    public long H1;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final int[] f5078J;
    public final float[] K;
    public final float[] L;
    public final AtomicReference L0;
    public final C0FMN<InterfaceC392340FJt> L1;
    public long M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f5079O;
    public boolean P;
    public final C0FNI P0;
    public final C392820FLp<Function0<Unit>> P1;
    public final ParcelableSnapshotMutableState Q;
    public final DerivedSnapshotState R;
    public Function1<? super C0FH4, Unit> S;
    public final ViewTreeObserverOnGlobalLayoutListenerC393180FMz T;
    public final C0FMP T1;
    public final C0FN0 U;
    public final C0FMS V;
    public final C392910FLy V0;
    public final ARunnableS345S0100000_8 V1;
    public final C0FM8 W;
    public final CoroutineContext a;
    public long b;
    public final ParcelableSnapshotMutableState b1;
    public boolean b2;
    public final boolean c;
    public final C389970FAq d;
    public C0F03 e;
    public final FocusOwnerImpl f;
    public final DragAndDropModifierOnDragListener g;
    public int g1;
    public final Function0<Unit> g2;
    public final C0FMJ h;
    public final InterfaceC387190Ezy i;
    public final InterfaceC387190Ezy j;
    public final C0FN2 k;
    public final LayoutNode l;

    /* renamed from: m, reason: collision with root package name */
    public final AndroidComposeView f5080m;
    public final C0FL3 n;
    public final AndroidComposeViewAccessibilityDelegateCompat o;
    public final C392980FMf p;
    public final ParcelableSnapshotMutableState p1;
    public final C0FNG p2;
    public final List<InterfaceC392340FJt> q;
    public List<InterfaceC392340FJt> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final C0FM0 f5081t;
    public final C373480Edr u;
    public final C0FNH u1;
    public boolean u2;
    public Function1<? super Configuration, Unit> v;
    public final C0FMH v1;
    public final C390360FCd v2;
    public final C0FMZ w;
    public boolean x;
    public final ModifierLocalManager x1;
    public final C393050FMm y;
    public final AndroidTextToolbar y1;
    public final C392970FMe z;

    @Deprecated(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @Override // X.C0FK8
    public final void LJ() {
    }

    public View getView() {
        return this;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // X.C0FK8
    public C392970FMe getAccessibilityManager() {
        return this.z;
    }

    @Override // X.C0FK8
    public InterfaceC392640FKx getAutofill() {
        return this.w;
    }

    @Override // X.C0FK8
    public C392980FMf getAutofillTree() {
        return this.p;
    }

    @Override // X.C0FK8
    public C393050FMm getClipboardManager() {
        return this.y;
    }

    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.v;
    }

    @Override // X.C0FK8
    public CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // X.C0FK8
    public InterfaceC371120Ea3 getDensity() {
        return this.e;
    }

    @Override // X.C0FK8
    public C0FLU getDragAndDropManager() {
        return this.g;
    }

    @Override // X.C0FK8
    public C0FKH getFocusOwner() {
        return this.f;
    }

    @Override // X.C0FK8
    public C0FCB getFontLoader() {
        return this.V0;
    }

    @Override // X.C0FK8
    public InterfaceC392570FKq getHapticFeedBack() {
        return this.u1;
    }

    @Override // X.C0FK8
    public InterfaceC372280Ebv getInputModeManager() {
        return this.v1;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.M;
    }

    @Override // X.C0FK8
    public ModifierLocalManager getModifierLocalManager() {
        return this.x1;
    }

    @Override // X.C0FK8
    public InterfaceC390380FCf getPointerIconService() {
        return this.v2;
    }

    @Override // X.C0FK8
    public LayoutNode getRoot() {
        return this.l;
    }

    public InterfaceC393260FNh getRootForTest() {
        return this.f5080m;
    }

    public C0FL3 getSemanticsOwner() {
        return this.n;
    }

    @Override // X.C0FK8
    public C389970FAq getSharedDrawScope() {
        return this.d;
    }

    @Override // X.C0FK8
    public boolean getShowLayoutBounds() {
        return this.B;
    }

    @Override // X.C0FK8
    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.A;
    }

    @Override // X.C0FK8
    public InterfaceC392620FKv getSoftwareKeyboardController() {
        return this.P0;
    }

    @Override // X.C0FK8
    public C0FN1 getTextInputService() {
        return this.H0;
    }

    @Override // X.C0FK8
    public InterfaceC392630FKw getTextToolbar() {
        return this.y1;
    }

    @Override // X.C0FK8
    public InterfaceC371430EaY getViewConfiguration() {
        return this.H;
    }

    @Override // X.C0FK8
    public InterfaceC392590FKs getWindowInfo() {
        return this.h;
    }

    @Override // X.C0FK8
    public C0F45 getPlacementScope() {
        Function1<InterfaceC389360F8h, Unit> function1 = PlaceableKt.LIZ;
        return new C0F45(this) { // from class: X.0FHK
            public final C0FK8 LIZ;

            @Override // X.C0F45
            public final LayoutDirection LIZ() {
                return this.LIZ.getLayoutDirection();
            }

            @Override // X.C0F45
            public final int LIZIZ() {
                return this.LIZ.getRoot().y.LJIILJJIL.a;
            }

            {
                this.LIZ = this;
            }
        };
    }

    @Override // X.C0FK8
    public InterfaceC376370EiW getFontFamilyResolver() {
        return (InterfaceC376370EiW) this.b1.getValue();
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.G.LIZIZ.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.ViewParent, X.C0FK8
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.p1.getValue();
    }

    public final C0FH4 getViewTreeOwners() {
        return (C0FH4) this.R.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0FH4 get_viewTreeOwners() {
        return (C0FH4) this.Q.getValue();
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        this.L0.get();
        this.W.getClass();
        return false;
    }

    @Override // X.C0FK8
    public final void LJIILJJIL() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.o;
        androidComposeViewAccessibilityDelegateCompat.v = true;
        if (androidComposeViewAccessibilityDelegateCompat.LJIIZILJ() && !androidComposeViewAccessibilityDelegateCompat.f5082J) {
            androidComposeViewAccessibilityDelegateCompat.f5082J = true;
            androidComposeViewAccessibilityDelegateCompat.i.post(androidComposeViewAccessibilityDelegateCompat.K);
        }
    }

    public final C2215208fL getAndroidViewsHandler$ui_release() {
        if (this.C == null) {
            C2215208fL c2215208fL = new C2215208fL(getContext());
            this.C = c2215208fL;
            addView(c2215208fL);
        }
        C2215208fL c2215208fL2 = this.C;
        Intrinsics.checkNotNull(c2215208fL2);
        return c2215208fL2;
    }

    public long getMeasureIteration() {
        C0FK4 c0fk4 = this.G;
        if (c0fk4.LIZJ) {
            return c0fk4.LJFF;
        }
        "measureIteration should be only used during the measure/layout pass".toString();
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass");
    }

    @Override // X.C0FK8
    public final void LJII() {
        if (this.x) {
            getSnapshotObserver().LIZ();
            this.x = false;
        }
        C2215208fL c2215208fL = this.C;
        if (c2215208fL != null) {
            LJIIZILJ(c2215208fL);
        }
        while (this.P1.LJIIJ()) {
            int i = this.P1.c;
            for (int i2 = 0; i2 < i; i2++) {
                C392820FLp<Function0<Unit>> c392820FLp = this.P1;
                Function0<Unit> function0 = c392820FLp.a[i2];
                c392820FLp.LJIILJJIL(i2, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.P1.LJIILIIL(0, i);
        }
    }

    public final void LJJIJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.f5078J);
        long j = this.I;
        int i = (int) (j >> 32);
        int iLIZJ = C387380F0r.LIZJ(j);
        int[] iArr = this.f5078J;
        boolean z = false;
        int i2 = iArr[0];
        if (i != i2 || iLIZJ != iArr[1]) {
            this.I = C371070EZy.LIZ(i2, iArr[1]);
            if (i != Integer.MAX_VALUE && iLIZJ != Integer.MAX_VALUE) {
                getRoot().y.LJIILJJIL.LJJLI();
                z = true;
            }
        }
        this.G.LIZ(z);
    }

    public final void LJJIIJ() {
        if (!this.N) {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (jCurrentAnimationTimeMillis != this.M) {
                this.M = jCurrentAnimationTimeMillis;
                this.p2.LIZ(this, this.K);
                C0FNF.LIZ(this.K, this.L);
                ViewParent parent = getParent();
                View view = this;
                while (parent instanceof ViewGroup) {
                    view = (View) parent;
                    parent = view.getParent();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.f5078J);
                int[] iArr = this.f5078J;
                float f = iArr[0];
                float f2 = iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                int[] iArr2 = this.f5078J;
                this.f5079O = C0EX3.LIZ(f - iArr2[0], f2 - iArr2[1]);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0FMZ c0fmz;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle2;
        super.onDetachedFromWindow();
        OwnerSnapshotObserver snapshotObserver = getSnapshotObserver();
        C0FOC c0foc = snapshotObserver.LIZ.LJI;
        if (c0foc != null) {
            c0foc.dispose();
        }
        snapshotObserver.LIZ.LIZ();
        C0FH4 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycleOwner2 = viewTreeOwners.LIZ) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle2.removeObserver(this);
        }
        C0FH4 viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycleOwner = viewTreeOwners2.LIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.o);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && (c0fmz = this.w) != null) {
            C393070FMo.LIZ.LIZIZ(c0fmz);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getViewTreeObserver(), this.T);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(getViewTreeObserver(), this.U);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.V);
        if (i >= 31) {
            C0FN4.LIZ.LIZ(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        if (r3 != r0) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r6 = this;
            super.onAttachedToWindow()
            androidx.compose.ui.node.LayoutNode r0 = r6.getRoot()
            r6.LJIL(r0)
            androidx.compose.ui.node.LayoutNode r0 = r6.getRoot()
            LJIJJLI(r0)
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r6.getSnapshotObserver()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = r0.LIZ
            r1.getClass()
            kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, X.0FR4, kotlin.Unit> r0 = r1.LIZLLL
            X.0FOC r0 = X.C0FQP.LIZJ(r0)
            r1.LJI = r0
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            r4 = 1
            if (r2 < r0) goto L32
            X.0FMZ r1 = r6.w
            if (r1 == 0) goto L32
            X.0FMo r0 = X.C393070FMo.LIZ
            r0.LIZ(r1)
        L32:
            androidx.lifecycle.LifecycleOwner r5 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r6)
            androidx.savedstate.SavedStateRegistryOwner r3 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r6)
            X.0FH4 r1 = r6.getViewTreeOwners()
            if (r1 == 0) goto Lcf
            if (r5 == 0) goto L70
            if (r3 == 0) goto L70
            androidx.lifecycle.LifecycleOwner r0 = r1.LIZ
            if (r5 != r0) goto L4a
            if (r3 == r0) goto L70
        L4a:
            androidx.lifecycle.LifecycleOwner r0 = r1.LIZ
            if (r0 == 0) goto L57
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L57
            r0.removeObserver(r6)
        L57:
            androidx.lifecycle.Lifecycle r0 = r5.getLifecycle()
            r0.addObserver(r6)
            X.0FH4 r1 = new X.0FH4
            r1.<init>(r5, r3)
            r6.set_viewTreeOwners(r1)
            kotlin.jvm.functions.Function1<? super X.0FH4, kotlin.Unit> r0 = r6.S
            if (r0 == 0) goto L6d
            r0.invoke(r1)
        L6d:
            r0 = 0
            r6.S = r0
        L70:
            X.0FMH r1 = r6.v1
            boolean r0 = r6.isInTouchMode()
            if (r0 != 0) goto L79
            r4 = 2
        L79:
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r1.LIZIZ
            X.0FMv r0 = new X.0FMv
            r0.<init>(r4)
            r1.setValue(r0)
            X.0FH4 r0 = r6.getViewTreeOwners()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.lifecycle.LifecycleOwner r0 = r0.LIZ
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            r0.addObserver(r6)
            X.0FH4 r0 = r6.getViewTreeOwners()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.lifecycle.LifecycleOwner r0 = r0.LIZ
            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r6.o
            r1.addObserver(r0)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            X.0FMz r0 = r6.T
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(r1, r0)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            X.0FN0 r0 = r6.U
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(r1, r0)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            X.0FMS r0 = r6.V
            r1.addOnTouchModeChangeListener(r0)
            r0 = 31
            if (r2 < r0) goto Lce
            X.0FN4 r1 = X.C0FN4.LIZ
            X.0FM2 r0 = new X.0FM2
            r0.<init>()
            r1.LIZIZ(r6, r0)
        Lce:
            return
        Lcf:
            if (r5 == 0) goto Ldf
            if (r3 == 0) goto Ld7
            if (r1 == 0) goto L57
            goto L4a
        Ld7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!"
            r1.<init>(r0)
            throw r1
        Ldf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.onAttachedToWindow():void");
    }

    public final void setConfigurationChangeObserver(Function1<? super Configuration, Unit> function1) {
        this.v = function1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.M = j;
    }

    @Override // X.C0FK8
    public void setShowLayoutBounds(boolean z) {
        this.B = z;
    }

    private void setFontFamilyResolver(InterfaceC376370EiW interfaceC376370EiW) {
        this.b1.setValue(interfaceC376370EiW);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.p1.setValue(layoutDirection);
    }

    private final void set_viewTreeOwners(C0FH4 c0fh4) {
        this.Q.setValue(c0fh4);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        setShowLayoutBounds(C0FMI.LIZ());
    }

    @Override // X.C0FK8
    public final void LIZJ(C0FKN c0fkn) {
        this.G.LJ.LIZIZ(c0fkn);
        LJJIIJZLJL(null);
    }

    @Override // X.C0FK8
    public final void LJI(Function0<Unit> function0) {
        if (!this.P1.LJI(function0)) {
            this.P1.LIZIZ(function0);
        }
    }

    @Override // X.C0FK8
    public final void LJIIJ(LayoutNode layoutNode) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.o;
        androidComposeViewAccessibilityDelegateCompat.v = true;
        if (androidComposeViewAccessibilityDelegateCompat.LJIIZILJ()) {
            androidComposeViewAccessibilityDelegateCompat.LJIJJLI(layoutNode);
        }
    }

    @Override // X.C0FK8
    public final long LJIILIIL(long j) {
        LJJIIJ();
        return C0EUY.LIZJ(j, this.K);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.o.LJ(i, this.b, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.o.LJ(i, this.b, true);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        this.L0.get();
        this.W.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray<ViewTranslationResponse> longSparseArray) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.o;
        androidComposeViewAccessibilityDelegateCompat.getClass();
        C0FM3.LIZ.LIZJ(androidComposeViewAccessibilityDelegateCompat, longSparseArray);
    }

    public static void LJIJJLI(LayoutNode layoutNode) {
        layoutNode.LJJIIZI();
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
        int i = c392820FLpLJJIII.c;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i2 = 0;
            do {
                LJIJJLI(layoutNodeArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    @Override // X.C0FK8
    public final void LJIIJJI(LayoutNode layoutNode) {
        C0FKR c0fkr = this.G.LIZIZ;
        c0fkr.LIZ.LJ(layoutNode);
        c0fkr.LIZIZ.LJ(layoutNode);
        this.x = true;
    }

    @Override // X.C0FK8
    public final void LJIIL(LayoutNode layoutNode) {
        this.G.LIZLLL.LIZ.LIZIZ(layoutNode);
        layoutNode.D = true;
        LJJIIJZLJL(null);
    }

    public final void LJIL(LayoutNode layoutNode) {
        int i = 0;
        this.G.LJIILLIIL(layoutNode, false);
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNode.LJJIII();
        int i2 = c392820FLpLJJIII.c;
        if (i2 > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            do {
                LJIL(layoutNodeArr[i]);
                i++;
            } while (i < i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if ((!isFocused() || !getFocusOwner().Ua(keyEvent)) && !super.dispatchKeyEventPreIme(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        LayoutDirection layoutDirection;
        if (this.c) {
            if (i == 0 || i != 1) {
                layoutDirection = LayoutDirection.Ltr;
            } else {
                layoutDirection = LayoutDirection.Rtl;
            }
            setLayoutDirection(layoutDirection);
            getFocusOwner().LIZ(layoutDirection);
        }
    }

    public final void setOnViewTreeOwnersAvailable(Function1<? super C0FH4, Unit> function1) {
        C0FH4 viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (!isAttachedToWindow()) {
            this.S = function1;
        }
    }

    public static void LJIIZILJ(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).LJII();
            } else if (childAt instanceof ViewGroup) {
                LJIIZILJ((ViewGroup) childAt);
            }
        }
    }

    public static long LJIJ(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    return LJJIII(size, size);
                }
                throw new IllegalStateException();
            }
            return LJJIII(0, UserPublishActiveness.INVALID_VALUE);
        }
        return LJJIII(0, size);
    }

    @Override // X.C0FK8
    public final void LIZIZ(boolean z) {
        Function0<Unit> function0;
        if (this.G.LIZIZ.LIZIZ() || this.G.LIZLLL.LIZ.LJIIJ()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (!z) {
                function0 = null;
            } else {
                try {
                    function0 = this.g2;
                } finally {
                    Trace.endSection();
                }
            }
            if (this.G.LJII(function0)) {
                requestLayout();
            }
            this.G.LIZ(false);
        }
    }

    @Override // X.InterfaceC373550Edy
    public final long LIZLLL(long j) {
        LJJIIJ();
        long jLIZJ = C0EUY.LIZJ(j, this.K);
        return C0EX3.LIZ(C0EYM.LIZLLL(jLIZJ) + C0EYM.LIZLLL(this.f5079O), C0EYM.LJ(jLIZJ) + C0EYM.LJ(this.f5079O));
    }

    @Override // X.InterfaceC373550Edy
    public final long LJIIIZ(long j) {
        LJJIIJ();
        float fLIZLLL = C0EYM.LIZLLL(j) - C0EYM.LIZLLL(this.f5079O);
        float fLJ = C0EYM.LJ(j) - C0EYM.LJ(this.f5079O);
        return C0EUY.LIZJ(C0EX3.LIZ(fLIZLLL, fLJ), this.L);
    }

    public final boolean LJJI(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (0.0f <= x && x <= getWidth() && 0.0f <= y && y <= getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIFFI(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (motionEvent.getPointerCount() != 1 || (motionEvent2 = this.C1) == null || motionEvent2.getPointerCount() != motionEvent.getPointerCount() || motionEvent.getRawX() != motionEvent2.getRawX() || motionEvent.getRawY() != motionEvent2.getRawY()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (isFocused()) {
            C0FMJ c0fmj = this.h;
            int metaState = keyEvent.getMetaState();
            c0fmj.getClass();
            C0FMJ.LIZIZ.setValue(new C2077607yF(metaState));
            if (!getFocusOwner().cb(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws NoSuchMethodException, SecurityException {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View").getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[]{Integer.valueOf(i)});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof View) {
                    return (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                }
                return null;
            }
            return LJIJI(i, this);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        C370530EXw c370530EXwXa = getFocusOwner().Xa();
        if (c370530EXwXa != null) {
            rect.left = MathKt__MathJVMKt.roundToInt(c370530EXwXa.LIZ);
            rect.top = MathKt__MathJVMKt.roundToInt(c370530EXwXa.LIZIZ);
            rect.right = MathKt__MathJVMKt.roundToInt(c370530EXwXa.LIZJ);
            rect.bottom = MathKt__MathJVMKt.roundToInt(c370530EXwXa.LIZLLL);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        this.e = C389460F8r.LIZ(getContext());
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 0;
        if (i2 >= 31) {
            i = configuration.fontWeightAdjustment;
        } else {
            i = 0;
        }
        if (i != this.g1) {
            if (i2 >= 31) {
                i3 = configuration.fontWeightAdjustment;
            }
            this.g1 = i3;
            setFontFamilyResolver(C0FC2.LIZ(getContext()));
        }
        this.v.invoke(configuration);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zLIZ;
        this.h.LIZ.setValue(Boolean.valueOf(z));
        this.u2 = true;
        super.onWindowFocusChanged(z);
        if (z && getShowLayoutBounds() != (zLIZ = C0FMI.LIZ())) {
            setShowLayoutBounds(zLIZ);
            LJIJJLI(getRoot());
        }
    }

    public static boolean LJJ(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        if (!Float.isInfinite(x) && !Float.isNaN(x)) {
            float y = motionEvent.getY();
            if (!Float.isInfinite(y) && !Float.isNaN(y)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                        boolean z = false;
                        int pointerCount = motionEvent.getPointerCount();
                        for (int i = 1; i < pointerCount; i++) {
                            float x3 = motionEvent.getX(i);
                            if (!Float.isInfinite(x3) && !Float.isNaN(x3)) {
                                float y3 = motionEvent.getY(i);
                                if (!Float.isInfinite(y3) && !Float.isNaN(y3) && (Build.VERSION.SDK_INT < 29 || C392950FMc.LIZ.LIZ(motionEvent, i))) {
                                    z = false;
                                }
                            }
                            return true;
                        }
                        return z;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(androidx.compose.ui.node.LayoutNode r4) {
        /*
            r3 = this;
            boolean r0 = r3.isLayoutRequested()
            if (r0 != 0) goto L54
            boolean r0 = r3.isAttachedToWindow()
            if (r0 == 0) goto L54
            if (r4 == 0) goto L45
        Le:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.y
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r0.LJIILJJIL
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r0.k
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r1 != r0) goto L34
            boolean r0 = r3.F
            if (r0 != 0) goto L3e
            androidx.compose.ui.node.LayoutNode r0 = r4.LJJI()
            if (r0 == 0) goto L34
            X.0FK5 r0 = r0.x
            X.0FJi r0 = r0.LIZIZ
            long r1 = r0.d
            boolean r0 = X.C0F43.LJFF(r1)
            if (r0 == 0) goto L3e
            boolean r0 = X.C0F43.LJ(r1)
            if (r0 == 0) goto L3e
        L34:
            androidx.compose.ui.node.LayoutNode r0 = r3.getRoot()
            if (r4 != r0) goto L45
            r3.requestLayout()
            return
        L3e:
            androidx.compose.ui.node.LayoutNode r4 = r4.LJJI()
            if (r4 == 0) goto L34
            goto Le
        L45:
            int r0 = r3.getWidth()
            if (r0 == 0) goto L55
            int r0 = r3.getHeight()
            if (r0 == 0) goto L55
            r3.invalidate()
        L54:
            return
        L55:
            r3.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.LJJIIJZLJL(androidx.compose.ui.node.LayoutNode):void");
    }

    public final int LJJIIZ(MotionEvent motionEvent) {
        C373250EdU c373250EdU;
        if (this.u2) {
            this.u2 = false;
            C0FMJ c0fmj = this.h;
            int metaState = motionEvent.getMetaState();
            c0fmj.getClass();
            C0FMJ.LIZIZ.setValue(new C2077607yF(metaState));
        }
        C373540Edx c373540EdxLIZ = this.f5081t.LIZ(motionEvent, this);
        if (c373540EdxLIZ != null) {
            List<C373250EdU> list = c373540EdxLIZ.LIZ;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    c373250EdU = list.get(size);
                    if (!c373250EdU.LJ) {
                        if (i < 0) {
                            break;
                        }
                        size = i;
                    } else {
                        break;
                    }
                }
                c373250EdU = null;
            } else {
                c373250EdU = null;
            }
            C373250EdU c373250EdU2 = c373250EdU;
            if (c373250EdU2 != null) {
                this.b = c373250EdU2.LIZLLL;
            }
            int iLIZ = this.u.LIZ(c373540EdxLIZ, this, LJJI(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (iLIZ & 1) == 0) {
                C0FM0 c0fm0 = this.f5081t;
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                c0fm0.LIZJ.delete(pointerId);
                c0fm0.LIZIZ.delete(pointerId);
            }
            return iLIZ;
        }
        this.u.LIZIZ();
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            LJIJJLI(getRoot());
        }
        LIZIZ(true);
        C0FQP.LIZLLL();
        this.s = true;
        C0FN2 c0fn2 = this.k;
        C392700FLd c392700FLd = c0fn2.LIZ;
        Canvas canvas2 = c392700FLd.LIZ;
        c392700FLd.LIZ = canvas;
        getRoot().LJIILLIIL(c392700FLd);
        c0fn2.LIZ.LIZ = canvas2;
        if (true ^ ((ArrayList) this.q).isEmpty()) {
            int size = ((ArrayList) this.q).size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC392340FJt) ((ArrayList) this.q).get(i)).LIZJ();
            }
        }
        if (ViewLayer.u) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        ((ArrayList) this.q).clear();
        this.s = false;
        List<InterfaceC392340FJt> list = this.r;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            ((ArrayList) this.q).addAll(list);
            ((ArrayList) list).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.032z] */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 8) {
            if (motionEvent.isFromSource(4194304)) {
                ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                float f = -motionEvent.getAxisValue(26);
                final float scaledVerticalScrollFactor = f * ViewConfigurationCompat.getScaledVerticalScrollFactor(viewConfiguration, getContext());
                final float scaledHorizontalScrollFactor = f * ViewConfigurationCompat.getScaledHorizontalScrollFactor(viewConfiguration, getContext());
                final long eventTime = motionEvent.getEventTime();
                final int deviceId = motionEvent.getDeviceId();
                return getFocusOwner().eb(new Object(deviceId, eventTime, scaledVerticalScrollFactor, scaledHorizontalScrollFactor) { // from class: X.032z
                    public final float LIZ;
                    public final float LIZIZ;
                    public final long LIZJ;
                    public final int LIZLLL;

                    public final int hashCode() {
                        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
                        long j = this.LIZJ;
                        return ((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL;
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RotaryScrollEvent(verticalScrollPixels=");
                        sb.append(this.LIZ);
                        sb.append(",horizontalScrollPixels=");
                        sb.append(this.LIZIZ);
                        sb.append(",uptimeMillis=");
                        sb.append(this.LIZJ);
                        sb.append(",deviceId=");
                        sb.append(this.LIZLLL);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    public final boolean equals(Object obj) {
                        if (!(obj instanceof C8222032z)) {
                            return false;
                        }
                        C8222032z c8222032z = (C8222032z) obj;
                        if (c8222032z.LIZ != this.LIZ || c8222032z.LIZIZ != this.LIZIZ || c8222032z.LIZJ != this.LIZJ || c8222032z.LIZLLL != this.LIZLLL) {
                            return false;
                        }
                        return true;
                    }

                    {
                        this.LIZ = scaledVerticalScrollFactor;
                        this.LIZIZ = scaledHorizontalScrollFactor;
                        this.LIZJ = eventTime;
                        this.LIZLLL = deviceId;
                    }
                });
            }
            if (!LJJ(motionEvent) && isAttachedToWindow()) {
                if ((LJIJJ(motionEvent) & 1) != 0) {
                    return true;
                }
                return false;
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.b2) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.V1);
            MotionEvent motionEvent2 = this.C1;
            Intrinsics.checkNotNull(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.b2 = false;
            } else {
                this.V1.run();
            }
        }
        if (LJJ(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !LJJIFFI(motionEvent)) {
            return false;
        }
        int iLJIJJ = LJIJJ(motionEvent);
        if ((iLJIJJ & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if ((iLJIJJ & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc A[Catch: all -> 0x00df, TryCatch #1 {all -> 0x00df, blocks: (B:4:0x0053, B:6:0x005c, B:11:0x0067, B:13:0x0071, B:29:0x00a7, B:37:0x00b8, B:39:0x00be, B:41:0x00cc, B:42:0x00cf, B:15:0x007b, B:17:0x0081, B:23:0x008d, B:28:0x009e, B:27:0x0098), top: B:53:0x0053, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJJ(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r6 = r17
            X.0FMP r0 = r6.T1
            t.TimonTransmit.android_view_View_removeCallbacks(r6, r0)
            r1 = 0
            long r2 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()     // Catch: java.lang.Throwable -> Le4
            r6.M = r2     // Catch: java.lang.Throwable -> Le4
            X.0FNG r2 = r6.p2     // Catch: java.lang.Throwable -> Le4
            float[] r0 = r6.K     // Catch: java.lang.Throwable -> Le4
            r2.LIZ(r6, r0)     // Catch: java.lang.Throwable -> Le4
            float[] r2 = r6.K     // Catch: java.lang.Throwable -> Le4
            float[] r0 = r6.L     // Catch: java.lang.Throwable -> Le4
            X.C0FNF.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Le4
            float[] r4 = r6.K     // Catch: java.lang.Throwable -> Le4
            r12 = r18
            float r2 = r12.getX()     // Catch: java.lang.Throwable -> Le4
            float r0 = r12.getY()     // Catch: java.lang.Throwable -> Le4
            long r2 = X.C0EX3.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Le4
            long r4 = X.C0EUY.LIZJ(r2, r4)     // Catch: java.lang.Throwable -> Le4
            float r3 = r12.getRawX()     // Catch: java.lang.Throwable -> Le4
            float r0 = X.C0EYM.LIZLLL(r4)     // Catch: java.lang.Throwable -> Le4
            float r3 = r3 - r0
            float r2 = r12.getRawY()     // Catch: java.lang.Throwable -> Le4
            float r0 = X.C0EYM.LJ(r4)     // Catch: java.lang.Throwable -> Le4
            float r2 = r2 - r0
            long r2 = X.C0EX3.LIZ(r3, r2)     // Catch: java.lang.Throwable -> Le4
            r6.f5079O = r2     // Catch: java.lang.Throwable -> Le4
            r11 = 1
            r6.N = r11     // Catch: java.lang.Throwable -> Le4
            r6.LIZIZ(r1)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r0 = "AndroidOwner:onTouch"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> Le4
            int r3 = r12.getActionMasked()     // Catch: java.lang.Throwable -> Ldf
            android.view.MotionEvent r7 = r6.C1     // Catch: java.lang.Throwable -> Ldf
            r4 = 3
            if (r7 == 0) goto L64
            int r0 = r7.getToolType(r1)     // Catch: java.lang.Throwable -> Ldf
            if (r0 != r4) goto L64
            r5 = 1
            goto L67
        L64:
            r5 = 0
            if (r7 == 0) goto La7
        L67:
            int r2 = r7.getSource()     // Catch: java.lang.Throwable -> Ldf
            int r0 = r12.getSource()     // Catch: java.lang.Throwable -> Ldf
            if (r2 != r0) goto L7b
            int r2 = r7.getToolType(r1)     // Catch: java.lang.Throwable -> Ldf
            int r0 = r12.getToolType(r1)     // Catch: java.lang.Throwable -> Ldf
            if (r2 == r0) goto La7
        L7b:
            int r0 = r7.getButtonState()     // Catch: java.lang.Throwable -> Ldf
            if (r0 != 0) goto L98
            int r2 = r7.getActionMasked()     // Catch: java.lang.Throwable -> Ldf
            if (r2 == 0) goto L98
            r0 = 2
            if (r2 == r0) goto L98
            r0 = 6
            if (r2 == r0) goto L98
            int r2 = r7.getActionMasked()     // Catch: java.lang.Throwable -> Ldf
            r0 = 10
            if (r2 == r0) goto La7
            if (r5 == 0) goto La7
            goto L9e
        L98:
            X.0Edr r0 = r6.u     // Catch: java.lang.Throwable -> Ldf
            r0.LIZIZ()     // Catch: java.lang.Throwable -> Ldf
            goto La7
        L9e:
            r8 = 10
            long r9 = r7.getEventTime()     // Catch: java.lang.Throwable -> Ldf
            r6.LJJIIZI(r7, r8, r9, r11)     // Catch: java.lang.Throwable -> Ldf
        La7:
            int r0 = r12.getToolType(r1)     // Catch: java.lang.Throwable -> Ldf
            if (r0 == r4) goto Lae
            r11 = 0
        Lae:
            if (r5 != 0) goto Lca
            if (r11 == 0) goto Lca
            if (r3 == r4) goto Lca
            r0 = 9
            if (r3 == r0) goto Lca
            boolean r0 = r6.LJJI(r12)     // Catch: java.lang.Throwable -> Ldf
            if (r0 == 0) goto Lca
            r13 = 9
            long r14 = r12.getEventTime()     // Catch: java.lang.Throwable -> Ldf
            r16 = 1
            r11 = r6
            r11.LJJIIZI(r12, r13, r14, r16)     // Catch: java.lang.Throwable -> Ldf
        Lca:
            if (r7 == 0) goto Lcf
            r7.recycle()     // Catch: java.lang.Throwable -> Ldf
        Lcf:
            android.view.MotionEvent r0 = android.view.MotionEvent.obtainNoHistory(r12)     // Catch: java.lang.Throwable -> Ldf
            r6.C1 = r0     // Catch: java.lang.Throwable -> Ldf
            int r0 = r6.LJJIIZ(r12)     // Catch: java.lang.Throwable -> Ldf
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Le4
            r6.N = r1
            return r0
        Ldf:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Le4
            throw r0     // Catch: java.lang.Throwable -> Le4
        Le4:
            r0 = move-exception
            r6.N = r1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.LJIJJ(android.view.MotionEvent):int");
    }

    @Override // android.view.View
    public final void autofill(SparseArray<AutofillValue> sparseArray) {
        C0FMZ c0fmz;
        if (Build.VERSION.SDK_INT >= 26 && (c0fmz = this.w) != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = sparseArray.get(iKeyAt);
                C0FMK c0fmk = C0FMK.LIZ;
                if (c0fmk.LIZLLL(autofillValue)) {
                    C392980FMf c392980FMf = c0fmz.LIZIZ;
                    c0fmk.LJIIIIZZ(autofillValue).toString();
                    ((LinkedHashMap) c392980FMf.LIZ).get(Integer.valueOf(iKeyAt));
                } else if (!c0fmk.LIZIZ(autofillValue)) {
                    if (!c0fmk.LIZJ(autofillValue)) {
                        if (c0fmk.LJ(autofillValue)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("b/138604541:  Add onFill() callback for toggle");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("An operation is not implemented: ");
                        sb2.append("b/138604541: Add onFill() callback for list");
                        throw new NotImplementedError(StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("An operation is not implemented: ");
                    sb3.append("b/138604541: Add onFill() callback for date");
                    throw new NotImplementedError(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z;
        LayoutNode layoutNodeLJ;
        C0FK5 c0fk5;
        if (this.b2) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.V1);
            this.V1.run();
        }
        if (LJJ(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.o;
        if (androidComposeViewAccessibilityDelegateCompat.d.isEnabled() && androidComposeViewAccessibilityDelegateCompat.d.isTouchExplorationEnabled()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int action = motionEvent.getAction();
            int iLJJII = Integer.MIN_VALUE;
            if (action != 7 && action != 9) {
                if (action == 10) {
                    if (androidComposeViewAccessibilityDelegateCompat.b != Integer.MIN_VALUE) {
                        androidComposeViewAccessibilityDelegateCompat.updateHoveredVirtualView(Integer.MIN_VALUE);
                    } else {
                        androidComposeViewAccessibilityDelegateCompat.a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    }
                }
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                androidComposeViewAccessibilityDelegateCompat.a.LIZIZ(true);
                C392280FJn c392280FJn = new C392280FJn();
                LayoutNode root = androidComposeViewAccessibilityDelegateCompat.a.getRoot();
                root.x.LIZJ.LJLLLLLL(NodeCoordinator.G, root.x.LIZJ.LJLJJI(C0EX3.LIZ(x, y)), c392280FJn, true, true);
                C0FK7 c0fk7 = (C0FK7) CollectionsKt___CollectionsKt.lastOrNull((List) c392280FJn);
                if (c0fk7 != null && (layoutNodeLJ = C0FK2.LJ(c0fk7)) != null && (c0fk5 = layoutNodeLJ.x) != null && c0fk5.LIZJ(8) && C0FLL.LJI(C0FL1.LIZ(layoutNodeLJ, false)) && androidComposeViewAccessibilityDelegateCompat.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(layoutNodeLJ) == null) {
                    iLJJII = androidComposeViewAccessibilityDelegateCompat.LJJII(layoutNodeLJ.b);
                }
                androidComposeViewAccessibilityDelegateCompat.a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                androidComposeViewAccessibilityDelegateCompat.updateHoveredVirtualView(iLJJII);
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && LJJI(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.C1;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.C1 = MotionEvent.obtainNoHistory(motionEvent);
                this.b2 = true;
                TimonTransmit.android_view_View_post(this, this.V1);
                return false;
            }
        } else if (!LJJIFFI(motionEvent)) {
            return false;
        }
        if ((LJIJJ(motionEvent) & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0FK8
    public final void LJIIIIZZ(LayoutNode layoutNode, boolean z) {
        this.G.LIZLLL(layoutNode, z);
    }

    public static long LJJIII(int i, int i2) {
        long j = i;
        ULong.m2040constructorimpl(j);
        long j2 = j << 32;
        ULong.m2040constructorimpl(j2);
        long j3 = i2;
        ULong.m2040constructorimpl(j3);
        long j4 = j3 | j2;
        ULong.m2040constructorimpl(j4);
        return j4;
    }

    @Override // X.C0FK8
    public final void LIZ(LayoutNode layoutNode, long j) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.G.LJIIIIZZ(layoutNode, j);
            if (!this.G.LIZIZ.LIZIZ()) {
                this.G.LIZ(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void LJJII(InterfaceC392340FJt interfaceC392340FJt, boolean z) {
        if (!z) {
            if (!this.s) {
                this.q.remove(interfaceC392340FJt);
                List<InterfaceC392340FJt> list = this.r;
                if (list != null) {
                    list.remove(interfaceC392340FJt);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.s) {
            this.q.add(interfaceC392340FJt);
            return;
        }
        List arrayList = this.r;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.r = arrayList;
        }
        arrayList.add(interfaceC392340FJt);
    }

    public static View LJIJI(int i, View view) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View").getDeclaredMethod("getAccessibilityViewId", new Class[0]);
            declaredMethod.setAccessible(true);
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, view, new Object[0]), Integer.valueOf(i))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View viewLJIJI = LJIJI(i, viewGroup.getChildAt(i2));
                    if (viewLJIJI != null) {
                        return viewLJIJI;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        C0FMZ c0fmz;
        if (Build.VERSION.SDK_INT >= 26 && viewStructure != null && (c0fmz = this.w) != null) {
            int iLIZ = C393040FMl.LIZ.LIZ(viewStructure, c0fmz.LIZIZ.LIZ.size());
            for (Map.Entry entry : ((LinkedHashMap) c0fmz.LIZIZ.LIZ).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Object value = entry.getValue();
                C393040FMl c393040FMl = C393040FMl.LIZ;
                ViewStructure viewStructureLIZIZ = c393040FMl.LIZIZ(viewStructure, iLIZ);
                if (viewStructureLIZIZ == null) {
                    iLIZ++;
                } else {
                    C0FMK c0fmk = C0FMK.LIZ;
                    AutofillId autofillIdLIZ = c0fmk.LIZ(viewStructure);
                    Intrinsics.checkNotNull(autofillIdLIZ);
                    c0fmk.LJI(viewStructureLIZIZ, autofillIdLIZ, iIntValue);
                    c393040FMl.LIZLLL(viewStructureLIZIZ, iIntValue, c0fmz.LIZ.getContext().getPackageName(), null, null);
                    c0fmk.LJII(viewStructureLIZIZ, 1);
                    value.getClass();
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0FK8
    public final InterfaceC392340FJt LJIILL(Function0 function0, Function1 function1) {
        InterfaceC392340FJt interfaceC392340FJt;
        C0FM1 c0fm1;
        C0FMN<InterfaceC392340FJt> c0fmn = this.L1;
        while (true) {
            Reference<? extends InterfaceC392340FJt> referencePoll = c0fmn.LIZIZ.poll();
            if (referencePoll == null) {
                break;
            }
            c0fmn.LIZ.LJIIJJI(referencePoll);
        }
        while (true) {
            if (c0fmn.LIZ.LJIIJ()) {
                interfaceC392340FJt = c0fmn.LIZ.LJIIL(r1.c - 1).get();
                if (interfaceC392340FJt != null) {
                    break;
                }
            } else {
                interfaceC392340FJt = null;
                break;
            }
        }
        InterfaceC392340FJt interfaceC392340FJt2 = interfaceC392340FJt;
        if (interfaceC392340FJt2 != null) {
            interfaceC392340FJt2.LIZ(function0, function1);
            return interfaceC392340FJt2;
        }
        if (isHardwareAccelerated() && this.P) {
            try {
                return new RenderNodeLayer(this, function1, function0);
            } catch (Throwable unused) {
                this.P = false;
            }
        }
        if (this.D == null) {
            if (!ViewLayer.f5086t) {
                C0FMB.LIZ(new View(getContext()));
            }
            if (ViewLayer.u) {
                c0fm1 = new C0FM1(getContext());
            } else {
                final Context context = getContext();
                c0fm1 = new C0FM1(context) { // from class: X.0AyI
                    @Override // X.C0FM1, android.view.ViewGroup, android.view.View
                    public final void dispatchDraw(Canvas canvas) {
                    }

                    public final void dispatchGetDisplayList() {
                    }

                    @Override // X.C0FM1, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                }
                            } catch (Exception unused2) {
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            }
            this.D = c0fm1;
            addView(c0fm1);
        }
        C0FM1 c0fm12 = this.D;
        Intrinsics.checkNotNull(c0fm12);
        return new ViewLayer(this, c0fm12, function1, function0);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        long jNanoTime = System.nanoTime();
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                LJIL(getRoot());
            }
            long jLJIJ = LJIJ(i);
            long j = jLJIJ >>> 32;
            ULong.m2040constructorimpl(j);
            long j2 = jLJIJ & 4294967295L;
            ULong.m2040constructorimpl(j2);
            int i3 = (int) j2;
            long jLJIJ2 = LJIJ(i2);
            long j3 = jLJIJ2 >>> 32;
            ULong.m2040constructorimpl(j3);
            long j4 = 4294967295L & jLJIJ2;
            ULong.m2040constructorimpl(j4);
            long jLIZ = C0F42.LIZ((int) j, i3, (int) j3, (int) j4);
            C0F43 c0f43 = this.E;
            if (c0f43 == null) {
                this.E = new C0F43(jLIZ);
                this.F = false;
            } else if (!C0F43.LIZIZ(c0f43.LIZ, jLIZ)) {
                this.F = true;
            }
            this.G.LJIIZILJ(jLIZ);
            this.G.LJIIIZ();
            setMeasuredDimension(getRoot().y.LJIILJJIL.a, getRoot().y.LJIILJJIL.b);
            if (this.C != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().y.LJIILJJIL.a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().y.LJIILJJIL.b, 1073741824));
            }
            Trace.endSection();
            ByteKmpPerformanceTask byteKmpPerformanceTask = ByteKmpPerformanceLancet.enableFetchMeasureData;
            if (byteKmpPerformanceTask != null && !byteKmpPerformanceTask.hasReport) {
                ByteKmpPerformanceLancet.enableFetchMeasureData.onEventListener.onEvent(System.nanoTime() - jNanoTime);
                ByteKmpPerformanceLancet.enableFetchMeasureData.hasReport = true;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0FMe] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.0FMz] */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0FN0] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0FMS] */
    /* JADX WARN: Type inference failed for: r0v53, types: [X.0FNI] */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.0FLy] */
    /* JADX WARN: Type inference failed for: r0v66, types: [X.0FNH] */
    /* JADX WARN: Type inference failed for: r0v74, types: [X.0FMP] */
    /* JADX WARN: Type inference failed for: r0v81, types: [X.0FCd] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0FMj] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0FN1] */
    public AndroidComposeView(final Context context, CoroutineContext coroutineContext) {
        boolean z;
        C0FMZ c0fmz;
        int i;
        LayoutDirection layoutDirection;
        C0FNG c0fng;
        super(context);
        this.a = coroutineContext;
        this.b = C0EYM.LIZLLL;
        this.c = true;
        this.d = new C389970FAq();
        this.e = C389460F8r.LIZ(context);
        EmptySemanticsElement emptySemanticsElement = EmptySemanticsElement.LIZIZ;
        this.f = new FocusOwnerImpl(new ALambdaS892S0100000_8(this, 75));
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new AndroidComposeView$dragAndDropModifierOnDragListener$1(this));
        this.g = dragAndDropModifierOnDragListener;
        this.h = new C0FMJ();
        C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
        InterfaceC387190Ezy interfaceC387190EzyLIZ = C371730Eb2.LIZ(c387180Ezx, new ALambdaS892S0100000_8(this, 76));
        this.i = interfaceC387190EzyLIZ;
        InterfaceC387190Ezy interfaceC387190EzyLIZ2 = C0FLX.LIZ(c387180Ezx, AFLambdaS360S0000000_8.get$arr$(85));
        this.j = interfaceC387190EzyLIZ2;
        this.k = new C0FN2();
        LayoutNode layoutNode = new LayoutNode(false, 3, 0);
        layoutNode.LIZJ(RootMeasurePolicy.LIZIZ);
        layoutNode.LIZLLL(getDensity());
        c387180Ezx.getClass();
        emptySemanticsElement.getClass();
        layoutNode.LJI(C0F0A.LIZ(emptySemanticsElement, interfaceC387190EzyLIZ2).LJIIIZ(getFocusOwner().Va()).LJIIIZ(interfaceC387190EzyLIZ).LJIIIZ(dragAndDropModifierOnDragListener.LIZLLL));
        this.l = layoutNode;
        this.f5080m = this;
        this.n = new C0FL3(getRoot());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.o = androidComposeViewAccessibilityDelegateCompat;
        this.p = new C392980FMf();
        this.q = new ArrayList();
        this.f5081t = new C0FM0();
        this.u = new C373480Edr(getRoot());
        this.v = AFLambdaS360S0000000_8.get$arr$(84);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c0fmz = new C0FMZ(this, getAutofillTree());
        } else {
            c0fmz = null;
        }
        this.w = c0fmz;
        this.y = new C393050FMm(context);
        this.z = new InterfaceC392600FKt(context) { // from class: X.0FMe
            {
                Intrinsics.checkNotNull(context.getSystemService("accessibility"), "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            }
        };
        this.A = new OwnerSnapshotObserver(new ALambdaS892S0100000_8(this, 77));
        this.G = new C0FK4(getRoot());
        final ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.H = new InterfaceC371430EaY(viewConfiguration) { // from class: X.0FMj
            public final ViewConfiguration LIZ;

            @Override // X.InterfaceC371430EaY
            public final long LIZ() {
                return ViewConfiguration.getDoubleTapTimeout();
            }

            @Override // X.InterfaceC371430EaY
            public final long LIZIZ() {
                return ViewConfiguration.getLongPressTimeout();
            }

            @Override // X.InterfaceC371430EaY
            public final float LIZJ() {
                return this.LIZ.getScaledTouchSlop();
            }

            @Override // X.InterfaceC371430EaY
            public final long LIZLLL() {
                float f = 48;
                return C386580Eyz.LIZIZ(f, f);
            }

            @Override // X.InterfaceC371430EaY
            public final float LJ() {
                return this.LIZ.getScaledMaximumFlingVelocity();
            }

            {
                this.LIZ = viewConfiguration;
            }
        };
        this.I = C371070EZy.LIZ(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
        this.f5078J = new int[]{0, 0};
        final float[] fArrLIZ = C0EUY.LIZ();
        this.K = C0EUY.LIZ();
        this.L = C0EUY.LIZ();
        this.M = -1L;
        this.f5079O = C0EYM.LIZJ;
        this.P = true;
        C388910F6o.LJIILIIL();
        this.Q = C388910F6o.LJ(null, C385960Exz.LIZ);
        this.R = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, 54));
        this.T = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0FMz
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LJJIJ();
            }
        };
        this.U = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0FN0
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.LJJIJ();
            }
        };
        this.V = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: X.0FMS
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                int i3;
                C0FMH c0fmh = this.a.v1;
                if (z2) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                c0fmh.LIZIZ.setValue(new C393140FMv(i3));
            }
        };
        getView();
        C0FM8 c0fm8 = new C0FM8(this, this);
        this.W = c0fm8;
        final InterfaceC393270FNi interfaceC393270FNiInvoke = AndroidComposeView_androidKt.LIZ.invoke(c0fm8);
        this.H0 = new Object(interfaceC393270FNiInvoke) { // from class: X.0FN1
            public final InterfaceC393270FNi LIZ;

            {
                this.LIZ = interfaceC393270FNiInvoke;
                new AtomicReference(null);
            }
        };
        this.L0 = new AtomicReference(null);
        getTextInputService();
        this.P0 = new InterfaceC392620FKv() { // from class: X.0FNI
        };
        this.V0 = new C0FCB() { // from class: X.0FLy
        };
        C390290FBw c390290FBwLIZ = C0FC2.LIZ(context);
        C388910F6o.LJIIJ();
        this.b1 = C388910F6o.LJ(c390290FBwLIZ, C0F7U.LIZ);
        Configuration configuration = context.getResources().getConfiguration();
        if (i2 >= 31) {
            i = configuration.fontWeightAdjustment;
        } else {
            i = 0;
        }
        this.g1 = i;
        int layoutDirection2 = context.getResources().getConfiguration().getLayoutDirection();
        if (layoutDirection2 == 0 || layoutDirection2 != 1) {
            layoutDirection = LayoutDirection.Ltr;
        } else {
            layoutDirection = LayoutDirection.Rtl;
        }
        C388910F6o.LJIILIIL();
        this.p1 = C388910F6o.LJ(layoutDirection, C385960Exz.LIZ);
        this.u1 = new InterfaceC392570FKq(this) { // from class: X.0FNH
            public final View LIZ;

            {
                this.LIZ = this;
            }
        };
        this.v1 = new C0FMH(new ALambdaS892S0100000_8(this, 74), isInTouchMode() ? 1 : 2);
        this.x1 = new ModifierLocalManager(this);
        this.y1 = new AndroidTextToolbar(this);
        this.L1 = new C0FMN<>();
        this.P1 = new C392820FLp<>(new Function0[16]);
        this.T1 = new Runnable() { // from class: X.0FMP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                TimonTransmit.android_view_View_removeCallbacks(this.a, this);
                MotionEvent motionEvent = this.a.C1;
                if (motionEvent != null) {
                    if (motionEvent.getToolType(0) == 3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (z2) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i3 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i3 = 2;
                    }
                    AndroidComposeView androidComposeView = this.a;
                    androidComposeView.LJJIIZI(motionEvent, i3, androidComposeView.H1, false);
                }
            }
        };
        this.V1 = new ARunnableS345S0100000_8(this, 1);
        this.g2 = new ALambdaS839S0100000_8(this, 53);
        if (i2 >= 29) {
            c0fng = new C0FNG() { // from class: X.0FMG
                public final Matrix LIZ = new Matrix();
                public final int[] LIZIZ = new int[2];

                @Override // X.C0FNG
                public void LIZ(View view, float[] fArr) {
                    this.LIZ.reset();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_transformMatrixToGlobal(view, this.LIZ);
                    ViewParent parent = view.getParent();
                    while (parent instanceof View) {
                        view = parent;
                        parent = view.getParent();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.LIZIZ);
                    int[] iArr = this.LIZIZ;
                    int i3 = iArr[0];
                    int i4 = iArr[1];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                    int[] iArr2 = this.LIZIZ;
                    this.LIZ.postTranslate(iArr2[0] - i3, iArr2[1] - i4);
                    C392810FLo.LIZIZ(this.LIZ, fArr);
                }
            };
        } else {
            c0fng = new C0FNG(fArrLIZ) { // from class: X.0FMC
                public final float[] LIZ;
                public final int[] LIZIZ = new int[2];

                {
                    this.LIZ = fArrLIZ;
                }

                @Override // X.C0FNG
                public final void LIZ(View view, float[] fArr) {
                    C0EUY.LJ(fArr);
                    LIZIZ(view, fArr);
                }

                public final void LIZIZ(View view, float[] fArr) {
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        LIZIZ((View) parent, fArr);
                        float[] fArr2 = this.LIZ;
                        C0EUY.LJ(fArr2);
                        C0EUY.LJIIIIZZ(fArr2, -view.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
                        AndroidComposeView_androidKt.LIZIZ(fArr, fArr2);
                        float left = view.getLeft();
                        float top = view.getTop();
                        float[] fArr3 = this.LIZ;
                        C0EUY.LJ(fArr3);
                        C0EUY.LJIIIIZZ(fArr3, left, top);
                        AndroidComposeView_androidKt.LIZIZ(fArr, fArr3);
                    } else {
                        int[] iArr = this.LIZIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                        float[] fArr4 = this.LIZ;
                        C0EUY.LJ(fArr4);
                        C0EUY.LJIIIIZZ(fArr4, -view.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
                        AndroidComposeView_androidKt.LIZIZ(fArr, fArr4);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float[] fArr5 = this.LIZ;
                        C0EUY.LJ(fArr5);
                        C0EUY.LJIIIIZZ(fArr5, f, f2);
                        AndroidComposeView_androidKt.LIZIZ(fArr, fArr5);
                    }
                    Matrix matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
                    if (!matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.isIdentity()) {
                        C392810FLo.LIZIZ(matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix, this.LIZ);
                        AndroidComposeView_androidKt.LIZIZ(fArr, this.LIZ);
                    }
                }
            };
        }
        this.p2 = c0fng;
        setWillNotDraw(false);
        setFocusable(true);
        if (i2 >= 26) {
            C0FNN.LIZ.LIZ(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        ViewCompat.setAccessibilityDelegate(this, androidComposeViewAccessibilityDelegateCompat);
        C0FN7.LJIIIIZZ.getClass();
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().LJIIJJI(this);
        if (i2 >= 29) {
            C0FNS.LIZ.LIZ(this);
        }
        this.v2 = new InterfaceC390380FCf() { // from class: X.0FCd
            {
                InterfaceC390350FCc.LIZ.getClass();
            }

            @Override // X.InterfaceC390380FCf
            public final void LIZ(InterfaceC390350FCc interfaceC390350FCc) {
                if (interfaceC390350FCc == null) {
                    InterfaceC390350FCc.LIZ.getClass();
                    interfaceC390350FCc = C390340FCb.LIZIZ;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    C390370FCe.LIZ.LIZ(this.LIZ, interfaceC390350FCc);
                }
            }
        };
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.o;
        androidComposeViewAccessibilityDelegateCompat.getClass();
        C0FM3.LIZ.LIZIZ(androidComposeViewAccessibilityDelegateCompat, jArr, iArr, consumer);
    }

    @Override // X.C0FK8
    public final void LJIILLIIL(LayoutNode layoutNode, boolean z, boolean z2) {
        if (z) {
            if (this.G.LJIILIIL(layoutNode, z2)) {
                LJJIIJZLJL(null);
            }
        } else {
            if (!this.G.LJIILL(layoutNode, z2)) {
                return;
            }
            LJJIIJZLJL(null);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        C0FKB c0fkbYa = getFocusOwner().Ya();
        c0fkbYa.LIZIZ.LIZIZ(new ALambdaS122S0110000_8(z, this, 0));
        if (c0fkbYa.LIZJ) {
            if (z) {
                getFocusOwner().bb();
                return;
            } else {
                getFocusOwner().Ta();
                return;
            }
        }
        try {
            c0fkbYa.LIZJ = true;
            if (z) {
                getFocusOwner().bb();
            } else {
                getFocusOwner().Ta();
            }
        } finally {
            c0fkbYa.LIZIZ();
        }
    }

    @Override // X.C0FK8
    public final void LJFF(LayoutNode layoutNode, boolean z, boolean z2, boolean z3) {
        if (z) {
            if (this.G.LJIILJJIL(layoutNode, z2) && z3) {
                LJJIIJZLJL(layoutNode);
                return;
            }
            return;
        }
        if (!this.G.LJIILLIIL(layoutNode, z2) || !z3) {
            return;
        }
        LJJIIJZLJL(layoutNode);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(android.view.MotionEvent r21, int r22, long r23, boolean r25) {
        /*
            r20 = this;
            r3 = r21
            int r1 = r3.getActionMasked()
            r0 = 1
            r8 = r22
            if (r1 == r0) goto L1f
            r0 = 6
            if (r1 != r0) goto L29
            int r6 = r3.getActionIndex()
        L12:
            int r9 = r3.getPointerCount()
            if (r6 < 0) goto L1d
            r0 = 1
        L19:
            int r9 = r9 - r0
            if (r9 != 0) goto L2b
            return
        L1d:
            r0 = 0
            goto L19
        L1f:
            r0 = 9
            if (r8 == r0) goto L29
            r0 = 10
            if (r8 == r0) goto L29
            r6 = 0
            goto L12
        L29:
            r6 = -1
            goto L12
        L2b:
            android.view.MotionEvent$PointerProperties[] r10 = new android.view.MotionEvent.PointerProperties[r9]
            r1 = 0
        L2e:
            if (r1 >= r9) goto L3a
            android.view.MotionEvent$PointerProperties r0 = new android.view.MotionEvent$PointerProperties
            r0.<init>()
            r10[r1] = r0
            int r1 = r1 + 1
            goto L2e
        L3a:
            android.view.MotionEvent$PointerCoords[] r11 = new android.view.MotionEvent.PointerCoords[r9]
            r1 = 0
        L3d:
            if (r1 >= r9) goto L49
            android.view.MotionEvent$PointerCoords r0 = new android.view.MotionEvent$PointerCoords
            r0.<init>()
            r11[r1] = r0
            int r1 = r1 + 1
            goto L3d
        L49:
            r5 = 0
        L4a:
            r2 = r20
            if (r5 >= r9) goto L7b
            if (r6 < 0) goto L79
            if (r5 < r6) goto L79
            r1 = 1
        L53:
            int r1 = r1 + r5
            r0 = r10[r5]
            r3.getPointerProperties(r1, r0)
            r4 = r11[r5]
            r3.getPointerCoords(r1, r4)
            float r1 = r4.x
            float r0 = r4.y
            long r0 = X.C0EX3.LIZ(r1, r0)
            long r1 = r2.LIZLLL(r0)
            float r0 = X.C0EYM.LIZLLL(r1)
            r4.x = r0
            float r0 = X.C0EYM.LJ(r1)
            r4.y = r0
            int r5 = r5 + 1
            goto L4a
        L79:
            r1 = 0
            goto L53
        L7b:
            if (r25 == 0) goto Lc5
            r13 = 0
        L7e:
            long r6 = r3.getDownTime()
            long r4 = r3.getEventTime()
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = r23
            if (r0 != 0) goto Lc0
            r4 = r6
        L8d:
            int r12 = r3.getMetaState()
            float r14 = r3.getXPrecision()
            float r15 = r3.getYPrecision()
            int r16 = r3.getDeviceId()
            int r17 = r3.getEdgeFlags()
            int r18 = r3.getSource()
            int r19 = r3.getFlags()
            android.view.MotionEvent r4 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            X.0FM0 r0 = r2.f5081t
            X.0Edx r3 = r0.LIZ(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            X.0Edr r1 = r2.u
            r0 = 1
            r1.LIZ(r3, r2, r0)
            r4.recycle()
            return
        Lc0:
            long r4 = r3.getDownTime()
            goto L8d
        Lc5:
            int r13 = r3.getButtonState()
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.LJJIIZI(android.view.MotionEvent, int, long, boolean):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.G.LJII(this.g2);
        this.E = null;
        LJJIJ();
        if (this.C != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }
}
