package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C0AQZ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ImageModel__ProtoDecoder implements IProtoDecoder<ImageModel> {
    public static final C0AQZ Companion;
    public static final InterfaceC21248117ym<ImageModel> META;
    public static final InterfaceC21252217zR meta_avg_color;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_image_type;
    public static final InterfaceC21252217zR meta_is_animated;
    public static final InterfaceC21252217zR meta_open_web_url;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_content$_anonymous_() {
        ImageModel_Content__ProtoDecoder.Companion.getClass();
        return ImageModel_Content__ProtoDecoder.META;
    }

    static {
        C0AQZ c0aqz = new C0AQZ();
        Companion = c0aqz;
        C21247917yk c21247917yk = new C21247917yk("image_type", 6, C260330A2a.LIZJ, null);
        meta_image_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 8, new C21247617yh("webcast.data.Image.Content"), new AObjectS15S0000000_5(7));
        meta_content = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("uri", 2, c260390A2g, null);
        meta_uri = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avg_color", 5, c260390A2g, null);
        meta_avg_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_web_url", 7, c260390A2g, null);
        meta_open_web_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("is_animated", 9, C260360A2d.LIZJ, null);
        meta_is_animated = c21247917yk7;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("height", 3, c0a2z, null);
        meta_height = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("width", 4, c0a2z, null);
        meta_width = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk4, c21247917yk9, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk, c21247917yk8};
        ImageModel__ProtoDecoder$Companion$META$1 imageModel__ProtoDecoder$Companion$META$1 = new ImageModel__ProtoDecoder$Companion$META$1(c0aqz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Image");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(ImageModel.class, c21247617yh, arrayList, arrayList2, imageModel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ImageModel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQZ.LIZ(flexDataNode);
    }
}
