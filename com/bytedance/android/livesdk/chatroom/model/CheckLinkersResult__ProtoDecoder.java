package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C265410ALo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CheckLinkersResult__ProtoDecoder implements IProtoDecoder<CheckLinkersResult> {
    public static final C265410ALo Companion;
    public static final InterfaceC21248117ym<CheckLinkersResult> META;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_sleep_second;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265410ALo c265410ALo = new C265410ALo();
        Companion = c265410ALo;
        C21247917yk c21247917yk = new C21247917yk("sleep_second", 2, C0A2Z.LIZJ, null);
        meta_sleep_second = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linkmic_id_str", 1, new C1607280rop(C260390A2g.LIZJ), null);
        meta_linkmic_id_str = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CheckLinkersResult__ProtoDecoder$Companion$META$1 checkLinkersResult__ProtoDecoder$Companion$META$1 = new CheckLinkersResult__ProtoDecoder$Companion$META$1(c265410ALo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.CheckLinkersResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(CheckLinkersResult.class, c21247617yh, arrayList, arrayList2, checkLinkersResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CheckLinkersResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265410ALo.LIZ(flexDataNode);
    }
}
