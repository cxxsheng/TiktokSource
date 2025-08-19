package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1583480rCR;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OptItem__ProtoDecoder implements IProtoDecoder<OptItem> {
    public static final C1583480rCR Companion;
    public static final InterfaceC21248117ym<OptItem> META;
    public static final InterfaceC21252217zR meta_display_area;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_priority;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583480rCR c1583480rCR = new C1583480rCR();
        Companion = c1583480rCR;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, c0a2z, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("priority", 3, c0a2z, null);
        meta_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_area", 2, c0a2z, null);
        meta_display_area = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        OptItem__ProtoDecoder$Companion$META$1 optItem__ProtoDecoder$Companion$META$1 = new OptItem__ProtoDecoder$Companion$META$1(c1583480rCR);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MsgOptPanel.OptItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(OptItem.class, c21247617yh, arrayList, optItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public OptItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583480rCR.LIZ(flexDataNode);
    }
}
