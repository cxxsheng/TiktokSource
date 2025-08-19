package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1IFO;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class Contributor__ProtoDecoder implements IProtoDecoder<Contributor> {
    public static final C1IFO Companion;
    public static final InterfaceC21248117ym<Contributor> META;
    public static final InterfaceC21252217zR meta_contribution_count;
    public static final InterfaceC21252217zR meta_index;
    public static final InterfaceC21252217zR meta_ranking;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C1IFO c1ifo = new C1IFO();
        Companion = c1ifo;
        C21247917yk c21247917yk = new C21247917yk("ranking", 1, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(28));
        meta_ranking = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("contribution_count", 2, c0a2z, null);
        meta_contribution_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("index", 3, c0a2z, null);
        meta_index = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        Contributor__ProtoDecoder$Companion$META$1 contributor__ProtoDecoder$Companion$META$1 = new Contributor__ProtoDecoder$Companion$META$1(c1ifo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.Contributor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(Contributor.class, c21247617yh, arrayList, contributor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public Contributor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFO.LIZ(flexDataNode);
    }
}
