package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2185381AYb {
    public final String LIZ;
    public final String LIZIZ;
    public RedPacketInfoResponse LIZJ;
    public Message LIZLLL;
    public RedPacketDetailResponse LJ;
    public Object LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketOpenEnv{orderNumber=");
        sb.append(this.LIZIZ);
        sb.append(", redPacketInfo=");
        sb.append(this.LIZJ);
        sb.append(", redPacketDetail=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C2185381AYb(String conversationId, String orderNumber) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.LIZ = conversationId;
        this.LIZIZ = orderNumber;
    }
}
