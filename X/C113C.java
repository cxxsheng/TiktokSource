package X;

import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Comparator;

/* renamed from: X.113C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C113C<T> implements Comparator {
    public static final C113C<T> a = new C113C<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        FriendList friendList = (FriendList) obj2;
        CloseFriendsDataService closeFriendsDataService = CloseFriendsDataService.INSTANCE;
        User user = ((FriendList) obj).getUser();
        Integer numValueOf2 = null;
        if (user != null) {
            numValueOf = Integer.valueOf(user.getCloseFriendType());
        } else {
            numValueOf = null;
        }
        int iLIZ = C113E.LIZ(closeFriendsDataService.LJII(numValueOf));
        User user2 = friendList.getUser();
        if (user2 != null) {
            numValueOf2 = Integer.valueOf(user2.getCloseFriendType());
        }
        return C113E.LIZ(closeFriendsDataService.LJII(numValueOf2)) - iLIZ;
    }
}
