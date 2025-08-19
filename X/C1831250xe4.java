package X;

import android.widget.TextView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831250xe4 {
    public static final Map<String, String> LIZ;

    static {
        C965350b7S.LIZ.getClass();
        Map<String, String> mapLJII = C965350b7S.LIZIZ.LJII();
        Intrinsics.checkNotNull(mapLJII);
        LIZ = mapLJII;
    }

    public static void LIZ(C1831260xe5 labelModel, TextView labelView) {
        Intrinsics.checkNotNullParameter(labelModel, "labelModel");
        Intrinsics.checkNotNullParameter(labelView, "labelView");
        String strLJFF = LIZ.get(labelModel.LIZIZ);
        if (strLJFF == null) {
            int i = labelModel.LIZ;
            if (i == 0) {
                strLJFF = labelModel.LIZJ;
            } else {
                strLJFF = C817760Vvn.LJFF(i);
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            }
        }
        labelView.setText(strLJFF);
    }
}
