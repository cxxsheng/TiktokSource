package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.StampMessageInfo;
import com.bytedance.android.livesdk.message.model.StampMessageInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466209ej {
    public static InterfaceC21248117ym LIZIZ() {
        return StampMessageInfo__ProtoDecoder.META;
    }

    public static StampMessageInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        StampMessageInfo stampMessageInfo = new StampMessageInfo();
        StampMessageInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = StampMessageInfo__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            stampMessageInfo.type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = StampMessageInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            stampMessageInfo.id = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = StampMessageInfo__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            stampMessageInfo.title = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = StampMessageInfo__ProtoDecoder.meta_open_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            stampMessageInfo.openUrl = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = StampMessageInfo__ProtoDecoder.meta_web_url;
        if (dataNode.contains(interfaceC21252217zR5)) {
            stampMessageInfo.webUrl = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = StampMessageInfo__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR6)) {
            stampMessageInfo.description = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = StampMessageInfo__ProtoDecoder.meta_thumbnail;
        if (dataNode.contains(interfaceC21252217zR7)) {
            stampMessageInfo.thumbnail = (ImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = StampMessageInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR8)) {
            stampMessageInfo.status = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = StampMessageInfo__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR9)) {
            stampMessageInfo.icon = (ImageModel) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = StampMessageInfo__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR10)) {
            stampMessageInfo.extra = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = StampMessageInfo__ProtoDecoder.meta_log_extra;
        if (dataNode.contains(interfaceC21252217zR11)) {
            stampMessageInfo.logExtra = (String) dataNode.get(interfaceC21252217zR11);
        }
        return stampMessageInfo;
    }
}
