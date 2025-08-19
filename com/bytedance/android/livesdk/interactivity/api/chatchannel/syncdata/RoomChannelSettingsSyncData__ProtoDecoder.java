package com.bytedance.android.livesdk.interactivity.api.chatchannel.syncdata;

import X.C1579770r6S;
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

/* loaded from: classes27.dex */
public final class RoomChannelSettingsSyncData__ProtoDecoder implements IProtoDecoder<RoomChannelSettingsSyncData> {
    public static final C1579770r6S Companion;
    public static final InterfaceC21248117ym<RoomChannelSettingsSyncData> META;
    public static final InterfaceC21252217zR meta_link_mic_switch;
    public static final InterfaceC21252217zR meta_member_invite_switch;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579770r6S c1579770r6S = new C1579770r6S();
        Companion = c1579770r6S;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("link_mic_switch", 2, c260360A2d, null);
        meta_link_mic_switch = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("member_invite_switch", 4, c260360A2d, null);
        meta_member_invite_switch = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomChannelSettingsSyncData__ProtoDecoder$Companion$META$1 roomChannelSettingsSyncData__ProtoDecoder$Companion$META$1 = new RoomChannelSettingsSyncData__ProtoDecoder$Companion$META$1(c1579770r6S);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelSettingsSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(RoomChannelSettingsSyncData.class, c21247617yh, arrayList, roomChannelSettingsSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomChannelSettingsSyncData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579770r6S.LIZ(flexDataNode);
    }
}
