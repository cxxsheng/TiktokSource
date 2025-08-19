package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1582900rBV;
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

/* loaded from: classes27.dex */
public final class InputFunction__ProtoDecoder implements IProtoDecoder<InputFunction> {
    public static final C1582900rBV Companion;
    public static final InterfaceC21248117ym<InputFunction> META;
    public static final InterfaceC21252217zR meta_carrier_id;
    public static final InterfaceC21252217zR meta_carrier_type;
    public static final InterfaceC21252217zR meta_priority;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1582900rBV c1582900rBV = new C1582900rBV();
        Companion = c1582900rBV;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("carrier_id", 1, c0a2z, null);
        meta_carrier_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 3, c0a2z, null);
        meta_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("carrier_type", 2, C260330A2a.LIZJ, null);
        meta_carrier_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        InputFunction__ProtoDecoder$Companion$META$1 inputFunction__ProtoDecoder$Companion$META$1 = new InputFunction__ProtoDecoder$Companion$META$1(c1582900rBV);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatInputPanel.CarrierItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(InputFunction.class, c21247617yh, arrayList, inputFunction__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InputFunction decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1582900rBV.LIZ(flexDataNode);
    }
}
