package Y;

import X.C2244151Clm;
import com.ss.android.ugc.aweme.friends.model.SugFriendsResponse;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import io.reactivex.functions.Function;
import java.util.List;

/* loaded from: classes44.dex */
public class AFunctionS7S1100100_48 implements Function {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$0(AFunctionS7S1100100_48 aFunctionS7S1100100_48, Object obj) {
        int size;
        List list = (List) aFunctionS7S1100100_48.l1;
        String str = aFunctionS7S1100100_48.s0;
        long j = aFunctionS7S1100100_48.j2;
        SugFriendsResponse sugFriendsResponse = (SugFriendsResponse) obj;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        return C2244151Clm.LIZ(str, j, size, sugFriendsResponse);
    }

    public static final Object apply$1(AFunctionS7S1100100_48 aFunctionS7S1100100_48, Object obj) {
        int size;
        SummonFriendList summonFriendList = (SummonFriendList) aFunctionS7S1100100_48.l1;
        String str = aFunctionS7S1100100_48.s0;
        long j = aFunctionS7S1100100_48.j2;
        SugFriendsResponse sugFriendsResponse = (SugFriendsResponse) obj;
        if (summonFriendList != null && summonFriendList.getItems() != null) {
            size = summonFriendList.getItems().size();
        } else {
            size = 0;
        }
        return C2244151Clm.LIZ(str, j, size, sugFriendsResponse);
    }

    public static final Object apply$2(AFunctionS7S1100100_48 aFunctionS7S1100100_48, Object obj) {
        int size;
        SummonFriendList summonFriendList = (SummonFriendList) aFunctionS7S1100100_48.l1;
        String str = aFunctionS7S1100100_48.s0;
        long j = aFunctionS7S1100100_48.j2;
        SugFriendsResponse sugFriendsResponse = (SugFriendsResponse) obj;
        if (summonFriendList != null && summonFriendList.getItems() != null) {
            size = summonFriendList.getItems().size();
        } else {
            size = 0;
        }
        return C2244151Clm.LIZ(str, j, size, sugFriendsResponse);
    }

    public static final Object apply$3(AFunctionS7S1100100_48 aFunctionS7S1100100_48, Object obj) {
        int size;
        SummonFriendList summonFriendList = (SummonFriendList) aFunctionS7S1100100_48.l1;
        String str = aFunctionS7S1100100_48.s0;
        long j = aFunctionS7S1100100_48.j2;
        SugFriendsResponse sugFriendsResponse = (SugFriendsResponse) obj;
        if (summonFriendList != null && summonFriendList.getItems() != null) {
            size = summonFriendList.getItems().size();
        } else {
            size = 0;
        }
        return C2244151Clm.LIZ(str, j, size, sugFriendsResponse);
    }

    public AFunctionS7S1100100_48(SummonFriendList summonFriendList, String str, int i) {
        this.$t = i;
        this.l1 = summonFriendList;
        this.s0 = str;
        this.j2 = 20L;
    }

    public AFunctionS7S1100100_48(List list, String str, int i) {
        this.$t = i;
        this.l1 = list;
        this.s0 = str;
        this.j2 = 20L;
    }

    public AFunctionS7S1100100_48(SummonFriendList summonFriendList, String str, long j, int i) {
        this.$t = i;
        this.l1 = summonFriendList;
        this.s0 = str;
        this.j2 = j;
    }
}
