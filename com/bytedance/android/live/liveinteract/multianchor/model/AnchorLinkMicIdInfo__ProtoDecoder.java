package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265880ANj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkMicIdInfo__ProtoDecoder implements IProtoDecoder<AnchorLinkMicIdInfo> {
    public static final C265880ANj Companion;
    public static final InterfaceC21248117ym<AnchorLinkMicIdInfo> META;
    public static final InterfaceC21252217zR meta_backup_linkmic_id_str;
    public static final InterfaceC21252217zR meta_main_linkmic_id_str;
    public static final InterfaceC21252217zR meta_use_backup_stream;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C265880ANj c265880ANj = new C265880ANj();
        Companion = c265880ANj;
        C21247917yk c21247917yk = new C21247917yk("use_backup_stream", 3, C260360A2d.LIZJ, null);
        meta_use_backup_stream = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("main_linkmic_id_str", 1, c260390A2g, null);
        meta_main_linkmic_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("backup_linkmic_id_str", 2, c260390A2g, null);
        meta_backup_linkmic_id_str = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AnchorLinkMicIdInfo__ProtoDecoder$Companion$META$1 anchorLinkMicIdInfo__ProtoDecoder$Companion$META$1 = new AnchorLinkMicIdInfo__ProtoDecoder$Companion$META$1(c265880ANj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnchorLinkmicIDInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AnchorLinkMicIdInfo.class, c21247617yh, arrayList, arrayList2, anchorLinkMicIdInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorLinkMicIdInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265880ANj.LIZ(flexDataNode);
    }
}
