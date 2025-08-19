package Y;

import X.C10KA;
import X.C194774112b;
import X.C2262451DaC;
import X.C2262601DaR;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class AOSubscribeS92S0101000_38 implements ObservableOnSubscribe {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Pair<List<FriendList>, C194774112b>> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS92S0101000_38 aOSubscribeS92S0101000_38, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CloseFriendsManageViewModel closeFriendsManageViewModel = (CloseFriendsManageViewModel) aOSubscribeS92S0101000_38.l0;
        closeFriendsManageViewModel.b.gl1(it, closeFriendsManageViewModel.l, null, null, aOSubscribeS92S0101000_38.i1);
    }

    public static final void subscribe$1(AOSubscribeS92S0101000_38 aOSubscribeS92S0101000_38, ObservableEmitter emitter) throws JSONException {
        FeedItemList feedItemListLIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        if (curUser.isSecret()) {
            feedItemListLIZ = new FeedItemList();
        } else {
            feedItemListLIZ = C2262451DaC.LIZ(new C2262601DaR(0, curUser.getUid(), curUser.getSecUid(), ((C10KA) aOSubscribeS92S0101000_38.l0).d, aOSubscribeS92S0101000_38.i1, null, null, 6));
            Intrinsics.checkNotNull(feedItemListLIZ);
        }
        emitter.onNext(feedItemListLIZ);
    }

    public AOSubscribeS92S0101000_38(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
