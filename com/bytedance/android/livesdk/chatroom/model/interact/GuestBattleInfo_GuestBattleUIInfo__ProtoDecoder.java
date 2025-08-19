package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0AN0;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder implements IProtoDecoder<GuestBattleInfo.GuestBattleUIInfo> {
    public static final C0AN0 Companion;
    public static final InterfaceC21248117ym<GuestBattleInfo.GuestBattleUIInfo> META;
    public static final InterfaceC21252217zR meta_hot_battle_open_animation;
    public static final InterfaceC21252217zR meta_open_animation;
    public static final InterfaceC21252217zR meta_score_icon;
    public static final InterfaceC21252217zR meta_sprint_open_animation;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN0 c0an0 = new C0AN0();
        Companion = c0an0;
        C21247917yk c21247917yk = new C21247917yk("open_animation", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(903));
        meta_open_animation = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(904));
        meta_score_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("hot_battle_open_animation", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(902));
        meta_hot_battle_open_animation = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sprint_open_animation", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(905));
        meta_sprint_open_animation = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder$Companion$META$1 guestBattleInfo_GuestBattleUIInfo__ProtoDecoder$Companion$META$1 = new GuestBattleInfo_GuestBattleUIInfo__ProtoDecoder$Companion$META$1(c0an0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleUIInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GuestBattleInfo.GuestBattleUIInfo.class, c21247617yh, arrayList, arrayList2, guestBattleInfo_GuestBattleUIInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfo.GuestBattleUIInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN0.LIZ(flexDataNode);
    }
}
