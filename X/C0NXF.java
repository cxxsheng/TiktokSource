package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NXF<T extends View> {
    public final T LIZ;
    public C0NXG LIZIZ;

    public C0NXF(ShopContainerType type, T view) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        C0NXG c0nxg = C0NXG.LJFF;
        this.LIZIZ = C0NXG.LJFF;
    }

    public final boolean LIZ(C0NXG newConfig, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (!Intrinsics.areEqual(newConfig, this.LIZIZ)) {
            this.LIZIZ = newConfig;
            if (z) {
                ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.width = newConfig.LIZ;
                    marginLayoutParams.height = newConfig.LIZIZ;
                    Rect rect = newConfig.LIZJ;
                    marginLayoutParams.topMargin = rect.top;
                    marginLayoutParams.bottomMargin = rect.bottom;
                    marginLayoutParams.rightMargin = rect.right;
                    marginLayoutParams.leftMargin = rect.left;
                }
                this.LIZ.requestLayout();
                return true;
            }
            return true;
        }
        return false;
    }
}
