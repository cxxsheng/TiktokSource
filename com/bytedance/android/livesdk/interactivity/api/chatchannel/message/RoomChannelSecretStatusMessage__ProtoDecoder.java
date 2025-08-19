package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C0A2Z;
import X.C1579530r64;
import X.C1579910r6g;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelSecretStatusMessage__ProtoDecoder implements IProtoDecoder<C1579530r64> {
    public static final C1579910r6g Companion;
    public static final InterfaceC21248117ym<C1579530r64> META;
    public static final InterfaceC21252217zR meta_SecretStatus;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579910r6g c1579910r6g = new C1579910r6g();
        Companion = c1579910r6g;
        C21247917yk c21247917yk = new C21247917yk("SecretStatus", 2, C0A2Z.LIZJ, null);
        meta_SecretStatus = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(226));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomChannelSecretStatusMessage__ProtoDecoder$Companion$META$1 roomChannelSecretStatusMessage__ProtoDecoder$Companion$META$1 = new RoomChannelSecretStatusMessage__ProtoDecoder$Companion$META$1(c1579910r6g);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelSecretStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1579530r64.class, c21247617yh, arrayList, roomChannelSecretStatusMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579530r64 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579910r6g.LIZ(flexDataNode);
    }
}
