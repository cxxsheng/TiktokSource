package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0ARO;
import X.C0ARP;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkAutoMatchActivityTime__ProtoDecoder implements IProtoDecoder<C0ARO> {
    public static final C0ARP Companion;
    public static final InterfaceC21248117ym<C0ARO> META;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_start_time;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARP c0arp = new C0ARP();
        Companion = c0arp;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_time", 2, c0a2z, null);
        meta_end_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 1, c0a2z, null);
        meta_start_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AnchorLinkAutoMatchActivityTime__ProtoDecoder$Companion$META$1 anchorLinkAutoMatchActivityTime__ProtoDecoder$Companion$META$1 = new AnchorLinkAutoMatchActivityTime__ProtoDecoder$Companion$META$1(c0arp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.RivalsResponse.ActivityTime");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ARO.class, c21247617yh, arrayList, anchorLinkAutoMatchActivityTime__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARO decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARP.LIZ(flexDataNode);
    }
}
