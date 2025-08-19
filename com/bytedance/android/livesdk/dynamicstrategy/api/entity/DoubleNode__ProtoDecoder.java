package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619300s8D;
import X.C1619630s8k;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleNode__ProtoDecoder implements IProtoDecoder<C1619300s8D> {
    public static final C1619630s8k Companion;
    public static final InterfaceC21248117ym<C1619300s8D> META;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619630s8k c1619630s8k = new C1619630s8k();
        Companion = c1619630s8k;
        C21247917yk c21247917yk = new C21247917yk("value", 1, C260370A2e.LIZJ, null);
        meta_value = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        DoubleNode__ProtoDecoder$Companion$META$1 doubleNode__ProtoDecoder$Companion$META$1 = new DoubleNode__ProtoDecoder$Companion$META$1(c1619630s8k);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Float64Node");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619300s8D.class, c21247617yh, arrayList, doubleNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619300s8D decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619630s8k.LIZ(flexDataNode);
    }
}
