package X;

import com.bytedance.android.livesdk.message.model.BattleAutoMatchMessage;
import com.bytedance.android.livesdk.message.model.BattleAutoMatchMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2428209Wr {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleAutoMatchMessage__ProtoDecoder.META;
    }

    public static BattleAutoMatchMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BattleAutoMatchMessage battleAutoMatchMessage = new BattleAutoMatchMessage();
        ((ReflectiveFlexDataNode) battleAutoMatchMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        BattleAutoMatchMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleAutoMatchMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            battleAutoMatchMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return battleAutoMatchMessage;
    }
}
