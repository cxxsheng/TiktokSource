package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C953660aob;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActivityBadges_GradientColor__ProtoDecoder implements IProtoDecoder<ActivityBadges.GradientColor> {
    public static final C953660aob Companion;
    public static final InterfaceC21248117ym<ActivityBadges.GradientColor> META;
    public static final InterfaceC21252217zR meta_from;
    public static final InterfaceC21252217zR meta_to;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953660aob c953660aob = new C953660aob();
        Companion = c953660aob;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from", 1, c260390A2g, null);
        meta_from = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to", 2, c260390A2g, null);
        meta_to = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ActivityBadges_GradientColor__ProtoDecoder$Companion$META$1 activityBadges_GradientColor__ProtoDecoder$Companion$META$1 = new ActivityBadges_GradientColor__ProtoDecoder$Companion$META$1(c953660aob);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ActivityBadges.GradientColor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ActivityBadges.GradientColor.class, c21247617yh, arrayList, activityBadges_GradientColor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityBadges.GradientColor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953660aob.LIZ(flexDataNode);
    }
}
