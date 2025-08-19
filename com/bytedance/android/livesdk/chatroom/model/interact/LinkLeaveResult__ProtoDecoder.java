package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265400ALn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkLeaveResult__ProtoDecoder implements IProtoDecoder<LinkLeaveResult> {
    public static final C265400ALn Companion;
    public static final InterfaceC21248117ym<LinkLeaveResult> META;
    public static final InterfaceC21252217zR meta_diamond_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265400ALn c265400ALn = new C265400ALn();
        Companion = c265400ALn;
        C21247917yk c21247917yk = new C21247917yk("diamond_count", 1, C0A2Z.LIZJ, null);
        meta_diamond_count = c21247917yk;
        LinkLeaveResult__ProtoDecoder$Companion$META$1 linkLeaveResult__ProtoDecoder$Companion$META$1 = new LinkLeaveResult__ProtoDecoder$Companion$META$1(c265400ALn);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.LeaveResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkLeaveResult.class, c21247617yh, arrayList, arrayList2, linkLeaveResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkLeaveResult decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265400ALn.LIZ(flexDataNode);
    }
}
