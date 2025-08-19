package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ARS;
import X.C0ART;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalGroupData__ProtoDecoder implements IProtoDecoder<C0ART> {
    public static final C0ARS Companion;
    public static final InterfaceC21248117ym<C0ART> META;
    public static final InterfaceC21252217zR meta_group_name;
    public static final InterfaceC21252217zR meta_log_id;
    public static final InterfaceC21252217zR meta_rivals_list;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARS c0ars = new C0ARS();
        Companion = c0ars;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("log_id", 4, c260390A2g, null);
        meta_log_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rivals_list", 3, new C1607280rop(new C21247617yh("webcast.data.Room")), AFLambdaS301S0000000_5.get$arr$(761));
        meta_rivals_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_name", 2, c260390A2g, null);
        meta_group_name = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        RivalGroupData__ProtoDecoder$Companion$META$1 rivalGroupData__ProtoDecoder$Companion$META$1 = new RivalGroupData__ProtoDecoder$Companion$META$1(c0ars);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.RivalGroupData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ART.class, c21247617yh, arrayList, rivalGroupData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ART decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARS.LIZ(flexDataNode);
    }
}
