package X;

import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MEF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MEF {
    public final Integer LIZ;
    public final FeedItemList LIZIZ;
    public final Map<String, String> LIZJ;

    public C0MEF(Integer num, FeedItemList feedItemList, Map monitorData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        this.LIZ = num;
        this.LIZIZ = feedItemList;
        this.LIZJ = monitorData;
    }
}
