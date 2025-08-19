package X;

import com.bytedance.android.livesdk.message.model.FansGroupGuideMessage;
import com.bytedance.android.livesdk.message.model.FansGroupGuideMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463509eI {
    public static InterfaceC21248117ym LIZIZ() {
        return FansGroupGuideMessage__ProtoDecoder.META;
    }

    public static FansGroupGuideMessage LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        FansGroupGuideMessage fansGroupGuideMessage = new FansGroupGuideMessage();
        FansGroupGuideMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = FansGroupGuideMessage__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            fansGroupGuideMessage.title = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = FansGroupGuideMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            fansGroupGuideMessage.content = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = FansGroupGuideMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            fansGroupGuideMessage.guideType = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = FansGroupGuideMessage__ProtoDecoder.meta_auto_record_duration_ms;
        if (dataNode.contains(interfaceC21252217zR4)) {
            fansGroupGuideMessage.duration = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = FansGroupGuideMessage__ProtoDecoder.meta_rich_text;
        if (dataNode.contains(interfaceC21252217zR5)) {
            fansGroupGuideMessage.richText = (Text) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = FansGroupGuideMessage__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            fansGroupGuideMessage.schemeUrl = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = FansGroupGuideMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            fansGroupGuideMessage.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return fansGroupGuideMessage;
    }
}
