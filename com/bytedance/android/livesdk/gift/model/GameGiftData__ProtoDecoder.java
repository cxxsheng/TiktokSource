package com.bytedance.android.livesdk.gift.model;

import X.C0ARF;
import X.C0ARG;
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
public final class GameGiftData__ProtoDecoder implements IProtoDecoder<C0ARF> {
    public static final C0ARG Companion;
    public static final InterfaceC21248117ym<C0ARF> META;
    public static final InterfaceC21252217zR meta_data;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARG c0arg = new C0ARG();
        Companion = c0arg;
        C21247917yk c21247917yk = new C21247917yk("data", 1, new C21247617yh("webcast.data.GameGiftData.MonkeyData"), AFLambdaS301S0000000_5.get$arr$(1022));
        meta_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        GameGiftData__ProtoDecoder$Companion$META$1 gameGiftData__ProtoDecoder$Companion$META$1 = new GameGiftData__ProtoDecoder$Companion$META$1(c0arg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameGiftData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0ARF.class, c21247617yh, arrayList, gameGiftData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARG.LIZ(flexDataNode);
    }
}
