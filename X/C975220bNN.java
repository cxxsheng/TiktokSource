package X;

import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyShowRecordMgr;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0bNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975220bNN {
    public static NearbyShowRecordMgr LIZ(NearbyPageType nearbyPageType) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInstance...pageType = ");
        sb.append(nearbyPageType);
        log.d("NearbyShowRecordMgr", StringBuilderCache.release(sb));
        if (NearbyPageType.TAB_GROUP_BUY == nearbyPageType) {
            return NearbyShowRecordMgr.LIZIZ.LIZ(nearbyPageType, true);
        }
        return null;
    }
}
