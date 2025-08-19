package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266470APq;
import X.C266480APr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomOwner__ProtoDecoder implements IProtoDecoder<C266480APr> {
    public static final C266470APq Companion;
    public static final InterfaceC21248117ym<C266480APr> META;
    public static final InterfaceC21252217zR meta_anchor_industry_type;
    public static final InterfaceC21252217zR meta_brand_store_title;
    public static final InterfaceC21252217zR meta_left_color;
    public static final InterfaceC21252217zR meta_right_color;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_brand_store_title$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_title$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C266470APq c266470APq = new C266470APq();
        Companion = c266470APq;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("right_color", 4, c260390A2g, null);
        meta_right_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("left_color", 3, c260390A2g, null);
        meta_left_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("brand_store_title", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(13));
        meta_brand_store_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_title", 2, c260390A2g, null);
        meta_sub_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(14));
        meta_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_industry_type", 5, C260330A2a.LIZJ, null);
        meta_anchor_industry_type = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk5};
        RoomOwner__ProtoDecoder$Companion$META$1 roomOwner__ProtoDecoder$Companion$META$1 = new RoomOwner__ProtoDecoder$Companion$META$1(c266470APq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryCertificationRoom.RoomOwner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C266480APr.class, c21247617yh, arrayList, roomOwner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266480APr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266470APq.LIZ(flexDataNode);
    }
}
