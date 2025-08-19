package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0AQ3;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FastMatchData__ProtoDecoder implements IProtoDecoder<FastMatchData> {
    public static final C0AQ3 Companion;
    public static final InterfaceC21248117ym<FastMatchData> META;
    public static final InterfaceC21252217zR meta_count_down_seconds;
    public static final InterfaceC21252217zR meta_linked_user;
    public static final InterfaceC21252217zR meta_live_room_mode;
    public static final InterfaceC21252217zR meta_matched_anchor;
    public static final InterfaceC21252217zR meta_matched_room_id;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;
    public static final InterfaceC21252217zR meta_req_id;
    public static final InterfaceC21252217zR meta_result_tag;
    public static final InterfaceC21252217zR meta_room_title;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_stop_match;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_toast;
    public static final InterfaceC21252217zR meta_topic_str;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AQ3 c0aq3 = new C0AQ3();
        Companion = c0aq3;
        C21247917yk c21247917yk = new C21247917yk("linked_user", 8, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(792));
        meta_linked_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("mic_pos_tag_info", 13, new C21247617yh("webcast.data.MicPosTagInfo"), AFLambdaS301S0000000_5.get$arr$(794));
        meta_mic_pos_tag_info = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("req_id", 5, c260390A2g, null);
        meta_req_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("toast", 4, c260390A2g, null);
        meta_toast = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("topic_str", 6, new C1607280rop(c260390A2g), null);
        meta_topic_str = c21247917yk5;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("count_down_seconds", 9, c0a2z, null);
        meta_count_down_seconds = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("live_room_mode", 10, c0a2z, null);
        meta_live_room_mode = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("tag", 17, new C21247617yh("webcast.data.ListUserTag"), AFLambdaS301S0000000_5.get$arr$(796));
        meta_tag = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("matched_room_id", 2, c0a2z, null);
        meta_matched_room_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("text", 15, c260390A2g, null);
        meta_text = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk(Scene.SCENE_SERVICE, 7, C260330A2a.LIZJ, null);
        meta_scene = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("result_tag", 11, new C1607280rop(new C21247617yh("webcast.data.FastMatchResultTag")), AFLambdaS301S0000000_5.get$arr$(795));
        meta_result_tag = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("matched_anchor", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(793));
        meta_matched_anchor = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("stop_match", 3, C260360A2d.LIZJ, null);
        meta_stop_match = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("room_title", 16, c260390A2g, null);
        meta_room_title = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk14, c21247917yk15, c21247917yk11, c21247917yk3, c21247917yk9, c21247917yk4, c21247917yk13, c21247917yk12, c21247917yk, c21247917yk8, c21247917yk10, c21247917yk7};
        FastMatchData__ProtoDecoder$Companion$META$1 fastMatchData__ProtoDecoder$Companion$META$1 = new FastMatchData__ProtoDecoder$Companion$META$1(c0aq3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.FastMatchResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(FastMatchData.class, c21247617yh, arrayList, arrayList2, fastMatchData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FastMatchData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQ3.LIZ(flexDataNode);
    }
}
