package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384441IFr;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NobleLevelInfo__ProtoDecoder implements IProtoDecoder<NobleLevelInfo> {
    public static final C2384441IFr Companion;
    public static final InterfaceC21248117ym<NobleLevelInfo> META;
    public static final InterfaceC21252217zR meta_expire_time;
    public static final InterfaceC21252217zR meta_noble_background;
    public static final InterfaceC21252217zR meta_noble_background_color;
    public static final InterfaceC21252217zR meta_noble_big_icon;
    public static final InterfaceC21252217zR meta_noble_boarder;
    public static final InterfaceC21252217zR meta_noble_icon;
    public static final InterfaceC21252217zR meta_noble_icon_with_back;
    public static final InterfaceC21252217zR meta_noble_level;
    public static final InterfaceC21252217zR meta_noble_name;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384441IFr c2384441IFr = new C2384441IFr();
        Companion = c2384441IFr;
        C21247917yk c21247917yk = new C21247917yk("noble_background", 1, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(34));
        meta_noble_background = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("noble_level", 2, c0a2z, null);
        meta_noble_level = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("expire_time", 5, c0a2z, null);
        meta_expire_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("noble_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(37));
        meta_noble_icon = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("noble_name", 4, c260390A2g, null);
        meta_noble_name = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("noble_background_color", 9, new C1607280rop(c260390A2g), null);
        meta_noble_background_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("noble_boarder", 8, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(36));
        meta_noble_boarder = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("noble_big_icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(35));
        meta_noble_big_icon = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("noble_icon_with_back", 7, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(38));
        meta_noble_icon_with_back = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk9, c21247917yk7, c21247917yk2};
        NobleLevelInfo__ProtoDecoder$Companion$META$1 nobleLevelInfo__ProtoDecoder$Companion$META$1 = new NobleLevelInfo__ProtoDecoder$Companion$META$1(c2384441IFr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.NobleLevelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(NobleLevelInfo.class, c21247617yh, arrayList, nobleLevelInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public NobleLevelInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384441IFr.LIZ(flexDataNode);
    }
}
