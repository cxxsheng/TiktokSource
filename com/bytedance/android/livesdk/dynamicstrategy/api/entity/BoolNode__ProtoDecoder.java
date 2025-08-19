package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619500s8X;
import X.C1619660s8n;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BoolNode__ProtoDecoder implements IProtoDecoder<C1619500s8X> {
    public static final C1619660s8n Companion;
    public static final InterfaceC21248117ym<C1619500s8X> META;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619660s8n c1619660s8n = new C1619660s8n();
        Companion = c1619660s8n;
        C21247917yk c21247917yk = new C21247917yk("value", 1, C260360A2d.LIZJ, null);
        meta_value = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BoolNode__ProtoDecoder$Companion$META$1 boolNode__ProtoDecoder$Companion$META$1 = new BoolNode__ProtoDecoder$Companion$META$1(c1619660s8n);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BoolNode");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1619500s8X.class, c21247617yh, arrayList, boolNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619500s8X decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619660s8n.LIZ(flexDataNode);
    }
}
