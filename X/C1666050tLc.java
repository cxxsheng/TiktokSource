package X;

import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666050tLc {
    public static int LIZ(AbstractFeedAdapter abstractFeedAdapter, int i) {
        int iLIZ = C20347114ck.LIZ(abstractFeedAdapter);
        Intrinsics.checkNotNullParameter(abstractFeedAdapter, "<this>");
        int i2 = iLIZ + i;
        if (i2 >= 0 && i2 < abstractFeedAdapter.getCount()) {
            return abstractFeedAdapter.getItemViewType(i2);
        }
        return -1;
    }
}
