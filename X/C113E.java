package X;

import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.113E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C113E {
    public static int LIZ(CloseFriendRelationStatus closeFriendRelationStatus) {
        switch (C117G.LIZ[closeFriendRelationStatus.ordinal()]) {
            case 1:
            case 2:
                return 4;
            case 3:
                return 3;
            case 4:
            case 5:
                return 2;
            case 6:
                return 1;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
