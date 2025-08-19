package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264970AJw;
import X.C264990AJy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EmojiTag__ProtoDecoder implements IProtoDecoder<C264990AJy> {
    public static final C264970AJw Companion;
    public static final InterfaceC21248117ym<C264990AJy> META;
    public static final InterfaceC21252217zR meta_content;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C264970AJw c264970AJw = new C264970AJw();
        Companion = c264970AJw;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        EmojiTag__ProtoDecoder$Companion$META$1 emojiTag__ProtoDecoder$Companion$META$1 = new EmojiTag__ProtoDecoder$Companion$META$1(c264970AJw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EmojiTag");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C264990AJy.class, c21247617yh, arrayList, emojiTag__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264990AJy decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264970AJw.LIZ(flexDataNode);
    }
}
