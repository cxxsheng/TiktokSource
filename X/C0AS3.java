package X;

import com.bytedance.android.livesdk.chatroom.model.PrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.PrepareApplyResult__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AS3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS3 {
    public static PrepareApplyResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        PrepareApplyResult prepareApplyResult = new PrepareApplyResult();
        ((ReflectiveFlexDataNode) prepareApplyResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        PrepareApplyResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PrepareApplyResult__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            prepareApplyResult.displayText = (Text) dataNode.get(interfaceC21252217zR);
        }
        return prepareApplyResult;
    }
}
