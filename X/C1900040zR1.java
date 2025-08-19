package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900040zR1 extends TouchDelegate {
    public final int LIZ;
    public final int LIZIZ;
    public final ViewGroup LIZJ;
    public final View LIZLLL;
    public final Rect LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        int i;
        int i2;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LIZLLL.isShown() || !this.LIZLLL.isEnabled()) {
            return false;
        }
        C847350X5u.LIZIZ(this.LIZJ, this.LIZLLL, (Rect) this.LJI.getValue());
        Rect rect = (Rect) this.LJI.getValue();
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
            Rect rect2 = this.LJ;
            if (rect2 == null) {
                int i11 = i / 2;
                rect.left = i6 - i11;
                int i12 = i2 / 2;
                rect.top = i9 - i12;
                rect.right = i5 + i11;
                rect.bottom = i8 + i12;
            } else {
                rect.left = i6 - rect2.left;
                rect.top = i9 - rect2.top;
                rect.right = i5 + rect2.right;
                rect.bottom = i8 + rect2.bottom;
            }
        }
        ((Rect) this.LJII.getValue()).set((Rect) this.LJI.getValue());
        ((Rect) this.LJII.getValue()).inset(-((Number) this.LJIIIIZZ.getValue()).intValue(), -((Number) this.LJIIIIZZ.getValue()).intValue());
        int x = (int) event.getX();
        int y = (int) event.getY();
        int action = event.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action != 1 && action != 2) {
                if (action != 3) {
                    return false;
                }
                z = this.LJFF;
                this.LJFF = false;
                z2 = true;
            } else {
                z = this.LJFF;
                if (!z) {
                    return false;
                }
                if (!((Rect) this.LJII.getValue()).contains(x, y)) {
                    z2 = false;
                }
            }
            if (!z) {
                return false;
            }
        } else {
            if (!((Rect) this.LJI.getValue()).contains(x, y)) {
                return false;
            }
            this.LJFF = true;
            z2 = true;
        }
        View view = this.LIZLLL;
        if (z2) {
            event.setLocation(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        } else {
            float f = -(((Number) this.LJIIIIZZ.getValue()).intValue() * 2);
            event.setLocation(f, f);
        }
        return view.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1900040zR1(int i, int i2, Rect rect, View mDelegateView, ViewGroup mParent) {
        super(new Rect(), mDelegateView);
        Intrinsics.checkNotNullParameter(mParent, "mParent");
        Intrinsics.checkNotNullParameter(mDelegateView, "mDelegateView");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = mParent;
        this.LIZLLL = mDelegateView;
        this.LJ = rect;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(675));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 445));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 444));
    }
}
