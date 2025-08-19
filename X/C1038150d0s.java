package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;

/* renamed from: X.0d0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038150d0s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Comment comment) {
        if (comment == null) {
            return false;
        }
        if (DiggNotCheckLoginExperiment.LJ() && !AccountProxyService.userService().isLogin() && C08EC.LIZIZ()) {
            return false;
        }
        return true;
    }
}
