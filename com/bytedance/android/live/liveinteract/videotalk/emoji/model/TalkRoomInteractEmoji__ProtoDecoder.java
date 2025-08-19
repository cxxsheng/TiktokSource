package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0APU;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TalkRoomInteractEmoji__ProtoDecoder implements IProtoDecoder<TalkRoomInteractEmoji> {
    public static final C0APU Companion;
    public static final InterfaceC21248117ym<TalkRoomInteractEmoji> META;
    public static final InterfaceC21252217zR meta_from_image;
    public static final InterfaceC21252217zR meta_pass_image;
    public static final InterfaceC21252217zR meta_to_image;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_from_image$_anonymous_$0() {
        InteractEmojiAnim__ProtoDecoder.Companion.getClass();
        return InteractEmojiAnim__ProtoDecoder.META;
    }

    public static final Type meta_pass_image$_anonymous_() {
        InteractEmojiAnim__ProtoDecoder.Companion.getClass();
        return InteractEmojiAnim__ProtoDecoder.META;
    }

    public static final Type meta_to_image$_anonymous_$1() {
        InteractEmojiAnim__ProtoDecoder.Companion.getClass();
        return InteractEmojiAnim__ProtoDecoder.META;
    }

    static {
        C0APU c0apu = new C0APU();
        Companion = c0apu;
        C21247917yk c21247917yk = new C21247917yk("pass_image", 2, new C21247617yh("webcast.data.SendInteractEmojiConfig"), new AObjectS15S0000000_5(945));
        meta_pass_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("from_image", 1, new C21247617yh("webcast.data.SendInteractEmojiConfig"), new AObjectS15S0000000_5(946));
        meta_from_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_image", 3, new C21247617yh("webcast.data.SendInteractEmojiConfig"), new AObjectS15S0000000_5(947));
        meta_to_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        TalkRoomInteractEmoji__ProtoDecoder$Companion$META$1 talkRoomInteractEmoji__ProtoDecoder$Companion$META$1 = new TalkRoomInteractEmoji__ProtoDecoder$Companion$META$1(c0apu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EmojiInteractResource");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(TalkRoomInteractEmoji.class, c21247617yh, arrayList, arrayList2, talkRoomInteractEmoji__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TalkRoomInteractEmoji decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APU.LIZ(flexDataNode);
    }
}
