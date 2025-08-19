package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C266680AQl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkmicUserSettings__ProtoDecoder implements IProtoDecoder<AnchorLinkmicUserSettings> {
    public static final C266680AQl Companion;
    public static final InterfaceC21248117ym<AnchorLinkmicUserSettings> META;
    public static final InterfaceC21252217zR meta_accept_multi_linkmic;
    public static final InterfaceC21252217zR meta_accept_not_follower_invite;
    public static final InterfaceC21252217zR meta_allow_gift_to_other_anchors;
    public static final InterfaceC21252217zR meta_is_turn_on;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266680AQl c266680AQl = new C266680AQl();
        Companion = c266680AQl;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_turn_on", 1, c260360A2d, null);
        meta_is_turn_on = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("accept_multi_linkmic", 2, c260360A2d, null);
        meta_accept_multi_linkmic = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("accept_not_follower_invite", 3, c260360A2d, null);
        meta_accept_not_follower_invite = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("allow_gift_to_other_anchors", 4, c260360A2d, null);
        meta_allow_gift_to_other_anchors = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        AnchorLinkmicUserSettings__ProtoDecoder$Companion$META$1 anchorLinkmicUserSettings__ProtoDecoder$Companion$META$1 = new AnchorLinkmicUserSettings__ProtoDecoder$Companion$META$1(c266680AQl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLinkmicUserSettings");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(AnchorLinkmicUserSettings.class, c21247617yh, arrayList, arrayList2, anchorLinkmicUserSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorLinkmicUserSettings decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266680AQl.LIZ(flexDataNode);
    }
}
