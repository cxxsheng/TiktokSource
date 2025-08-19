package com.bytedance.android.livesdk.interactivity.api.chatchannel.model;

import X.C1578880r51;
import X.C1579870r6c;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DisbandChannelResponse__ProtoDecoder implements IProtoDecoder<C1578880r51> {
    public static final C1579870r6c Companion;
    public static final InterfaceC21248117ym<C1578880r51> META;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579870r6c c1579870r6c = new C1579870r6c();
        Companion = c1579870r6c;
        C21247917yk c21247917yk = new C21247917yk("toast", 1, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        DisbandChannelResponse__ProtoDecoder$Companion$META$1 disbandChannelResponse__ProtoDecoder$Companion$META$1 = new DisbandChannelResponse__ProtoDecoder$Companion$META$1(c1579870r6c);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room_channel.DisbandChannelResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1578880r51.class, c21247617yh, arrayList, disbandChannelResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1578880r51 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579870r6c.LIZ(flexDataNode);
    }
}
