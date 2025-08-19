package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AN3;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class LinkReplyResult__ProtoDecoder implements IProtoDecoder<LinkReplyResult> {
    public static final C0AN3 Companion;
    public static final InterfaceC21248117ym<LinkReplyResult> META;
    public static final InterfaceC21252217zR meta_access_key;
    public static final InterfaceC21252217zR meta_biz_join_channel;
    public static final InterfaceC21252217zR meta_confluence_type;
    public static final InterfaceC21252217zR meta_joinable;
    public static final InterfaceC21252217zR meta_kicked_users_unique_id;
    public static final InterfaceC21252217zR meta_link_mic_id;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public static final InterfaceC21252217zR meta_rival_linkmic_id;
    public static final InterfaceC21252217zR meta_rival_linkmic_id_str;
    public static final InterfaceC21252217zR meta_rtc_app_id;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN3 c0an3 = new C0AN3();
        Companion = c0an3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("link_mic_id", 2, c0a2z, null);
        meta_link_mic_id = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("joinable", 3, c260360A2d, null);
        meta_joinable = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("confluence_type", 4, C260330A2a.LIZJ, null);
        meta_confluence_type = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rtc_app_id", 6, c260390A2g, null);
        meta_rtc_app_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rtc_ext_info", 5, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linkmic_id_str", 15, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rival_linkmic_id", 16, c0a2z, null);
        meta_rival_linkmic_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rival_linkmic_id_str", 17, c260390A2g, null);
        meta_rival_linkmic_id_str = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("multi_channel_info", 20, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(938));
        meta_multi_channel_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linker_content_map", 21, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(937));
        meta_linker_content_map = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("kicked_users_unique_id", 23, c260390A2g, null);
        meta_kicked_users_unique_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("access_key", 1, c260390A2g, null);
        meta_access_key = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("biz_join_channel", 18, c260360A2d, null);
        meta_biz_join_channel = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk8, c21247917yk9, c21247917yk5, c21247917yk4, c21247917yk10, c21247917yk11, c21247917yk6, c21247917yk12, c21247917yk3, c21247917yk13, c21247917yk2, c21247917yk};
        LinkReplyResult__ProtoDecoder$Companion$META$1 linkReplyResult__ProtoDecoder$Companion$META$1 = new LinkReplyResult__ProtoDecoder$Companion$META$1(c0an3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ReplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(LinkReplyResult.class, c21247617yh, arrayList, arrayList2, linkReplyResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkReplyResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN3.LIZ(flexDataNode);
    }
}
