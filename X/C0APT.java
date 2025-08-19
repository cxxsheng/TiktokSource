package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDigitAvatarEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji__ProtoDecoder;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiPermission;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomInteractEmoji;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APT {
    public static InterfaceC21248117ym LIZIZ() {
        return TalkRoomDynamicEmoji__ProtoDecoder.META;
    }

    public static TalkRoomDynamicEmoji LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = new TalkRoomDynamicEmoji();
        ((ReflectiveFlexDataNode) talkRoomDynamicEmoji.getDelegate().getDataNode()).setupFieldValueMapFrom(dataNode);
        TalkRoomDynamicEmoji__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_tag;
        if (dataNode.contains(interfaceC21252217zR)) {
            talkRoomDynamicEmoji.emojiTag = (C264990AJy) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            talkRoomDynamicEmoji.emojiStatus = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TalkRoomDynamicEmoji__ProtoDecoder.meta_interact_resource;
        if (dataNode.contains(interfaceC21252217zR3)) {
            talkRoomDynamicEmoji.interactEmoji = (TalkRoomInteractEmoji) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TalkRoomDynamicEmoji__ProtoDecoder.meta_is_random;
        if (dataNode.contains(interfaceC21252217zR4)) {
            talkRoomDynamicEmoji.isRandomEmoji = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TalkRoomDynamicEmoji__ProtoDecoder.meta_avatar_resource;
        if (dataNode.contains(interfaceC21252217zR5)) {
            talkRoomDynamicEmoji.digitAvatarEmojiData = (TalkRoomDigitAvatarEmoji) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TalkRoomDynamicEmoji__ProtoDecoder.meta_need_reverse;
        if (dataNode.contains(interfaceC21252217zR6)) {
            talkRoomDynamicEmoji.needReverse = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = TalkRoomDynamicEmoji__ProtoDecoder.meta_permission;
        if (dataNode.contains(interfaceC21252217zR7)) {
            talkRoomDynamicEmoji.emojiPermission = (TalkRoomEmojiPermission) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_dynamic_image;
        if (dataNode.contains(interfaceC21252217zR8)) {
            talkRoomDynamicEmoji.emojiDynamicImage = (IImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = TalkRoomDynamicEmoji__ProtoDecoder.meta_customized_random_resource;
        if (dataNode.contains(interfaceC21252217zR9)) {
            talkRoomDynamicEmoji.customizedRandomResource = (EmojiCustomizedRandomResource) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_label;
        if (dataNode.contains(interfaceC21252217zR10)) {
            talkRoomDynamicEmoji.emojiLabel = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_image;
        if (dataNode.contains(interfaceC21252217zR11)) {
            talkRoomDynamicEmoji.emojiImage = (IImageModel) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_id;
        if (dataNode.contains(interfaceC21252217zR12)) {
            talkRoomDynamicEmoji.emojiId = ((Long) dataNode.get(interfaceC21252217zR12)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR13 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_name;
        if (dataNode.contains(interfaceC21252217zR13)) {
            talkRoomDynamicEmoji.emojiName = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = TalkRoomDynamicEmoji__ProtoDecoder.meta_animation_duration_ms;
        if (dataNode.contains(interfaceC21252217zR14)) {
            talkRoomDynamicEmoji.animationDuration = ((Long) dataNode.get(interfaceC21252217zR14)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_result_duration_ms;
        if (dataNode.contains(interfaceC21252217zR15)) {
            talkRoomDynamicEmoji.emojiResultShowDuration = ((Long) dataNode.get(interfaceC21252217zR15)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = TalkRoomDynamicEmoji__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR16)) {
            talkRoomDynamicEmoji.emojiType = ((Integer) dataNode.get(interfaceC21252217zR16)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR17 = TalkRoomDynamicEmoji__ProtoDecoder.meta_category_type;
        if (dataNode.contains(interfaceC21252217zR17)) {
            talkRoomDynamicEmoji.emojiCategory = ((Integer) dataNode.get(interfaceC21252217zR17)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = TalkRoomDynamicEmoji__ProtoDecoder.meta_emoji_sound;
        if (dataNode.contains(interfaceC21252217zR18)) {
            talkRoomDynamicEmoji.emojiSoundUrl = (String) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = TalkRoomDynamicEmoji__ProtoDecoder.meta_disable;
        if (dataNode.contains(interfaceC21252217zR19)) {
            talkRoomDynamicEmoji.disable = ((Boolean) dataNode.get(interfaceC21252217zR19)).booleanValue();
        }
        return talkRoomDynamicEmoji;
    }
}
