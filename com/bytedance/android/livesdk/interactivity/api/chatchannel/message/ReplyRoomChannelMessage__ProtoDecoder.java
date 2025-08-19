package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579150r5S;
import X.C1579760r6R;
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
public final class ReplyRoomChannelMessage__ProtoDecoder implements IProtoDecoder<C1579150r5S> {
    public static final C1579760r6R Companion;
    public static final InterfaceC21248117ym<C1579150r5S> META;
    public static final InterfaceC21252217zR meta_channel_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_permit;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579760r6R c1579760r6R = new C1579760r6R();
        Companion = c1579760r6R;
        C21247917yk c21247917yk = new C21247917yk("channel_info", 3, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS330S0000000_32.get$arr$(212));
        meta_channel_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 4, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("permit", 2, C260360A2d.LIZJ, null);
        meta_permit = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(213));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        ReplyRoomChannelMessage__ProtoDecoder$Companion$META$1 replyRoomChannelMessage__ProtoDecoder$Companion$META$1 = new ReplyRoomChannelMessage__ProtoDecoder$Companion$META$1(c1579760r6R);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ReplyRoomChannelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1579150r5S.class, c21247617yh, arrayList, replyRoomChannelMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579150r5S decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579760r6R.LIZ(flexDataNode);
    }
}
