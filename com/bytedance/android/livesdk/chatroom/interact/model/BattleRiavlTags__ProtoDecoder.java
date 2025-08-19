package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0AQQ;
import X.C0AQR;
import X.C1607280rop;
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
public final class BattleRiavlTags__ProtoDecoder implements IProtoDecoder<C0AQR> {
    public static final C0AQQ Companion;
    public static final InterfaceC21248117ym<C0AQR> META;
    public static final InterfaceC21252217zR meta_tags;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AQQ c0aqq = new C0AQQ();
        Companion = c0aqq;
        C21247917yk c21247917yk = new C21247917yk("tags", 1, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(722));
        meta_tags = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BattleRiavlTags__ProtoDecoder$Companion$META$1 battleRiavlTags__ProtoDecoder$Companion$META$1 = new BattleRiavlTags__ProtoDecoder$Companion$META$1(c0aqq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.Tags");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0AQR.class, c21247617yh, arrayList, battleRiavlTags__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AQR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQQ.LIZ(flexDataNode);
    }
}
