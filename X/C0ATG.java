package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.Prop__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.BannerInRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATG {
    public static InterfaceC21248117ym LIZIZ() {
        return Prop__ProtoDecoder.META;
    }

    public static Prop LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Prop prop = new Prop();
        ((ReflectiveFlexDataNode) prop.getDataNode()).setupFieldValueMapFrom(dataNode);
        Prop__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Prop__ProtoDecoder.meta_primary_effect_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            prop.primaryEffectId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Prop__ProtoDecoder.meta_next_expire;
        if (dataNode.contains(interfaceC21252217zR2)) {
            prop.nextExpire = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Prop__ProtoDecoder.meta_description;
        if (dataNode.contains(interfaceC21252217zR3)) {
            prop.description = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Prop__ProtoDecoder.meta_prop_def_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            prop.id = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Prop__ProtoDecoder.meta_manual;
        if (dataNode.contains(interfaceC21252217zR5)) {
            prop.manual = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Prop__ProtoDecoder.meta_diamond;
        if (dataNode.contains(interfaceC21252217zR6)) {
            prop.diamond = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = Prop__ProtoDecoder.meta_reddot_tip;
        if (dataNode.contains(interfaceC21252217zR7)) {
            prop.reddotTip = ((Boolean) dataNode.get(interfaceC21252217zR7)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = Prop__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR8)) {
            prop.icon = (ImageModel) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = Prop__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR9)) {
            prop.count = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR10 = Prop__ProtoDecoder.meta_name;
        if (dataNode.contains(interfaceC21252217zR10)) {
            prop.name = (String) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = Prop__ProtoDecoder.meta_gift;
        if (dataNode.contains(interfaceC21252217zR11)) {
            prop.gift = (Gift) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = Prop__ProtoDecoder.meta_label_icon;
        if (dataNode.contains(interfaceC21252217zR12)) {
            prop.labelIcon = (ImageModel) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = Prop__ProtoDecoder.meta_diamond_icon;
        if (dataNode.contains(interfaceC21252217zR13)) {
            prop.diamondLabel = (ImageModel) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = Prop__ProtoDecoder.meta_is_aweme_free_gift;
        if (dataNode.contains(interfaceC21252217zR14)) {
            prop.isAwemeFreeGift = ((Long) dataNode.get(interfaceC21252217zR14)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = Prop__ProtoDecoder.meta_banner;
        if (dataNode.contains(interfaceC21252217zR15)) {
            prop.banner = (BannerInRoom) dataNode.get(interfaceC21252217zR15);
        }
        InterfaceC21252217zR interfaceC21252217zR16 = Prop__ProtoDecoder.meta_prop_def_type;
        if (dataNode.contains(interfaceC21252217zR16)) {
            prop.propType = ((Long) dataNode.get(interfaceC21252217zR16)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR17 = Prop__ProtoDecoder.meta_prop_def_sub_type;
        if (dataNode.contains(interfaceC21252217zR17)) {
            prop.propDefSubType = ((Long) dataNode.get(interfaceC21252217zR17)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR18 = Prop__ProtoDecoder.meta_scheme_url;
        if (dataNode.contains(interfaceC21252217zR18)) {
            prop.schemeUrl = (String) dataNode.get(interfaceC21252217zR18);
        }
        InterfaceC21252217zR interfaceC21252217zR19 = Prop__ProtoDecoder.meta_is_displayed_on_panel;
        if (dataNode.contains(interfaceC21252217zR19)) {
            prop.isDisplayedOnPanel = ((Boolean) dataNode.get(interfaceC21252217zR19)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR20 = Prop__ProtoDecoder.meta_set_gray;
        if (dataNode.contains(interfaceC21252217zR20)) {
            prop.setGray = ((Boolean) dataNode.get(interfaceC21252217zR20)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR21 = Prop__ProtoDecoder.meta_prop_description;
        if (dataNode.contains(interfaceC21252217zR21)) {
            prop.propDescription = (String) dataNode.get(interfaceC21252217zR21);
        }
        InterfaceC21252217zR interfaceC21252217zR22 = Prop__ProtoDecoder.meta_expire_description;
        if (dataNode.contains(interfaceC21252217zR22)) {
            prop.expireDescription = (String) dataNode.get(interfaceC21252217zR22);
        }
        InterfaceC21252217zR interfaceC21252217zR23 = Prop__ProtoDecoder.meta_ref_id;
        if (dataNode.contains(interfaceC21252217zR23)) {
            prop.refId = (String) dataNode.get(interfaceC21252217zR23);
        }
        return prop;
    }
}
