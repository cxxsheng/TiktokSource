package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957210auK;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShopEntrance__ProtoDecoder implements IProtoDecoder<ShopEntrance> {
    public static final C957210auK Companion;
    public static final InterfaceC21248117ym<ShopEntrance> META;
    public static final InterfaceC21252217zR meta_entrance_type;
    public static final InterfaceC21252217zR meta_shop_url;
    public static final InterfaceC21252217zR meta_window_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957210auK c957210auK = new C957210auK();
        Companion = c957210auK;
        C21247917yk c21247917yk = new C21247917yk("entrance_type", 1, C260330A2a.LIZJ, null);
        meta_entrance_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("shop_url", 2, c260390A2g, null);
        meta_shop_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("window_url", 3, c260390A2g, null);
        meta_window_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        ShopEntrance__ProtoDecoder$Companion$META$1 shopEntrance__ProtoDecoder$Companion$META$1 = new ShopEntrance__ProtoDecoder$Companion$META$1(c957210auK);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ShopEntrance");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ShopEntrance.class, c21247617yh, arrayList, shopEntrance__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShopEntrance decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957210auK.LIZ(flexDataNode);
    }
}
