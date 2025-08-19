package com.bytedance.android.live.broadcast.api.model;

import X.C1463650o5A;
import X.C1463660o5B;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastConfig_BroadcastGuideConfig__ProtoDecoder implements IProtoDecoder<C1463650o5A> {
    public static final C1463660o5B Companion;
    public static final InterfaceC21248117ym<C1463650o5A> META;
    public static final InterfaceC21252217zR meta_new_anchor;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463660o5B c1463660o5B = new C1463660o5B();
        Companion = c1463660o5B;
        C21247917yk c21247917yk = new C21247917yk("new_anchor", 1, C260360A2d.LIZJ, null);
        meta_new_anchor = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        BroadcastConfig_BroadcastGuideConfig__ProtoDecoder$Companion$META$1 broadcastConfig_BroadcastGuideConfig__ProtoDecoder$Companion$META$1 = new BroadcastConfig_BroadcastGuideConfig__ProtoDecoder$Companion$META$1(c1463660o5B);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.LiveSenarioMessage.LiveToastMessage");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1463650o5A.class, c21247617yh, arrayList, broadcastConfig_BroadcastGuideConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1463650o5A decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463660o5B.LIZ(flexDataNode);
    }
}
