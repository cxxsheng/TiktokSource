package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AO4;
import X.C1607280rop;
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
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkInitResult__ProtoDecoder implements IProtoDecoder<LinkInitResult> {
    public static final C0AO4 Companion;
    public static final InterfaceC21248117ym<LinkInitResult> META;
    public static final InterfaceC21252217zR meta_access_key;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_app_sign;
    public static final InterfaceC21252217zR meta_chorus_accompaniment_info;
    public static final InterfaceC21252217zR meta_chorus_cdn_info;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_function_type;
    public static final InterfaceC21252217zR meta_is_first_init;
    public static final InterfaceC21252217zR meta_linker_session_id;
    public static final InterfaceC21252217zR meta_linkmic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_play_modes;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_sub_rtc_ext_info;
    public static final InterfaceC21252217zR meta_support_update_link_type;
    public static final InterfaceC21252217zR meta_ui_layout;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AO4 c0ao4 = new C0AO4();
        Companion = c0ao4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 4, c260390A2g, null);
        meta_app_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 3, c260330A2a, null);
        meta_vendor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multi_live_core_info", 14, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(924));
        meta_multi_live_core_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_core_ext_info", 9, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(Scene.SCENE_SERVICE, 12, c260330A2a, null);
        meta_scene = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("app_sign", 5, c260390A2g, null);
        meta_app_sign = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rtc_ext_info", 7, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linker_session_id", 18, c260390A2g, null);
        meta_linker_session_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("linkmic_id_str", 6, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("client_ui_info", 21, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(923));
        meta_client_ui_info = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("ui_layout", 15, c260330A2a, null);
        meta_ui_layout = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("chorus_cdn_info", 20, new C21247617yh("webcast.data.ChorusCDNInfo"), AFLambdaS301S0000000_5.get$arr$(922));
        meta_chorus_cdn_info = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("chorus_accompaniment_info", 22, new C21247617yh("webcast.data.ChorusAccompanimentInfo"), AFLambdaS301S0000000_5.get$arr$(921));
        meta_chorus_accompaniment_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("access_key", 1, c260390A2g, null);
        meta_access_key = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("sub_rtc_ext_info", 19, c260390A2g, null);
        meta_sub_rtc_ext_info = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("multi_rtc_info", 13, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(925));
        meta_multi_rtc_info = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("function_type", 17, c260390A2g, null);
        meta_function_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("play_modes", 10, new C1607280rop(c260330A2a), null);
        meta_play_modes = c21247917yk18;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk19 = new C21247917yk("is_first_init", 16, c260360A2d, null);
        meta_is_first_init = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("linkmic_id", 2, C0A2Z.LIZJ, null);
        meta_linkmic_id = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("support_update_link_type", 8, c260360A2d, null);
        meta_support_update_link_type = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk7, c21247917yk17, c21247917yk21, c21247917yk8, c21247917yk16, c21247917yk5, c21247917yk9, c21247917yk13, c21247917yk10, c21247917yk18, c21247917yk20, c21247917yk12, c21247917yk2, c21247917yk14, c21247917yk15, c21247917yk11, c21247917yk19, c21247917yk3, c21247917yk};
        LinkInitResult__ProtoDecoder$Companion$META$1 linkInitResult__ProtoDecoder$Companion$META$1 = new LinkInitResult__ProtoDecoder$Companion$META$1(c0ao4);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InitResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247817yj(LinkInitResult.class, c21247617yh, arrayList, arrayList2, linkInitResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkInitResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO4.LIZ(flexDataNode);
    }
}
