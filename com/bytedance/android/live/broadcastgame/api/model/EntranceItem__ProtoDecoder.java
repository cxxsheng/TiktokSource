package com.bytedance.android.live.broadcastgame.api.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263340ADp;
import X.C263350ADq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EntranceItem__ProtoDecoder implements IProtoDecoder<C263350ADq> {
    public static final C263340ADp Companion;
    public static final InterfaceC21248117ym<C263350ADq> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_group_type;
    public static final InterfaceC21252217zR meta_icon_url;
    public static final InterfaceC21252217zR meta_interact_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_support_live_entrance_list;
    public static final InterfaceC21252217zR meta_support_live_mode_list;
    public static final InterfaceC21252217zR meta_support_players;
    public final long __Kcp__timeStamp = 1754560496835L;

    static {
        C263340ADp c263340ADp = new C263340ADp();
        Companion = c263340ADp;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("interact_id", 1, c0a2z, null);
        meta_interact_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, new C1607280rop(c260390A2g), null);
        meta_icon_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rank", 4, c0a2z, null);
        meta_rank = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("group_type", 5, c0a2z, null);
        meta_group_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, c260390A2g, null);
        meta_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("support_players", 7, c0a2z, null);
        meta_support_players = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("support_live_mode_list", 8, new C1607280rop(c0a2z), null);
        meta_support_live_mode_list = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("support_live_entrance_list", 9, new C1607280rop(c0a2z), null);
        meta_support_live_entrance_list = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk6, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk7, c21247917yk9};
        EntranceItem__ProtoDecoder$Companion$META$1 entranceItem__ProtoDecoder$Companion$META$1 = new EntranceItem__ProtoDecoder$Companion$META$1(c263340ADp);
        C21247617yh c21247617yh = new C21247617yh("webcast.game.api.EntranceResponse.EntranceItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C263350ADq.class, c21247617yh, arrayList, entranceItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263350ADq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263340ADp.LIZ(flexDataNode);
    }
}
