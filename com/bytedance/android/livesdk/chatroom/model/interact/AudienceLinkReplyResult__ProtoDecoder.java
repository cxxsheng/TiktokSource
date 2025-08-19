package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0A6V;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AudienceLinkReplyResult__ProtoDecoder implements IProtoDecoder<AudienceLinkReplyResult> {
    public static final C0A6V Companion;
    public static final InterfaceC21248117ym<AudienceLinkReplyResult> META;
    public static final InterfaceC21252217zR meta_access_key;
    public static final InterfaceC21252217zR meta_anchor_linkmic_id_str;
    public static final InterfaceC21252217zR meta_join_channel_response;
    public static final InterfaceC21252217zR meta_linkmic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_mcu_content;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_rtc_app_id;
    public static final InterfaceC21252217zR meta_rtc_app_sign;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0A6V c0a6v = new C0A6V();
        Companion = c0a6v;
        C21247917yk c21247917yk = new C21247917yk("join_channel_response", 15, new C21247617yh("webcast.api.linkmic_audience.ReplyResponse.EarlyJoinChannelData"), AFLambdaS301S0000000_5.get$arr$(872));
        meta_join_channel_response = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("anchor_linkmic_id_str", 13, c260390A2g, null);
        meta_anchor_linkmic_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("vendor", 3, C260330A2a.LIZJ, null);
        meta_vendor = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_live_core_info", 10, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(875));
        meta_multi_live_core_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rtc_app_sign", 5, c260390A2g, null);
        meta_rtc_app_sign = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("multi_channel_info", 11, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(874));
        meta_multi_channel_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("multi_rtc_info", 9, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(876));
        meta_multi_rtc_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("access_key", 1, c260390A2g, null);
        meta_access_key = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("rtc_ext_info", 7, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("mcu_content", 12, new C21247617yh("webcast.data.MCUContent"), AFLambdaS301S0000000_5.get$arr$(873));
        meta_mcu_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("rtc_app_id", 4, c260390A2g, null);
        meta_rtc_app_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("linkmic_id_str", 6, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("linkmic_id", 2, C0A2Z.LIZJ, null);
        meta_linkmic_id = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk9, c21247917yk11, c21247917yk10, c21247917yk7, c21247917yk12, c21247917yk13, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk8, c21247917yk5, c21247917yk4};
        AudienceLinkReplyResult__ProtoDecoder$Companion$META$1 audienceLinkReplyResult__ProtoDecoder$Companion$META$1 = new AudienceLinkReplyResult__ProtoDecoder$Companion$META$1(c0a6v);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ReplyResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(AudienceLinkReplyResult.class, c21247617yh, arrayList, arrayList2, audienceLinkReplyResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AudienceLinkReplyResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6V.LIZ(flexDataNode);
    }
}
