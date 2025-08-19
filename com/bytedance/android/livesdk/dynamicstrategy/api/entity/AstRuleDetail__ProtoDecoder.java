package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619510s8Y;
import X.C1619520s8Z;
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
public final class AstRuleDetail__ProtoDecoder implements IProtoDecoder<C1619510s8Y> {
    public static final C1619520s8Z Companion;
    public static final InterfaceC21248117ym<C1619510s8Y> META;
    public static final InterfaceC21252217zR meta_root;
    public static final InterfaceC21252217zR meta_rule;
    public static final InterfaceC21252217zR meta_rule_key_name;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619520s8Z c1619520s8Z = new C1619520s8Z();
        Companion = c1619520s8Z;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rule", 1, c260390A2g, null);
        meta_rule = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rule_key_name", 3, c260390A2g, null);
        meta_rule_key_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("root", 2, new C21247617yh("webcast.data.ASTNode"), AFLambdaS330S0000000_32.get$arr$(91));
        meta_root = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AstRuleDetail__ProtoDecoder$Companion$META$1 astRuleDetail__ProtoDecoder$Companion$META$1 = new AstRuleDetail__ProtoDecoder$Companion$META$1(c1619520s8Z);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AstRuleDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1619510s8Y.class, c21247617yh, arrayList, astRuleDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619510s8Y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619520s8Z.LIZ(flexDataNode);
    }
}
