package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G28, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G28 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(NearbyFeedItemList dataList, boolean z) {
        boolean z2;
        Aweme awemeLLIIIZ;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        String requestId = dataList.getRequestId();
        if (requestId != null && requestId.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            Extra extra = dataList.getExtra();
            if (extra != null) {
                requestId = extra.LIZIZ();
            } else {
                requestId = null;
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(requestId)) {
            C1972707hK.LIZ.LJII(dataList.getLogPb(), requestId);
            List<Aweme> items = dataList.getItems();
            if (items != null && items.size() != 0) {
                int size = items.size();
                for (int i = 0; i < size; i++) {
                    Aweme aweme = items.get(i);
                    if (aweme != null) {
                        aweme.setRequestId(requestId);
                        aweme.isSourcFromNearbyInner = z;
                        if ((!aweme.isLive() || aweme.isAd()) && (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme)) != null) {
                            IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(awemeLLIIIZ.getAid());
                            sb.append(7);
                            iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), requestId);
                            items.set(i, awemeLLIIIZ);
                        }
                    }
                }
            }
        }
    }
}
