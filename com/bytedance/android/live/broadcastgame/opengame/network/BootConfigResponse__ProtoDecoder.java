package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475140oNh;
import X.C1475150oNi;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BootConfigResponse__ProtoDecoder implements IProtoDecoder<C1475140oNh> {
    public static final C1475150oNi Companion;
    public static final InterfaceC21248117ym<C1475140oNh> META;
    public static final InterfaceC21252217zR meta_ability_list;
    public static final InterfaceC21252217zR meta_block_consume_list;
    public static final InterfaceC21252217zR meta_disable_interact_im;
    public static final InterfaceC21252217zR meta_domain_allow_list;
    public static final InterfaceC21252217zR meta_game_category;
    public static final InterfaceC21252217zR meta_live_scene;
    public static final InterfaceC21252217zR meta_room_crypt;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475150oNi c1475150oNi = new C1475150oNi();
        Companion = c1475150oNi;
        C21247917yk c21247917yk = new C21247917yk("domain_allow_list", 3, new C1607280rop(new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.Domain")), AFLambdaS328S0000000_30.get$arr$(209));
        meta_domain_allow_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_scene", 6, new C1607280rop(C260330A2a.LIZJ), null);
        meta_live_scene = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("disable_interact_im", 4, c260360A2d, null);
        meta_disable_interact_im = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("block_consume_list", 5, c260360A2d, null);
        meta_block_consume_list = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("game_category", 7, C260390A2g.LIZJ, null);
        meta_game_category = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_crypt", 1, new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.RoomCrypt"), AFLambdaS328S0000000_30.get$arr$(210));
        meta_room_crypt = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ability_list", 2, new C1607280rop(new C21247617yh("webcast.open.api.GetBootConfigResponse.Data.Ability")), AFLambdaS328S0000000_30.get$arr$(208));
        meta_ability_list = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk, c21247917yk4};
        BootConfigResponse__ProtoDecoder$Companion$META$1 bootConfigResponse__ProtoDecoder$Companion$META$1 = new BootConfigResponse__ProtoDecoder$Companion$META$1(c1475150oNi);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetBootConfigResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C1475140oNh.class, c21247617yh, arrayList, bootConfigResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475140oNh decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475150oNi.LIZ(flexDataNode);
    }
}
