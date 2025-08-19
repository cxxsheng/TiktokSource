package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1619590s8g;
import X.C1619600s8h;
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
public final class MapNode__ProtoDecoder implements IProtoDecoder<C1619600s8h> {
    public static final C1619590s8g Companion;
    public static final InterfaceC21248117ym<C1619600s8h> META;
    public static final InterfaceC21252217zR meta_pairs;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619590s8g c1619590s8g = new C1619590s8g();
        Companion = c1619590s8g;
        C21247917yk c21247917yk = new C21247917yk("pairs", 1, new C1607280rop(new C21247617yh("webcast.data.PairNode")), AFLambdaS330S0000000_32.get$arr$(103));
        meta_pairs = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MapNode__ProtoDecoder$Companion$META$1 mapNode__ProtoDecoder$Companion$META$1 = new MapNode__ProtoDecoder$Companion$META$1(c1619590s8g);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MapNode");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619600s8h.class, c21247617yh, arrayList, mapNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619600s8h decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619590s8g.LIZ(flexDataNode);
    }
}
