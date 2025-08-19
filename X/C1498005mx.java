package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionArticle;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1498005mx {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();
    public static final String LIZIZ = "article_id";

    public static void LIZJ(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", action);
        C1866710yZG.LJFF("subscription_box_setting", linkedHashMap);
    }

    public static Map LIZ(SubscriptionCardUIModel subscriptionCardUIModel, int i) {
        SubscriptionArticle subscriptionArticle;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_id", String.valueOf(subscriptionCardUIModel.getRawServerData().getCardId()));
        List<SubscriptionArticle> articleList = subscriptionCardUIModel.getRawServerData().getArticleList();
        if (C1748690vUu.LIZIZ(articleList)) {
            if (articleList != null && (subscriptionArticle = articleList.get(0)) != null) {
                linkedHashMap.put(LIZIZ, String.valueOf(subscriptionArticle.getArticleId()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i + 1);
                sb.append('_');
                sb.append(1);
                linkedHashMap.put("recommendation_ranking", StringBuilderCache.release(sb));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i + 1);
            sb2.append('_');
            sb2.append(1);
            linkedHashMap.put("recommendation_ranking", StringBuilderCache.release(sb2));
        }
        return linkedHashMap;
    }

    public static Map LIZIZ(SubscriptionCardUIModel subscriptionCardUIModel, int i) {
        SubscriptionArticle subscriptionArticle;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_id", String.valueOf(subscriptionCardUIModel.getRawServerData().getCardId()));
        linkedHashMap.put("article_send_time", String.valueOf(subscriptionCardUIModel.getRawServerData().getReceiveTime()));
        List<SubscriptionArticle> articleList = subscriptionCardUIModel.getRawServerData().getArticleList();
        if (C1748690vUu.LIZIZ(articleList)) {
            if (articleList != null && (subscriptionArticle = articleList.get(0)) != null) {
                linkedHashMap.put(LIZIZ, String.valueOf(subscriptionArticle.getArticleId()));
                String title = subscriptionArticle.getTitle();
                if (title != null) {
                    linkedHashMap.put("article_title", title);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i + 1);
                sb.append('_');
                sb.append(1);
                linkedHashMap.put("recommendation_ranking", StringBuilderCache.release(sb));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i + 1);
            sb2.append('_');
            sb2.append(1);
            linkedHashMap.put("recommendation_ranking", StringBuilderCache.release(sb2));
        }
        return linkedHashMap;
    }
}
