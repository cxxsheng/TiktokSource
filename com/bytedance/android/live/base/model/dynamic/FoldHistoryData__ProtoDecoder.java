package com.bytedance.android.live.base.model.dynamic;

import X.C0AM3;
import X.C0AM4;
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
public final class FoldHistoryData__ProtoDecoder implements IProtoDecoder<C0AM4> {
    public static final C0AM3 Companion;
    public static final InterfaceC21248117ym<C0AM4> META;
    public static final InterfaceC21252217zR meta_history_data;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM3 c0am3 = new C0AM3();
        Companion = c0am3;
        C21247917yk c21247917yk = new C21247917yk("history_data", 1, new C1607280rop(new C21247617yh("webcast.api.moment.HistoryPrecipitationDetail")), AFLambdaS301S0000000_5.get$arr$(189));
        meta_history_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        FoldHistoryData__ProtoDecoder$Companion$META$1 foldHistoryData__ProtoDecoder$Companion$META$1 = new FoldHistoryData__ProtoDecoder$Companion$META$1(c0am3);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.moment.FoldHistoryData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AM4.class, c21247617yh, arrayList, foldHistoryData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AM4 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM3.LIZ(flexDataNode);
    }
}
