package com.bytedance.android.live.liveinteract.voicechat.model;

import X.C0A2L;
import X.C0A2M;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SendTalkRoomEmojiResponse__ProtoDecoder implements IProtoDecoder<C0A2M> {
    public static final C0A2L Companion;
    public static final InterfaceC21248117ym<C0A2M> META;
    public static final InterfaceC21252217zR meta_emoji_msg;
    public final long __Kcp__timeStamp = 1754640275336L;

    static {
        C0A2L c0a2l = new C0A2L();
        Companion = c0a2l;
        C21247917yk c21247917yk = new C21247917yk("emoji_msg", 1, new C21247617yh("webcast.im.LinkMicSendEmojiMessage"), AFLambdaS301S0000000_5.get$arr$(658));
        meta_emoji_msg = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        SendTalkRoomEmojiResponse__ProtoDecoder$Companion$META$1 sendTalkRoomEmojiResponse__ProtoDecoder$Companion$META$1 = new SendTalkRoomEmojiResponse__ProtoDecoder$Companion$META$1(c0a2l);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.SendEmojiResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0A2M.class, c21247617yh, arrayList, sendTalkRoomEmojiResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A2M decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A2L.LIZ(flexDataNode);
    }
}
