package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C1607280rop;
import X.C1IG1;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AdventureStageInfo__ProtoDecoder implements IProtoDecoder<AdventureStageInfo> {
    public static final C1IG1 Companion;
    public static final InterfaceC21248117ym<AdventureStageInfo> META;
    public static final InterfaceC21252217zR meta_button_status;
    public static final InterfaceC21252217zR meta_paired_user_avatar_bg;
    public static final InterfaceC21252217zR meta_process_bar_bubble_header_image;
    public static final InterfaceC21252217zR meta_process_bar_bubble_image;
    public static final InterfaceC21252217zR meta_process_bar_dot_image;
    public static final InterfaceC21252217zR meta_process_bar_header_image;
    public static final InterfaceC21252217zR meta_process_bar_image;
    public static final InterfaceC21252217zR meta_process_bar_track_image;
    public static final InterfaceC21252217zR meta_stage_background;
    public static final InterfaceC21252217zR meta_stage_call_duration;
    public static final InterfaceC21252217zR meta_stage_call_duration_list;
    public static final InterfaceC21252217zR meta_stage_id;
    public static final InterfaceC21252217zR meta_stage_lower_limit_score;
    public static final InterfaceC21252217zR meta_stage_lower_limit_score_list;
    public static final InterfaceC21252217zR meta_stage_name;
    public static final InterfaceC21252217zR meta_stage_type;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C1IG1 c1ig1 = new C1IG1();
        Companion = c1ig1;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("stage_id", 1, c0a2z, null);
        meta_stage_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stage_name", 2, C260390A2g.LIZJ, null);
        meta_stage_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("stage_lower_limit_score", 5, c0a2z, null);
        meta_stage_lower_limit_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("stage_lower_limit_score_list", 6, new C1607280rop(c0a2z), null);
        meta_stage_lower_limit_score_list = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("button_status", 7, c260330A2a, null);
        meta_button_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("stage_call_duration", 8, c0a2z, null);
        meta_stage_call_duration = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("stage_call_duration_list", 9, new C1607280rop(c0a2z), null);
        meta_stage_call_duration_list = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("stage_type", 10, c260330A2a, null);
        meta_stage_type = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("process_bar_track_image", 11, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(118));
        meta_process_bar_track_image = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("process_bar_image", 12, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(117));
        meta_process_bar_image = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("process_bar_dot_image", 13, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(115));
        meta_process_bar_dot_image = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("process_bar_header_image", 14, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(116));
        meta_process_bar_header_image = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("process_bar_bubble_image", 15, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(114));
        meta_process_bar_bubble_image = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("process_bar_bubble_header_image", 16, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(113));
        meta_process_bar_bubble_header_image = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("stage_background", 3, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(119));
        meta_stage_background = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("paired_user_avatar_bg", 17, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(112));
        meta_paired_user_avatar_bg = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk16, c21247917yk8, c21247917yk, c21247917yk12, c21247917yk3, c21247917yk14, c21247917yk7, c21247917yk15, c21247917yk5, c21247917yk10, c21247917yk2, c21247917yk6, c21247917yk13, c21247917yk4, c21247917yk9};
        AdventureStageInfo__ProtoDecoder$Companion$META$1 adventureStageInfo__ProtoDecoder$Companion$META$1 = new AdventureStageInfo__ProtoDecoder$Companion$META$1(c1ig1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventureStageInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(AdventureStageInfo.class, c21247617yh, arrayList, arrayList2, adventureStageInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureStageInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IG1.LIZ(flexDataNode);
    }
}
