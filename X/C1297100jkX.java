package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297100jkX {
    public static void LIZ(View view, InterfaceC1296940jkH interfaceC1296940jkH) {
        C1306510jzi c1306510jzi;
        Intrinsics.checkNotNullParameter(view, "view");
        while (view != null && !(view instanceof DmtSlidingPaneLayout)) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        if ((view instanceof C1306510jzi) && (c1306510jzi = (C1306510jzi) view) != null) {
            c1306510jzi.setSwipeInterceptor(interfaceC1296940jkH);
        }
    }
}
