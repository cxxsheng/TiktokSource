package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0A72;
import X.C1607280rop;
import X.C1607300ror;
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
public final class SwitchSceneResponse__ProtoDecoder implements IProtoDecoder<SwitchSceneResponse> {
    public static final C0A72 Companion;
    public static final InterfaceC21248117ym<SwitchSceneResponse> META;
    public static final InterfaceC21252217zR meta_Scene;
    public static final InterfaceC21252217zR meta_chorus_cdn_info;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_function_type;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_max_mc_num;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_total_apply;
    public static final InterfaceC21252217zR meta_total_linked;
    public static final InterfaceC21252217zR meta_ui_layout;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540347605L;

    static {
        C0A72 c0a72 = new C0A72();
        Companion = c0a72;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("total_linked", 11, c0a2z, null);
        meta_total_linked = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("version", 9, c0a2z, null);
        meta_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("total_apply", 10, c0a2z, null);
        meta_total_apply = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_live_core_info", 8, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(974));
        meta_multi_live_core_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("max_mc_num", 6, c0a2z, null);
        meta_max_mc_num = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("live_core_ext_info", 2, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("Scene", 12, c260330A2a, null);
        meta_Scene = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rtc_ext_info", 1, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("client_ui_info", 17, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(971));
        meta_client_ui_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ui_layout", 13, c260330A2a, null);
        meta_ui_layout = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("chorus_cdn_info", 16, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(970));
        meta_chorus_cdn_info = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(972));
        meta_linked_users = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("multi_rtc_info", 7, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(975));
        meta_multi_rtc_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("function_type", 15, c260390A2g, null);
        meta_function_type = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("linker_content_map", 14, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(973));
        meta_linker_content_map = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("play_modes", 3, new C1607280rop(c260330A2a), null);
        meta_play_modes = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk14, c21247917yk7, c21247917yk2, c21247917yk15, c21247917yk13, c21247917yk9, c21247917yk16, c21247917yk12, c21247917yk11, c21247917yk10, c21247917yk4};
        SwitchSceneResponse__ProtoDecoder$Companion$META$1 switchSceneResponse__ProtoDecoder$Companion$META$1 = new SwitchSceneResponse__ProtoDecoder$Companion$META$1(c0a72);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.SwitchSceneResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(SwitchSceneResponse.class, c21247617yh, arrayList, arrayList2, switchSceneResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SwitchSceneResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A72.LIZ(flexDataNode);
    }
}
