package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957120auB;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ConsumerCentreInfo__ProtoDecoder implements IProtoDecoder<ConsumerCentreInfo> {
    public static final C957120auB Companion;
    public static final InterfaceC21248117ym<ConsumerCentreInfo> META;
    public static final InterfaceC21252217zR meta_schema;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957120auB c957120auB = new C957120auB();
        Companion = c957120auB;
        C21247917yk c21247917yk = new C21247917yk("schema", 1, C260390A2g.LIZJ, null);
        meta_schema = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ConsumerCentreInfo__ProtoDecoder$Companion$META$1 consumerCentreInfo__ProtoDecoder$Companion$META$1 = new ConsumerCentreInfo__ProtoDecoder$Companion$META$1(c957120auB);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ConsumerCentreInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ConsumerCentreInfo.class, c21247617yh, arrayList, consumerCentreInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ConsumerCentreInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957120auB.LIZ(flexDataNode);
    }
}
