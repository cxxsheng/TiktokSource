package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.GroupShowUserItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21241217xf {
    public static InterfaceC21248117ym LIZIZ() {
        return GroupShowUserItem__ProtoDecoder.META;
    }

    public static C21241117xe LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C21241117xe c21241117xe = new C21241117xe();
        GroupShowUserItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GroupShowUserItem__ProtoDecoder.meta_show_end_time;
        if (dataNode.contains(interfaceC21252217zR)) {
            c21241117xe.LJFF = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GroupShowUserItem__ProtoDecoder.meta_group_show_cur_round_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c21241117xe.LJ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GroupShowUserItem__ProtoDecoder.meta_group_show_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c21241117xe.LIZ = (IBaseUser) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GroupShowUserItem__ProtoDecoder.meta_show_status_label;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c21241117xe.LJIIIZ = (C266700AQn) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GroupShowUserItem__ProtoDecoder.meta_identity_label;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c21241117xe.LJI = ((Integer) dataNode.get(interfaceC21252217zR5)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GroupShowUserItem__ProtoDecoder.meta_is_best_shower;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c21241117xe.LJIIJ = ((Boolean) dataNode.get(interfaceC21252217zR6)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GroupShowUserItem__ProtoDecoder.meta_bg_image;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c21241117xe.LJIIIIZZ = (IImageModel) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GroupShowUserItem__ProtoDecoder.meta_send_button_text;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c21241117xe.LIZJ = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = GroupShowUserItem__ProtoDecoder.meta_group_show_fan_ticket_count;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c21241117xe.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = GroupShowUserItem__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c21241117xe.LIZIZ = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = GroupShowUserItem__ProtoDecoder.meta_live_avatar_frame_image;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c21241117xe.LJII = (IImageModel) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = GroupShowUserItem__ProtoDecoder.meta_show_status;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c21241117xe.LJIIJJI = ((Integer) dataNode.get(interfaceC21252217zR12)).intValue();
        }
        return c21241117xe;
    }
}
