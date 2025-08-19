package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0AQN;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MicDress_VoiceWave__ProtoDecoder implements IProtoDecoder<MicDress.VoiceWave> {
    public static final C0AQN Companion;
    public static final InterfaceC21248117ym<MicDress.VoiceWave> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_high_img;
    public static final InterfaceC21252217zR meta_low_img;
    public static final InterfaceC21252217zR meta_medium_img;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_high_img$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_low_img$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_medium_img$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AQN c0aqn = new C0AQN();
        Companion = c0aqn;
        C21247917yk c21247917yk = new C21247917yk("medium_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(28));
        meta_medium_img = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("low_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(29));
        meta_low_img = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dress_id", 1, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("high_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(30));
        meta_high_img = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        MicDress_VoiceWave__ProtoDecoder$Companion$META$1 micDress_VoiceWave__ProtoDecoder$Companion$META$1 = new MicDress_VoiceWave__ProtoDecoder$Companion$META$1(c0aqn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VoiceWave");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(MicDress.VoiceWave.class, c21247617yh, arrayList, arrayList2, micDress_VoiceWave__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MicDress.VoiceWave decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQN.LIZ(flexDataNode);
    }
}
