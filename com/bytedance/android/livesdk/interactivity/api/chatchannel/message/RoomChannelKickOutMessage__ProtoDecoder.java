package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579170r5U;
import X.C1579800r6V;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelKickOutMessage__ProtoDecoder implements IProtoDecoder<C1579170r5U> {
    public static final C1579800r6V Companion;
    public static final InterfaceC21248117ym<C1579170r5U> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_online_channel_list;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579800r6V c1579800r6V = new C1579800r6V();
        Companion = c1579800r6V;
        C21247917yk c21247917yk = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("online_channel_list", 3, new C1607280rop(new C21247617yh("webcast.data.RoomChannelInfo")), AFLambdaS330S0000000_32.get$arr$(222));
        meta_online_channel_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(221));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        RoomChannelKickOutMessage__ProtoDecoder$Companion$META$1 roomChannelKickOutMessage__ProtoDecoder$Companion$META$1 = new RoomChannelKickOutMessage__ProtoDecoder$Companion$META$1(c1579800r6V);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelKickOutMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1579170r5U.class, c21247617yh, arrayList, roomChannelKickOutMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579170r5U decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579800r6V.LIZ(flexDataNode);
    }
}
