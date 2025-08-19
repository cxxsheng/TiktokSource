package X;

import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474860oNF {
    public static boolean LIZ(PanelType panelType) {
        if (panelType != PanelType.PANEL_TYPE_PORTRAIT && panelType != PanelType.PANEL_TYPE_LANDSCAPE) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(PanelType fromType, PanelType toType) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(toType, "toType");
        int i = C1474850oNE.LIZ[fromType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                if (toType == PanelType.PANEL_TYPE_PORTRAIT || toType == PanelType.PANEL_TYPE_X_SCREEN_LOW || toType == PanelType.PANEL_TYPE_X_SCREEN) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (toType == PanelType.PANEL_TYPE_LANDSCAPE) {
            return true;
        }
        return false;
    }
}
