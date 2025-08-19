package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.BaseProfileInfo__ProtoDecoder;
import com.bytedance.android.live.base.model.user.ProfilePoiInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384341IFh {
    public static BaseProfileInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        BaseProfileInfo baseProfileInfo = new BaseProfileInfo();
        ((ReflectiveFlexDataNode) baseProfileInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        BaseProfileInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BaseProfileInfo__ProtoDecoder.meta_nickname;
        if (dataNode.contains(interfaceC21252217zR)) {
            baseProfileInfo.nickName = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BaseProfileInfo__ProtoDecoder.meta_poi_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            baseProfileInfo.poiInfo = (ProfilePoiInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BaseProfileInfo__ProtoDecoder.meta_signature;
        if (dataNode.contains(interfaceC21252217zR3)) {
            baseProfileInfo.signature = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BaseProfileInfo__ProtoDecoder.meta_sec_uid;
        if (dataNode.contains(interfaceC21252217zR4)) {
            baseProfileInfo.secUid = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BaseProfileInfo__ProtoDecoder.meta_city;
        if (dataNode.contains(interfaceC21252217zR5)) {
            baseProfileInfo.city = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BaseProfileInfo__ProtoDecoder.meta_location_city;
        if (dataNode.contains(interfaceC21252217zR6)) {
            baseProfileInfo.locationCity = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = BaseProfileInfo__ProtoDecoder.meta_age;
        if (dataNode.contains(interfaceC21252217zR7)) {
            baseProfileInfo.age = ((Integer) dataNode.get(interfaceC21252217zR7)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = BaseProfileInfo__ProtoDecoder.meta_school;
        if (dataNode.contains(interfaceC21252217zR8)) {
            baseProfileInfo.school = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = BaseProfileInfo__ProtoDecoder.meta_gender;
        if (dataNode.contains(interfaceC21252217zR9)) {
            baseProfileInfo.gender = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = BaseProfileInfo__ProtoDecoder.meta_display_id;
        if (dataNode.contains(interfaceC21252217zR10)) {
            baseProfileInfo.displayId = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = BaseProfileInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR11)) {
            baseProfileInfo.avatarThumb = (IImageModel) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = BaseProfileInfo__ProtoDecoder.meta_avatar_medium;
        if (dataNode.contains(interfaceC21252217zR12)) {
            baseProfileInfo.avatarMedium = (IImageModel) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = BaseProfileInfo__ProtoDecoder.meta_avatar_large;
        if (dataNode.contains(interfaceC21252217zR13)) {
            baseProfileInfo.avatarLarge = (IImageModel) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = BaseProfileInfo__ProtoDecoder.meta_id_str;
        if (dataNode.contains(interfaceC21252217zR14)) {
            baseProfileInfo.idStr = (String) dataNode.get(interfaceC21252217zR14);
        }
        InterfaceC21252217zR interfaceC21252217zR15 = BaseProfileInfo__ProtoDecoder.meta_secret;
        if (dataNode.contains(interfaceC21252217zR15)) {
            baseProfileInfo.secret = ((Integer) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = BaseProfileInfo__ProtoDecoder.meta_remark_name;
        if (dataNode.contains(interfaceC21252217zR16)) {
            baseProfileInfo.remarkName = (String) dataNode.get(interfaceC21252217zR16);
        }
        InterfaceC21252217zR interfaceC21252217zR17 = BaseProfileInfo__ProtoDecoder.meta_mystery_man;
        if (dataNode.contains(interfaceC21252217zR17)) {
            baseProfileInfo.mysteryMan = ((Integer) dataNode.get(interfaceC21252217zR17)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = BaseProfileInfo__ProtoDecoder.meta_saas_base_info;
        if (dataNode.contains(interfaceC21252217zR18)) {
            baseProfileInfo.saasBaseInfo = (C957720av9) dataNode.get(interfaceC21252217zR18);
        }
        return baseProfileInfo;
    }
}
