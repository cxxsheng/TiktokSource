package com.bytedance.android.livesdk.chatroom.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C261020A4r;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LockPositionData__ProtoDecoder implements IProtoDecoder<LockPositionData> {
    public static final C261020A4r Companion;
    public static final InterfaceC21248117ym<LockPositionData> META;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_locked_positions;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C261020A4r c261020A4r = new C261020A4r();
        Companion = c261020A4r;
        C21247917yk c21247917yk = new C21247917yk("locked_positions", 2, new C1607280rop(new C21247617yh("webcast.data.LinkmicPositionItem")), AFLambdaS301S0000000_5.get$arr$(835));
        meta_locked_positions = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(834));
        meta_linked_users = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LockPositionData__ProtoDecoder$Companion$META$1 lockPositionData__ProtoDecoder$Companion$META$1 = new LockPositionData__ProtoDecoder$Companion$META$1(c261020A4r);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LockPositionResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LockPositionData.class, c21247617yh, arrayList, arrayList2, lockPositionData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LockPositionData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261020A4r.LIZ(flexDataNode);
    }
}
