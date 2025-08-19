package X;

import com.bytedance.android.livesdk.message.model.ag.Highlight;
import com.bytedance.android.livesdk.message.model.ag.Highlight__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2438709aI {
    public static InterfaceC21248117ym LIZIZ() {
        return Highlight__ProtoDecoder.META;
    }

    public static Highlight LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Highlight highlight = new Highlight();
        Highlight__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Highlight__ProtoDecoder.meta_highlight_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            highlight.highlight_type = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Highlight__ProtoDecoder.meta_item_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            highlight.item_id = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Highlight__ProtoDecoder.meta_replay_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            highlight.replay_id = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Highlight__ProtoDecoder.meta_video_source;
        if (dataNode.contains(interfaceC21252217zR4)) {
            highlight.video_source = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Highlight__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            highlight.unique_id = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Highlight__ProtoDecoder.meta_cover_img_url;
        if (dataNode.contains(interfaceC21252217zR6)) {
            highlight.cover_img_url = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = Highlight__ProtoDecoder.meta_play_time_ms;
        if (dataNode.contains(interfaceC21252217zR7)) {
            highlight.play_time_ms = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = Highlight__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR8)) {
            highlight.title = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = Highlight__ProtoDecoder.meta_group_name;
        if (dataNode.contains(interfaceC21252217zR9)) {
            highlight.group_name = (String) dataNode.get(interfaceC21252217zR9);
        }
        return highlight;
    }
}
