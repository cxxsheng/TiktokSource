package X;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedCustomInsertDataPriority;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023360cd1 {
    public final FTFeedCustomInsertDataPriority LIZ;
    public int LIZIZ;
    public final FamiliarFeed LIZJ;

    public C1023360cd1(FTFeedCustomInsertDataPriority priority, int i, FamiliarFeed data) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = priority;
        this.LIZIZ = i;
        this.LIZJ = data;
    }
}
