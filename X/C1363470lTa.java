package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;

/* renamed from: X.0lTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363470lTa {
    public static int LIZ = -1;
    public static final int LIZIZ;
    public static final boolean LIZJ;

    static {
        int iDp2px;
        if (LIZJ) {
            iDp2px = UnitUtils.dp2px(35.0d);
        } else {
            iDp2px = UnitUtils.dp2px(70.0d);
        }
        LIZIZ = iDp2px;
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_new_style_dislike", 31744, 0) != 1) {
            z = false;
        }
        LIZJ = z;
    }
}
