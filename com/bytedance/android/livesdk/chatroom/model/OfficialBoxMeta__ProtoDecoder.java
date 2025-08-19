package com.bytedance.android.livesdk.chatroom.model;

import X.C21233117wM;
import X.C21233217wN;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class OfficialBoxMeta__ProtoDecoder implements IProtoDecoder<C21233217wN> {
    public static final C21233117wM Companion;
    public static final InterfaceC21248117ym<C21233217wN> META;
    public static final InterfaceC21252217zR meta_ad_image;
    public static final InterfaceC21252217zR meta_animation_desc;
    public static final InterfaceC21252217zR meta_before_unpack_desc;
    public static final InterfaceC21252217zR meta_content_amount_desc;
    public static final InterfaceC21252217zR meta_content_count_desc;
    public static final InterfaceC21252217zR meta_fail_unpack_desc;
    public static final InterfaceC21252217zR meta_im_desc;
    public static final InterfaceC21252217zR meta_success_unpack_desc;
    public static final InterfaceC21252217zR meta_title_desc;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_ad_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C21233117wM c21233117wM = new C21233117wM();
        Companion = c21233117wM;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("title_desc", 1, c260390A2g, null);
        meta_title_desc = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("content_count_desc", 2, c260390A2g, null);
        meta_content_count_desc = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("animation_desc", 4, c260390A2g, null);
        meta_animation_desc = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("content_amount_desc", 3, c260390A2g, null);
        meta_content_amount_desc = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("before_unpack_desc", 5, c260390A2g, null);
        meta_before_unpack_desc = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("success_unpack_desc", 6, c260390A2g, null);
        meta_success_unpack_desc = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("fail_unpack_desc", 7, c260390A2g, null);
        meta_fail_unpack_desc = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ad_image", 8, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(33));
        meta_ad_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("im_desc", 9, c260390A2g, null);
        meta_im_desc = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk9, c21247917yk8, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk5};
        OfficialBoxMeta__ProtoDecoder$Companion$META$1 officialBoxMeta__ProtoDecoder$Companion$META$1 = new OfficialBoxMeta__ProtoDecoder$Companion$META$1(c21233117wM);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxMessage.BoxMeta");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C21233217wN.class, c21247617yh, arrayList, officialBoxMeta__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21233217wN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21233117wM.LIZ(flexDataNode);
    }
}
