package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.api.ReverseCloseFriendsResponse;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsAddReverseListToLastSettings;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102H, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102H {
    public static Pair<String, ? extends User> LJII;
    public boolean LIZIZ;
    public boolean LIZLLL;
    public ReverseCloseFriendsResponse LJI;
    public boolean LIZ = false;
    public String LIZJ = "";
    public final List<FriendList> LJ = new ArrayList();
    public final List<FriendList> LJFF = new ArrayList();

    public final List<FriendList> LIZ(List<? extends FriendList> list, List<? extends FriendList> list2) {
        Set setEmptySet;
        int i;
        Pair<String, ? extends User> pair;
        User second;
        User user;
        int i2;
        List<String> listLJJLIIIJLJLI;
        String uid;
        String uid2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            User user2 = ((FriendList) it.next()).getUser();
            if (user2 != null && (uid2 = user2.getUid()) != null) {
                str = uid2;
            }
            arrayList2.add(str);
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<? extends FriendList> it2 = list2.iterator();
        while (it2.hasNext()) {
            User user3 = it2.next().getUser();
            if (user3 == null || (uid = user3.getUid()) == null) {
                uid = "";
            }
            arrayList3.add(uid);
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList3);
        ReverseCloseFriendsResponse reverseCloseFriendsResponse = this.LJI;
        if (reverseCloseFriendsResponse == null || (listLJJLIIIJLJLI = reverseCloseFriendsResponse.LJJLIIIJLJLI()) == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(listLJJLIIIJLJLI)) == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        if (!setEmptySet.isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                User user4 = ((FriendList) it3.next()).getUser();
                if (user4 != null && user4.getCloseFriendType() == 0) {
                    boolean zContains = CollectionsKt___CollectionsKt.contains(setEmptySet, user4.getUid());
                    if (user4.getIsCloseFriend() == 1) {
                        if (zContains) {
                            i2 = 3;
                        } else {
                            i2 = 1;
                        }
                    } else if (zContains) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    user4.setCloseFriendType(i2);
                }
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
        if (!((Boolean) CloseFriendsAddReverseListToLastSettings.LIZ.getValue()).booleanValue()) {
            i = 0;
            for (FriendList friendList : list) {
                User user5 = friendList.getUser();
                if (user5 != null && user5.getCloseFriendType() == 0 && ((user = friendList.getUser()) == null || user.getIsCloseFriend() != 1)) {
                    break;
                }
                i++;
            }
            i = -1;
        } else {
            i = -1;
        }
        if (this.LJI != null && (pair = LJII) != null && Intrinsics.areEqual(pair.getFirst(), AccountProxyService.userService().getCurUserId()) && (second = pair.getSecond()) != null && StringUtilsKt.isNonNullOrEmpty(second.getUid()) && Intrinsics.areEqual(second.getUid(), this.LIZJ)) {
            if (!CollectionsKt___CollectionsKt.contains(set, second.getUid()) && !CollectionsKt___CollectionsKt.contains(set2, second.getUid())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert notice user to reverse close friends, ");
                sb.append(second.getNickname());
                C103Y.LIZ(StringBuilderCache.release(sb));
                mutableList.add(0, new FriendList(second));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notice user already exist in reverse close friends, skip insert, ");
                sb2.append(second.getNickname());
                C103Y.LIZ(StringBuilderCache.release(sb2));
            }
        }
        if (i >= 0) {
            arrayList.addAll(i, mutableList);
        } else {
            arrayList.addAll(mutableList);
        }
        C103Y.LIZ("mergeFriendsAndReverseCloseFriends finish, " + list.size() + "->" + arrayList.size() + ",insertIndex=" + i);
        return arrayList;
    }
}
