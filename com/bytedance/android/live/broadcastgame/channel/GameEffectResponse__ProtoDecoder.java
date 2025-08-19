package com.bytedance.android.live.broadcastgame.channel;

import X.C1475860oOr;
import X.C1475870oOs;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GameEffectResponse__ProtoDecoder implements IProtoDecoder<C1475870oOs> {
    public static final C1475860oOr Companion;
    public static final InterfaceC21248117ym<C1475870oOs> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475860oOr c1475860oOr = new C1475860oOr();
        Companion = c1475860oOr;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 2, c260390A2g, null);
        meta_extra = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        GameEffectResponse__ProtoDecoder$Companion$META$1 gameEffectResponse__ProtoDecoder$Companion$META$1 = new GameEffectResponse__ProtoDecoder$Companion$META$1(c1475860oOr);
        C21247617yh c21247617yh = new C21247617yh("webcast.game.api.GameEffectResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1475870oOs.class, c21247617yh, arrayList, gameEffectResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475870oOs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475860oOr.LIZ(flexDataNode);
    }
}
