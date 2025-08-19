package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266410APk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalExtraInfo__ProtoDecoder implements IProtoDecoder<RivalExtraInfo> {
    public static final C266410APk Companion;
    public static final InterfaceC21248117ym<RivalExtraInfo> META;
    public static final InterfaceC21252217zR meta_anchor_layer;
    public static final InterfaceC21252217zR meta_from_server_invite_type;
    public static final InterfaceC21252217zR meta_game_info;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_linker_info;
    public static final InterfaceC21252217zR meta_linkmic_user_settings;
    public static final InterfaceC21252217zR meta_recommend_info;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266410APk c266410APk = new C266410APk();
        Companion = c266410APk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text_type", 2, c260330A2a, null);
        meta_text_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("label", 3, c260390A2g, null);
        meta_label = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_layer", 4, c260330A2a, null);
        meta_anchor_layer = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linker_info", 5, new C21247617yh("webcast.data.RivalExtraInfo.LinkerInfo"), AFLambdaS301S0000000_5.get$arr$(759));
        meta_linker_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linkmic_user_settings", 6, new C21247617yh("webcast.data.AnchorLinkmicUserSettings"), AFLambdaS301S0000000_5.get$arr$(760));
        meta_linkmic_user_settings = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("game_info", 9, new C21247617yh("webcast.data.RivalExtraInfo.GameInfo"), AFLambdaS301S0000000_5.get$arr$(758));
        meta_game_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("recommend_info", 11, c260390A2g, null);
        meta_recommend_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("from_server_invite_type", 12, c260330A2a, null);
        meta_from_server_invite_type = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk9, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk8};
        RivalExtraInfo__ProtoDecoder$Companion$META$1 rivalExtraInfo__ProtoDecoder$Companion$META$1 = new RivalExtraInfo__ProtoDecoder$Companion$META$1(c266410APk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RivalExtraInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(RivalExtraInfo.class, c21247617yh, arrayList, arrayList2, rivalExtraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RivalExtraInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266410APk.LIZ(flexDataNode);
    }
}
