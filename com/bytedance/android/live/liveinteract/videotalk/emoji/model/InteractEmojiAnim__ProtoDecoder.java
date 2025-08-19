package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0A2Z;
import X.C0AXR;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractEmojiAnim__ProtoDecoder implements IProtoDecoder<InteractEmojiAnim> {
    public static final C0AXR Companion;
    public static final InterfaceC21248117ym<InteractEmojiAnim> META;
    public static final InterfaceC21252217zR meta_duration_ms;
    public static final InterfaceC21252217zR meta_interact_emoji;
    public static final InterfaceC21252217zR meta_offset;
    public static final InterfaceC21252217zR meta_own_emoji;
    public static final InterfaceC21252217zR meta_own_emoji_duration_ms;
    public static final InterfaceC21252217zR meta_reshape;
    public static final InterfaceC21252217zR meta_reshape_start;
    public static final InterfaceC21252217zR meta_scale_up;
    public static final InterfaceC21252217zR meta_sound_url;
    public static final InterfaceC21252217zR meta_start;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_interact_emoji$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_own_emoji$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AXR c0axr = new C0AXR();
        Companion = c0axr;
        C21247917yk c21247917yk = new C21247917yk("interact_emoji", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(936));
        meta_interact_emoji = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("own_emoji", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(937));
        meta_own_emoji = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("duration_ms", 2, c0a2z, null);
        meta_duration_ms = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start", 3, c0a2z, null);
        meta_start = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("offset", 6, c0a2z, null);
        meta_offset = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scale_up", 7, c0a2z, null);
        meta_scale_up = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("reshape", 8, C260360A2d.LIZJ, null);
        meta_reshape = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("reshape_start", 10, c0a2z, null);
        meta_reshape_start = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("sound_url", 9, C260390A2g.LIZJ, null);
        meta_sound_url = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("own_emoji_duration_ms", 5, c0a2z, null);
        meta_own_emoji_duration_ms = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk9, c21247917yk5, c21247917yk10, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk7, c21247917yk8};
        InteractEmojiAnim__ProtoDecoder$Companion$META$1 interactEmojiAnim__ProtoDecoder$Companion$META$1 = new InteractEmojiAnim__ProtoDecoder$Companion$META$1(c0axr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SendInteractEmojiConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(InteractEmojiAnim.class, c21247617yh, arrayList, arrayList2, interactEmojiAnim__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InteractEmojiAnim decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AXR.LIZ(flexDataNode);
    }
}
