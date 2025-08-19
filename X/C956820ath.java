package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ath, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956820ath {
    public static ProfileCustomSkin LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileCustomSkin profileCustomSkin = new ProfileCustomSkin();
        ProfileCustomSkin__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileCustomSkin__ProtoDecoder.meta_bg_ui;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileCustomSkin.bgSkin = (ProfileCustomSkin.BgUI) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileCustomSkin__ProtoDecoder.meta_avatar_border;
        if (dataNode.contains(interfaceC21252217zR2)) {
            profileCustomSkin.avatarBorder = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProfileCustomSkin__ProtoDecoder.meta_secondary_button_ui;
        if (dataNode.contains(interfaceC21252217zR3)) {
            profileCustomSkin.secondaryButtonSkin = (ProfileCustomSkin.SecondaryButtonUI) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProfileCustomSkin__ProtoDecoder.meta_nickname_color;
        if (dataNode.contains(interfaceC21252217zR4)) {
            profileCustomSkin.nickNameColor = (ProfileCustomSkin.GradientColor) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProfileCustomSkin__ProtoDecoder.meta_tag_ui;
        if (dataNode.contains(interfaceC21252217zR5)) {
            profileCustomSkin.tagSkin = (ProfileCustomSkin.TagUI) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ProfileCustomSkin__ProtoDecoder.meta_follow_info_color;
        if (dataNode.contains(interfaceC21252217zR6)) {
            profileCustomSkin.followInfoColor = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ProfileCustomSkin__ProtoDecoder.meta_signature_color;
        if (dataNode.contains(interfaceC21252217zR7)) {
            profileCustomSkin.signatureColor = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ProfileCustomSkin__ProtoDecoder.meta_honor_wall_ui;
        if (dataNode.contains(interfaceC21252217zR8)) {
            profileCustomSkin.honorWallSkin = (ProfileCustomSkin.HonorWallUI) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ProfileCustomSkin__ProtoDecoder.meta_avatar_border_dress_id;
        if (dataNode.contains(interfaceC21252217zR9)) {
            profileCustomSkin.avatarBorderDressId = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ProfileCustomSkin__ProtoDecoder.meta_main_button_ui;
        if (dataNode.contains(interfaceC21252217zR10)) {
            profileCustomSkin.mainButtonUI = (ProfileCustomSkin.MainButtonUI) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ProfileCustomSkin__ProtoDecoder.meta_panel;
        if (dataNode.contains(interfaceC21252217zR11)) {
            profileCustomSkin.panel = (ProfileCustomSkin.Panel) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ProfileCustomSkin__ProtoDecoder.meta_bg_ui_webp;
        if (dataNode.contains(interfaceC21252217zR12)) {
            profileCustomSkin.bgUIWebp = (ProfileCustomSkin.BgUIWebp) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ProfileCustomSkin__ProtoDecoder.meta_dress_id;
        if (dataNode.contains(interfaceC21252217zR13)) {
            profileCustomSkin.dressId = (String) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = ProfileCustomSkin__ProtoDecoder.meta_visitor_button_color;
        if (dataNode.contains(interfaceC21252217zR14)) {
            profileCustomSkin.visitorButtonColor = (String) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = ProfileCustomSkin__ProtoDecoder.meta_suit_shop_enter_button;
        if (dataNode.contains(interfaceC21252217zR15)) {
            profileCustomSkin.suitShopEnterButton = (ProfileCustomSkin.SuitShopEnterButton) dataNode.get(interfaceC21252217zR15);
        }
        return profileCustomSkin;
    }
}
