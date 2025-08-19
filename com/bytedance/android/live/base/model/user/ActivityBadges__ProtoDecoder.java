package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C953650aoa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ActivityBadges__ProtoDecoder implements IProtoDecoder<ActivityBadges> {
    public static final C953650aoa Companion;
    public static final InterfaceC21248117ym<ActivityBadges> META;
    public static final InterfaceC21252217zR meta_badges;
    public static final InterfaceC21252217zR meta_open_url;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C953650aoa c953650aoa = new C953650aoa();
        Companion = c953650aoa;
        C21247917yk c21247917yk = new C21247917yk("badges", 1, new C1607280rop(new C21247617yh("webcast.api.user.ActivityBadges.Badge")), AFLambdaS320S0000000_22.get$arr$(BalanceExecutionNormalLow.ID));
        meta_badges = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_url", 2, C260390A2g.LIZJ, null);
        meta_open_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ActivityBadges__ProtoDecoder$Companion$META$1 activityBadges__ProtoDecoder$Companion$META$1 = new ActivityBadges__ProtoDecoder$Companion$META$1(c953650aoa);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ActivityBadges");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ActivityBadges.class, c21247617yh, arrayList, activityBadges__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ActivityBadges decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C953650aoa.LIZ(flexDataNode);
    }
}
