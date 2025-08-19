package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2518609nB;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PanelArea__ProtoDecoder implements IProtoDecoder<PanelArea> {
    public static final C2518609nB Companion;
    public static final InterfaceC21248117ym<PanelArea> META;
    public static final InterfaceC21252217zR meta_area_pattern;
    public static final InterfaceC21252217zR meta_area_type;
    public static final InterfaceC21252217zR meta_widget_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2518609nB c2518609nB = new C2518609nB();
        Companion = c2518609nB;
        C21247917yk c21247917yk = new C21247917yk("widget_list", 1, new C1607280rop(new C21247617yh("webcast.data.PanelWidget")), AFLambdaS301S0000000_5.get$arr$(1000));
        meta_widget_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("area_type", 2, C260330A2a.LIZJ, null);
        meta_area_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("area_pattern", 3, new C21247617yh("webcast.api.room.AreaPattern"), AFLambdaS301S0000000_5.get$arr$(999));
        meta_area_pattern = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        PanelArea__ProtoDecoder$Companion$META$1 panelArea__ProtoDecoder$Companion$META$1 = new PanelArea__ProtoDecoder$Companion$META$1(c2518609nB);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PanelArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PanelArea.class, c21247617yh, arrayList, panelArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PanelArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2518609nB.LIZ(flexDataNode);
    }
}
