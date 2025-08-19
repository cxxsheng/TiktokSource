package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C0A2Z;
import X.C1475730oOe;
import X.C1475740oOf;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder implements IProtoDecoder<C1475730oOe> {
    public static final C1475740oOf Companion;
    public static final InterfaceC21248117ym<C1475730oOe> META;
    public static final InterfaceC21252217zR meta_is_collected;
    public static final InterfaceC21252217zR meta_last_collect_time;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475740oOf c1475740oOf = new C1475740oOf();
        Companion = c1475740oOf;
        C21247917yk c21247917yk = new C21247917yk("is_collected", 1, C260360A2d.LIZJ, null);
        meta_is_collected = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("last_collect_time", 2, C0A2Z.LIZJ, null);
        meta_last_collect_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder$Companion$META$1 getUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder$Companion$META$1 = new GetUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder$Companion$META$1(c1475740oOf);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetUserCollectionStatusResponse.Data.UserCollectionStatus");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1475730oOe.class, c21247617yh, arrayList, getUserCollectionStatusResponse_UserCollectionStatus__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475730oOe decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475740oOf.LIZ(flexDataNode);
    }
}
