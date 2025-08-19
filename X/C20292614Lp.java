package X;

import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20292614Lp {
    public static HangoutFeedRequestParam LIZIZ(C20292614Lp c20292614Lp, HangoutFeedRequestParam.PullType pullType) {
        boolean z;
        c20292614Lp.getClass();
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        HangoutFeedRequestParam hangoutFeedRequestParam = new HangoutFeedRequestParam();
        hangoutFeedRequestParam.pullType(pullType.getValue());
        if (C1294110jfi.LIZIZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        hangoutFeedRequestParam.locationPermission(z);
        hangoutFeedRequestParam.feedStyle(1);
        int i = C20292014Lj.LIZ[pullType.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            hangoutFeedRequestParam.sourceType(2);
            return hangoutFeedRequestParam;
        }
        hangoutFeedRequestParam.sourceType(1);
        hangoutFeedRequestParam.addTabType();
        hangoutFeedRequestParam.videoCoverShrink(201);
        return hangoutFeedRequestParam;
    }

    public final HangoutFeedRequestParam LIZ(RequestType requestType, boolean z, int i) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        HangoutFeedRequestParam.PullType pullType = HangoutFeedRequestParam.PullType.REFRESH;
        HangoutFeedRequestParam hangoutFeedRequestParamLIZIZ = LIZIZ(this, pullType);
        hangoutFeedRequestParamLIZIZ.realReqType(requestType);
        hangoutFeedRequestParamLIZIZ.isInitialReq(z);
        hangoutFeedRequestParamLIZIZ.count(i);
        hangoutFeedRequestParamLIZIZ.needSearchBarSug(false);
        hangoutFeedRequestParamLIZIZ.setPullType(pullType);
        return hangoutFeedRequestParamLIZIZ;
    }
}
