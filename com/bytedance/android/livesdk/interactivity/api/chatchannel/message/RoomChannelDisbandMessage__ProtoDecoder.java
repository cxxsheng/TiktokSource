package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579140r5R;
import X.C1579940r6j;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelDisbandMessage__ProtoDecoder implements IProtoDecoder<C1579140r5R> {
    public static final C1579940r6j Companion;
    public static final InterfaceC21248117ym<C1579140r5R> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579940r6j c1579940r6j = new C1579940r6j();
        Companion = c1579940r6j;
        C21247917yk c21247917yk = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(217));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RoomChannelDisbandMessage__ProtoDecoder$Companion$META$1 roomChannelDisbandMessage__ProtoDecoder$Companion$META$1 = new RoomChannelDisbandMessage__ProtoDecoder$Companion$META$1(c1579940r6j);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelDisbandMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1579140r5R.class, c21247617yh, arrayList, roomChannelDisbandMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579140r5R decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579940r6j.LIZ(flexDataNode);
    }
}
