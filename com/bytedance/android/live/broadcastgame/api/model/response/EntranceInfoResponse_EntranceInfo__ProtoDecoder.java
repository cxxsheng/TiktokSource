package com.bytedance.android.live.broadcastgame.api.model.response;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C263280ADj;
import X.C263290ADk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EntranceInfoResponse_EntranceInfo__ProtoDecoder implements IProtoDecoder<C263290ADk> {
    public static final C263280ADj Companion;
    public static final InterfaceC21248117ym<C263290ADk> META;
    public static final InterfaceC21252217zR meta_disable_entrance;
    public static final InterfaceC21252217zR meta_entrances;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263280ADj c263280ADj = new C263280ADj();
        Companion = c263280ADj;
        C21247917yk c21247917yk = new C21247917yk("entrances", 1, new C21247617yh("webcast.data.AudienceEntranceInfo"), AFLambdaS301S0000000_5.get$arr$(464));
        meta_entrances = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("disable_entrance", 2, C260360A2d.LIZJ, null);
        meta_disable_entrance = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        EntranceInfoResponse_EntranceInfo__ProtoDecoder$Companion$META$1 entranceInfoResponse_EntranceInfo__ProtoDecoder$Companion$META$1 = new EntranceInfoResponse_EntranceInfo__ProtoDecoder$Companion$META$1(c263280ADj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.EntranceInfoResponse.Data.EntranceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C263290ADk.class, c21247617yh, arrayList, entranceInfoResponse_EntranceInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263290ADk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263280ADj.LIZ(flexDataNode);
    }
}
