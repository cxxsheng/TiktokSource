package X;

import com.bytedance.squirtle.security.jump.api.JudgeType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0iAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236510iAo {
    public static final String LIZ(JudgeType judgeType) {
        switch (C1236650iB2.LIZ[judgeType.ordinal()]) {
            case 1:
                return "probe_check";
            case 2:
                return "precision_check";
            case 3:
                return "seclink_check";
            case 4:
                return "white_list";
            case 5:
                return "uncaught";
            case 6:
                return "ruler_check";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
