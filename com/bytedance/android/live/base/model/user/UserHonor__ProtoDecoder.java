package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384451IFs;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class UserHonor__ProtoDecoder implements IProtoDecoder<UserHonor> {
    public static final C2384451IFs Companion;
    public static final InterfaceC21248117ym<UserHonor> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_background_back;
    public static final InterfaceC21252217zR meta_buff_info;
    public static final InterfaceC21252217zR meta_diamond_icon;
    public static final InterfaceC21252217zR meta_grade_banner;
    public static final InterfaceC21252217zR meta_grade_describe;
    public static final InterfaceC21252217zR meta_grade_describe_shining;
    public static final InterfaceC21252217zR meta_grade_icon_list;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_im_icon;
    public static final InterfaceC21252217zR meta_im_icon_with_level;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_live_icon;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_new_im_icon_with_level;
    public static final InterfaceC21252217zR meta_new_live_icon;
    public static final InterfaceC21252217zR meta_next_diamond;
    public static final InterfaceC21252217zR meta_next_icon;
    public static final InterfaceC21252217zR meta_next_name;
    public static final InterfaceC21252217zR meta_next_privileges;
    public static final InterfaceC21252217zR meta_now_diamond;
    public static final InterfaceC21252217zR meta_pay_diamond_bak;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_screen_chat_type;
    public static final InterfaceC21252217zR meta_this_grade_max_diamond;
    public static final InterfaceC21252217zR meta_this_grade_min_diamond;
    public static final InterfaceC21252217zR meta_total_diamond_count;
    public static final InterfaceC21252217zR meta_upgrade_need_consume;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384451IFs c2384451IFs = new C2384451IFs();
        Companion = c2384451IFs;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 3, c260390A2g, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("next_name", 5, c260390A2g, null);
        meta_next_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(42));
        meta_icon = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("total_diamond_count", 1, c0a2z, null);
        meta_total_diamond_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("diamond_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(41));
        meta_diamond_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("grade_icon_list", 14, new C1607280rop(new C21247617yh("webcast.data.User.PayGrade.GradeIcon")), AFLambdaS301S0000000_5.get$arr$(356));
        meta_grade_icon_list = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("grade_banner", 1001, c260390A2g, null);
        meta_grade_banner = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("now_diamond", 9, c0a2z, null);
        meta_now_diamond = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("buff_info", 26, new C21247617yh("webcast.data.GradeBuffInfo"), AFLambdaS301S0000000_5.get$arr$(355));
        meta_buff_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("next_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(48));
        meta_next_icon = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("new_im_icon_with_level", 19, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(46));
        meta_new_im_icon_with_level = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("grade_describe_shining", 27, C260360A2d.LIZJ, null);
        meta_grade_describe_shining = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("im_icon", 16, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(43));
        meta_im_icon = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("this_grade_max_diamond", 11, c0a2z, null);
        meta_this_grade_max_diamond = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("next_diamond", 8, c0a2z, null);
        meta_next_diamond = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("score", 25, c0a2z, null);
        meta_score = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("new_live_icon", 20, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(47));
        meta_new_live_icon = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("next_privileges", 22, c260390A2g, null);
        meta_next_privileges = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("pay_diamond_bak", 12, c0a2z, null);
        meta_pay_diamond_bak = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("background", 23, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(39));
        meta_background = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("level", 6, c0a2z, null);
        meta_level = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("grade_describe", 13, c260390A2g, null);
        meta_grade_describe = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("this_grade_min_diamond", 10, c0a2z, null);
        meta_this_grade_min_diamond = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("background_back", 24, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(40));
        meta_background_back = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("screen_chat_type", 15, c0a2z, null);
        meta_screen_chat_type = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("im_icon_with_level", 17, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(44));
        meta_im_icon_with_level = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("live_icon", 18, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(45));
        meta_live_icon = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("upgrade_need_consume", 21, c0a2z, null);
        meta_upgrade_need_consume = c21247917yk28;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk23, c21247917yk3, c21247917yk9, c21247917yk14, c21247917yk8, c21247917yk5, c21247917yk10, c21247917yk6, c21247917yk16, c21247917yk19, c21247917yk18, c21247917yk2, c21247917yk17, c21247917yk26, c21247917yk24, c21247917yk21, c21247917yk28, c21247917yk11, c21247917yk12, c21247917yk25, c21247917yk13, c21247917yk27, c21247917yk20, c21247917yk, c21247917yk7, c21247917yk22, c21247917yk15};
        UserHonor__ProtoDecoder$Companion$META$1 userHonor__ProtoDecoder$Companion$META$1 = new UserHonor__ProtoDecoder$Companion$META$1(c2384451IFs);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.PayGrade");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 28);
        META = new C21247817yj(UserHonor.class, c21247617yh, arrayList, arrayList2, userHonor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserHonor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384451IFs.LIZ(flexDataNode);
    }
}
