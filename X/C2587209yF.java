package X;

import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage;
import com.bytedance.android.livesdk.message.model.LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2587209yF {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder.META;
    }

    public static LinkMicBigEventMessage.KtvEffectDegradeContent LIZ(FlexDataNode dataNode) {
        List<Long> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkMicBigEventMessage.KtvEffectDegradeContent ktvEffectDegradeContent = new LinkMicBigEventMessage.KtvEffectDegradeContent();
        ((ReflectiveFlexDataNode) ktvEffectDegradeContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkMicBigEventMessage_KtvEffectDegradeContent__ProtoDecoder.meta_effect_types;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (ktvEffectDegradeContent.effectTypes == null) {
                arrayList = new ArrayList<>();
            }
            return ktvEffectDegradeContent;
        }
        ktvEffectDegradeContent.effectTypes = arrayList;
        return ktvEffectDegradeContent;
    }
}
