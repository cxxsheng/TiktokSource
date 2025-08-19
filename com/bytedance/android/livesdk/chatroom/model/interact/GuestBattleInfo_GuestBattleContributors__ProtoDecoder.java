package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AMJ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfo_GuestBattleContributors__ProtoDecoder implements IProtoDecoder<GuestBattleInfo.GuestBattleContributors> {
    public static final C0AMJ Companion;
    public static final InterfaceC21248117ym<GuestBattleInfo.GuestBattleContributors> META;
    public static final InterfaceC21252217zR meta_open_ids;
    public static final InterfaceC21252217zR meta_user_ids;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMJ c0amj = new C0AMJ();
        Companion = c0amj;
        C21247917yk c21247917yk = new C21247917yk("user_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_user_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null);
        meta_open_ids = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        GuestBattleInfo_GuestBattleContributors__ProtoDecoder$Companion$META$1 guestBattleInfo_GuestBattleContributors__ProtoDecoder$Companion$META$1 = new GuestBattleInfo_GuestBattleContributors__ProtoDecoder$Companion$META$1(c0amj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleContributors");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GuestBattleInfo.GuestBattleContributors.class, c21247617yh, arrayList, arrayList2, guestBattleInfo_GuestBattleContributors__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfo.GuestBattleContributors decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMJ.LIZ(flexDataNode);
    }
}
