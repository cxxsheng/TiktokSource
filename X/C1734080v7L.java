package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734080v7L {
    public static RedPacketCoverManageViewModel LIZ(FragmentActivity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (RedPacketCoverManageViewModel) C1754270vdu.LIZIZ().LJJJLZIJ(ctx, RedPacketCoverManageViewModel.class);
        }
        return (RedPacketCoverManageViewModel) ViewModelProviders.of(ctx).get(RedPacketCoverManageViewModel.class);
    }
}
