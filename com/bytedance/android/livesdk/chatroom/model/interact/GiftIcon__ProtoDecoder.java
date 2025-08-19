package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2470809fT;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftIcon__ProtoDecoder implements IProtoDecoder<GiftIcon> {
    public static final C2470809fT Companion;
    public static final InterfaceC21248117ym<GiftIcon> META;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_icon;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2470809fT c2470809fT = new C2470809fT();
        Companion = c2470809fT;
        C21247917yk c21247917yk = new C21247917yk("gift_id", 1, C0A2Z.LIZJ, null);
        meta_gift_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(893));
        meta_icon = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        GiftIcon__ProtoDecoder$Companion$META$1 giftIcon__ProtoDecoder$Companion$META$1 = new GiftIcon__ProtoDecoder$Companion$META$1(c2470809fT);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftCycleReleaseMessage.GiftIcon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(GiftIcon.class, c21247617yh, arrayList, giftIcon__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftIcon decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2470809fT.LIZ(flexDataNode);
    }
}
