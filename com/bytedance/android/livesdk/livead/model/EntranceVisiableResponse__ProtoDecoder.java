package com.bytedance.android.livesdk.livead.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2516509mq;
import X.C2516609mr;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EntranceVisiableResponse__ProtoDecoder implements IProtoDecoder<C2516609mr> {
    public static final C2516509mq Companion;
    public static final InterfaceC21248117ym<C2516609mr> META;
    public static final InterfaceC21252217zR meta_disable_entrance;
    public final long __Kcp__timeStamp = 1754645484829L;

    static {
        C2516509mq c2516509mq = new C2516509mq();
        Companion = c2516509mq;
        C21247917yk c21247917yk = new C21247917yk("disable_entrance", 1, C260360A2d.LIZJ, null);
        meta_disable_entrance = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        EntranceVisiableResponse__ProtoDecoder$Companion$META$1 entranceVisiableResponse__ProtoDecoder$Companion$META$1 = new EntranceVisiableResponse__ProtoDecoder$Companion$META$1(c2516509mq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.EntranceVisiableResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2516609mr.class, c21247617yh, arrayList, entranceVisiableResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2516609mr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2516509mq.LIZ(flexDataNode);
    }
}
