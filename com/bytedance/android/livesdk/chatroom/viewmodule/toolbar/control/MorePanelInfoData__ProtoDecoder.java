package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2518509nA;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MorePanelInfoData__ProtoDecoder implements IProtoDecoder<MorePanelInfoData> {
    public static final C2518509nA Companion;
    public static final InterfaceC21248117ym<MorePanelInfoData> META;
    public static final InterfaceC21252217zR meta_area_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2518509nA c2518509nA = new C2518509nA();
        Companion = c2518509nA;
        C21247917yk c21247917yk = new C21247917yk("area_list", 1, new C1607280rop(new C21247617yh("webcast.api.room.PanelArea")), AFLambdaS301S0000000_5.get$arr$(997));
        meta_area_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MorePanelInfoData__ProtoDecoder$Companion$META$1 morePanelInfoData__ProtoDecoder$Companion$META$1 = new MorePanelInfoData__ProtoDecoder$Companion$META$1(c2518509nA);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.MorePanelInfoData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(MorePanelInfoData.class, c21247617yh, arrayList, morePanelInfoData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MorePanelInfoData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2518509nA.LIZ(flexDataNode);
    }
}
