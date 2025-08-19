package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.BattleRivalTag;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266450APo {
    public static InterfaceC21248117ym LIZIZ() {
        return RivalsSearchAnchorInfo__ProtoDecoder.META;
    }

    public static RivalsSearchAnchorInfo LIZ(FlexDataNode dataNode) {
        List<BattleRivalTag> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RivalsSearchAnchorInfo rivalsSearchAnchorInfo = new RivalsSearchAnchorInfo();
        ((ReflectiveFlexDataNode) rivalsSearchAnchorInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        RivalsSearchAnchorInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalsSearchAnchorInfo__ProtoDecoder.meta_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            rivalsSearchAnchorInfo.userId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalsSearchAnchorInfo__ProtoDecoder.meta_open_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rivalsSearchAnchorInfo.userOpenId = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RivalsSearchAnchorInfo__ProtoDecoder.meta_sec_user_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            rivalsSearchAnchorInfo.secUserId = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RivalsSearchAnchorInfo__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            rivalsSearchAnchorInfo.roomId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RivalsSearchAnchorInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR5)) {
            rivalsSearchAnchorInfo.avatarThumb = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RivalsSearchAnchorInfo__ProtoDecoder.meta_nick_name;
        if (dataNode.contains(interfaceC21252217zR6)) {
            rivalsSearchAnchorInfo.nickName = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RivalsSearchAnchorInfo__ProtoDecoder.meta_short_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            rivalsSearchAnchorInfo.shortId = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RivalsSearchAnchorInfo__ProtoDecoder.meta_fans_num;
        if (dataNode.contains(interfaceC21252217zR8)) {
            rivalsSearchAnchorInfo.fansNum = ((Long) dataNode.get(interfaceC21252217zR8)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RivalsSearchAnchorInfo__ProtoDecoder.meta_link_status;
        if (dataNode.contains(interfaceC21252217zR9)) {
            rivalsSearchAnchorInfo.linkStatus = ((Long) dataNode.get(interfaceC21252217zR9)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = RivalsSearchAnchorInfo__ProtoDecoder.meta_status_reason;
        if (dataNode.contains(interfaceC21252217zR10)) {
            rivalsSearchAnchorInfo.statusReason = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = RivalsSearchAnchorInfo__ProtoDecoder.meta_custom_verify;
        if (dataNode.contains(interfaceC21252217zR11)) {
            rivalsSearchAnchorInfo.customVerify = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = RivalsSearchAnchorInfo__ProtoDecoder.meta_display_id;
        if (dataNode.contains(interfaceC21252217zR12)) {
            rivalsSearchAnchorInfo.displayId = (String) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = RivalsSearchAnchorInfo__ProtoDecoder.meta_room;
        if (dataNode.contains(interfaceC21252217zR13)) {
            rivalsSearchAnchorInfo.room = (Room) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = RivalsSearchAnchorInfo__ProtoDecoder.meta_follow_type;
        if (dataNode.contains(interfaceC21252217zR14)) {
            rivalsSearchAnchorInfo.followType = ((Integer) dataNode.get(interfaceC21252217zR14)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = RivalsSearchAnchorInfo__ProtoDecoder.meta_sign_extra;
        if (dataNode.contains(interfaceC21252217zR15)) {
            rivalsSearchAnchorInfo.signExtra = (String) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = RivalsSearchAnchorInfo__ProtoDecoder.meta_extra_info;
        if (dataNode.contains(interfaceC21252217zR16)) {
            rivalsSearchAnchorInfo.rivalExtraInfo = (RivalExtraInfo) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = RivalsSearchAnchorInfo__ProtoDecoder.meta_gender;
        if (dataNode.contains(interfaceC21252217zR17)) {
            rivalsSearchAnchorInfo.gender = ((Long) dataNode.get(interfaceC21252217zR17)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = RivalsSearchAnchorInfo__ProtoDecoder.meta_link_text;
        if (dataNode.contains(interfaceC21252217zR18)) {
            rivalsSearchAnchorInfo.linkText = (String) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = RivalsSearchAnchorInfo__ProtoDecoder.meta_battle_attached_info;
        if (dataNode.contains(interfaceC21252217zR19)) {
            rivalsSearchAnchorInfo.battleAttachedInfo = (String) dataNode.get(interfaceC21252217zR19);
        }
        InterfaceC21252217zR interfaceC21252217zR20 = RivalsSearchAnchorInfo__ProtoDecoder.meta_tags;
        if (dataNode.contains(interfaceC21252217zR20)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR20);
        } else {
            if (rivalsSearchAnchorInfo.tags == null) {
                arrayList = new ArrayList<>();
            }
            return rivalsSearchAnchorInfo;
        }
        rivalsSearchAnchorInfo.tags = arrayList;
        return rivalsSearchAnchorInfo;
    }
}
