package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619620s8j;
import X.C1619690s8q;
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
public final class RuleDetail__ProtoDecoder implements IProtoDecoder<C1619690s8q> {
    public static final C1619620s8j Companion;
    public static final InterfaceC21248117ym<C1619690s8q> META;
    public static final InterfaceC21252217zR meta_ast_rule;
    public static final InterfaceC21252217zR meta_json_rule;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619620s8j c1619620s8j = new C1619620s8j();
        Companion = c1619620s8j;
        C21247917yk c21247917yk = new C21247917yk("ast_rule", 1, new C21247617yh("webcast.data.AstRuleDetail"), AFLambdaS330S0000000_32.get$arr$(110));
        meta_ast_rule = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("json_rule", 2, C260390A2g.LIZJ, null);
        meta_json_rule = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RuleDetail__ProtoDecoder$Companion$META$1 ruleDetail__ProtoDecoder$Companion$META$1 = new RuleDetail__ProtoDecoder$Companion$META$1(c1619620s8j);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RuleDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1619690s8q.class, c21247617yh, arrayList, ruleDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619690s8q decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619620s8j.LIZ(flexDataNode);
    }
}
