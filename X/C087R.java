package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;

/* renamed from: X.087R, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087R {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        String str;
        if (aweme == null) {
            return null;
        }
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo != null && (str = feedEventCardInfo.businessId) != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aweme.getAwemeType());
            sb.append('_');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(aweme.getAwemeType());
    }
}
