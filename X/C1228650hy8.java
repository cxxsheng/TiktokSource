package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228650hy8 extends TouchDelegate {
    public final int LIZ;
    public final int LIZIZ;
    public final ViewGroup LIZJ;
    public final View LIZLLL;
    public final Rect LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public final Rect LIZ() {
        return (Rect) this.LJI.getValue();
    }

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
        Rect out = LIZ();
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(descendant, "descendant");
        Intrinsics.checkNotNullParameter(out, "out");
        out.set(0, 0, descendant.getWidth(), descendant.getHeight());
        ThreadLocal<Matrix> threadLocal = C0QIJ.LIZ;
        Matrix matrix = threadLocal.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal.set(matrix);
        } else {
            matrix.reset();
        }
        C0QIJ.LIZ(parent, descendant, matrix);
        ThreadLocal<RectF> threadLocal2 = C0QIJ.LIZIZ;
        RectF rectF = threadLocal2.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal2.set(rectF);
        }
        rectF.set(out);
        matrix.mapRect(rectF);
        out.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
        Rect rectLIZ = LIZ();
        int i3 = this.LIZ;
        int i4 = this.LIZIZ;
        int i5 = rectLIZ.right;
        int i6 = rectLIZ.left;
        int i7 = i5 - i6;
        int i8 = rectLIZ.bottom;
        int i9 = rectLIZ.top;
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
            Rect rect = this.LJ;
            if (rect == null) {
                int i11 = i / 2;
                rectLIZ.left = i6 - i11;
                int i12 = i2 / 2;
                rectLIZ.top = i9 - i12;
                rectLIZ.right = i5 + i11;
                rectLIZ.bottom = i8 + i12;
            } else {
                rectLIZ.left = i6 - rect.left;
                rectLIZ.top = i9 - rect.top;
                rectLIZ.right = i5 + rect.right;
                rectLIZ.bottom = i8 + rect.bottom;
            }
        }
        ((Rect) this.LJII.getValue()).set(LIZ());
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
            Rect rectLIZ2 = LIZ();
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bounds: ");
            sb.append(LIZ());
            sb.append(", event: ");
            sb.append(event);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
            if (!rectLIZ2.contains(x, y)) {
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
    public C1228650hy8(int i, int i2, Rect rect, View mDelegateView, ViewGroup mParent) {
        super(new Rect(), mDelegateView);
        Intrinsics.checkNotNullParameter(mParent, "mParent");
        Intrinsics.checkNotNullParameter(mDelegateView, "mDelegateView");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = mParent;
        this.LIZLLL = mDelegateView;
        this.LJ = rect;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1012));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1179));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1178));
    }
}
