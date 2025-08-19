package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1580180r77;
import X.C1580190r78;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelChatMessage__ProtoDecoder implements IProtoDecoder<C1580190r78> {
    public static final C1580180r77 Companion;
    public static final InterfaceC21248117ym<C1580190r78> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_mention;
    public static final InterfaceC21252217zR meta_rtf_content_v2;
    public static final InterfaceC21252217zR meta_show_identity;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580180r77 c1580180r77 = new C1580180r77();
        Companion = c1580180r77;
        C21247917yk c21247917yk = new C21247917yk("rtf_content_v2", 7, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(129));
        meta_rtf_content_v2 = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(130));
        meta_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("mention", 6, C260360A2d.LIZJ, null);
        meta_mention = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_identity", 5, C260330A2a.LIZJ, null);
        meta_show_identity = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(216));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk5, c21247917yk3};
        RoomChannelChatMessage__ProtoDecoder$Companion$META$1 roomChannelChatMessage__ProtoDecoder$Companion$META$1 = new RoomChannelChatMessage__ProtoDecoder$Companion$META$1(c1580180r77);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C1580190r78.class, c21247617yh, arrayList, roomChannelChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580190r78 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580180r77.LIZ(flexDataNode);
    }
}
