package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0ALK;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PublicAreaBadgeInfo__ProtoDecoder implements IProtoDecoder<PublicAreaBadgeInfo> {
    public static final C0ALK Companion;
    public static final InterfaceC21248117ym<PublicAreaBadgeInfo> META;
    public static final InterfaceC21252217zR meta_badge_info_map;
    public static final InterfaceC21252217zR meta_badge_list;
    public static final InterfaceC21252217zR meta_webcast_dsl_badge_list;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_badge_info_map$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_webcast_dsl_badge_list$_anonymous_$0() {
        PublicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder.Companion.getClass();
        return PublicAreaBadgeInfo_WebcastDslBadgeList__ProtoDecoder.META;
    }

    static {
        C0ALK c0alk = new C0ALK();
        Companion = c0alk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("badge_list", 2, new C1607280rop(c0a2z), null);
        meta_badge_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("badge_info_map", 1, new C1607300ror(c0a2z, new C21247617yh("webcast.data.Image")), new AObjectS15S0000000_5(18));
        meta_badge_info_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("webcast_dsl_badge_list", 3, new C1607280rop(new C21247617yh("webcast.data.User.PublicAreaBadgeInfo.WebcastDslBadgeList")), new AObjectS15S0000000_5(19));
        meta_webcast_dsl_badge_list = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        PublicAreaBadgeInfo__ProtoDecoder$Companion$META$1 publicAreaBadgeInfo__ProtoDecoder$Companion$META$1 = new PublicAreaBadgeInfo__ProtoDecoder$Companion$META$1(c0alk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.PublicAreaBadgeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(PublicAreaBadgeInfo.class, c21247617yh, arrayList, publicAreaBadgeInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublicAreaBadgeInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALK.LIZ(flexDataNode);
    }
}
