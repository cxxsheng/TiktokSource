package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1583900rD7;
import X.C1583910rD8;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OperateItem__ProtoDecoder implements IProtoDecoder<C1583910rD8> {
    public static final C1583900rD7 Companion;
    public static final InterfaceC21248117ym<C1583910rD8> META;
    public static final InterfaceC21252217zR meta_can_show;
    public static final InterfaceC21252217zR meta_inside_name;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_outside_name;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_show_outside;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583900rD7 c1583900rD7 = new C1583900rD7();
        Companion = c1583900rD7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, c0a2z, null);
        meta_item_id = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("show_outside", 6, c260360A2d, null);
        meta_show_outside = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("priority", 2, c0a2z, null);
        meta_priority = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("can_show", 5, c260360A2d, null);
        meta_can_show = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("outside_name", 3, new C1607280rop(c260390A2g), null);
        meta_outside_name = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("inside_name", 4, new C1607280rop(c260390A2g), null);
        meta_inside_name = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk3};
        OperateItem__ProtoDecoder$Companion$META$1 operateItem__ProtoDecoder$Companion$META$1 = new OperateItem__ProtoDecoder$Companion$META$1(c1583900rD7);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudienceMsgOptPanel.OptItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C1583910rD8.class, c21247617yh, arrayList, operateItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1583910rD8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583900rD7.LIZ(flexDataNode);
    }
}
