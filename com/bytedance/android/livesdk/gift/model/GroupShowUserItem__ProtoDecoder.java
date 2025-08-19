package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C21241117xe;
import X.C21241217xf;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GroupShowUserItem__ProtoDecoder implements IProtoDecoder<C21241117xe> {
    public static final C21241217xf Companion;
    public static final InterfaceC21248117ym<C21241117xe> META;
    public static final InterfaceC21252217zR meta_bg_image;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_group_show_cur_round_fan_ticket_count;
    public static final InterfaceC21252217zR meta_group_show_fan_ticket_count;
    public static final InterfaceC21252217zR meta_group_show_user;
    public static final InterfaceC21252217zR meta_identity_label;
    public static final InterfaceC21252217zR meta_is_best_shower;
    public static final InterfaceC21252217zR meta_live_avatar_frame_image;
    public static final InterfaceC21252217zR meta_send_button_text;
    public static final InterfaceC21252217zR meta_show_end_time;
    public static final InterfaceC21252217zR meta_show_status;
    public static final InterfaceC21252217zR meta_show_status_label;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_bg_image$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_group_show_user$_anonymous_() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Type meta_live_avatar_frame_image$_anonymous_$2() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_show_status_label$_anonymous_$0() {
        ShowStatusLabel__ProtoDecoder.Companion.getClass();
        return ShowStatusLabel__ProtoDecoder.META;
    }

    static {
        C21241217xf c21241217xf = new C21241217xf();
        Companion = c21241217xf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_end_time", 6, c0a2z, null);
        meta_show_end_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_show_cur_round_fan_ticket_count", 5, c0a2z, null);
        meta_group_show_cur_round_fan_ticket_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_show_user", 1, new C21247617yh("webcast.data.User"), new AObjectS46S0000000_43(83));
        meta_group_show_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_status_label", 10, new C21247617yh("webcast.data.ShowStatusLabel"), new AObjectS46S0000000_43(49));
        meta_show_status_label = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("identity_label", 7, c260330A2a, null);
        meta_identity_label = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_best_shower", 11, C260360A2d.LIZJ, null);
        meta_is_best_shower = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("bg_image", 9, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(52));
        meta_bg_image = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("send_button_text", 3, c260390A2g, null);
        meta_send_button_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("group_show_fan_ticket_count", 4, c0a2z, null);
        meta_group_show_fan_ticket_count = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_DESC, 2, c260390A2g, null);
        meta_description = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("live_avatar_frame_image", 8, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(55));
        meta_live_avatar_frame_image = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("show_status", 12, c260330A2a, null);
        meta_show_status = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk8, c21247917yk3, c21247917yk6, c21247917yk10, c21247917yk11, c21247917yk4, c21247917yk12, c21247917yk7, c21247917yk9, c21247917yk2};
        GroupShowUserItem__ProtoDecoder$Companion$META$1 groupShowUserItem__ProtoDecoder$Companion$META$1 = new GroupShowUserItem__ProtoDecoder$Companion$META$1(c21241217xf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GroupShowUserItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(C21241117xe.class, c21247617yh, arrayList, groupShowUserItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21241117xe decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21241217xf.LIZ(flexDataNode);
    }
}
