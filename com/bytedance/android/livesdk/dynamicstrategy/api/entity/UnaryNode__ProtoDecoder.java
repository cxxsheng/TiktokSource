package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619270s8A;
import X.C1619550s8c;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UnaryNode__ProtoDecoder implements IProtoDecoder<C1619270s8A> {
    public static final C1619550s8c Companion;
    public static final InterfaceC21248117ym<C1619270s8A> META;
    public static final InterfaceC21252217zR meta_node;
    public static final InterfaceC21252217zR meta_operator;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619550s8c c1619550s8c = new C1619550s8c();
        Companion = c1619550s8c;
        C21247917yk c21247917yk = new C21247917yk("operator", 1, C260390A2g.LIZJ, null);
        meta_operator = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("node", 2, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(117));
        meta_node = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        UnaryNode__ProtoDecoder$Companion$META$1 unaryNode__ProtoDecoder$Companion$META$1 = new UnaryNode__ProtoDecoder$Companion$META$1(c1619550s8c);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UnaryNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619270s8A.class, c21247617yh, arrayList, unaryNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619270s8A decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619550s8c.LIZ(flexDataNode);
    }
}
