package X;

import com.bytedance.android.livesdk.message.model.LuckyBoxTempStatusMessage;
import com.bytedance.android.livesdk.message.model.LuckyBoxTempStatusMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09X3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09X3 {
    public static InterfaceC21248117ym LIZIZ() {
        return LuckyBoxTempStatusMessage__ProtoDecoder.META;
    }

    public static LuckyBoxTempStatusMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LuckyBoxTempStatusMessage luckyBoxTempStatusMessage = new LuckyBoxTempStatusMessage();
        ((ReflectiveFlexDataNode) luckyBoxTempStatusMessage.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        LuckyBoxTempStatusMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxTempStatusMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            luckyBoxTempStatusMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return luckyBoxTempStatusMessage;
    }
}
