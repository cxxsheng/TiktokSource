package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C0A2Z;
import X.C1580160r75;
import X.C1580170r76;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelEmojiChatMessage__ProtoDecoder implements IProtoDecoder<C1580160r75> {
    public static final C1580170r76 Companion;
    public static final InterfaceC21248117ym<C1580160r75> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_default_content;
    public static final InterfaceC21252217zR meta_emoji_content;
    public static final InterfaceC21252217zR meta_emoji_id;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1580170r76 c1580170r76 = new C1580170r76();
        Companion = c1580170r76;
        C21247917yk c21247917yk = new C21247917yk("emoji_id", 3, C0A2Z.LIZJ, null);
        meta_emoji_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(132));
        meta_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("emoji_content", 4, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(131));
        meta_emoji_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("default_content", 5, C260390A2g.LIZJ, null);
        meta_default_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(218));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        RoomChannelEmojiChatMessage__ProtoDecoder$Companion$META$1 roomChannelEmojiChatMessage__ProtoDecoder$Companion$META$1 = new RoomChannelEmojiChatMessage__ProtoDecoder$Companion$META$1(c1580170r76);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelEmojiChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1580160r75.class, c21247617yh, arrayList, roomChannelEmojiChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1580160r75 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1580170r76.LIZ(flexDataNode);
    }
}
