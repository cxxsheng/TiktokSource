package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266500APt;
import X.C266510APu;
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
public final class GroupShowInfo__ProtoDecoder implements IProtoDecoder<C266510APu> {
    public static final C266500APt Companion;
    public static final InterfaceC21248117ym<C266510APu> META;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_description_style;
    public static final InterfaceC21252217zR meta_group_show_scene;
    public static final InterfaceC21252217zR meta_group_show_users;
    public static final InterfaceC21252217zR meta_is_live_show;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_toast_text;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_background_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_group_show_users$_anonymous_$0() {
        GroupShowUserItem__ProtoDecoder.Companion.getClass();
        return GroupShowUserItem__ProtoDecoder.META;
    }

    static {
        C266500APt c266500APt = new C266500APt();
        Companion = c266500APt;
        C21247917yk c21247917yk = new C21247917yk("background_image", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(222));
        meta_background_image = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("group_show_scene", 6, c0a2z, null);
        meta_group_show_scene = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("sub_title", 4, c260390A2g, null);
        meta_sub_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("group_show_users", 1, new C1607280rop(new C21247617yh("webcast.data.GroupShowUserItem")), new AObjectS15S0000000_5(227));
        meta_group_show_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("description_style", 2, c0a2z, null);
        meta_description_style = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("is_live_show", 7, C260360A2d.LIZJ, null);
        meta_is_live_show = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("toast_text", 8, c260390A2g, null);
        meta_toast_text = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk8, c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk6};
        GroupShowInfo__ProtoDecoder$Companion$META$1 groupShowInfo__ProtoDecoder$Companion$META$1 = new GroupShowInfo__ProtoDecoder$Companion$META$1(c266500APt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GroupShowInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C266510APu.class, c21247617yh, arrayList, groupShowInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266510APu decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266500APt.LIZ(flexDataNode);
    }
}
