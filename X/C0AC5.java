package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.MatchInfo_MatchSkinInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AC5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC5 {
    public static C0AC6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0AC6 c0ac6 = new C0AC6();
        MatchInfo_MatchSkinInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_user_banner_image;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0ac6.LJII = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_tool_bar_image;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0ac6.LJIIIIZZ = (IImageModel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_tab_unselected_color;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0ac6.LIZLLL = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_unfollow_skin;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0ac6.LIZ = (C262870ABu) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_anchor_name_color;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0ac6.LJFF = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_anchor_info_color;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0ac6.LJI = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_comment_place_holder_bg_color;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c0ac6.LJIIIZ = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_comment_place_holder_color;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c0ac6.LJ = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_tab_selected_color;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c0ac6.LIZJ = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_share_icon;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c0ac6.LJIIJ = (IImageModel) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = MatchInfo_MatchSkinInfo__ProtoDecoder.meta_followed_skin;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c0ac6.LIZIZ = (C262870ABu) dataNode.get(interfaceC21252217zR11);
        }
        return c0ac6;
    }
}
