package androidx.compose.ui.window;

import X.AbstractC2386651IOe;
import X.C0EYM;
import X.C0F47;
import X.C0F5S;
import X.C0FCV;
import X.C0FMT;
import X.C0FOC;
import X.C0FQP;
import X.C1IOV;
import X.C371070EZy;
import X.C385950Exy;
import X.C385960Exz;
import X.C386400Eyh;
import X.C387380F0r;
import X.C388910F6o;
import X.C389850FAe;
import X.C393030FMk;
import X.InterfaceC371120Ea3;
import X.InterfaceC372210Ebo;
import X.InterfaceC388040F3f;
import X.InterfaceC393010FMi;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes54.dex */
public final class PopupLayout extends AbstractComposeView {
    public static final Function1<PopupLayout, Unit> A = AFLambdaS360S0000000_8.get$arr$(124);
    public Function0<Unit> i;
    public C0FMT j;
    public String k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC393010FMi f5088m;
    public final WindowManager n;
    public final WindowManager.LayoutParams o;
    public InterfaceC388040F3f p;
    public LayoutDirection q;
    public final ParcelableSnapshotMutableState r;
    public final ParcelableSnapshotMutableState s;

    /* renamed from: t, reason: collision with root package name */
    public C0FCV f5089t;
    public final DerivedSnapshotState u;
    public final Rect v;
    public final SnapshotStateObserver w;
    public final ParcelableSnapshotMutableState x;
    public boolean y;
    public final int[] z;

    public PopupLayout() {
        throw null;
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.o;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.q;
    }

    public final InterfaceC388040F3f getPositionProvider() {
        return this.p;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.y;
    }

    public final String getTestTag() {
        return this.k;
    }

    private final Function2<C0F5S, Integer, Unit> getContent() {
        return (Function2) this.x.getValue();
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final InterfaceC372210Ebo getParentLayoutCoordinates() {
        return (InterfaceC372210Ebo) this.s.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final C0F47 m72getPopupContentSizebOM6tXw() {
        return (C0F47) this.r.getValue();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SnapshotStateObserver snapshotStateObserver = this.w;
        snapshotStateObserver.getClass();
        snapshotStateObserver.LJI = C0FQP.LIZJ(snapshotStateObserver.LIZLLL);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0FOC c0foc = this.w.LJI;
        if (c0foc != null) {
            c0foc.dispose();
        }
        this.w.LIZ();
    }

    private final int getDisplayHeight() {
        return MathKt__MathJVMKt.roundToInt(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return MathKt__MathJVMKt.roundToInt(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0FCV, java.lang.Object] */
    public final void LJIIIIZZ() {
        InterfaceC372210Ebo parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null) {
            return;
        }
        long jLIZ = parentLayoutCoordinates.LIZ();
        long jLJJIZ = parentLayoutCoordinates.LJJIZ(C0EYM.LIZIZ);
        long jLIZ2 = C371070EZy.LIZ(MathKt__MathJVMKt.roundToInt(C0EYM.LIZLLL(jLJJIZ)), MathKt__MathJVMKt.roundToInt(C0EYM.LJ(jLJJIZ)));
        final int i = (int) (jLIZ2 >> 32);
        final int iLIZJ = C387380F0r.LIZJ(jLIZ2);
        final int i2 = ((int) (jLIZ >> 32)) + i;
        final int iLIZJ2 = C387380F0r.LIZJ(jLIZ2) + C0F47.LIZIZ(jLIZ);
        ?? r5 = new Object(i, iLIZJ, i2, iLIZJ2) { // from class: X.0FCV
            public final int LIZ;
            public final int LIZIZ;
            public final int LIZJ;
            public final int LIZLLL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0FCV)) {
                    return false;
                }
                C0FCV c0fcv = (C0FCV) obj;
                return this.LIZ == c0fcv.LIZ && this.LIZIZ == c0fcv.LIZIZ && this.LIZJ == c0fcv.LIZJ && this.LIZLLL == c0fcv.LIZLLL;
            }

            public final int hashCode() {
                return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IntRect.fromLTRB(");
                sb.append(this.LIZ);
                sb.append(", ");
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append(this.LIZJ);
                sb.append(", ");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = i;
                this.LIZIZ = iLIZJ;
                this.LIZJ = i2;
                this.LIZLLL = iLIZJ2;
            }
        };
        if (!Intrinsics.areEqual((Object) r5, this.f5089t)) {
            this.f5089t = r5;
            LJIIJ();
        }
    }

    public final void LJIIJ() {
        C0F47 c0f47M72getPopupContentSizebOM6tXw;
        final C0FCV c0fcv = this.f5089t;
        if (c0fcv != null && (c0f47M72getPopupContentSizebOM6tXw = m72getPopupContentSizebOM6tXw()) != null) {
            final long j = c0f47M72getPopupContentSizebOM6tXw.LIZ;
            Rect rect = this.v;
            this.f5088m.LIZJ(rect, this.l);
            C385950Exy c385950Exy = AndroidPopup_androidKt.LIZ;
            final long jLIZ = C386400Eyh.LIZ(rect.right - rect.left, rect.bottom - rect.top);
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = C387380F0r.LIZIZ;
            this.w.LIZLLL(this, new Function0<Unit>() { // from class: androidx.compose.ui.window.PopupLayout$updatePosition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    longRef.element = this.getPositionProvider().LIZ(c0fcv, jLIZ, this.getParentLayoutDirection(), j);
                    return Unit.INSTANCE;
                }
            }, A);
            WindowManager.LayoutParams layoutParams = this.o;
            long j2 = longRef.element;
            layoutParams.x = (int) (j2 >> 32);
            layoutParams.y = C387380F0r.LIZJ(j2);
            if (this.j.LJ) {
                this.f5088m.LIZ((int) (jLIZ >> 32), C0F47.LIZIZ(jLIZ), this);
            }
            this.f5088m.LIZIZ(this.n, this, this.o);
        }
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.q = layoutDirection;
    }

