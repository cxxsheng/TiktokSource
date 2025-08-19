package com.bytedance.android.live.base.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266360APf;
import X.C266370APg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchInfo__ProtoDecoder implements IProtoDecoder<C266370APg> {
    public static final C266360APf Companion;
    public static final InterfaceC21248117ym<C266370APg> META;
    public static final InterfaceC21252217zR meta_accessible_name;
    public static final InterfaceC21252217zR meta_animation_quota;
    public static final InterfaceC21252217zR meta_animation_type;
    public static final InterfaceC21252217zR meta_container_type;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_img_layers;
    public static final InterfaceC21252217zR meta_img_url;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_short_touch_fallback_url;
    public static final InterfaceC21252217zR meta_short_touch_url;
    public static final InterfaceC21252217zR meta_show_animation;
    public static final InterfaceC21252217zR meta_sub_item_list;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_img_layers$_anonymous_() {
        ShortTouchInfo_ShortTouchImageLayers__ProtoDecoder.Companion.getClass();
        return ShortTouchInfo_ShortTouchImageLayers__ProtoDecoder.META;
    }

    static {
        C266360APf c266360APf = new C266360APf();
        Companion = c266360APf;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("img_url", 6, c260390A2g, null);
        meta_img_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("short_touch_fallback_url", 2, c260390A2g, null);
        meta_short_touch_fallback_url = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("animation_type", 9, c260330A2a, null);
        meta_animation_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("jump_schema", 7, c260390A2g, null);
        meta_jump_schema = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("height", 5, c260330A2a, null);
        meta_height = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("container_type", 3, c260330A2a, null);
        meta_container_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("accessible_name", 13, c260390A2g, null);
        meta_accessible_name = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("show_animation", 8, c260330A2a, null);
        meta_show_animation = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("img_layers", 11, new C21247617yh("webcast.data.ShortTouchImageLayers"), new AObjectS15S0000000_5(20));
        meta_img_layers = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("animation_quota", 12, c260330A2a, null);
        meta_animation_quota = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("short_touch_url", 1, c260390A2g, null);
        meta_short_touch_url = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("width", 4, c260330A2a, null);
        meta_width = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("sub_item_list", 10, new C1607280rop(c260390A2g), null);
        meta_sub_item_list = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk10, c21247917yk, c21247917yk6, c21247917yk9, c21247917yk12, c21247917yk8, c21247917yk13, c21247917yk5};
        ShortTouchInfo__ProtoDecoder$Companion$META$1 shortTouchInfo__ProtoDecoder$Companion$META$1 = new ShortTouchInfo__ProtoDecoder$Companion$META$1(c266360APf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(C266370APg.class, c21247617yh, arrayList, shortTouchInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266370APg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266360APf.LIZ(flexDataNode);
    }
}
