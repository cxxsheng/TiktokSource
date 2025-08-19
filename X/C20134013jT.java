package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20134013jT {
    public static final long LIZ = TimeUnit.SECONDS.toMillis(1);
    public static final DecimalFormat LIZIZ = new DecimalFormat("0.##");

    public static final boolean LIZ(FeedItemList feedItemList) {
        if (feedItemList != null && feedItemList.getItems() != null) {
            List<Aweme> items = feedItemList.getItems();
            Intrinsics.checkNotNull(items);
            if (items.size() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
