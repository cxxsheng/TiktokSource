package X;

import com.ss.android.ugc.aweme.mate.apply.MateApplyStatusEnum;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0Es5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382300Es5 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(User user) {
        if (user == null) {
            return -1;
        }
        if (!C19315810an.LIZIZ(user) && C19315810an.LJIIJ(user)) {
            return 3;
        }
        return user.getFollowStatus();
    }

    public static String LIZIZ(int i) {
        if (i == MateApplyStatusEnum.MATE_APPLY_ADDED_FIRST.getValue()) {
            return "add_pass";
        }
        if (i == MateApplyStatusEnum.MATE_APPLY_ADDED_AGREED.getValue()) {
            return "added_pass";
        }
        if (i == MateApplyStatusEnum.MATE_APPLY_NEED_CHECK.getValue()) {
            return "added_nopass";
        }
        if (i == MateApplyStatusEnum.MATE_APPLY_CHECKING.getValue()) {
            return "add_nopass";
        }
        if (i == MateApplyStatusEnum.MATE_APPLY_ADD_EXPIRED.getValue()) {
            return "add_expire";
        }
        if (i == MateApplyStatusEnum.MATE_APPLY_ADDED_EXPIRED.getValue()) {
            return "added_expire";
        }
        MateApplyStatusEnum.MATE_APPLY_DEFAULT.getValue();
        return "unknow";
    }
}
