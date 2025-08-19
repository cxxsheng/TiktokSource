package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C267040ARv;
import X.C267050ARw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GroupRivals__ProtoDecoder implements IProtoDecoder<C267050ARw> {
    public static final C267040ARv Companion;
    public static final InterfaceC21248117ym<C267050ARw> META;
    public static final InterfaceC21252217zR meta_detail_type;
    public static final InterfaceC21252217zR meta_group_name;
    public static final InterfaceC21252217zR meta_group_rivals_type;
    public static final InterfaceC21252217zR meta_impr_id;
    public static final InterfaceC21252217zR meta_rivals;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267040ARv c267040ARv = new C267040ARv();
        Companion = c267040ARv;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("detail_type", 5, c260390A2g, null);
        meta_detail_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("impr_id", 3, c260390A2g, null);
        meta_impr_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rivals", 2, new C1607280rop(new C21247617yh("webcast.data.BattleRival")), AFLambdaS301S0000000_5.get$arr$(735));
        meta_rivals = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("group_rivals_type", 1, C260330A2a.LIZJ, null);
        meta_group_rivals_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("group_name", 4, c260390A2g, null);
        meta_group_name = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
        GroupRivals__ProtoDecoder$Companion$META$1 groupRivals__ProtoDecoder$Companion$META$1 = new GroupRivals__ProtoDecoder$Companion$META$1(c267040ARv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.GroupRivals");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C267050ARw.class, c21247617yh, arrayList, groupRivals__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C267050ARw decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267040ARv.LIZ(flexDataNode);
    }
}
