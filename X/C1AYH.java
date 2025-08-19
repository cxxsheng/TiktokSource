package X;

import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYH {
    public static RedPacketDetailResponse LIZ(RedPacketOpenResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        RedPacketDetailResponse redPacketDetailResponse = new RedPacketDetailResponse();
        redPacketDetailResponse.LJLJJLL(response.LJLI());
        redPacketDetailResponse.LJLJLJ(response.LJLIL());
        redPacketDetailResponse.LJLJLLL(response.LJLILLLLZI());
        redPacketDetailResponse.LJLILLLLZI(response.LJJLL());
        redPacketDetailResponse.LJLJL(response.LJLIIL());
        redPacketDetailResponse.LJLJJI(response.LJJZ());
        redPacketDetailResponse.setHasMore(response.getHasMore());
        redPacketDetailResponse.LJLIIL(response.LJJLJ());
        redPacketDetailResponse.LJLIL(response.LJJLJLI());
        redPacketDetailResponse.LJLI(response.LJJLIIJ());
        redPacketDetailResponse.LJLJJL(response.LJJZZIII());
        return redPacketDetailResponse;
    }
}
