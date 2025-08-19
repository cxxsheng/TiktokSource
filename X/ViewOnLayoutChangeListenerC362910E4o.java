package X;

import android.view.View;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;

/* renamed from: X.0E4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnLayoutChangeListenerC362910E4o implements View.OnLayoutChangeListener {
    public final /* synthetic */ ProductListManager a;

    public ViewOnLayoutChangeListenerC362910E4o(ProductListManager productListManager) {
        this.a = productListManager;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        this.a.f.LJIJJLI();
    }
}
