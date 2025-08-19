package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.locallife.dito.Dito;
import defpackage.v2;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16WL, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16WL extends RecyclerView {
    public final Map<String, Method> a;
    public InterfaceC1917920ztr b;
    public Function1<? super MotionEvent, Unit> c;
    public int d;
    public final Lazy e;
    public int f;
    public volatile boolean g;
    public final ConcurrentHashMap<String, Boolean> h;

    public void LJJI(int i) {
    }

    public final InterfaceC1917920ztr getDitoNestedRecycleViewExtension() {
        return this.b;
    }

    public final boolean getEnableScroll() {
        return this.g;
    }

    public final int getNestedTotalScrollY() {
        return this.d;
    }

    public final Function1<MotionEvent, Unit> getOnTouchEventCallback() {
        return this.c;
    }

    public final int getSmoothScrollToTargetPosition() {
        return this.f;
    }

    public final OverScroller getFlingOverScroll() {
        return this.mViewFlinger.mOverScroller;
    }

    public final List<RecyclerView.OnScrollListener> getNestedChildScrollListeners() {
        return (List) this.e.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void consumePendingUpdateOperations() {
        int targetPosition;
        super.consumePendingUpdateOperations();
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null && layoutManager.isSmoothScrolling()) {
            RecyclerView.SmoothScroller smoothScroller = layoutManager.mSmoothScroller;
            if (smoothScroller != null) {
                targetPosition = smoothScroller.getTargetPosition();
            } else {
                targetPosition = -1;
            }
            this.f = targetPosition;
        }
    }

    public final void LJJIFFI(int i) {
        setScrollStateSafely(i);
    }

    public final void setDitoNestedRecycleViewExtension(InterfaceC1917920ztr interfaceC1917920ztr) {
        this.b = interfaceC1917920ztr;
    }

    public final void setEnableScroll(boolean z) {
        this.g = z;
    }

    public final void setNestedTotalScrollY(int i) {
        this.d = i;
    }

    public final void setOnTouchEventCallback(Function1<? super MotionEvent, Unit> function1) {
        this.c = function1;
    }

    public final void setSmoothScrollToTargetPosition(int i) {
        this.f = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i) {
        super.setScrollState(i);
        if (i == 0) {
            this.f = -1;
        }
    }

    private final void setScrollStateSafely(int i) {
        try {
            setScrollState(i);
        } catch (Throwable unused) {
            Dito dito = Dito.LIZ;
            if (C1912680zlP.LJIIJ().getDisableScrollMethodCompatible()) {
                return;
            }
            LJJ("setScrollState", Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Function1<? super MotionEvent, Unit> function1;
        if (motionEvent != null && (function1 = this.c) != null) {
            function1.invoke(motionEvent);
        }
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

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void absorbGlows(int i, int i2) {
        LJJI(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WL(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(1));
        this.f = -1;
        this.g = true;
        this.h = new ConcurrentHashMap<>();
    }

    private final void LJJ(String str, Object... objArr) {
        Object objCreateFailure;
        Method method;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
            Object obj = linkedHashMap.get(str);
            Object obj2 = obj;
            if (obj == null) {
                Method[] declaredMethods = RecyclerView.class.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "RecyclerView::class.java.declaredMethods");
                int length = declaredMethods.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Method method2 = declaredMethods[i];
                        if (Intrinsics.areEqual(method2.getName(), str)) {
                            method2.setAccessible(true);
                            method = method2;
                            break;
                        }
                        i++;
                    } else {
                        method = null;
                        break;
                    }
                }
                linkedHashMap.put(str, method);
                obj2 = method;
            }
            objCreateFailure = (Method) obj2;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Method method3 = (Method) objCreateFailure;
        if (method3 != null) {
            try {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, this, new Object[]{objArr});
            } catch (Throwable th2) {
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return;
            }
        }
        Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
    }

    public final void LJIJJLI(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        consumed[0] = 0;
        consumed[1] = 1;
        try {
            scrollStep(0, i, consumed);
        } catch (Throwable unused) {
            Dito dito = Dito.LIZ;
            if (!C1912680zlP.LJIIJ().getDisableScrollMethodCompatible()) {
                LJJ("scrollStep", 0, Integer.valueOf(i), consumed);
            }
        }
        int i2 = consumed[0];
        int i3 = consumed[1];
        if (i2 != 0 || i3 != 0) {
            try {
                dispatchOnScrolled(i2, i3);
            } catch (Throwable unused2) {
                Dito dito2 = Dito.LIZ;
                if (!C1912680zlP.LJIIJ().getDisableScrollMethodCompatible()) {
                    LJJ("dispatchOnScrolled", Integer.valueOf(i2), Integer.valueOf(i3));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WL(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(1));
        this.f = -1;
        this.g = true;
        this.h = new ConcurrentHashMap<>();
    }
}
