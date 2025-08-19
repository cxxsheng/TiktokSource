package Y;

import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.FavAwemeModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AOSubscribeS51S1200000_13 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Object> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS51S1200000_13 aOSubscribeS51S1200000_13, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLJJJJIZL = ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJIZL(aOSubscribeS51S1200000_13.s0);
        if (feedItemListLJJJJIZL == null) {
            feedItemListLJJJJIZL = new FeedItemList();
        }
        if (feedItemListLJJJJIZL.getItems() == null) {
            feedItemListLJJJJIZL.setItems(new ArrayList(1));
        }
        List<Aweme> items = feedItemListLJJJJIZL.getItems();
        Intrinsics.checkNotNull(items);
        items.add(0, (Aweme) aOSubscribeS51S1200000_13.l2);
        ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJI(feedItemListLJJJJIZL, aOSubscribeS51S1200000_13.s0);
    }

    public static final void subscribe$1(AOSubscribeS51S1200000_13 aOSubscribeS51S1200000_13, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLJJJJIZL = ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJIZL(aOSubscribeS51S1200000_13.s0);
        if (feedItemListLJJJJIZL != null && feedItemListLJJJJIZL.getItems() != null) {
            C21629519e6.LIZIZ(feedItemListLJJJJIZL.getItems(), (Aweme) aOSubscribeS51S1200000_13.l2, null);
            ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJI(feedItemListLJJJJIZL, aOSubscribeS51S1200000_13.s0);
        }
    }

    public static final void subscribe$2(AOSubscribeS51S1200000_13 aOSubscribeS51S1200000_13, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLJJJJIZL = ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJIZL(aOSubscribeS51S1200000_13.s0);
        if (feedItemListLJJJJIZL != null && feedItemListLJJJJIZL.getItems() != null) {
            Iterator it = ((Collection) aOSubscribeS51S1200000_13.l2).iterator();
            while (it.hasNext()) {
                C21629519e6.LIZIZ(feedItemListLJJJJIZL.getItems(), (Aweme) it.next(), null);
            }
            ((FavAwemeModel) aOSubscribeS51S1200000_13.l1).LJJJJI(feedItemListLJJJJIZL, aOSubscribeS51S1200000_13.s0);
        }
    }

    public AOSubscribeS51S1200000_13(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
