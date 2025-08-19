package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266350APe;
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
public final class ShortTouchArea__ProtoDecoder implements IProtoDecoder<ShortTouchArea> {
    public static final C266350APe Companion;
    public static final InterfaceC21248117ym<ShortTouchArea> META;
    public static final InterfaceC21252217zR meta_bubble_params;
    public static final InterfaceC21252217zR meta_container_payload;
    public static final InterfaceC21252217zR meta_dynamic_priority;
    public static final InterfaceC21252217zR meta_enhanced_touch;
    public static final InterfaceC21252217zR meta_hide_mode;
    public static final InterfaceC21252217zR meta_load_type;
    public static final InterfaceC21252217zR meta_min_webcast_sdk_version;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_short_touch_big_card;
    public static final InterfaceC21252217zR meta_short_touch_info;
    public static final InterfaceC21252217zR meta_short_touch_type;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_bubble_params$_anonymous_$0() {
        ShortTouchBubble__ProtoDecoder.Companion.getClass();
        return ShortTouchBubble__ProtoDecoder.META;
    }

    public static final Type meta_short_touch_big_card$_anonymous_() {
        ShortTouchBigCard__ProtoDecoder.Companion.getClass();
        return ShortTouchBigCard__ProtoDecoder.META;
    }

    public static final Type meta_short_touch_info$_anonymous_$1() {
        ShortTouchInfo__ProtoDecoder.Companion.getClass();
        return ShortTouchInfo__ProtoDecoder.META;
    }

    static {
        C266350APe c266350APe = new C266350APe();
        Companion = c266350APe;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("enhanced_touch", 12, c260330A2a, null);
        meta_enhanced_touch = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("short_touch_big_card", 6, new C21247617yh("webcast.data.ShortTouchBigCard"), new AObjectS15S0000000_5(8));
        meta_short_touch_big_card = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("min_webcast_sdk_version", 3, c0a2z, null);
        meta_min_webcast_sdk_version = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("name", 10, c260390A2g, null);
        meta_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bubble_params", 9, new C21247617yh("webcast.data.ShortTouchBubble"), new AObjectS15S0000000_5(9));
        meta_bubble_params = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dynamic_priority", 13, c0a2z, null);
        meta_dynamic_priority = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("short_touch_info", 5, new C21247617yh("webcast.data.ShortTouchInfo"), new AObjectS15S0000000_5(10));
        meta_short_touch_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("container_payload", 7, c260390A2g, null);
        meta_container_payload = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("hide_mode", 11, c260330A2a, null);
        meta_hide_mode = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("priority", 2, c260330A2a, null);
        meta_priority = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("load_type", 8, c260330A2a, null);
        meta_load_type = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("short_touch_type", 4, c260330A2a, null);
        meta_short_touch_type = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk6, c21247917yk13, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk8, c21247917yk10, c21247917yk12, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk9};
        ShortTouchArea__ProtoDecoder$Companion$META$1 shortTouchArea__ProtoDecoder$Companion$META$1 = new ShortTouchArea__ProtoDecoder$Companion$META$1(c266350APe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(ShortTouchArea.class, c21247617yh, arrayList, shortTouchArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTouchArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266350APe.LIZ(flexDataNode);
    }
}
