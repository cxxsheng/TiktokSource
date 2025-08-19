package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C956890ato;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HonorWallV2__ProtoDecoder implements IProtoDecoder<HonorWallV2> {
    public static final C956890ato Companion;
    public static final InterfaceC21248117ym<HonorWallV2> META;
    public static final InterfaceC21252217zR meta_honor_wall_element;
    public static final InterfaceC21252217zR meta_honor_wall_switch;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956890ato c956890ato = new C956890ato();
        Companion = c956890ato;
        C21247917yk c21247917yk = new C21247917yk("honor_wall_element", 1, new C1607280rop(new C21247617yh("webcast.api.user.HonorWallElement")), AFLambdaS320S0000000_22.get$arr$(179));
        meta_honor_wall_element = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("honor_wall_switch", 2, C260360A2d.LIZJ, null);
        meta_honor_wall_switch = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        HonorWallV2__ProtoDecoder$Companion$META$1 honorWallV2__ProtoDecoder$Companion$META$1 = new HonorWallV2__ProtoDecoder$Companion$META$1(c956890ato);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HonorWallV2");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(HonorWallV2.class, c21247617yh, arrayList, honorWallV2__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HonorWallV2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956890ato.LIZ(flexDataNode);
    }
}
