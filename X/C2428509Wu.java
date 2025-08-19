package X;

import com.bytedance.android.livesdk.message.model.BattleStateSyncMessage;
import com.bytedance.android.livesdk.message.model.BattleStateSyncMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428509Wu {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleStateSyncMessage__ProtoDecoder.META;
    }

    public static BattleStateSyncMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleStateSyncMessage battleStateSyncMessage = new BattleStateSyncMessage();
        ((ReflectiveFlexDataNode) battleStateSyncMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleStateSyncMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleStateSyncMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleStateSyncMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return battleStateSyncMessage;
    }
}
