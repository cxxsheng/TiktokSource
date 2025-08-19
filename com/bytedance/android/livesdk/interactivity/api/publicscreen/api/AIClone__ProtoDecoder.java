package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0ACM;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AIClone__ProtoDecoder implements IProtoDecoder<AIClone> {
    public static final C0ACM Companion;
    public static final InterfaceC21248117ym<AIClone> META;
    public static final InterfaceC21252217zR meta_ai_conv_list;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C0ACM c0acm = new C0ACM();
        Companion = c0acm;
        C21247917yk c21247917yk = new C21247917yk("ai_conv_list", 1, new C1607280rop(new C21247617yh("webcast.data.AICloneConvItem")), AFLambdaS301S0000000_5.get$arr$(1086));
        meta_ai_conv_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AIClone__ProtoDecoder$Companion$META$1 aIClone__ProtoDecoder$Companion$META$1 = new AIClone__ProtoDecoder$Companion$META$1(c0acm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AIClone");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(AIClone.class, c21247617yh, arrayList, aIClone__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AIClone decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ACM.LIZ(flexDataNode);
    }
}
