package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ASJ;
import X.C0ASK;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorBattleUserSettings__ProtoDecoder implements IProtoDecoder<C0ASK> {
    public static final C0ASJ Companion;
    public static final InterfaceC21248117ym<C0ASK> META;
    public static final InterfaceC21252217zR meta_accept_friend_invite;
    public static final InterfaceC21252217zR meta_accept_hourly_rank_invite;
    public static final InterfaceC21252217zR meta_accept_not_follower_invite;
    public static final InterfaceC21252217zR meta_accept_popularity_rank_invite;
    public static final InterfaceC21252217zR meta_allow_gift_to_other_anchors;
    public static final InterfaceC21252217zR meta_is_turn_on;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASJ c0asj = new C0ASJ();
        Companion = c0asj;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("accept_not_follower_invite", 2, c260360A2d, null);
        meta_accept_not_follower_invite = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("accept_friend_invite", 4, c260360A2d, null);
        meta_accept_friend_invite = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("allow_gift_to_other_anchors", 3, c260360A2d, null);
        meta_allow_gift_to_other_anchors = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_turn_on", 1, c260360A2d, null);
        meta_is_turn_on = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("accept_hourly_rank_invite", 5, c260360A2d, null);
        meta_accept_hourly_rank_invite = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("accept_popularity_rank_invite", 6, c260360A2d, null);
        meta_accept_popularity_rank_invite = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk4};
        AnchorBattleUserSettings__ProtoDecoder$Companion$META$1 anchorBattleUserSettings__ProtoDecoder$Companion$META$1 = new AnchorBattleUserSettings__ProtoDecoder$Companion$META$1(c0asj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleUserSettings");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0ASK.class, c21247617yh, arrayList, anchorBattleUserSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASK decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASJ.LIZ(flexDataNode);
    }
}
