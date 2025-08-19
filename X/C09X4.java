package X;

import com.bytedance.android.livesdkapi.depend.message.ProfitInteractionScoreMessage;
import com.bytedance.android.livesdkapi.depend.message.ProfitInteractionScoreMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X4 {
    public static InterfaceC21248117ym LIZIZ() {
        return ProfitInteractionScoreMessage__ProtoDecoder.META;
    }

    public static ProfitInteractionScoreMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfitInteractionScoreMessage profitInteractionScoreMessage = new ProfitInteractionScoreMessage();
        ((ReflectiveFlexDataNode) profitInteractionScoreMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        ProfitInteractionScoreMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfitInteractionScoreMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            profitInteractionScoreMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return profitInteractionScoreMessage;
    }
}
