package Y;

import X.C0AY4;
import android.util.Pair;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import io.reactivex.functions.Consumer;
import java.util.List;

/* loaded from: classes51.dex */
public class AConsumerS175S0000000_5 implements Consumer {
    public final int $t;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                ALogger.d("ShakeUtils", "galileo error.");
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
        }
    }

    public AConsumerS175S0000000_5(int i) {
        this.$t = i;
    }

    public static final void accept$0(AConsumerS175S0000000_5 aConsumerS175S0000000_5, Object obj) {
        ALogger.e("ShakeUtils", (Throwable) obj);
    }

    public static final void accept$3(AConsumerS175S0000000_5 aConsumerS175S0000000_5, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && !Lists.isEmpty((List) pair.first)) {
            for (FeedItem feedItem : (List) pair.first) {
                if (((FeedExtra) pair.second).LIZ() != null) {
                    feedItem.logPb = ((FeedExtra) pair.second).LIZ().toString();
                }
            }
        }
    }

    public static final void accept$4(AConsumerS175S0000000_5 aConsumerS175S0000000_5, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && !Lists.isEmpty((List) pair.first)) {
            for (FeedItem feedItem : (List) pair.first) {
                if (((FeedExtra) pair.second).LIZ() != null) {
                    feedItem.logPb = ((FeedExtra) pair.second).LIZ().toString();
                }
            }
        }
    }

    public static final void accept$2(AConsumerS175S0000000_5 aConsumerS175S0000000_5, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && !Lists.isEmpty((List) pair.first) && pair.second != null) {
            for (FeedItem feedItem : (List) pair.first) {
                if (feedItem != null) {
                    if (((FeedExtra) pair.second).LIZ() != null) {
                        Room room = feedItem.getRoom();
                        room.adRawString = feedItem.adRawString;
                        room.isFromRecommendCard = feedItem.isRecommendCard;
                        room.liveReason = feedItem.liveReason;
                        room.liveRecommendInfo = feedItem.liveRecommendInfo;
                        feedItem.logPb = ((FeedExtra) pair.second).LIZ().toString();
                    }
                    C0AY4.LIZIZ(feedItem.getRoom());
                }
            }
        }
    }
}
