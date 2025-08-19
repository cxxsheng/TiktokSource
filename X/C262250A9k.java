package X;

import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdkapi.message.CommonBubbleConfig__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262250A9k {
    public static InterfaceC21248117ym LIZIZ() {
        return CommonBubbleConfig__ProtoDecoder.META;
    }

    public static C262260A9l LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C262260A9l c262260A9l = new C262260A9l();
        CommonBubbleConfig__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CommonBubbleConfig__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c262260A9l.LJI = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CommonBubbleConfig__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c262260A9l.LIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = CommonBubbleConfig__ProtoDecoder.meta_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c262260A9l.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = CommonBubbleConfig__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c262260A9l.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = CommonBubbleConfig__ProtoDecoder.meta_background_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c262260A9l.LJ = (IFlexImageStruct) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = CommonBubbleConfig__ProtoDecoder.meta_rich_text;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c262260A9l.LIZIZ = (IText) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = CommonBubbleConfig__ProtoDecoder.meta_arrow_image;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c262260A9l.LJFF = (IImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = CommonBubbleConfig__ProtoDecoder.meta_arrow_position;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c262260A9l.LJII = ((Integer) dataNode.get(interfaceC21252217zR8)).intValue();
        }
        return c262260A9l;
    }
}
