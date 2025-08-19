package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C0A2Z;
import X.C1579710r6M;
import X.C1579740r6P;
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
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelStateMessage__ProtoDecoder implements IProtoDecoder<C1579710r6M> {
    public static final C1579740r6P Companion;
    public static final InterfaceC21248117ym<C1579710r6M> META;
    public static final InterfaceC21252217zR meta_channel_name;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_member_count;
    public static final InterfaceC21252217zR meta_need_approval_user;
    public static final InterfaceC21252217zR meta_owner;
    public static final InterfaceC21252217zR meta_top_user_list;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579740r6P c1579740r6P = new C1579740r6P();
        Companion = c1579740r6P;
        C21247917yk c21247917yk = new C21247917yk("channel_name", 4, C260390A2g.LIZJ, null);
        meta_channel_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("member_count", 2, C0A2Z.LIZJ, null);
        meta_member_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_approval_user", 5, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(136));
        meta_need_approval_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("owner", 6, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(137));
        meta_owner = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("top_user_list", 3, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS350S0000000_52.get$arr$(138));
        meta_top_user_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(228));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk3, c21247917yk2};
        RoomChannelStateMessage__ProtoDecoder$Companion$META$1 roomChannelStateMessage__ProtoDecoder$Companion$META$1 = new RoomChannelStateMessage__ProtoDecoder$Companion$META$1(c1579740r6P);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelStateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C1579710r6M.class, c21247617yh, arrayList, roomChannelStateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579710r6M decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579740r6P.LIZ(flexDataNode);
    }
}
