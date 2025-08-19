package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2490009iZ;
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
public final class EnterRoomExtra__ProtoDecoder implements IProtoDecoder<EnterRoomExtra> {
    public static final C2490009iZ Companion;
    public static final InterfaceC21248117ym<EnterRoomExtra> META;
    public static final InterfaceC21252217zR meta_city_name;
    public static final InterfaceC21252217zR meta_connect_page;
    public static final InterfaceC21252217zR meta_digg_color;
    public static final InterfaceC21252217zR meta_enter_msg;
    public static final InterfaceC21252217zR meta_is_official_channel;
    public static final InterfaceC21252217zR meta_pay_scores;
    public static final InterfaceC21252217zR meta_signature;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2490009iZ c2490009iZ = new C2490009iZ();
        Companion = c2490009iZ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("digg_color", 1, c0a2z, null);
        meta_digg_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pay_scores", 2, c0a2z, null);
        meta_pay_scores = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enter_msg", 3, new C21247617yh("webcast.im.MemberMessage"), AFLambdaS301S0000000_5.get$arr$(791));
        meta_enter_msg = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_official_channel", 4, C260360A2d.LIZJ, null);
        meta_is_official_channel = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("connect_page", 6, new C21247617yh("webcast.api.room.ConnectPage"), AFLambdaS301S0000000_5.get$arr$(790));
        meta_connect_page = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("city_name", 8, c260390A2g, null);
        meta_city_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("signature", 7, c260390A2g, null);
        meta_signature = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        EnterRoomExtra__ProtoDecoder$Companion$META$1 enterRoomExtra__ProtoDecoder$Companion$META$1 = new EnterRoomExtra__ProtoDecoder$Companion$META$1(c2490009iZ);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.EnterRoomResponse.EnterRoomExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(EnterRoomExtra.class, c21247617yh, arrayList, enterRoomExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EnterRoomExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2490009iZ.LIZ(flexDataNode);
    }
}
