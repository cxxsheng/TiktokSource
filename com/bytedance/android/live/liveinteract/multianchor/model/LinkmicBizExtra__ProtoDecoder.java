package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0AEN;
import X.C21247617yh;
import X.C21247817yj;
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
public final class LinkmicBizExtra__ProtoDecoder implements IProtoDecoder<LinkmicBizExtra> {
    public static final C0AEN Companion;
    public static final InterfaceC21248117ym<LinkmicBizExtra> META;
    public static final InterfaceC21252217zR meta_open_game_config;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AEN c0aen = new C0AEN();
        Companion = c0aen;
        C21247917yk c21247917yk = new C21247917yk("open_game_config", 1, new C21247617yh("webcast.data.OpenGameConfig"), AFLambdaS301S0000000_5.get$arr$(601));
        meta_open_game_config = c21247917yk;
        LinkmicBizExtra__ProtoDecoder$Companion$META$1 linkmicBizExtra__ProtoDecoder$Companion$META$1 = new LinkmicBizExtra__ProtoDecoder$Companion$META$1(c0aen);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMicBizExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkmicBizExtra.class, c21247617yh, arrayList, arrayList2, linkmicBizExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicBizExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AEN.LIZ(flexDataNode);
    }
}
