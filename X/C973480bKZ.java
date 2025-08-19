package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973480bKZ {
    public static final NearbyC2FeedData<NearbyC2CardData> LIZ(C973460bKX c973460bKX) {
        int tabId;
        Intrinsics.checkNotNullParameter(c973460bKX, "<this>");
        Map<Integer, NearbyC2FeedData<NearbyC2CardData>> map = c973460bKX.l;
        if (map != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKX.s;
            if (nearbyC2HomepageInfo != null) {
                tabId = nearbyC2HomepageInfo.getCurrentFeedTab();
            } else {
                tabId = FeedTab.RECOMMEND.getTabId();
            }
            return map.get(Integer.valueOf(tabId));
        }
        return null;
    }

    public static final int LIZIZ(C973460bKX c973460bKX) {
        int tabId;
        Intrinsics.checkNotNullParameter(c973460bKX, "<this>");
        Map<Integer, C973470bKY> map = c973460bKX.f2755m;
        if (map != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = c973460bKX.s;
            if (nearbyC2HomepageInfo != null) {
                tabId = nearbyC2HomepageInfo.getCurrentFeedTab();
            } else {
                tabId = FeedTab.RECOMMEND.getTabId();
            }
            C973470bKY c973470bKY = map.get(Integer.valueOf(tabId));
            if (c973470bKY != null) {
                return c973470bKY.LJIIIIZZ;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(X.C973460bKX r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Map<java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData<com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData>> r1 = r2.l
            if (r1 == 0) goto L39
            com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo r0 = r2.s
            if (r0 == 0) goto L32
            int r0 = r0.getCurrentFeedTab()
        L11:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData r0 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData) r0
            if (r0 == 0) goto L39
            java.util.List r0 = r0.getCardList()
        L21:
            r1 = 0
            if (r0 == 0) goto L2a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L31
        L2a:
            int r0 = LIZIZ(r2)
            if (r0 != 0) goto L31
            r1 = 1
        L31:
            return r1
        L32:
            com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab r0 = com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab.RECOMMEND
            int r0 = r0.getTabId()
            goto L11
        L39:
            r0 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C973480bKZ.LIZJ(X.0bKX):boolean");
    }
}
