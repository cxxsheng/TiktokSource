package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C954000ap9;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class HonorWallElement__ProtoDecoder implements IProtoDecoder<HonorWallElement> {
    public static final C954000ap9 Companion;
    public static final InterfaceC21248117ym<HonorWallElement> META;
    public static final InterfaceC21252217zR meta_extra_info;
    public static final InterfaceC21252217zR meta_honor_wall_content;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954000ap9 c954000ap9 = new C954000ap9();
        Companion = c954000ap9;
        C21247917yk c21247917yk = new C21247917yk("id", 1, C260330A2a.LIZJ, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("honor_wall_content", 2, new C21247617yh("webcast.api.user.HonorWallContent"), AFLambdaS320S0000000_22.get$arr$(176));
        meta_honor_wall_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("extra_info", 3, new C21247617yh("webcast.api.user.ExtraInfo"), AFLambdaS320S0000000_22.get$arr$(175));
        meta_extra_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 4, C260390A2g.LIZJ, null);
        meta_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        HonorWallElement__ProtoDecoder$Companion$META$1 honorWallElement__ProtoDecoder$Companion$META$1 = new HonorWallElement__ProtoDecoder$Companion$META$1(c954000ap9);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.HonorWallElement");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(HonorWallElement.class, c21247617yh, arrayList, honorWallElement__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HonorWallElement decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954000ap9.LIZ(flexDataNode);
    }
}
