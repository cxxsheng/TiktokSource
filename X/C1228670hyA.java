package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228670hyA extends TouchDelegate {
    public final int LIZ;
    public final int LIZIZ;
    public final ViewGroup LIZJ;
    public final View LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        int i;
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZLLL.isShown() || !this.LIZLLL.isEnabled()) {
            return false;
        }
        ViewGroup parent = this.LIZJ;
        View descendant = this.LIZLLL;
        Rect out = (Rect) this.LJFF.getValue();
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(descendant, "descendant");
        Intrinsics.checkNotNullParameter(out, "out");
        out.set(0, 0, descendant.getWidth(), descendant.getHeight());
        ThreadLocal<Matrix> threadLocal = C0QII.LIZ;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        C0QII.LIZ(parent, descendant, matrix);
        ThreadLocal<RectF> threadLocal2 = C0QII.LIZIZ;
        RectF rectF = threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(out);
        matrix.mapRect(rectF);
        out.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
        Rect rect = (Rect) this.LJFF.getValue();
        int i3 = this.LIZ;
        int i4 = this.LIZIZ;
        int i5 = rect.right;
        int i6 = rect.left;
        int i7 = i5 - i6;
        int i8 = rect.bottom;
        int i9 = rect.top;
        int i10 = i8 - i9;
        if (i7 < i3) {
            i = i3 - i7;
        } else {
            i = 0;
        }
        if (i10 < i4) {
            i2 = i4 - i10;
        } else {
            i2 = 0;
        }
        if (i != 0 || i2 != 0) {
            int i11 = i / 2;
            rect.left = i6 - i11;
            int i12 = i2 / 2;
            rect.top = i9 - i12;
            rect.right = i5 + i11;
            rect.bottom = i8 + i12;
        }
        ((Rect) this.LJI.getValue()).set((Rect) this.LJFF.getValue());
        ((Rect) this.LJI.getValue()).inset(-((Number) this.LJII.getValue()).intValue(), -((Number) this.LJII.getValue()).intValue());
        int x = (int) event.getX();
        int y = (int) event.getY();
        int action = event.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action != 1 && action != 2) {
                if (action != 3) {
                    return false;
                }
                z = this.LJ;
                this.LJ = false;
                z2 = true;
            } else {
                z = this.LJ;
                if (!z) {
                    return false;
                }
                if (!((Rect) this.LJI.getValue()).contains(x, y)) {
                    z2 = false;
                }
            }
            if (!z) {
                return false;
            }
        } else {
            if (!((Rect) this.LJFF.getValue()).contains(x, y)) {
                return false;
            }
            this.LJ = true;
            z2 = true;
        }
        View view = this.LIZLLL;
        if (z2) {
            event.setLocation(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        } else {
            float f = -(((Number) this.LJII.getValue()).intValue() * 2);
            event.setLocation(f, f);
        }
        return view.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1228670hyA(int i, int i2, View mDelegateView, ViewGroup mParent) {
        super(new Rect(), mDelegateView);
        Intrinsics.checkNotNullParameter(mParent, "mParent");
        Intrinsics.checkNotNullParameter(mDelegateView, "mDelegateView");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = mParent;
        this.LIZLLL = mDelegateView;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(438));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 433));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 432));
    }
}