    public final void setPositionProvider(InterfaceC388040F3f interfaceC388040F3f) {
        this.p = interfaceC388040F3f;
    }

    public final void setTestTag(String str) {
        this.k = str;
    }

    private final void setContent(Function2<? super C0F5S, ? super Integer, Unit> function2) {
        this.x.setValue(function2);
    }

    private final void setParentLayoutCoordinates(InterfaceC372210Ebo interfaceC372210Ebo) {
        this.s.setValue(interfaceC372210Ebo);
    }

    public final void LJIIIZ(InterfaceC372210Ebo interfaceC372210Ebo) {
        setParentLayoutCoordinates(interfaceC372210Ebo);
        LJIIIIZZ();
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m73setPopupContentSizefhxjrPA(C0F47 c0f47) {
        this.r.setValue(c0f47);
    }

    private final void setClippingEnabled(boolean z) {
        int i;
        if (z) {
            i = this.o.flags & (-513);
        } else {
            i = this.o.flags | 512;
        }
        WindowManager.LayoutParams layoutParams = this.o;
        layoutParams.flags = i;
        this.f5088m.LIZIZ(this.n, this, layoutParams);
    }

    private final void setIsFocusable(boolean z) {
        int i;
        if (!z) {
            i = this.o.flags | 8;
        } else {
            i = this.o.flags & (-9);
        }
        WindowManager.LayoutParams layoutParams = this.o;
        layoutParams.flags = i;
        this.f5088m.LIZIZ(this.n, this, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setSecurePolicy(androidx.compose.ui.window.SecureFlagPolicy r5) {
        /*
            r4 = this;
            android.view.View r1 = r4.l
            X.0Exy r0 = androidx.compose.ui.window.AndroidPopup_androidKt.LIZ
            android.view.View r0 = r1.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r0 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r0 == 0) goto L49
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
        L12:
            r3 = 1
            if (r1 == 0) goto L47
            int r0 = r1.flags
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L47
            r2 = 1
        L1c:
            int[] r1 = X.C393290FNk.LIZ
            int r0 = r5.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L40
            r0 = 2
            if (r1 == r0) goto L2e
            r0 = 3
            if (r1 != r0) goto L4b
            if (r2 == 0) goto L40
        L2e:
            android.view.WindowManager$LayoutParams r0 = r4.o
            int r0 = r0.flags
            r0 = r0 | 8192(0x2000, float:1.14794E-41)
        L34:
            android.view.WindowManager$LayoutParams r2 = r4.o
            r2.flags = r0
            X.0FMi r1 = r4.f5088m
            android.view.WindowManager r0 = r4.n
            r1.LIZIZ(r0, r4, r2)
            return
        L40:
            android.view.WindowManager$LayoutParams r0 = r4.o
            int r0 = r0.flags
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            goto L34
        L47:
            r2 = 0
            goto L1c
        L49:
            r1 = 0
            goto L12
        L4b:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.PopupLayout.setSecurePolicy(androidx.compose.ui.window.SecureFlagPolicy):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.j.LIZIZ) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0<Unit> function0 = this.i;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            X.0FMT r0 = r4.j
            boolean r0 = r0.LIZJ
            if (r0 != 0) goto L15
            boolean r3 = super.onTouchEvent(r5)
        La:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L77
            boolean r1 = r0.booleanValue()
            goto L65
        L15:
            r3 = 1
            if (r5 == 0) goto L60
            int r0 = r5.getAction()
            if (r0 != 0) goto L51
            float r0 = r5.getX()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L49
            float r1 = r5.getX()
            int r0 = r4.getWidth()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L49
            float r0 = r5.getY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L49
            float r1 = r5.getY()
            int r0 = r4.getHeight()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L51
        L49:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4.i
            if (r0 == 0) goto La
            r0.invoke()
            goto La
        L51:
            int r1 = r5.getAction()
            r0 = 4
            if (r1 != r0) goto L60
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4.i
            if (r0 == 0) goto La
            r0.invoke()
            goto La
        L60:
            boolean r3 = super.onTouchEvent(r5)
            goto La
        L65:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L76
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L76
            defpackage.v2.LIZJ(r1, r5, r4)     // Catch: java.lang.Exception -> L76
        L76:
            return r1
        L77:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.PopupLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJI(AbstractC2386651IOe abstractC2386651IOe, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        setParentCompositionContext(abstractC2386651IOe);
        setContent(function2);
        this.y = true;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void LJ(int i, int i2) {
        if (this.j.LJI) {
            super.LJ(i, i2);
        } else {
            super.LJ(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void LIZ(C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-857613600);
        getContent().invoke(composerImplLJIJJLI, 0);
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(this, i, 7);
        }
    }

    public final void LJII(Function0<Unit> function0, C0FMT c0fmt, String str, LayoutDirection layoutDirection) {
        this.i = function0;
        if (c0fmt.LJI && !this.j.LJI) {
            WindowManager.LayoutParams layoutParams = this.o;
            layoutParams.width = -2;
            layoutParams.height = -2;
            this.f5088m.LIZIZ(this.n, this, layoutParams);
        }
        this.j = c0fmt;
        this.k = str;
        setIsFocusable(c0fmt.LIZ);
        setSecurePolicy(c0fmt.LIZLLL);
        setClippingEnabled(c0fmt.LJFF);
        int i = C389850FAe.LIZ[layoutDirection.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i2 = 0;
        }
        super.setLayoutDirection(i2);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void LIZLLL(int i, int i2, int i3, int i4, boolean z) {
        View childAt;
        super.LIZLLL(i, i2, i3, i4, z);
        if (this.j.LJI || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.o.width = childAt.getMeasuredWidth();
        this.o.height = childAt.getMeasuredHeight();
        this.f5088m.LIZIZ(this.n, this, this.o);
    }

    public PopupLayout(Function0 function0, C0FMT c0fmt, String str, View view, InterfaceC371120Ea3 interfaceC371120Ea3, InterfaceC388040F3f interfaceC388040F3f, UUID uuid) {
        C393030FMk c393030FMk;
        if (Build.VERSION.SDK_INT >= 29) {
            c393030FMk = new C393030FMk() { // from class: X.0FMa
                @Override // X.C393030FMk, X.InterfaceC393010FMi
                public final void LIZ(int i, int i2, View view2) {
                    view2.setSystemGestureExclusionRects(CollectionsKt__CollectionsKt.mutableListOf(new Rect(0, 0, i, i2)));
                }
            };
        } else {
            c393030FMk = new C393030FMk();
        }
        super(view.getContext());
        this.i = function0;
        this.j = c0fmt;
        this.k = str;
        this.l = view;
        this.f5088m = c393030FMk;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.n = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = (layoutParams.flags & (-8552473)) | 262144;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.__res_0x7f1122f5));
        this.o = layoutParams;
        this.p = interfaceC388040F3f;
        this.q = LayoutDirection.Ltr;
        C388910F6o.LJIILIIL();
        this.r = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.s = C388910F6o.LJ(null, C385960Exz.LIZ);
        this.u = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, 64));
        this.v = new Rect();
        this.w = new SnapshotStateObserver(new ALambdaS892S0100000_8(this, 89));
        setId(android.R.id.content);
        SceneContextHookUtil.setViewInvokePoint(this, "androidx.compose.ui.window.PopupLayout.<init>()");
        ViewTreeLifecycleOwner.LIZ(this, ViewTreeLifecycleOwner.get(view));
        ViewTreeViewModelStoreOwner.LIZ(this, ViewTreeViewModelStoreOwner.get(view));
        ViewTreeSavedStateRegistryOwner.LIZ(this, ViewTreeSavedStateRegistryOwner.get(view));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Popup:");
        sb.append(uuid);
        setTag(R.id.ev3, StringBuilderCache.release(sb));
        setClipChildren(false);
        setElevation(interfaceC371120Ea3.LJJLIIIJJIZ(8));
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.0FMY
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                outline.setRect(0, 0, view2.getWidth(), view2.getHeight());
                outline.setAlpha(0.0f);
            }
        });
        ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$AndroidPopup_androidKt.LIZ;
        C388910F6o.LJIILIIL();
        this.x = C388910F6o.LJ(composableLambdaImpl, C385960Exz.LIZ);
        this.z = new int[2];
    }
}
