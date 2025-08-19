package com.bytedance.android.live.broadcastgame.api.model.response;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263260ADh;
import X.C263270ADi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EntranceInfoResponse__ProtoDecoder implements IProtoDecoder<C263270ADi> {
    public static final C263260ADh Companion;
    public static final InterfaceC21248117ym<C263270ADi> META;
    public static final InterfaceC21252217zR meta_entrances;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263260ADh c263260ADh = new C263260ADh();
        Companion = c263260ADh;
        C21247917yk c21247917yk = new C21247917yk("entrances", 1, new C1607280rop(new C21247617yh("webcast.api.stamp.EntranceInfoResponse.Data.EntranceInfo")), AFLambdaS301S0000000_5.get$arr$(465));
        meta_entrances = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        EntranceInfoResponse__ProtoDecoder$Companion$META$1 entranceInfoResponse__ProtoDecoder$Companion$META$1 = new EntranceInfoResponse__ProtoDecoder$Companion$META$1(c263260ADh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.EntranceInfoResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C263270ADi.class, c21247617yh, arrayList, entranceInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263270ADi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263260ADh.LIZ(flexDataNode);
    }
}
