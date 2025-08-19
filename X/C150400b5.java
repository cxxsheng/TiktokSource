package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("fix_comment_survey_viewholder_exp")
/* renamed from: X.00b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C150400b5 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fix_comment_survey_viewholder_exp", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
