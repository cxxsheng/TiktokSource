package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16WM, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16WM extends RecyclerView {
    public InterfaceC1917910ztq a;
    public Function1<? super MotionEvent, Unit> b;
    public volatile boolean c;
    public final ConcurrentHashMap<String, Boolean> d;
    public int e;
    public final Lazy f;
    public int g;

    public void LJJ(int i) {
    }

    public final InterfaceC1917910ztq getDitoNestedRecycleViewExtension() {
        return this.a;
    }

    public final boolean getEnableScroll() {
        return this.c;
    }

    public final int getNestedTotalScrollY() {
        return this.e;
    }

    public final Function1<MotionEvent, Unit> getOnTouchEventCallback() {
        return this.b;
    }

    public final int getSmoothScrollToTargetPosition() {
        return this.g;
    }

    public final OverScroller getFlingOverScroll() {
        return this.mViewFlinger.mOverScroller;
    }

    public final List<RecyclerView.OnScrollListener> getNestedChildScrollListeners() {
        return (List) this.f.getValue();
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
            this.g = targetPosition;
        }
    }

    public final void setDitoNestedRecycleViewExtension(InterfaceC1917910ztq interfaceC1917910ztq) {
        this.a = interfaceC1917910ztq;
    }

    public final void setEnableScroll(boolean z) {
        this.c = z;
    }

    public final void setNestedTotalScrollY(int i) {
        this.e = i;
    }

    public final void setOnTouchEventCallback(Function1<? super MotionEvent, Unit> function1) {
        this.b = function1;
    }

    public final void setSmoothScrollToTargetPosition(int i) {
        this.g = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i) {
        super.setScrollState(i);
        if (i == 0) {
            this.g = -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Function1<? super MotionEvent, Unit> function1;
        if (motionEvent != null && (function1 = this.b) != null) {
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
        LJJ(i2);
    }

    public final void LJIJJLI(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        consumed[0] = 0;
        consumed[1] = 1;
        scrollStep(0, i, consumed);
        int i2 = consumed[0];
        int i3 = consumed[1];
        if (i2 != 0 || i3 != 0) {
            dispatchOnScrolled(i2, i3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WM(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = new ConcurrentHashMap<>();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(0));
        this.g = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WM(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = new ConcurrentHashMap<>();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(0));
        this.g = -1;
    }
}
