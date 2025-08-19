package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* renamed from: X.13Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20033713Ka {
    public static final void LIZ(C1240930iHw c1240930iHw, FeedDataOperation feedDataOperation) {
        String business = feedDataOperation.getBusiness();
        String eventType = feedDataOperation.getEventType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feedDataOperation.getOperation());
        sb.append(' ');
        sb.append(feedDataOperation.getResult());
        sb.append(' ');
        c1240930iHw.LJI(eventType, StringBuilderCache.release(sb), business, null, null, 4, FormatExtensionKtKt.toJSONObject(feedDataOperation.getParams$common_feed_release()));
    }
}
