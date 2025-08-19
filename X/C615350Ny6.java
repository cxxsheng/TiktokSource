package X;

import com.bytedance.android.window.shop.widget.popup.entity.WindowPopupActionType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0Ny6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615350Ny6 {
    public static AbstractC615340Ny5 LIZ(C0A9D c0a9d) {
        WindowPopupActionType windowPopupActionType;
        long jLongValue;
        if (c0a9d == null) {
            return null;
        }
        C615410NyC c615410NyC = WindowPopupActionType.Companion;
        String strLIZ = c0a9d.LIZ();
        c615410NyC.getClass();
        if (strLIZ == null || (windowPopupActionType = WindowPopupActionType.mapping.get(strLIZ)) == null) {
            return null;
        }
        int i = C615360Ny7.LIZ[windowPopupActionType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Long lLIZIZ = c0a9d.LIZIZ();
                    if (lLIZIZ != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 2000;
                    }
                    return new C615330Ny4(jLongValue);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new AbstractC615340Ny5() { // from class: X.0Ny9
                {
                    WindowPopupActionType windowPopupActionType2 = WindowPopupActionType.CLOSE_SELF;
                }
            };
        }
        String strLIZJ = c0a9d.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        return new C615370Ny8(strLIZJ);
    }
}
