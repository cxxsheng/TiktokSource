package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ARY;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserInfoDuringLinkmic__ProtoDecoder implements IProtoDecoder<UserInfoDuringLinkmic> {
    public static final C0ARY Companion;
    public static final InterfaceC21248117ym<UserInfoDuringLinkmic> META;
    public static final InterfaceC21252217zR meta_add_fan_ticket_str;
    public static final InterfaceC21252217zR meta_add_followers_count;
    public static final InterfaceC21252217zR meta_score_more_than;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARY c0ary = new C0ARY();
        Companion = c0ary;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("score_more_than", 3, c0a2z, null);
        meta_score_more_than = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("add_followers_count", 1, c0a2z, null);
        meta_add_followers_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("add_fan_ticket_str", 2, C260390A2g.LIZJ, null);
        meta_add_fan_ticket_str = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        UserInfoDuringLinkmic__ProtoDecoder$Companion$META$1 userInfoDuringLinkmic__ProtoDecoder$Companion$META$1 = new UserInfoDuringLinkmic__ProtoDecoder$Companion$META$1(c0ary);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.LeaveResponse.UserInfoDuringLinkmic");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(UserInfoDuringLinkmic.class, c21247617yh, arrayList, arrayList2, userInfoDuringLinkmic__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserInfoDuringLinkmic decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARY.LIZ(flexDataNode);
    }
}
