package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0AXY;
import X.C0AXZ;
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
public final class BorderInfo__ProtoDecoder implements IProtoDecoder<C0AXZ> {
    public static final C0AXY Companion;
    public static final InterfaceC21248117ym<C0AXZ> META;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_thumb_icon;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AXY c0axy = new C0AXY();
        Companion = c0axy;
        C21247917yk c21247917yk = new C21247917yk("thumb_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(335));
        meta_thumb_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level", 2, C0A2Z.LIZJ, null);
        meta_level = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(334));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("dress_id", 4, C260390A2g.LIZJ, null);
        meta_dress_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        BorderInfo__ProtoDecoder$Companion$META$1 borderInfo__ProtoDecoder$Companion$META$1 = new BorderInfo__ProtoDecoder$Companion$META$1(c0axy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.Border");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AXZ.class, c21247617yh, arrayList, borderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AXZ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AXY.LIZ(flexDataNode);
    }
}
