package com.bytedance.android.live.base.model.user;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C953730aoi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EcomInfo__ProtoDecoder implements IProtoDecoder<EcomInfo> {
    public static final C953730aoi Companion;
    public static final InterfaceC21248117ym<EcomInfo> META;
    public static final InterfaceC21252217zR meta_content_color;
    public static final InterfaceC21252217zR meta_ecom_type;
    public static final InterfaceC21252217zR meta_ecom_wall_bgs;
    public static final InterfaceC21252217zR meta_shop_header_info;
    public static final InterfaceC21252217zR meta_title_color;
    public static final InterfaceC21252217zR meta_window_header_info;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953730aoi c953730aoi = new C953730aoi();
        Companion = c953730aoi;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ecom_type", 1, c260330A2a, null);
        meta_ecom_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("shop_header_info", 2, new C21247617yh("webcast.api.user.ShopHeaderInfo"), AFLambdaS320S0000000_22.get$arr$(166));
        meta_shop_header_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("window_header_info", 3, new C21247617yh("webcast.api.user.WindowHeaderInfo"), AFLambdaS320S0000000_22.get$arr$(167));
        meta_window_header_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ecom_wall_bgs", 4, new C1607300ror(c260330A2a, new C21247617yh("webcast.api.user.HonorWallUi.Bg")), AFLambdaS320S0000000_22.get$arr$(165));
        meta_ecom_wall_bgs = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("title_color", 5, c260390A2g, null);
        meta_title_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("content_color", 6, c260390A2g, null);
        meta_content_color = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk3};
        EcomInfo__ProtoDecoder$Companion$META$1 ecomInfo__ProtoDecoder$Companion$META$1 = new EcomInfo__ProtoDecoder$Companion$META$1(c953730aoi);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.EcomInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(EcomInfo.class, c21247617yh, arrayList, ecomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EcomInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953730aoi.LIZ(flexDataNode);
    }
}
