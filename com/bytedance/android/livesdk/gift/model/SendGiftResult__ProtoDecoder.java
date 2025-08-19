package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C0AK7;
import X.C1607280rop;
import X.C1640790sgs;
import X.C1641210shY;
import X.C1641220shZ;
import X.C17V4;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C212607181y;
import X.C2518409n9;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.model.profit.DSLimitCalmPeriod__ProtoDecoder;
import com.bytedance.android.live.profit.privilege.ProfitCheckConfig;
import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SendGiftResult__ProtoDecoder implements IProtoDecoder<SendGiftResult> {
    public static final C212607181y Companion;
    public static final InterfaceC21248117ym<SendGiftResult> META;
    public static final InterfaceC21252217zR meta_anchor_gift;
    public static final InterfaceC21252217zR meta_calm_period;
    public static final InterfaceC21252217zR meta_client_gift_source;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_combo_hint;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_diy_item_info;
    public static final InterfaceC21252217zR meta_ds_alert_info;
    public static final InterfaceC21252217zR meta_extra_effect;
    public static final InterfaceC21252217zR meta_fan_ticket_count;
    public static final InterfaceC21252217zR meta_force_display_effects;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gift_struct;
    public static final InterfaceC21252217zR meta_gifts;
    public static final InterfaceC21252217zR meta_group_count;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_left_diamond;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_msg_ids;
    public static final InterfaceC21252217zR meta_multi_send_effect_level;
    public static final InterfaceC21252217zR meta_multi_send_success_count;
    public static final InterfaceC21252217zR meta_multi_send_to_openuid;
    public static final InterfaceC21252217zR meta_multi_send_to_user_id;
    public static final InterfaceC21252217zR meta_next_send_ctl;
    public static final InterfaceC21252217zR meta_pet_effect_info;
    public static final InterfaceC21252217zR meta_profit_check_config;
    public static final InterfaceC21252217zR meta_prop_def_id;
    public static final InterfaceC21252217zR meta_prop_type;
    public static final InterfaceC21252217zR meta_props;
    public static final InterfaceC21252217zR meta_repeat_count;
    public static final InterfaceC21252217zR meta_repeat_times;
    public static final InterfaceC21252217zR meta_room_fan_ticket_count;
    public static final InterfaceC21252217zR meta_send_time;
    public static final InterfaceC21252217zR meta_send_together;
    public static final InterfaceC21252217zR meta_series_gift_data;
    public static final InterfaceC21252217zR meta_to_openids;
    public static final InterfaceC21252217zR meta_to_user_ids;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_display_text$_anonymous_$0() {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Type meta_gift_struct$_anonymous_$6() {
        return C21247217yd.LIZJ(IGift.class);
    }

    public static final Type meta_props$_anonymous_$1() {
        return C21247217yd.LIZJ(IProp.class);
    }

    public static final Type meta_anchor_gift$_anonymous_$5() {
        IAnchorGiftData.Companion.getClass();
        return C0AK7.LIZJ;
    }

    public static final Type meta_calm_period$_anonymous_$7() {
        DSLimitCalmPeriod__ProtoDecoder.Companion.getClass();
        return DSLimitCalmPeriod__ProtoDecoder.META;
    }

    public static final Type meta_ds_alert_info$_anonymous_() {
        DSAlertInfo.Companion.getClass();
        return C17V4.LJIIJJI;
    }

    public static final Type meta_extra_effect$_anonymous_$9() {
        ExtraEffectInfo.Companion.getClass();
        return C1640790sgs.LIZLLL;
    }

    public static final Type meta_gifts$_anonymous_$2() {
        GiftResultData__ProtoDecoder.Companion.getClass();
        return GiftResultData__ProtoDecoder.META;
    }

    public static final Type meta_pet_effect_info$_anonymous_$12() {
        IPetEffectInfo.Companion.getClass();
        return C2518409n9.LJ;
    }

    public static final Type meta_profit_check_config$_anonymous_$10() {
        ProfitCheckConfig.Companion.getClass();
        return ProfitCheckConfig.META;
    }

    public static final Type meta_send_together$_anonymous_$8() {
        SendTogetherInfo.Companion.getClass();
        return C1641220shZ.LJ;
    }

    public static final Type meta_series_gift_data$_anonymous_$11() {
        SeriesPlayGiftData.Companion.getClass();
        return C1641210shY.LJII;
    }

    static {
        C212607181y c212607181y = new C212607181y();
        Companion = c212607181y;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("to_openids", 5001, new C1607280rop(c260390A2g), null);
        meta_to_openids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("multi_send_to_openuid", 5000, c260390A2g, null);
        meta_multi_send_to_openuid = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("to_user_ids", 24, new C1607280rop(c0a2z), null);
        meta_to_user_ids = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ds_alert_info", 37, new C21247617yh("webcast.data.DSAlertInfo"), new AObjectS46S0000000_43(77));
        meta_ds_alert_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("multi_send_to_user_id", 22, c0a2z, null);
        meta_multi_send_to_user_id = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("repeat_times", 38, c260330A2a, null);
        meta_repeat_times = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("msg_ids", 39, new C1607280rop(c0a2z), null);
        meta_msg_ids = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), new AObjectS46S0000000_43(56));
        meta_display_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("fan_ticket_count", 2, c0a2z, null);
        meta_fan_ticket_count = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_fan_ticket_count", 16, c0a2z, null);
        meta_room_fan_ticket_count = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("left_diamond", 6, c0a2z, null);
        meta_left_diamond = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("describe", 3, c260390A2g, null);
        meta_describe = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("gift_id", 4, c0a2z, null);
        meta_gift_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("group_count", 5, c0a2z, null);
        meta_group_count = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("group_id", 17, c0a2z, null);
        meta_group_id = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("repeat_count", 7, c0a2z, null);
        meta_repeat_count = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("combo_count", 8, c0a2z, null);
        meta_combo_count = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("msg_id", 12, c0a2z, null);
        meta_msg_id = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("prop_def_id", 9, c0a2z, null);
        meta_prop_def_id = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("prop_type", 10, c0a2z, null);
        meta_prop_type = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("props", 11, new C1607280rop(new C21247617yh("webcast.data.PropSummary")), new AObjectS46S0000000_43(58));
        meta_props = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("gifts", 15, new C1607280rop(new C21247617yh("webcast.api.gift.GiftData")), new AObjectS46S0000000_43(60));
        meta_gifts = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("combo_hint", 19, new C21247617yh("webcast.api.gift.ComboHint"), new AObjectS46S0000000_43(62));
        meta_combo_hint = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("diy_item_info", 20, c260390A2g, null);
        meta_diy_item_info = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("next_send_ctl", 35, new C21247617yh("webcast.api.gift.NextSendParams"), new AObjectS46S0000000_43(64));
        meta_next_send_ctl = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("multi_send_success_count", 21, c260330A2a, null);
        meta_multi_send_success_count = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("anchor_gift", 23, new C21247617yh("webcast.data.AnchorGiftData"), new AObjectS46S0000000_43(78));
        meta_anchor_gift = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("gift_struct", 27, new C21247617yh("webcast.data.GiftStruct"), new AObjectS46S0000000_43(79));
        meta_gift_struct = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("calm_period", 18, new C21247617yh("webcast.data.DSLimitCalmPeriod"), new AObjectS46S0000000_43(80));
        meta_calm_period = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("client_gift_source", 28, c260330A2a, null);
        meta_client_gift_source = c21247917yk30;
        C21247917yk c21247917yk31 = new C21247917yk("send_together", 29, new C21247617yh("webcast.data.SendTogether"), new AObjectS46S0000000_43(81));
        meta_send_together = c21247917yk31;
        C21247917yk c21247917yk32 = new C21247917yk("extra_effect", 30, new C21247617yh("webcast.data.ExtraEffect"), new AObjectS46S0000000_43(82));
        meta_extra_effect = c21247917yk32;
        C21247917yk c21247917yk33 = new C21247917yk("force_display_effects", 26, c0a2z, null);
        meta_force_display_effects = c21247917yk33;
        C21247917yk c21247917yk34 = new C21247917yk("send_time", 25, c0a2z, null);
        meta_send_time = c21247917yk34;
        C21247917yk c21247917yk35 = new C21247917yk("multi_send_effect_level", 31, c260330A2a, null);
        meta_multi_send_effect_level = c21247917yk35;
        C21247917yk c21247917yk36 = new C21247917yk("profit_check_config", 32, new C21247617yh("webcast.data.ProfitCheckConfig"), new AObjectS46S0000000_43(84));
        meta_profit_check_config = c21247917yk36;
        C21247917yk c21247917yk37 = new C21247917yk("series_gift_data", 36, new C1607280rop(new C21247617yh("webcast.data.SeriesPlayGift")), new AObjectS46S0000000_43(50));
        meta_series_gift_data = c21247917yk37;
        C21247917yk c21247917yk38 = new C21247917yk("pet_effect_info", 40, new C21247617yh("webcast.data.PetEffectInfo"), new AObjectS46S0000000_43(53));
        meta_pet_effect_info = c21247917yk38;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk26, c21247917yk14, c21247917yk33, c21247917yk35, c21247917yk3, c21247917yk36, c21247917yk16, c21247917yk20, c21247917yk8, c21247917yk, c21247917yk25, c21247917yk32, c21247917yk10, c21247917yk27, c21247917yk30, c21247917yk18, c21247917yk22, c21247917yk9, c21247917yk31, c21247917yk5, c21247917yk7, c21247917yk13, c21247917yk2, c21247917yk4, c21247917yk17, c21247917yk6, c21247917yk21, c21247917yk24, c21247917yk28, c21247917yk23, c21247917yk34, c21247917yk15, c21247917yk29, c21247917yk38, c21247917yk19, c21247917yk37, c21247917yk11, c21247917yk12};
        SendGiftResult__ProtoDecoder$Companion$META$1 sendGiftResult__ProtoDecoder$Companion$META$1 = new SendGiftResult__ProtoDecoder$Companion$META$1(c212607181y);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftSendResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 38);
        META = new C21247817yj(SendGiftResult.class, c21247617yh, arrayList, arrayList2, sendGiftResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SendGiftResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C212607181y.LIZ(flexDataNode);
    }
}
