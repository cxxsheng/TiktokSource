package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619290s8C;
import X.C1619580s8f;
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
public final class PairNode__ProtoDecoder implements IProtoDecoder<C1619290s8C> {
    public static final C1619580s8f Companion;
    public static final InterfaceC21248117ym<C1619290s8C> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619580s8f c1619580s8f = new C1619580s8f();
        Companion = c1619580s8f;
        C21247917yk c21247917yk = new C21247917yk("key", 1, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(107));
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("value", 2, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(108));
        meta_value = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PairNode__ProtoDecoder$Companion$META$1 pairNode__ProtoDecoder$Companion$META$1 = new PairNode__ProtoDecoder$Companion$META$1(c1619580s8f);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PairNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619290s8C.class, c21247617yh, arrayList, pairNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619290s8C decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619580s8f.LIZ(flexDataNode);
    }
}
