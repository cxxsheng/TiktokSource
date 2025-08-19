package com.bytedance.android.livesdk.chatroom.model;

import X.C0AGK;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FastMatchResultTag__ProtoDecoder implements IProtoDecoder<FastMatchResultTag> {
    public static final C0AGK Companion;
    public static final InterfaceC21248117ym<FastMatchResultTag> META;
    public static final InterfaceC21252217zR meta_tag_name;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGK c0agk = new C0AGK();
        Companion = c0agk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("value", 2, c260390A2g, null);
        meta_value = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tag_name", 1, c260390A2g, null);
        meta_tag_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        FastMatchResultTag__ProtoDecoder$Companion$META$1 fastMatchResultTag__ProtoDecoder$Companion$META$1 = new FastMatchResultTag__ProtoDecoder$Companion$META$1(c0agk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FastMatchResultTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(FastMatchResultTag.class, c21247617yh, arrayList, arrayList2, fastMatchResultTag__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FastMatchResultTag decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGK.LIZ(flexDataNode);
    }
}
