package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619250s88;
import X.C1619530s8a;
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
public final class BinaryNode__ProtoDecoder implements IProtoDecoder<C1619250s88> {
    public static final C1619530s8a Companion;
    public static final InterfaceC21248117ym<C1619250s88> META;
    public static final InterfaceC21252217zR meta_left;
    public static final InterfaceC21252217zR meta_operator;
    public static final InterfaceC21252217zR meta_right;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619530s8a c1619530s8a = new C1619530s8a();
        Companion = c1619530s8a;
        C21247917yk c21247917yk = new C21247917yk("operator", 1, C260390A2g.LIZJ, null);
        meta_operator = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("left", 2, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(92));
        meta_left = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("right", 3, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(93));
        meta_right = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        BinaryNode__ProtoDecoder$Companion$META$1 binaryNode__ProtoDecoder$Companion$META$1 = new BinaryNode__ProtoDecoder$Companion$META$1(c1619530s8a);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BinaryNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1619250s88.class, c21247617yh, arrayList, binaryNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619250s88 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619530s8a.LIZ(flexDataNode);
    }
}
