package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C212606181x;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PropConsumeResult__ProtoDecoder implements IProtoDecoder<PropConsumeResult> {
    public static final C212606181x Companion;
    public static final InterfaceC21248117ym<PropConsumeResult> META;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_fan_ticket_count;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_gifts;
    public static final InterfaceC21252217zR meta_group_count;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_is_aweme_free_gift;
    public static final InterfaceC21252217zR meta_left_diamond;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_prop_def_id;
    public static final InterfaceC21252217zR meta_prop_type;
    public static final InterfaceC21252217zR meta_props;
    public static final InterfaceC21252217zR meta_repeat_count;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_display_text$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Type meta_gifts$_anonymous_$1() {
        return C21247217yd.LIZJ(IGiftResultData.class);
    }

    public static final Type meta_props$_anonymous_$0() {
        return C21247217yd.LIZJ(IProp.class);
    }

    static {
        C212606181x c212606181x = new C212606181x();
        Companion = c212606181x;
        C21247917yk c21247917yk = new C21247917yk("display_text", 14, new C21247617yh("webcast.data.Text"), new AObjectS46S0000000_43(71));
        meta_display_text = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket_count", 2, c0a2z, null);
        meta_fan_ticket_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left_diamond", 6, c0a2z, null);
        meta_left_diamond = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("describe", 3, c260390A2g, null);
        meta_describe = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("gift_id", 4, c0a2z, null);
        meta_gift_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("group_count", 5, c0a2z, null);
        meta_group_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("group_id", 16, c0a2z, null);
        meta_group_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("repeat_count", 8, c0a2z, null);
        meta_repeat_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("combo_count", 9, c0a2z, null);
        meta_combo_count = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("msg_id", 1, c260390A2g, null);
        meta_msg_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("prop_def_id", 10, c0a2z, null);
        meta_prop_def_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("is_aweme_free_gift", 13, c0a2z, null);
        meta_is_aweme_free_gift = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("prop_type", 11, c0a2z, null);
        meta_prop_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("props", 12, new C1607280rop(new C21247617yh("webcast.data.PropSummary")), new AObjectS46S0000000_43(73));
        meta_props = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("gifts", 15, new C1607280rop(new C21247617yh("webcast.api.gift.GiftData")), new AObjectS46S0000000_43(75));
        meta_gifts = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk12, c21247917yk6, c21247917yk5, c21247917yk9, c21247917yk8, c21247917yk13, c21247917yk, c21247917yk14, c21247917yk7, c21247917yk11, c21247917yk3, c21247917yk4, c21247917yk10, c21247917yk15};
        PropConsumeResult__ProtoDecoder$Companion$META$1 propConsumeResult__ProtoDecoder$Companion$META$1 = new PropConsumeResult__ProtoDecoder$Companion$META$1(c212606181x);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.prop.PropConsumeResult.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(PropConsumeResult.class, c21247617yh, arrayList, arrayList2, propConsumeResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PropConsumeResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C212606181x.LIZ(flexDataNode);
    }
}
