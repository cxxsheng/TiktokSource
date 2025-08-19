package Y;

import X.C21629519e6;
import X.C2262431DaA;
import X.C2262461DaD;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AOSubscribeS55S1200000_48 implements ObservableOnSubscribe {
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
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLIZIZ = C2262461DaD.LIZ.LIZIZ(aOSubscribeS55S1200000_48.s0);
        if (feedItemListLIZIZ == null) {
            feedItemListLIZIZ = new FeedItemList();
        }
        if (feedItemListLIZIZ.getItems() == null) {
            feedItemListLIZIZ.setItems(new ArrayList(1));
        }
        List<Aweme> items = feedItemListLIZIZ.getItems();
        Intrinsics.checkNotNull(items);
        items.add(0, (Aweme) aOSubscribeS55S1200000_48.l1);
        ((PostAwemeModel) aOSubscribeS55S1200000_48.l2).LJJJJ(feedItemListLIZIZ, aOSubscribeS55S1200000_48.s0);
    }

    public static final void subscribe$1(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLIZIZ = C2262461DaD.LIZ.LIZIZ(aOSubscribeS55S1200000_48.s0);
        if (feedItemListLIZIZ != null && feedItemListLIZIZ.getItems() != null) {
            C21629519e6.LIZIZ(feedItemListLIZIZ.getItems(), (Aweme) aOSubscribeS55S1200000_48.l1, null);
            ((PostAwemeModel) aOSubscribeS55S1200000_48.l2).LJJJJ(feedItemListLIZIZ, aOSubscribeS55S1200000_48.s0);
        }
    }

    public static final void subscribe$2(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        C2262431DaA c2262431DaA = (C2262431DaA) aOSubscribeS55S1200000_48.l1;
        String str = aOSubscribeS55S1200000_48.s0;
        Aweme aweme = (Aweme) aOSubscribeS55S1200000_48.l2;
        FeedItemList feedItemListLJJJJIZL = c2262431DaA.LJJJJIZL(str);
        if (feedItemListLJJJJIZL == null) {
            feedItemListLJJJJIZL = new FeedItemList();
        }
        if (feedItemListLJJJJIZL.getItems() == null) {
            feedItemListLJJJJIZL.setItems(new ArrayList(1));
        }
        if (feedItemListLJJJJIZL.getItems() != null) {
            feedItemListLJJJJIZL.getItems().add(0, aweme);
        }
        c2262431DaA.LJJJJI(feedItemListLJJJJIZL, str);
    }

    public static final void subscribe$3(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        C2262431DaA c2262431DaA = (C2262431DaA) aOSubscribeS55S1200000_48.l1;
        String str = aOSubscribeS55S1200000_48.s0;
        Aweme aweme = (Aweme) aOSubscribeS55S1200000_48.l2;
        FeedItemList feedItemListLJJJJIZL = c2262431DaA.LJJJJIZL(str);
        if (feedItemListLJJJJIZL != null && feedItemListLJJJJIZL.getItems() != null) {
            C21629519e6.LIZIZ(feedItemListLJJJJIZL.getItems(), aweme, null);
            c2262431DaA.LJJJJI(feedItemListLJJJJIZL, str);
        }
    }

    public static final void subscribe$4(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        C2262431DaA c2262431DaA = (C2262431DaA) aOSubscribeS55S1200000_48.l1;
        String str = aOSubscribeS55S1200000_48.s0;
        Collection collection = (Collection) aOSubscribeS55S1200000_48.l2;
        FeedItemList feedItemListLJJJJIZL = c2262431DaA.LJJJJIZL(str);
        if (feedItemListLJJJJIZL != null && feedItemListLJJJJIZL.getItems() != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C21629519e6.LIZIZ(feedItemListLJJJJIZL.getItems(), (Aweme) it.next(), null);
            }
            c2262431DaA.LJJJJI(feedItemListLJJJJIZL, str);
        }
    }

    public static final void subscribe$5(AOSubscribeS55S1200000_48 aOSubscribeS55S1200000_48, ObservableEmitter observableEmitter) {
        FeedItemList feedItemListLIZIZ = C2262461DaD.LIZ.LIZIZ(aOSubscribeS55S1200000_48.s0);
        if (feedItemListLIZIZ != null && feedItemListLIZIZ.getItems() != null) {
            Iterator it = ((Collection) aOSubscribeS55S1200000_48.l1).iterator();
            while (it.hasNext()) {
                C21629519e6.LIZIZ(feedItemListLIZIZ.getItems(), (Aweme) it.next(), null);
            }
            ((PostAwemeModel) aOSubscribeS55S1200000_48.l2).LJJJJ(feedItemListLIZIZ, aOSubscribeS55S1200000_48.s0);
        }
    }

    public AOSubscribeS55S1200000_48(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
