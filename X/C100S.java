package X;

import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100S, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100S {
    public static final List<FriendList> LIZ(List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (User user : list) {
            FriendList friendList = new FriendList();
            user.newFriendType = 1;
            friendList.setUser(user);
            arrayList.add(friendList);
        }
        return arrayList;
    }
}
