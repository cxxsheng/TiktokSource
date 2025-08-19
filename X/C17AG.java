package X;

import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;

/* renamed from: X.17AG, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AG {
    public static PkPanelType LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return PkPanelType.PK;
            }
            if (num.intValue() == 1) {
                return PkPanelType.Anchor;
            }
            if (num.intValue() == 2) {
                return PkPanelType.GAME;
            }
            return null;
        }
        return null;
    }
}
