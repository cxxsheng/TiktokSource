package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579520r63;
import X.C1579900r6f;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelRoleMessage__ProtoDecoder implements IProtoDecoder<C1579520r63> {
    public static final C1579900r6f Companion;
    public static final InterfaceC21248117ym<C1579520r63> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_new_role;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579900r6f c1579900r6f = new C1579900r6f();
        Companion = c1579900r6f;
        C21247917yk c21247917yk = new C21247917yk("new_role", 2, C260330A2a.LIZJ, null);
        meta_new_role = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(223));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RoomChannelRoleMessage__ProtoDecoder$Companion$META$1 roomChannelRoleMessage__ProtoDecoder$Companion$META$1 = new RoomChannelRoleMessage__ProtoDecoder$Companion$META$1(c1579900r6f);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelRoleMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1579520r63.class, c21247617yh, arrayList, roomChannelRoleMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579520r63 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579900r6f.LIZ(flexDataNode);
    }
}
