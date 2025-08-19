package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957000atz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LynxContainer__ProtoDecoder implements IProtoDecoder<LynxContainer> {
    public static final C957000atz Companion;
    public static final InterfaceC21248117ym<LynxContainer> META;
    public static final InterfaceC21252217zR meta_extra_json;
    public static final InterfaceC21252217zR meta_scheme;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957000atz c957000atz = new C957000atz();
        Companion = c957000atz;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scheme", 1, c260390A2g, null);
        meta_scheme = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("extra_json", 2, c260390A2g, null);
        meta_extra_json = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LynxContainer__ProtoDecoder$Companion$META$1 lynxContainer__ProtoDecoder$Companion$META$1 = new LynxContainer__ProtoDecoder$Companion$META$1(c957000atz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LynxContainer");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LynxContainer.class, c21247617yh, arrayList, lynxContainer__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LynxContainer decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957000atz.LIZ(flexDataNode);
    }
}
