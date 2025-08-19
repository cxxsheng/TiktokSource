package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.InteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.InteractEmojiAnim__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXR {
    public static InterfaceC21248117ym LIZIZ() {
        return InteractEmojiAnim__ProtoDecoder.META;
    }

    public static InteractEmojiAnim LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InteractEmojiAnim interactEmojiAnim = new InteractEmojiAnim();
        ((ReflectiveFlexDataNode) interactEmojiAnim.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        InteractEmojiAnim__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InteractEmojiAnim__ProtoDecoder.meta_interact_emoji;
        if (dataNode.contains(interfaceC21252217zR)) {
            interactEmojiAnim.dynamicImage = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InteractEmojiAnim__ProtoDecoder.meta_own_emoji;
        if (dataNode.contains(interfaceC21252217zR2)) {
            interactEmojiAnim.extraDynamicImage = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InteractEmojiAnim__ProtoDecoder.meta_duration_ms;
        if (dataNode.contains(interfaceC21252217zR3)) {
            interactEmojiAnim.duration = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = InteractEmojiAnim__ProtoDecoder.meta_start;
        if (dataNode.contains(interfaceC21252217zR4)) {
            interactEmojiAnim.start = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = InteractEmojiAnim__ProtoDecoder.meta_offset;
        if (dataNode.contains(interfaceC21252217zR5)) {
            interactEmojiAnim.offset = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = InteractEmojiAnim__ProtoDecoder.meta_scale_up;
        if (dataNode.contains(interfaceC21252217zR6)) {
            interactEmojiAnim.sizeScale = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = InteractEmojiAnim__ProtoDecoder.meta_reshape;
        if (dataNode.contains(interfaceC21252217zR7)) {
            interactEmojiAnim.reshape = ((Boolean) dataNode.get(interfaceC21252217zR7)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = InteractEmojiAnim__ProtoDecoder.meta_reshape_start;
        if (dataNode.contains(interfaceC21252217zR8)) {
            interactEmojiAnim.reshapeStart = (Long) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = InteractEmojiAnim__ProtoDecoder.meta_sound_url;
        if (dataNode.contains(interfaceC21252217zR9)) {
            interactEmojiAnim.soundUrl = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = InteractEmojiAnim__ProtoDecoder.meta_own_emoji_duration_ms;
        if (dataNode.contains(interfaceC21252217zR10)) {
            interactEmojiAnim.extraDuration = ((Long) dataNode.get(interfaceC21252217zR10)).longValue();
        }
        return interactEmojiAnim;
    }
}
