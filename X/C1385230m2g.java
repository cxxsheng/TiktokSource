package X;

import Y.AComparatorS82S0000000_29;
import com.ss.android.ugc.aweme.friends.api.SummonFriendApi;
import com.ss.android.ugc.aweme.friends.model.RecentFriendModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385230m2g {
    public static Observable LIZ() {
        SummonFriendApi.SummonFriendService summonFriendService = SummonFriendApi.LIZ;
        Observable map = Observable.just("").subscribeOn(Schedulers.io()).map(new Function() { // from class: X.0m2f
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List<IMUser> listLJIILIIL = IMProxy.get().getContactService().LJIILIIL("FriendsUtils-queryFollowFriends4At");
                RecentFriendModel recentFriendModel = new RecentFriendModel();
                ArrayList arrayList = new ArrayList();
                Collections.sort(listLJIILIIL, new AComparatorS82S0000000_29(3));
                if (listLJIILIIL != null) {
                    Iterator<IMUser> it = listLJIILIIL.iterator();
                    while (it.hasNext()) {
                        arrayList.add(IMUser.toUser(it.next()));
                    }
                }
                recentFriendModel.setUsers(arrayList);
                recentFriendModel.setCursor(0L);
                recentFriendModel.setHasMore(false);
                return recentFriendModel;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "queryFollowFriends4At(...)");
        return map;
    }
}
