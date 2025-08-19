package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1579820r6X;
import X.C1579830r6Y;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AccessChannelResponse__ProtoDecoder implements IProtoDecoder<C1579830r6Y> {
    public static final C1579820r6X Companion;
    public static final InterfaceC21248117ym<C1579830r6Y> META;
    public static final InterfaceC21252217zR meta_channel_info;
    public static final InterfaceC21252217zR meta_need_review;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579820r6X c1579820r6X = new C1579820r6X();
        Companion = c1579820r6X;
        C21247917yk c21247917yk = new C21247917yk("toast", 3, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("channel_info", 1, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS330S0000000_32.get$arr$(230));
        meta_channel_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_review", 2, C260360A2d.LIZJ, null);
        meta_need_review = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AccessChannelResponse__ProtoDecoder$Companion$META$1 accessChannelResponse__ProtoDecoder$Companion$META$1 = new AccessChannelResponse__ProtoDecoder$Companion$META$1(c1579820r6X);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.AccessChannelResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1579830r6Y.class, c21247617yh, arrayList, accessChannelResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579830r6Y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579820r6X.LIZ(flexDataNode);
    }
}
