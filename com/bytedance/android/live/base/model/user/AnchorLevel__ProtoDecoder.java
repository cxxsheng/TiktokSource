package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384411IFo;
import X.C2384421IFp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AnchorLevel__ProtoDecoder implements IProtoDecoder<C2384411IFo> {
    public static final C2384421IFp Companion;
    public static final InterfaceC21248117ym<C2384411IFo> META;
    public static final InterfaceC21252217zR meta_experience;
    public static final InterfaceC21252217zR meta_highest_experience_this_level;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_lowest_experience_this_level;
    public static final InterfaceC21252217zR meta_profile_dialog_bg;
    public static final InterfaceC21252217zR meta_profile_dialog_bg_back;
    public static final InterfaceC21252217zR meta_small_icon;
    public static final InterfaceC21252217zR meta_stage_level;
    public static final InterfaceC21252217zR meta_task_decrease_experience;
    public static final InterfaceC21252217zR meta_task_end_time;
    public static final InterfaceC21252217zR meta_task_start_experience;
    public static final InterfaceC21252217zR meta_task_start_time;
    public static final InterfaceC21252217zR meta_task_target_experience;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384421IFp c2384421IFp = new C2384421IFp();
        Companion = c2384421IFp;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("task_start_time", 6, c0a2z, null);
        meta_task_start_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("task_decrease_experience", 7, c0a2z, null);
        meta_task_decrease_experience = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("task_end_time", 9, c0a2z, null);
        meta_task_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("task_target_experience", 8, c0a2z, null);
        meta_task_target_experience = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("small_icon", 13, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(23));
        meta_small_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("profile_dialog_bg", 10, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(21));
        meta_profile_dialog_bg = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("lowest_experience_this_level", 3, c0a2z, null);
        meta_lowest_experience_this_level = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("task_start_experience", 5, c0a2z, null);
        meta_task_start_experience = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("level", 1, c0a2z, null);
        meta_level = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("experience", 2, c0a2z, null);
        meta_experience = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("stage_level", 12, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(24));
        meta_stage_level = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("highest_experience_this_level", 4, c0a2z, null);
        meta_highest_experience_this_level = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("profile_dialog_bg_back", 11, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(22));
        meta_profile_dialog_bg_back = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk9, c21247917yk8, c21247917yk10, c21247917yk, c21247917yk12, c21247917yk13, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk11, c21247917yk7};
        AnchorLevel__ProtoDecoder$Companion$META$1 anchorLevel__ProtoDecoder$Companion$META$1 = new AnchorLevel__ProtoDecoder$Companion$META$1(c2384421IFp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.AnchorLevel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(C2384411IFo.class, c21247617yh, arrayList, anchorLevel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2384411IFo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384421IFp.LIZ(flexDataNode);
    }
}
