package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615510s26 {
    public static LuckyBoxTextMessageParams LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LuckyBoxTextMessageParams luckyBoxTextMessageParams = new LuckyBoxTextMessageParams();
        ((ReflectiveFlexDataNode) luckyBoxTextMessageParams.getDataNode()).setupFieldValueMapFrom(dataNode);
        LuckyBoxTextMessageParams__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LuckyBoxTextMessageParams__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            luckyBoxTextMessageParams.text = (IText) dataNode.get(interfaceC21252217zR);
        }
        return luckyBoxTextMessageParams;
    }
}
