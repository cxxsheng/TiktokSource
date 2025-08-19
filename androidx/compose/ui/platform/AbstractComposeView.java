package androidx.compose.ui.platform;

import X.AbstractC2386651IOe;
import X.C0F5S;
import X.C0FH3;
import X.C0FK8;
import X.C0XNL;
import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS945S0100000_8;

/* loaded from: classes54.dex */
public abstract class AbstractComposeView extends ViewGroup {
    public WeakReference<AbstractC2386651IOe> a;
    public IBinder b;
    public WrappedComposition c;
    public AbstractC2386651IOe d;
    public Function0<Unit> e;
    public boolean f;
    public boolean g;
    public boolean h;

    public static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public abstract void LIZ(C0F5S c0f5s, int i);

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean getShowLayoutBounds() {
        return this.f;
    }

    public final boolean getHasComposition() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        if (this.h && !super.isTransitionGroup()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            LIZJ();
        }
    }

    public final void LIZIZ() {
        if (this.g) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot add views to ");
        sb.append(getClass().getSimpleName());
        sb.append("; only Compose content is supported");
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }

    public final void LIZJ() {
        if (this.c == null) {
            try {
                this.g = true;
                this.c = C0FH3.LIZ(this, LJFF(), new ComposableLambdaImpl(-656146368, new ALambdaS945S0100000_8(this, 12), true));
            } finally {
                this.g = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f2  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IOe] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IOe] */
    /* JADX WARN: Type inference failed for: r2v13, types: [X.1IOe] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [X.1IOe] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.1IOe] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.1IOe, androidx.compose.runtime.Recomposer, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC2386651IOe LJFF() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AbstractComposeView.LJFF():X.1IOe");
    }

    public final void setParentCompositionContext(AbstractC2386651IOe abstractC2386651IOe) {
        setParentContext(abstractC2386651IOe);
    }

    public /* synthetic */ AbstractComposeView(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        LIZIZ();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.h = true;
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.b != iBinder) {
            this.b = iBinder;
            this.a = null;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    public final void setShowLayoutBounds(boolean z) {
        this.f = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((C0FK8) childAt).setShowLayoutBounds(z);
        }
    }

    public final void setViewCompositionStrategy(ViewCompositionStrategy viewCompositionStrategy) {
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
        this.e = viewCompositionStrategy.LIZ(this);
    }

    private final void setParentContext(AbstractC2386651IOe abstractC2386651IOe) {
        if (this.d != abstractC2386651IOe) {
            this.d = abstractC2386651IOe;
            if (abstractC2386651IOe != null) {
                this.a = null;
            }
            WrappedComposition wrappedComposition = this.c;
            if (wrappedComposition != null) {
                wrappedComposition.dispose();
                this.c = null;
                if (isAttachedToWindow()) {
                    LIZJ();
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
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
    public final void onMeasure(int i, int i2) {
        LIZJ();
        LJ(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        LIZIZ();
        super.addView(view, layoutParams);
    }

    public void LJ(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        LIZIZ();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        LIZIZ();
        return super.addViewInLayout(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        LIZIZ();
        super.addView(view, i, layoutParams);
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        ViewCompositionStrategy.LIZ.getClass();
        this.e = ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool.LIZIZ.LIZ(this);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        LIZIZ();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        LIZIZ();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LIZLLL(i, i2, i3, i4, z);
    }

    public void LIZLLL(int i, int i2, int i3, int i4, boolean z) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }
}
