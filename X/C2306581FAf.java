package X;

import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPublishState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306581FAf {
    public static final boolean LIZ(IMomentPublishState.SCOPE scope) {
        Intrinsics.checkNotNullParameter(scope, "<this>");
        if (scope != IMomentPublishState.SCOPE.MOMENT_FRIEND_SEE && scope != IMomentPublishState.SCOPE.MOMENT_MATE_SEE) {
            return false;
        }
        return true;
    }
}
