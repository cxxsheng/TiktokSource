package com.bytedance.android.livesdk.chatroom.msgboard;

import X.C0A2Z;
import X.C0AYL;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
public final class VSMsgBoardDress__ProtoDecoder implements IProtoDecoder<VSMsgBoardDress> {
    public static final C0AYL Companion;
    public static final InterfaceC21248117ym<VSMsgBoardDress> META;
    public static final InterfaceC21252217zR meta_badge_detail_info;
    public static final InterfaceC21252217zR meta_badge_mini_icon;
    public static final InterfaceC21252217zR meta_dress_color;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_dress_image;
    public static final InterfaceC21252217zR meta_dress_name;
    public static final InterfaceC21252217zR meta_dress_type;
    public static final InterfaceC21252217zR meta_entity_id;
    public static final InterfaceC21252217zR meta_has_paid;
    public static final InterfaceC21252217zR meta_paid_type;
    public final long __Kcp__timeStamp = 1754540395305L;

    public static final Type meta_badge_mini_icon$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_dress_image$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AYL c0ayl = new C0AYL();
        Companion = c0ayl;
        C21247917yk c21247917yk = new C21247917yk("badge_mini_icon", 7, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(975));
        meta_badge_mini_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dress_image", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(976));
        meta_dress_image = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("dress_type", 3, c260330A2a, null);
        meta_dress_type = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("dress_id", 1, c0a2z, null);
        meta_dress_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("has_paid", 9, c260330A2a, null);
        meta_has_paid = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("badge_detail_info", 10, c260390A2g, null);
        meta_badge_detail_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("dress_color", 8, c260390A2g, null);
        meta_dress_color = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("paid_type", 4, c260330A2a, null);
        meta_paid_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("entity_id", 2, c0a2z, null);
        meta_entity_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("dress_name", 5, c260390A2g, null);
        meta_dress_name = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk10, c21247917yk4, c21247917yk9};
        VSMsgBoardDress__ProtoDecoder$Companion$META$1 vSMsgBoardDress__ProtoDecoder$Companion$META$1 = new VSMsgBoardDress__ProtoDecoder$Companion$META$1(c0ayl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LiuYanDress");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(VSMsgBoardDress.class, c21247617yh, arrayList, vSMsgBoardDress__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSMsgBoardDress decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AYL.LIZ(flexDataNode);
    }
}
