package X;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartTwoRevNestedScrollView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360460Dxx extends C360540Dy5 {
    public final Rect LIZJ;
    public final Rect LIZLLL;
    public final /* synthetic */ CartTwoRevNestedScrollView LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C360460Dxx(CartTwoRevNestedScrollView cartTwoRevNestedScrollView) {
        this.LJ = cartTwoRevNestedScrollView;
        Context context = cartTwoRevNestedScrollView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context);
        this.LIZJ = new Rect();
        this.LIZLLL = new Rect();
    }

    public final boolean LIZ(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return false;
        }
        this.LJ.getGlobalVisibleRect(this.LIZJ);
        recyclerView.getGlobalVisibleRect(this.LIZLLL);
        Rect rect = this.LIZJ;
        if (rect.top != this.LIZLLL.top || rect.height() != this.LIZLLL.height()) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(RecyclerView recyclerView) {
        RecyclerView.OnScrollListener firstFpsHook = this.LJ.getFirstFpsHook();
        if (firstFpsHook != null && recyclerView != null) {
            recyclerView.removeOnScrollListener(firstFpsHook);
        }
        RecyclerView.OnScrollListener secondFpsHook = this.LJ.getSecondFpsHook();
        if (secondFpsHook != null) {
            if (recyclerView != null) {
                recyclerView.removeOnScrollListener(secondFpsHook);
            } else {
                return;
            }
        } else if (recyclerView == null) {
            return;
        }
        recyclerView.removeOnScrollListener(this.LJ.l);
        recyclerView.removeOnScrollListener(this.LJ.f7202m);
    }
}
