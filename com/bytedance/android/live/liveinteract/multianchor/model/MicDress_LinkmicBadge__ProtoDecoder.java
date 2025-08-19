package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0AKK;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MicDress_LinkmicBadge__ProtoDecoder implements IProtoDecoder<MicDress.LinkmicBadge> {
    public static final C0AKK Companion;
    public static final InterfaceC21248117ym<MicDress.LinkmicBadge> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_show_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AKK c0akk = new C0AKK();
        Companion = c0akk;
        C21247917yk c21247917yk = new C21247917yk("dress_id", 1, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_type", 2, C260330A2a.LIZJ, null);
        meta_show_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MicDress_LinkmicBadge__ProtoDecoder$Companion$META$1 micDress_LinkmicBadge__ProtoDecoder$Companion$META$1 = new MicDress_LinkmicBadge__ProtoDecoder$Companion$META$1(c0akk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicBadge");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MicDress.LinkmicBadge.class, c21247617yh, arrayList, arrayList2, micDress_LinkmicBadge__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MicDress.LinkmicBadge decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKK.LIZ(flexDataNode);
    }
}
