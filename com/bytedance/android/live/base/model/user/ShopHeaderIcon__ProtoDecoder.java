package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C953780aon;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ShopHeaderIcon__ProtoDecoder implements IProtoDecoder<ShopHeaderIcon> {
    public static final C953780aon Companion;
    public static final InterfaceC21248117ym<ShopHeaderIcon> META;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953780aon c953780aon = new C953780aon();
        Companion = c953780aon;
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("url", 2, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(284));
        meta_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ShopHeaderIcon__ProtoDecoder$Companion$META$1 shopHeaderIcon__ProtoDecoder$Companion$META$1 = new ShopHeaderIcon__ProtoDecoder$Companion$META$1(c953780aon);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ShopHeaderIcon");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ShopHeaderIcon.class, c21247617yh, arrayList, shopHeaderIcon__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShopHeaderIcon decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953780aon.LIZ(flexDataNode);
    }
}
