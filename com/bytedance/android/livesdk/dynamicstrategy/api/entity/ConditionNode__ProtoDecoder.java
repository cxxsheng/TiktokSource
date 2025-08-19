package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619260s89;
import X.C1619540s8b;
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
public final class ConditionNode__ProtoDecoder implements IProtoDecoder<C1619260s89> {
    public static final C1619540s8b Companion;
    public static final InterfaceC21248117ym<C1619260s89> META;
    public static final InterfaceC21252217zR meta_condition;
    public static final InterfaceC21252217zR meta_otherwise;
    public static final InterfaceC21252217zR meta_then;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619540s8b c1619540s8b = new C1619540s8b();
        Companion = c1619540s8b;
        C21247917yk c21247917yk = new C21247917yk("condition", 1, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(96));
        meta_condition = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("then", 2, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(98));
        meta_then = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("otherwise", 3, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(97));
        meta_otherwise = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        ConditionNode__ProtoDecoder$Companion$META$1 conditionNode__ProtoDecoder$Companion$META$1 = new ConditionNode__ProtoDecoder$Companion$META$1(c1619540s8b);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ConditionNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1619260s89.class, c21247617yh, arrayList, conditionNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619260s89 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619540s8b.LIZ(flexDataNode);
    }
}
