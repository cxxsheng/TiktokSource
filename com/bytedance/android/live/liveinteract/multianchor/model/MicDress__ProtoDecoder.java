package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0AKT;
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
public final class MicDress__ProtoDecoder implements IProtoDecoder<MicDress> {
    public static final C0AKT Companion;
    public static final InterfaceC21248117ym<MicDress> META;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_customized_random_emoji;
    public static final InterfaceC21252217zR meta_voice_wave;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_badge$_anonymous_$0() {
        MicDress_LinkmicBadge__ProtoDecoder.Companion.getClass();
        return MicDress_LinkmicBadge__ProtoDecoder.META;
    }

    public static final Type meta_customized_random_emoji$_anonymous_() {
        MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.Companion.getClass();
        return MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder.META;
    }

    public static final Type meta_voice_wave$_anonymous_$1() {
        MicDress_VoiceWave__ProtoDecoder.Companion.getClass();
        return MicDress_VoiceWave__ProtoDecoder.META;
    }

    static {
        C0AKT c0akt = new C0AKT();
        Companion = c0akt;
        C21247917yk c21247917yk = new C21247917yk("customized_random_emoji", 4, new C21247617yh("webcast.data.LinkmicCustomizedRandomEmoji"), new AObjectS15S0000000_5(31));
        meta_customized_random_emoji = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("badge", 3, new C21247617yh("webcast.data.LinkmicBadge"), new AObjectS15S0000000_5(32));
        meta_badge = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("voice_wave", 2, new C21247617yh("webcast.data.VoiceWave"), new AObjectS15S0000000_5(33));
        meta_voice_wave = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        MicDress__ProtoDecoder$Companion$META$1 micDress__ProtoDecoder$Companion$META$1 = new MicDress__ProtoDecoder$Companion$META$1(c0akt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MicDress");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(MicDress.class, c21247617yh, arrayList, arrayList2, micDress__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MicDress decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKT.LIZ(flexDataNode);
    }
}
