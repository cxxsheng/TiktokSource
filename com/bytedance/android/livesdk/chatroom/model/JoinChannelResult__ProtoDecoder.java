package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C265930ANo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class JoinChannelResult__ProtoDecoder implements IProtoDecoder<JoinChannelResult> {
    public static final C265930ANo Companion;
    public static final InterfaceC21248117ym<JoinChannelResult> META;
    public static final InterfaceC21252217zR meta_apply_type;
    public static final InterfaceC21252217zR meta_city_effect;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_delegate_setting;
    public static final InterfaceC21252217zR meta_is_paid_linkmic;
    public static final InterfaceC21252217zR meta_link_game_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_live_core_settings;
    public static final InterfaceC21252217zR meta_match_effect;
    public static final InterfaceC21252217zR meta_pay_count;
    public static final InterfaceC21252217zR meta_prompt;
    public static final InterfaceC21252217zR meta_prompt_with_earphone;
    public static final InterfaceC21252217zR meta_token;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C265930ANo c265930ANo = new C265930ANo();
        Companion = c265930ANo;
        C21247917yk c21247917yk = new C21247917yk("delegate_setting", 2, new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.DelegateSetting"), AFLambdaS301S0000000_5.get$arr$(818));
        meta_delegate_setting = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("prompt", 1, c260390A2g, null);
        meta_prompt = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("prompt_with_earphone", 13, c260390A2g, null);
        meta_prompt_with_earphone = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("city_effect", 10, new C21247617yh("webcast.im.CityEffect"), AFLambdaS301S0000000_5.get$arr$(816));
        meta_city_effect = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("live_core_settings", 4, c260390A2g, null);
        meta_live_core_settings = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("version", 7, c0a2z, null);
        meta_version = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("pay_count", 5, c0a2z, null);
        meta_pay_count = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("match_effect", 9, new C21247617yh("webcast.im.MatchEffect"), AFLambdaS301S0000000_5.get$arr$(821));
        meta_match_effect = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("token", 3, c260390A2g, null);
        meta_token = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("apply_type", 8, C260330A2a.LIZJ, null);
        meta_apply_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("linked_users", 6, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(820));
        meta_linked_users = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("is_paid_linkmic", 12, C260360A2d.LIZJ, null);
        meta_is_paid_linkmic = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("link_game_info", 15, new C21247617yh("webcast.data.LinkGameInfo"), AFLambdaS301S0000000_5.get$arr$(819));
        meta_link_game_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("client_ui_info", 17, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(817));
        meta_client_ui_info = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk9, c21247917yk14, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk11, c21247917yk, c21247917yk13, c21247917yk12, c21247917yk2, c21247917yk10};
        JoinChannelResult__ProtoDecoder$Companion$META$1 joinChannelResult__ProtoDecoder$Companion$META$1 = new JoinChannelResult__ProtoDecoder$Companion$META$1(c265930ANo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247817yj(JoinChannelResult.class, c21247617yh, arrayList, arrayList2, joinChannelResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public JoinChannelResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265930ANo.LIZ(flexDataNode);
    }
}
