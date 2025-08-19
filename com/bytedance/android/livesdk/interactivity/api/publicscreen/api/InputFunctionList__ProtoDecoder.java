package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1582910rBW;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InputFunctionList__ProtoDecoder implements IProtoDecoder<InputFunctionList> {
    public static final C1582910rBW Companion;
    public static final InterfaceC21248117ym<InputFunctionList> META;
    public static final InterfaceC21252217zR meta_carrier_list;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1582910rBW c1582910rBW = new C1582910rBW();
        Companion = c1582910rBW;
        C21247917yk c21247917yk = new C21247917yk("carrier_list", 1, new C1607280rop(new C21247617yh("webcast.data.ChatInputPanel.CarrierItem")), AFLambdaS330S0000000_32.get$arr$(265));
        meta_carrier_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        InputFunctionList__ProtoDecoder$Companion$META$1 inputFunctionList__ProtoDecoder$Companion$META$1 = new InputFunctionList__ProtoDecoder$Companion$META$1(c1582910rBW);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatInputPanel");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(InputFunctionList.class, c21247617yh, arrayList, inputFunctionList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InputFunctionList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1582910rBW.LIZ(flexDataNode);
    }
}
