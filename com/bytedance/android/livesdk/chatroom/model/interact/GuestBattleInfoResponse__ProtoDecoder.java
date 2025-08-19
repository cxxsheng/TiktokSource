package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0ALT;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleInfoResponse__ProtoDecoder implements IProtoDecoder<GuestBattleInfoResponse> {
    public static final C0ALT Companion;
    public static final InterfaceC21248117ym<GuestBattleInfoResponse> META;
    public static final InterfaceC21252217zR meta_guest_battle_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALT c0alt = new C0ALT();
        Companion = c0alt;
        C21247917yk c21247917yk = new C21247917yk("guest_battle_info", 1, new C21247617yh("webcast.data.GuestBattleInfo"), AFLambdaS301S0000000_5.get$arr$(895));
        meta_guest_battle_info = c21247917yk;
        GuestBattleInfoResponse__ProtoDecoder$Companion$META$1 guestBattleInfoResponse__ProtoDecoder$Companion$META$1 = new GuestBattleInfoResponse__ProtoDecoder$Companion$META$1(c0alt);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.OpenGuestBattleResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(GuestBattleInfoResponse.class, c21247617yh, arrayList, arrayList2, guestBattleInfoResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleInfoResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALT.LIZ(flexDataNode);
    }
}
