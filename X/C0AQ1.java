package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser__ProtoDecoder;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQ1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ1 {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorLinkUser__ProtoDecoder.META;
    }

    public static AnchorLinkUser LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorLinkUser anchorLinkUser = new AnchorLinkUser();
        ((ReflectiveFlexDataNode) anchorLinkUser.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorLinkUser__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorLinkUser__ProtoDecoder.meta_mc_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorLinkUser.mcStatus = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorLinkUser__ProtoDecoder.meta_silence_status;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorLinkUser.mSilenceStatus = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorLinkUser__ProtoDecoder.meta_k_song_uid;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorLinkUser.kSongUid = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = AnchorLinkUser__ProtoDecoder.meta_linker_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            anchorLinkUser.mLinkerId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = AnchorLinkUser__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR5)) {
            anchorLinkUser.mContent = (ListUserContent) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = AnchorLinkUser__ProtoDecoder.meta_user_position;
        if (dataNode.contains(interfaceC21252217zR6)) {
            anchorLinkUser.mUserPosition = ((Integer) dataNode.get(interfaceC21252217zR6)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = AnchorLinkUser__ProtoDecoder.meta_link_status;
        if (dataNode.contains(interfaceC21252217zR7)) {
            anchorLinkUser.mStatus = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = AnchorLinkUser__ProtoDecoder.meta_linkmic_unique_id;
        if (dataNode.contains(interfaceC21252217zR8)) {
            anchorLinkUser.mLinkmicUniqueIdStr = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = AnchorLinkUser__ProtoDecoder.meta_linkmic_id_str;
        if (dataNode.contains(interfaceC21252217zR9)) {
            anchorLinkUser.mLinkmicIdStr = (String) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = AnchorLinkUser__ProtoDecoder.meta_mic_pos_tag_info;
        if (dataNode.contains(interfaceC21252217zR10)) {
            anchorLinkUser.micPosTagInfo = (MicPosTagInfo) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = AnchorLinkUser__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR11)) {
            anchorLinkUser.mUser = (User) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = AnchorLinkUser__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR12)) {
            anchorLinkUser.extra = (String) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = AnchorLinkUser__ProtoDecoder.meta_role_type;
        if (dataNode.contains(interfaceC21252217zR13)) {
            anchorLinkUser.mRoleType = ((Integer) dataNode.get(interfaceC21252217zR13)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR14 = AnchorLinkUser__ProtoDecoder.meta_is_background;
        if (dataNode.contains(interfaceC21252217zR14)) {
            anchorLinkUser.isBackground = ((Long) dataNode.get(interfaceC21252217zR14)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = AnchorLinkUser__ProtoDecoder.meta_modify_time;
        if (dataNode.contains(interfaceC21252217zR15)) {
            anchorLinkUser.mModifyTime = ((Long) dataNode.get(interfaceC21252217zR15)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = AnchorLinkUser__ProtoDecoder.meta_link_type;
        if (dataNode.contains(interfaceC21252217zR16)) {
            anchorLinkUser.mLinkType = ((Integer) dataNode.get(interfaceC21252217zR16)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR17 = AnchorLinkUser__ProtoDecoder.meta_linkmic_id;
        if (dataNode.contains(interfaceC21252217zR17)) {
            anchorLinkUser.mLinkmicId = ((Long) dataNode.get(interfaceC21252217zR17)).longValue();
        }
        return anchorLinkUser;
    }
}
