package X;

import com.bytedance.android.live.base.model.data.ChatOperateData;
import com.bytedance.android.live.base.model.data.ChatOperateData__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2587409yH {
    public static InterfaceC21248117ym LIZIZ() {
        return ChatOperateData__ProtoDecoder.META;
    }

    public static ChatOperateData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ChatOperateData chatOperateData = new ChatOperateData();
        ChatOperateData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ChatOperateData__ProtoDecoder.meta_like_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            chatOperateData.likeStatus = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        return chatOperateData;
    }
}
