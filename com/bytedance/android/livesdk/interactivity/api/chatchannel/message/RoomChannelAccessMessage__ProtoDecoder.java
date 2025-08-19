package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C0A2Z;
import X.C1579370r5o;
import X.C1579920r6h;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelAccessMessage__ProtoDecoder implements IProtoDecoder<C1579370r5o> {
    public static final C1579920r6h Companion;
    public static final InterfaceC21248117ym<C1579370r5o> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_inviter;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579920r6h c1579920r6h = new C1579920r6h();
        Companion = c1579920r6h;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(128));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("inviter", 3, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(NitaOptAB.OPEN_ALL));
        meta_inviter = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 4, C0A2Z.LIZJ, null);
        meta_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(214));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        RoomChannelAccessMessage__ProtoDecoder$Companion$META$1 roomChannelAccessMessage__ProtoDecoder$Companion$META$1 = new RoomChannelAccessMessage__ProtoDecoder$Companion$META$1(c1579920r6h);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelAccessMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1579370r5o.class, c21247617yh, arrayList, roomChannelAccessMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579370r5o decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579920r6h.LIZ(flexDataNode);
    }
}
