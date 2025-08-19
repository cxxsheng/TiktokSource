package Y;

import X.C19405810pJ;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.Unit;

/* loaded from: classes31.dex */
public class AContinuationS96S1100000_36 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS96S1100000_36 aContinuationS96S1100000_36, Task task) {
        String str;
        C19405810pJ c19405810pJ = (C19405810pJ) aContinuationS96S1100000_36.l1;
        String str2 = aContinuationS96S1100000_36.s0;
        c19405810pJ.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (IMProxy.get().getUserActiveStatusService().LJFF()) {
            str = "" + c19405810pJ.s;
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", c19405810pJ.r);
        eventMapBuilderNewBuilder.appendParam("enter_method", "friends_list");
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        eventMapBuilderNewBuilder.appendParam("is_online", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FriendsSearchAdapter", "com.ss.android.ugc.aweme.following.FriendsSearchAdapter$ViewHolder", "lambda$logEvent$8", "(Ljava/lang/String;Lbolts/Task;)Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object then$1(AContinuationS96S1100000_36 aContinuationS96S1100000_36, Task task) {
        String strValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (IMProxy.get().getUserActiveStatusService().LJFF()) {
            strValueOf = String.valueOf(((RawFriendListItemViewHolder) aContinuationS96S1100000_36.l1).C);
        } else {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", ((RawFriendListItemViewHolder) aContinuationS96S1100000_36.l1).c.LJI());
        eventMapBuilderNewBuilder.appendParam("enter_method", "friends_list");
        eventMapBuilderNewBuilder.appendParam("event_type", aContinuationS96S1100000_36.s0);
        eventMapBuilderNewBuilder.appendParam("is_online", strValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder", "com.ss.android.ugc.aweme.friends.friendlist.RawFriendListItemViewHolder$logEvent$1", "then", "(Lbolts/Task;)V", "0");
        return Unit.INSTANCE;
    }

    public AContinuationS96S1100000_36(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
