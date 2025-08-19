package X;

import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfoAdapter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338131GXo {
    @JvmStatic
    public static BidInfoAdapter LIZ(long j, BidInfo bidInfo) {
        Intrinsics.checkNotNullParameter(bidInfo, "bidInfo");
        BidInfoAdapter.BidConfigAdapter[] bidConfigAdapterArr = new BidInfoAdapter.BidConfigAdapter[bidInfo.bidInfoMap.size()];
        int i = 0;
        for (BidInfo.BidConfig item : bidInfo.bidInfoMap.values()) {
            Intrinsics.checkNotNullExpressionValue(item, "item");
            String str = item.bid;
            Intrinsics.checkNotNullExpressionValue(str, "bidConfig.bid");
            bidConfigAdapterArr[i] = new BidInfoAdapter.BidConfigAdapter(str, item.hitSample, item.eventNameSample);
            i++;
        }
        return new BidInfoAdapter(j, bidConfigAdapterArr, bidInfo.regexList);
    }
}
