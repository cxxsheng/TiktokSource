package com.bytedance.android.livesdk.gift.model;

import X.C0ASQ;
import X.C0ASR;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameGiftData_RangeData__ProtoDecoder implements IProtoDecoder<C0ASR> {
    public static final C0ASQ Companion;
    public static final InterfaceC21248117ym<C0ASR> META;
    public static final InterfaceC21252217zR meta_max;
    public static final InterfaceC21252217zR meta_min;
    public static final InterfaceC21252217zR meta_result;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASQ c0asq = new C0ASQ();
        Companion = c0asq;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("result", 3, c260330A2a, null);
        meta_result = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("min", 1, c260330A2a, null);
        meta_min = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max", 2, c260330A2a, null);
        meta_max = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        GameGiftData_RangeData__ProtoDecoder$Companion$META$1 gameGiftData_RangeData__ProtoDecoder$Companion$META$1 = new GameGiftData_RangeData__ProtoDecoder$Companion$META$1(c0asq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameGiftData.MonkeyData.Range");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ASR.class, c21247617yh, arrayList, gameGiftData_RangeData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASQ.LIZ(flexDataNode);
    }
}
