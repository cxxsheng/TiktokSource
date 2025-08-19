package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModelKt;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19425410sT {
    public static final int LIZIZ(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(list)) {
            if (indexedValue.getValue() instanceof C19425510sU) {
                return indexedValue.getIndex();
            }
        }
        return -1;
    }

    public static final int LIZJ(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(list)) {
            if (indexedValue.getValue() instanceof C19425310sS) {
                return indexedValue.getIndex();
            }
        }
        return -1;
    }

    public static final List LIZ(String uid, List list) {
        boolean z;
        User user;
        Object next;
        FriendList friendList;
        String uid2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(uid, "uid");
        ArrayList arrayList = new ArrayList();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        Iterator it = mutableList.iterator();
        while (true) {
            z = false;
            user = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof FriendList) {
                    User user2 = ((FriendList) next).getUser();
                    if (user2 != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (TextUtils.equals(uid2, uid)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelToppingCloseFriend, ");
        sb.append(uid);
        sb.append(", found ");
        if (next != null) {
            z = true;
        }
        sb.append(z);
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        if (next == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancelToppingCloseFriend ");
            sb2.append(uid);
            sb2.append(", but not found");
            RelationLog.i("friends_list_log", StringBuilderCache.release(sb2));
            if (C084000Db.LIZ) {
                arrayList.addAll(mutableList);
            }
            return arrayList;
        }
        CloseFriendsDataCompactService closeFriendsDataCompactService = CloseFriendsDataCompactService.INSTANCE;
        if ((next instanceof FriendList) && (friendList = (FriendList) next) != null) {
            user = friendList.getUser();
        }
        closeFriendsDataCompactService.LIZLLL(user);
        mutableList.remove(next);
        int iLIZIZ = LIZIZ(mutableList);
        int iLIZJ = LIZJ(mutableList);
        if (iLIZIZ == mutableList.size() - 1 || iLIZIZ == iLIZJ - 1) {
            CloseFriendsManageViewModelKt.LJ(mutableList, AFLambdaS396S0000000_38.get$arr$(117));
            iLIZJ--;
        }
        if (iLIZJ >= 0) {
            mutableList.add(iLIZJ + 1, next);
        } else if (iLIZIZ >= 0) {
            mutableList.add(new C19425310sS(""));
            mutableList.add(next);
        }
        arrayList.addAll(mutableList);
        return arrayList;
    }

    public static final List LIZLLL(User user, List list) {
        boolean z;
        User user2;
        Object next;
        Object obj;
        FriendList friendList;
        String uid;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(user, "user");
        String uid2 = user.getUid();
        ArrayList arrayList = new ArrayList();
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        Iterator it = mutableList.iterator();
        while (true) {
            z = false;
            user2 = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof FriendList) {
                    User user3 = ((FriendList) next).getUser();
                    if (user3 != null) {
                        uid = user3.getUid();
                    } else {
                        uid = null;
                    }
                    if (TextUtils.equals(uid, uid2)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toppingCloseFriend, ");
        sb.append(uid2);
        sb.append(", found ");
        if (next != null) {
            z = true;
        }
        sb.append(z);
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
        if (next != null) {
            mutableList.remove(next);
            obj = next;
        } else {
            FriendList friendList2 = new FriendList();
            user.newFriendType = 1;
            friendList2.setUser(user);
            obj = friendList2;
        }
        CloseFriendsDataCompactService closeFriendsDataCompactService = CloseFriendsDataCompactService.INSTANCE;
        if ((obj instanceof FriendList) && (friendList = (FriendList) obj) != null) {
            user2 = friendList.getUser();
        }
        closeFriendsDataCompactService.LIZLLL(user2);
        int iLIZIZ = LIZIZ(mutableList);
        int iLIZJ = LIZJ(mutableList);
        if (iLIZJ == mutableList.size() - 1) {
            CloseFriendsManageViewModelKt.LJ(mutableList, AFLambdaS396S0000000_38.get$arr$(118));
        }
        if (iLIZIZ >= 0) {
            mutableList.add(iLIZIZ + 1, obj);
        } else if (iLIZJ >= 0) {
            mutableList.add(iLIZJ, new C19425510sU());
            mutableList.add(iLIZJ + 1, obj);
        }
        arrayList.addAll(mutableList);
        return arrayList;
    }
}
