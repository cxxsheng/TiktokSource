package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0A6U;
import X.C1607300ror;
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
public final class MultiAnchorLinkmicLiveCoreInfo__ProtoDecoder implements IProtoDecoder<MultiAnchorLinkmicLiveCoreInfo> {
    public static final C0A6U Companion;
    public static final InterfaceC21248117ym<MultiAnchorLinkmicLiveCoreInfo> META;
    public static final InterfaceC21252217zR meta_live_core_info_map;
    public static final InterfaceC21252217zR meta_push_stream_mode_live_core_map;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0A6U c0a6u = new C0A6U();
        Companion = c0a6u;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("live_core_info_map", 1, new C1607300ror(c0a2z, c260390A2g), null);
        meta_live_core_info_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("push_stream_mode_live_core_map", 2, new C1607300ror(c0a2z, c260390A2g), null);
        meta_push_stream_mode_live_core_map = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        MultiAnchorLinkmicLiveCoreInfo__ProtoDecoder$Companion$META$1 multiAnchorLinkmicLiveCoreInfo__ProtoDecoder$Companion$META$1 = new MultiAnchorLinkmicLiveCoreInfo__ProtoDecoder$Companion$META$1(c0a6u);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiAnchorLinkmicLiveCoreInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MultiAnchorLinkmicLiveCoreInfo.class, c21247617yh, arrayList, arrayList2, multiAnchorLinkmicLiveCoreInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiAnchorLinkmicLiveCoreInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6U.LIZ(flexDataNode);
    }
}
