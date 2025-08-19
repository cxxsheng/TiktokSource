package X;

import com.bytedance.android.live.base.model.user.AccountStats;
import com.bytedance.android.live.base.model.user.AccountStats__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384331IFg {
    public static AccountStats LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AccountStats accountStats = new AccountStats();
        AccountStats__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AccountStats__ProtoDecoder.meta_videos_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            accountStats.productCount = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AccountStats__ProtoDecoder.meta_videos_count_enable;
        if (dataNode.contains(interfaceC21252217zR2)) {
            accountStats.productCountEnable = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AccountStats__ProtoDecoder.meta_total_income;
        if (dataNode.contains(interfaceC21252217zR3)) {
            accountStats.anchorTotalIncome = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AccountStats__ProtoDecoder.meta_total_consume_to_target;
        if (dataNode.contains(interfaceC21252217zR4)) {
            accountStats.audienceConsumeToAnchor = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return accountStats;
    }
}
