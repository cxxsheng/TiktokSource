package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ANL;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RivalExtraInfo_GameInfo__ProtoDecoder implements IProtoDecoder<RivalExtraInfo.GameInfo> {
    public static final C0ANL Companion;
    public static final InterfaceC21248117ym<RivalExtraInfo.GameInfo> META;
    public static final InterfaceC21252217zR meta_game_name;
    public static final InterfaceC21252217zR meta_game_text;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANL c0anl = new C0ANL();
        Companion = c0anl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_text", 1, c260390A2g, null);
        meta_game_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_name", 2, c260390A2g, null);
        meta_game_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RivalExtraInfo_GameInfo__ProtoDecoder$Companion$META$1 rivalExtraInfo_GameInfo__ProtoDecoder$Companion$META$1 = new RivalExtraInfo_GameInfo__ProtoDecoder$Companion$META$1(c0anl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RivalExtraInfo.GameInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RivalExtraInfo.GameInfo.class, c21247617yh, arrayList, arrayList2, rivalExtraInfo_GameInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RivalExtraInfo.GameInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANL.LIZ(flexDataNode);
    }
}
