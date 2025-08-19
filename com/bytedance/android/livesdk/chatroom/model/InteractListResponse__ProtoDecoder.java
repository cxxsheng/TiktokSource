package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ARW;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractListResponse__ProtoDecoder implements IProtoDecoder<InteractListResponse> {
    public static final C0ARW Companion;
    public static final InterfaceC21248117ym<InteractListResponse> META;
    public static final InterfaceC21252217zR meta_cur_interact_type;
    public static final InterfaceC21252217zR meta_exclusive_list;
    public static final InterfaceC21252217zR meta_interact_items;
    public static final InterfaceC21252217zR meta_playing_list;
    public static final InterfaceC21252217zR meta_room_mode_item_list;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARW c0arw = new C0ARW();
        Companion = c0arw;
        C21247917yk c21247917yk = new C21247917yk("room_mode_item_list", 4, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.RoomModeItem")), AFLambdaS301S0000000_5.get$arr$(815));
        meta_room_mode_item_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("cur_interact_type", 5, new C1607280rop(C260330A2a.LIZJ), null);
        meta_cur_interact_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interact_items", 1, new C1607280rop(new C21247617yh("webcast.api.linkmic_audience.LinkmicInteractItem")), AFLambdaS301S0000000_5.get$arr$(814));
        meta_interact_items = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("playing_list", 2, new C1607280rop(c0a2z), null);
        meta_playing_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("exclusive_list", 3, new C1607300ror(c0a2z, new C21247617yh("webcast.api.linkmic_audience.InteractListResponse.ExclusiveList")), AFLambdaS301S0000000_5.get$arr$(813));
        meta_exclusive_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        InteractListResponse__ProtoDecoder$Companion$META$1 interactListResponse__ProtoDecoder$Companion$META$1 = new InteractListResponse__ProtoDecoder$Companion$META$1(c0arw);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InteractListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(InteractListResponse.class, c21247617yh, arrayList, arrayList2, interactListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InteractListResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARW.LIZ(flexDataNode);
    }
}
