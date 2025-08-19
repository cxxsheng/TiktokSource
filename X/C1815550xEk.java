package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.PullCMDResponse;
import com.bytedance.android.xr.xrsdk_api.model.XrFeedShareSyncInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815550xEk {
    public static final /* synthetic */ int LIZ = 0;

    public static ItemSharingParam LIZIZ(XrFeedShareSyncInfo feedShareSyncInfo) {
        Intrinsics.checkNotNullParameter(feedShareSyncInfo, "feedShareSyncInfo");
        return new ItemSharingParam(feedShareSyncInfo.getSharing_id(), feedShareSyncInfo.getFrom_uid(), feedShareSyncInfo.getVersion(), feedShareSyncInfo.getRoom_feature(), null, null, null, null);
    }

    public static ItemSharingParam LIZ(PullCMDResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBizInfo ");
        sb.append(data);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_feed] XrFeedShareManager", StringBuilderCache.release(sb), 1);
        return new ItemSharingParam(Long.valueOf(data.getSharingId()), Long.valueOf(data.getSharingUser()), Integer.valueOf((int) data.getSharingId()), Integer.valueOf((int) data.getRoomFeature()), Integer.valueOf(data.getSharingVersion()), data.getRoomABMap(), Integer.valueOf(data.getGuestSlidingOff()), Integer.valueOf(data.getHostSlidingOff()));
    }
}
