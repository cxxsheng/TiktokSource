package X;

import com.bytedance.android.livesdk.message.model.BattleMultiMatchMessage;
import com.bytedance.android.livesdk.message.model.BattleMultiMatchMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428309Ws {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMultiMatchMessage__ProtoDecoder.META;
    }

    public static BattleMultiMatchMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleMultiMatchMessage battleMultiMatchMessage = new BattleMultiMatchMessage();
        ((ReflectiveFlexDataNode) battleMultiMatchMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleMultiMatchMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMultiMatchMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleMultiMatchMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return battleMultiMatchMessage;
    }
}
