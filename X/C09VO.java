package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.NabobImNoticeMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09VO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09VO {
    public static InterfaceC21248117ym LIZIZ() {
        return NabobImNoticeMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.07MC, X.0rhu] */
    public static C07MC LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ?? r2 = new BaseLiveMessage() { // from class: X.07MC
            {
                this.type = MessageType.NABOB_IM_MESSAGE;
            }
        };
        NabobImNoticeMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = NabobImNoticeMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR)) {
            r2.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR);
        }
        return r2;
    }
}
