package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619310s8E;
import X.C1619670s8o;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IdentifierNode__ProtoDecoder implements IProtoDecoder<C1619310s8E> {
    public static final C1619670s8o Companion;
    public static final InterfaceC21248117ym<C1619310s8E> META;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619670s8o c1619670s8o = new C1619670s8o();
        Companion = c1619670s8o;
        C21247917yk c21247917yk = new C21247917yk("value", 1, C260390A2g.LIZJ, null);
        meta_value = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        IdentifierNode__ProtoDecoder$Companion$META$1 identifierNode__ProtoDecoder$Companion$META$1 = new IdentifierNode__ProtoDecoder$Companion$META$1(c1619670s8o);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IdentifierNode");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619310s8E.class, c21247617yh, arrayList, identifierNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619310s8E decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619670s8o.LIZ(flexDataNode);
    }
}
