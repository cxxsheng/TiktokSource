package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1607280rop;
import X.C1619390s8M;
import X.C1619560s8d;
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
public final class CallNode__ProtoDecoder implements IProtoDecoder<C1619390s8M> {
    public static final C1619560s8d Companion;
    public static final InterfaceC21248117ym<C1619390s8M> META;
    public static final InterfaceC21252217zR meta_arguments;
    public static final InterfaceC21252217zR meta_caller;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619560s8d c1619560s8d = new C1619560s8d();
        Companion = c1619560s8d;
        C21247917yk c21247917yk = new C21247917yk("caller", 1, new C21247617yh("webcast.data.IdentifierNode"), AFLambdaS330S0000000_32.get$arr$(95));
        meta_caller = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("arguments", 2, new C1607280rop(new C21247617yh("webcast.data.ASTNode")), AFLambdaS330S0000000_32.get$arr$(94));
        meta_arguments = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CallNode__ProtoDecoder$Companion$META$1 callNode__ProtoDecoder$Companion$META$1 = new CallNode__ProtoDecoder$Companion$META$1(c1619560s8d);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CallNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619390s8M.class, c21247617yh, arrayList, callNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619390s8M decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619560s8d.LIZ(flexDataNode);
    }
}
