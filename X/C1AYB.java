package X;

import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketFollowViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYB {
    public static RedPacketFollowViewModel LIZ(RedPacketReceiveActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (RedPacketFollowViewModel) C1754270vdu.LIZIZ().LJJJLZIJ(ctx, RedPacketFollowViewModel.class);
        }
        return (RedPacketFollowViewModel) ViewModelProviders.of(ctx).get(RedPacketFollowViewModel.class);
    }
}
