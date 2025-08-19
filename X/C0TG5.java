package X;

import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TG5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TG5 {
    public static final C1385470m34 LIZ(RedPacketInfo redPacketInfo) {
        Intrinsics.checkNotNullParameter(redPacketInfo, "<this>");
        return new C1385470m34(redPacketInfo.getTrackUploadId(), redPacketInfo.getRedPacketId(), redPacketInfo.getRedPacketOrderId(), redPacketInfo.getFirstTime(), Integer.valueOf(redPacketInfo.isCouponRp() ? 1 : 0), redPacketInfo.getCouponId(), redPacketInfo.getBizExtra());
    }
}
