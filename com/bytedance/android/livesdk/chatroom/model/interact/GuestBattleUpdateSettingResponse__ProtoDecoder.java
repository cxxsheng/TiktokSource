package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A12;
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
public final class GuestBattleUpdateSettingResponse__ProtoDecoder implements IProtoDecoder<GuestBattleUpdateSettingResponse> {
    public static final C0A12 Companion;
    public static final InterfaceC21248117ym<GuestBattleUpdateSettingResponse> META;
    public static final InterfaceC21252217zR meta_config_content;
    public static final InterfaceC21252217zR meta_guest_battle_info;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0A12 c0a12 = new C0A12();
        Companion = c0a12;
        C21247917yk c21247917yk = new C21247917yk("config_content", 1, new C21247617yh("webcast.data.GuestBattleConfigContent"), AFLambdaS301S0000000_5.get$arr$(911));
        meta_config_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("guest_battle_info", 2, new C21247617yh("webcast.data.GuestBattleInfo"), AFLambdaS301S0000000_5.get$arr$(912));
        meta_guest_battle_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        GuestBattleUpdateSettingResponse__ProtoDecoder$Companion$META$1 guestBattleUpdateSettingResponse__ProtoDecoder$Companion$META$1 = new GuestBattleUpdateSettingResponse__ProtoDecoder$Companion$META$1(c0a12);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.UpdateGuestBattleSettingsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(GuestBattleUpdateSettingResponse.class, c21247617yh, arrayList, arrayList2, guestBattleUpdateSettingResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleUpdateSettingResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A12.LIZ(flexDataNode);
    }
}
