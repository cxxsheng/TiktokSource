package X;

import com.bytedance.android.live.profit.redpacket.RedPacketState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21075417Sr {
    public static final boolean LIZ(RedPacketState redPacketState) {
        Intrinsics.checkNotNullParameter(redPacketState, "<this>");
        if (!(redPacketState instanceof RedPacketState.Rushed) && !(redPacketState instanceof RedPacketState.Empty) && !(redPacketState instanceof RedPacketState.Expired) && !(redPacketState instanceof RedPacketState.Disposed)) {
            return false;
        }
        return true;
    }
}
