package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import androidx.core.view.NestedScrollingParent3;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358220DuL extends C283300Awn implements NestedScrollingParent3 {
    public final C357620DtN e;
    public final C360930Dyi f;
    public final Scroller g;
    public int h;
    public int i;
    public int j;
    public final Lazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f1527m;
    public String n;
    public boolean o;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public final C357620DtN getActions() {
        return this.e;
    }

    public final C360930Dyi getObjectContainer() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        this.o = true;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.o = true;
        super.onDetachedFromWindow();
    }

    private final CartViewModel getCartVM() {
        return (CartViewModel) this.k.getValue();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        C360400Dxr.LIZJ(getCartVM(), "productContainerComputeScroll", new Runnable() { // from class: X.0DuM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.g.computeScrollOffset()) {
                    this.a.setTranslationX(r1.g.getCurrX());
                    this.a.invalidate();
                }
            }
        }, null);
    }

    public final void LJII() {
        C357620DtN c357620DtN = this.e;
        if (c357620DtN != null && c357620DtN.LIZ != null && Intrinsics.areEqual(c357620DtN.LIZ.invoke().get(), this)) {
            this.e.LIZIZ.invoke(new WeakReference<>(null));
        }
        this.g.forceFinished(true);
        setTranslationX(0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.o
            r2 = 0
            if (r0 == 0) goto L27
            if (r7 == 0) goto L32
            int r0 = r7.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L33
            int r0 = r1.intValue()
            if (r0 != 0) goto L33
            float r0 = r7.getRawX()
            int r0 = (int) r0
            r6.h = r0
            float r0 = r7.getRawX()
            int r0 = (int) r0
            r6.j = r0
            r6.l = r2
        L27:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L8b
            boolean r5 = r0.booleanValue()
            goto L6c
        L32:
            r1 = 0
        L33:
            r3 = 1
            if (r1 == 0) goto L61
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L61
            float r0 = r7.getRawX()
            int r1 = (int) r0
            r6.h = r1
            int r0 = r6.j
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            android.content.Context r0 = r6.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            if (r1 <= r0) goto L5b
            r6.l = r3
        L5b:
            int r0 = r6.l
            if (r0 != r3) goto L27
        L5f:
            r2 = 1
            goto L27
        L61:
            int r0 = r6.l
            if (r0 == r3) goto L5f
            boolean r0 = super.onInterceptTouchEvent(r7)
            if (r0 == 0) goto L27
            goto L5f
        L6c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L8a
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L7e
            return r5
        L7e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.new7.sl.wid.ProductCardContainerView"
            java.lang.String r0 = "com_bytedance_android_shopping_new_cart_slice_widgets_ProductCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8a:
            return r5
        L8b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C358220DuL.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C357620DtN c357620DtN;
        boolean zOnTouchEvent = false;
        if (motionEvent != null && ((c357620DtN = this.e) == null || c357620DtN.LIZ == null || c357620DtN.LIZ.invoke().get() == null || Intrinsics.areEqual(this.e.LIZ.invoke().get(), this))) {
            int translationX = (int) getTranslationX();
            int rawX = (int) motionEvent.getRawX();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                        }
                    } else {
                        int i = this.h - rawX;
                        this.h = rawX;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setTranslationX(-Math.min(this.i, Math.max(0, i - translationX)));
                    }
                }
                this.h = 0;
                if (Math.abs(translationX) < this.i / 2) {
                    LJI(this, false);
                } else {
                    LJI(this, true);
                }
                zOnTouchEvent = true;
            } else {
                this.h = rawX;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.ProductCardContainerView", "com_bytedance_android_shopping_new_cart_slice_widgets_ProductCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.o = true;
    }

    public static void LJI(C358220DuL c358220DuL, boolean z) {
        Function1<WeakReference<C358220DuL>, Unit> function1;
        int translationX = (int) c358220DuL.getTranslationX();
        if (z) {
            C357620DtN c357620DtN = c358220DuL.e;
            if (c357620DtN != null && (function1 = c357620DtN.LIZIZ) != null) {
                function1.invoke(new WeakReference<>(c358220DuL));
            }
            c358220DuL.g.startScroll(translationX, 0, (-c358220DuL.i) - translationX, 0, CameraPositionSearchWaitTime.DEFAULT);
            for (Object obj : c358220DuL.f1527m) {
                CartViewModel cartVM = c358220DuL.getCartVM();
                if (cartVM != null) {
                    cartVM.Zk1("cart_list_tab_show", null, MapsKt__MapsKt.mapOf(TuplesKt.to("tab_name", obj), TuplesKt.to("product_id", c358220DuL.n)));
                }
            }
        } else {
            c358220DuL.g.startScroll(translationX, 0, -translationX, 0, CameraPositionSearchWaitTime.DEFAULT);
            C357620DtN c357620DtN2 = c358220DuL.e;
            if (c357620DtN2 != null && c357620DtN2.LIZ != null && Intrinsics.areEqual(c357620DtN2.LIZ.invoke().get(), c358220DuL)) {
                c358220DuL.e.LIZIZ.invoke(new WeakReference<>(null));
            }
        }
        c358220DuL.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C358220DuL(Context context, C357620DtN c357620DtN, C360930Dyi c360930Dyi) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = c357620DtN;
        this.f = c360930Dyi;
        this.g = new Scroller(context);
        this.i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 730));
        this.f1527m = CollectionsKt__CollectionsKt.emptyList();
        this.n = "";
        this.o = true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.o = false;
        return true;
    }
}
