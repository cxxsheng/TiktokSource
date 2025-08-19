package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0AQB;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FraternityInfo__ProtoDecoder implements IProtoDecoder<FraternityInfo> {
    public static final C0AQB Companion;
    public static final InterfaceC21248117ym<FraternityInfo> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AQB c0aqb = new C0AQB();
        Companion = c0aqb;
        C21247917yk c21247917yk = new C21247917yk("background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(338));
        meta_background = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("font_color", 4, c260390A2g, null);
        meta_font_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("level", 2, C0A2Z.LIZJ, null);
        meta_level = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        FraternityInfo__ProtoDecoder$Companion$META$1 fraternityInfo__ProtoDecoder$Companion$META$1 = new FraternityInfo__ProtoDecoder$Companion$META$1(c0aqb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.BrotherhoodInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(FraternityInfo.class, c21247617yh, arrayList, fraternityInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FraternityInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQB.LIZ(flexDataNode);
    }
}
