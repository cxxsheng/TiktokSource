package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C954410apo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HonorWallBg__ProtoDecoder implements IProtoDecoder<HonorWallBg> {
    public static final C954410apo Companion;
    public static final InterfaceC21248117ym<HonorWallBg> META;
    public static final InterfaceC21252217zR meta_border_color;
    public static final InterfaceC21252217zR meta_color_end;
    public static final InterfaceC21252217zR meta_color_start;
    public static final InterfaceC21252217zR meta_icon;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954410apo c954410apo = new C954410apo();
        Companion = c954410apo;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("color_start", 1, c260390A2g, null);
        meta_color_start = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("color_end", 2, c260390A2g, null);
        meta_color_end = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(171));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("border_color", 4, c260390A2g, null);
        meta_border_color = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        HonorWallBg__ProtoDecoder$Companion$META$1 honorWallBg__ProtoDecoder$Companion$META$1 = new HonorWallBg__ProtoDecoder$Companion$META$1(c954410apo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HonorWallBg");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(HonorWallBg.class, c21247617yh, arrayList, honorWallBg__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HonorWallBg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954410apo.LIZ(flexDataNode);
    }
}
