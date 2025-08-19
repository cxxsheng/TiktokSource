package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C953640aoZ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActivityBadges_NewProfileBadge__ProtoDecoder implements IProtoDecoder<ActivityBadges.NewProfileBadge> {
    public static final C953640aoZ Companion;
    public static final InterfaceC21248117ym<ActivityBadges.NewProfileBadge> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_bg_icon;
    public static final InterfaceC21252217zR meta_expire_date;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_reward_date;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953640aoZ c953640aoZ = new C953640aoZ();
        Companion = c953640aoZ;
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(159));
        meta_image = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("reward_date", 2, c260390A2g, null);
        meta_reward_date = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("expire_date", 3, c260390A2g, null);
        meta_expire_date = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 5, c260390A2g, null);
        meta_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bg_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(158));
        meta_bg_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("bg_color", 6, new C21247617yh("webcast.api.user.ActivityBadges.GradientColor"), AFLambdaS320S0000000_22.get$arr$(157));
        meta_bg_color = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2};
        ActivityBadges_NewProfileBadge__ProtoDecoder$Companion$META$1 activityBadges_NewProfileBadge__ProtoDecoder$Companion$META$1 = new ActivityBadges_NewProfileBadge__ProtoDecoder$Companion$META$1(c953640aoZ);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ActivityBadges.Badge");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ActivityBadges.NewProfileBadge.class, c21247617yh, arrayList, activityBadges_NewProfileBadge__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityBadges.NewProfileBadge decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953640aoZ.LIZ(flexDataNode);
    }
}
