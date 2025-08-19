package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;

/* renamed from: X.0exe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113030exe {
    public static BaseShoppingWidgetAction LIZ() {
        if (C1112980exZ.LIZ() != 0) {
            return C1113010exc.o;
        }
        if (ABManager.getInstance().getIntValue(true, "ec_2x2_widget_order_style", 31744, 0) == 1) {
            return C1113020exd.o;
        }
        return C1113000exb.o;
    }
}
