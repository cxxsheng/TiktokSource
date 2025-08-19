package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AOZ;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InviteListUserInfo__ProtoDecoder implements IProtoDecoder<InviteListUserInfo> {
    public static final C0AOZ Companion;
    public static final InterfaceC21248117ym<InviteListUserInfo> META;
    public static final InterfaceC21252217zR meta_fuzzy_fan_ticket;
    public static final InterfaceC21252217zR meta_is_active;
    public static final InterfaceC21252217zR meta_last_7_days_gift_count_text;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AOZ c0aoz = new C0AOZ();
        Companion = c0aoz;
        C21247917yk c21247917yk = new C21247917yk("is_active", 3, C260360A2d.LIZJ, null);
        meta_is_active = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fuzzy_fan_ticket", 2, c260390A2g, null);
        meta_fuzzy_fan_ticket = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("last_7_days_gift_count_text", 1, c260390A2g, null);
        meta_last_7_days_gift_count_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        InviteListUserInfo__ProtoDecoder$Companion$META$1 inviteListUserInfo__ProtoDecoder$Companion$META$1 = new InviteListUserInfo__ProtoDecoder$Companion$META$1(c0aoz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InviteListUserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(InviteListUserInfo.class, c21247617yh, arrayList, arrayList2, inviteListUserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InviteListUserInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOZ.LIZ(flexDataNode);
    }
}
