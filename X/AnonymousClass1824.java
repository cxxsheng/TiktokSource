package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.GiftResultData;
import com.bytedance.android.livesdk.gift.model.GiftResultData__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper;
import com.bytedance.android.livesdk.gift.model.IGiftTip;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1824, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1824 {
    public static GiftResultData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GiftResultData giftResultData = new GiftResultData();
        ((ReflectiveFlexDataNode) giftResultData.getDataNode()).setupFieldValueMapFrom(dataNode);
        GiftResultData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GiftResultData__ProtoDecoder.meta_display_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            giftResultData.displayText = (IText) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GiftResultData__ProtoDecoder.meta_describe;
        if (dataNode.contains(interfaceC21252217zR2)) {
            giftResultData.describe = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GiftResultData__ProtoDecoder.meta_gift_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            giftResultData.giftId = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GiftResultData__ProtoDecoder.meta_group_count;
        if (dataNode.contains(interfaceC21252217zR4)) {
            giftResultData.groupCount = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GiftResultData__ProtoDecoder.meta_repeat_count;
        if (dataNode.contains(interfaceC21252217zR5)) {
            giftResultData.repeatCount = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = GiftResultData__ProtoDecoder.meta_combo_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            giftResultData.comboCount = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = GiftResultData__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR7)) {
            giftResultData.msgId = ((Long) dataNode.get(interfaceC21252217zR7)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR8 = GiftResultData__ProtoDecoder.meta_tray_display_text;
        if (dataNode.contains(interfaceC21252217zR8)) {
            giftResultData.trayDisplayText = (IText) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = GiftResultData__ProtoDecoder.meta_gift_banner;
        if (dataNode.contains(interfaceC21252217zR9)) {
            giftResultData.giftBanner = (C0AYD) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = GiftResultData__ProtoDecoder.meta_tray_info;
        if (dataNode.contains(interfaceC21252217zR10)) {
            giftResultData.giftTrayInfo = (GiftTrayInfo) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = GiftResultData__ProtoDecoder.meta_top_bar_text;
        if (dataNode.contains(interfaceC21252217zR11)) {
            giftResultData.topBarText = (String) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = GiftResultData__ProtoDecoder.meta_gift_extra;
        if (dataNode.contains(interfaceC21252217zR12)) {
            giftResultData.giftExtra = (IGiftExtraWrapper) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = GiftResultData__ProtoDecoder.meta_asset_effect_mix_info;
        if (dataNode.contains(interfaceC21252217zR13)) {
            giftResultData.assetEffectMixInfo = (AssetEffectMixInfo) dataNode.get(interfaceC21252217zR13);
        }
        InterfaceC21252217zR interfaceC21252217zR14 = GiftResultData__ProtoDecoder.meta_origin_gift_id;
        if (dataNode.contains(interfaceC21252217zR14)) {
            giftResultData.originGiftId = ((Long) dataNode.get(interfaceC21252217zR14)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR15 = GiftResultData__ProtoDecoder.meta_buff_level;
        if (dataNode.contains(interfaceC21252217zR15)) {
            giftResultData.buffLevel = ((Integer) dataNode.get(interfaceC21252217zR15)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR16 = GiftResultData__ProtoDecoder.meta_gift_tip;
        if (dataNode.contains(interfaceC21252217zR16)) {
            giftResultData.giftTip = (IGiftTip) dataNode.get(interfaceC21252217zR16);
        }
        return giftResultData;
    }
}
