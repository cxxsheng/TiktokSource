package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475710oOc;
import X.C1475720oOd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetUserCollectionStatusResponse__ProtoDecoder implements IProtoDecoder<C1475710oOc> {
    public static final C1475720oOd Companion;
    public static final InterfaceC21248117ym<C1475710oOc> META;
    public static final InterfaceC21252217zR meta_user_collection_status;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475720oOd c1475720oOd = new C1475720oOd();
        Companion = c1475720oOd;
        C21247917yk c21247917yk = new C21247917yk("user_collection_status", 1, new C21247617yh("webcast.open.api.GetUserCollectionStatusResponse.Data.UserCollectionStatus"), AFLambdaS328S0000000_30.get$arr$(214));
        meta_user_collection_status = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GetUserCollectionStatusResponse__ProtoDecoder$Companion$META$1 getUserCollectionStatusResponse__ProtoDecoder$Companion$META$1 = new GetUserCollectionStatusResponse__ProtoDecoder$Companion$META$1(c1475720oOd);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetUserCollectionStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475710oOc.class, c21247617yh, arrayList, getUserCollectionStatusResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475710oOc decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475720oOd.LIZ(flexDataNode);
    }
}
