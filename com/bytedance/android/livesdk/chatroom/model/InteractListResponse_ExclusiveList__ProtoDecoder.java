package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ARD;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.chatroom.model.InteractListResponse;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractListResponse_ExclusiveList__ProtoDecoder implements IProtoDecoder<InteractListResponse.ExclusiveList> {
    public static final C0ARD Companion;
    public static final InterfaceC21248117ym<InteractListResponse.ExclusiveList> META;
    public static final InterfaceC21252217zR meta_playmodes;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARD c0ard = new C0ARD();
        Companion = c0ard;
        C21247917yk c21247917yk = new C21247917yk("playmodes", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_playmodes = c21247917yk;
        InteractListResponse_ExclusiveList__ProtoDecoder$Companion$META$1 interactListResponse_ExclusiveList__ProtoDecoder$Companion$META$1 = new InteractListResponse_ExclusiveList__ProtoDecoder$Companion$META$1(c0ard);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.InteractListResponse.ExclusiveList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(InteractListResponse.ExclusiveList.class, c21247617yh, arrayList, arrayList2, interactListResponse_ExclusiveList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public InteractListResponse.ExclusiveList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARD.LIZ(flexDataNode);
    }
}
