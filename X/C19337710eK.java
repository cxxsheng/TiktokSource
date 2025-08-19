package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19337710eK {
    public static String LIZ(String str) {
        if (str == null) {
            return "feedRecommendCard_";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedRecommendCard_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(Aweme aweme) {
        HashMap<String, String> mobParams;
        String str;
        if (aweme == null || (mobParams = aweme.getMobParams()) == null || (str = mobParams.get("rec_user_large_card_unique_key")) == null) {
            return "";
        }
        return str;
    }

    public static String LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("145_");
            sb.append(BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2.getBusinessId());
            return StringBuilderCache.release(sb);
        }
        return "4000";
    }
}
