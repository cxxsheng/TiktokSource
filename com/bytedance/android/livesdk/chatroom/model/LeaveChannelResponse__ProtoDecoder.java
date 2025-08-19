package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ARX;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LeaveChannelResponse__ProtoDecoder implements IProtoDecoder<LeaveChannelResponse> {
    public static final C0ARX Companion;
    public static final InterfaceC21248117ym<LeaveChannelResponse> META;
    public static final InterfaceC21252217zR meta_control_type;
    public static final InterfaceC21252217zR meta_link_duration;
    public static final InterfaceC21252217zR meta_paid_count;
    public static final InterfaceC21252217zR meta_total_apply;
    public static final InterfaceC21252217zR meta_total_linked;
    public static final InterfaceC21252217zR meta_userinfo_during_linkmic;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARX c0arx = new C0ARX();
        Companion = c0arx;
        C21247917yk c21247917yk = new C21247917yk("control_type", 10, C260330A2a.LIZJ, null);
        meta_control_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("link_duration", 16, c0a2z, null);
        meta_link_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("userinfo_during_linkmic", 17, new C21247617yh("webcast.api.linkmic_audience.LeaveResponse.UserInfoDuringLinkmic"), AFLambdaS301S0000000_5.get$arr$(822));
        meta_userinfo_during_linkmic = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("total_linked", 14, c0a2z, null);
        meta_total_linked = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total_apply", 13, c0a2z, null);
        meta_total_apply = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("paid_count", 15, c0a2z, null);
        meta_paid_count = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk};
        LeaveChannelResponse__ProtoDecoder$Companion$META$1 leaveChannelResponse__ProtoDecoder$Companion$META$1 = new LeaveChannelResponse__ProtoDecoder$Companion$META$1(c0arx);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LeaveResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LeaveChannelResponse.class, c21247617yh, arrayList, arrayList2, leaveChannelResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LeaveChannelResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARX.LIZ(flexDataNode);
    }
}
