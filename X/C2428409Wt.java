package X;

import com.bytedance.android.livesdk.message.model.BattleSeasonPkResultMessage;
import com.bytedance.android.livesdk.message.model.BattleSeasonPkResultMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428409Wt {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleSeasonPkResultMessage__ProtoDecoder.META;
    }

    public static BattleSeasonPkResultMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleSeasonPkResultMessage battleSeasonPkResultMessage = new BattleSeasonPkResultMessage();
        ((ReflectiveFlexDataNode) battleSeasonPkResultMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleSeasonPkResultMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleSeasonPkResultMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleSeasonPkResultMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return battleSeasonPkResultMessage;
    }
}
