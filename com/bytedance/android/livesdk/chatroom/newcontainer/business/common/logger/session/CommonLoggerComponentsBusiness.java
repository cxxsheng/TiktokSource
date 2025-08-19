package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.session;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommonLoggerComponentsBusiness extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).put("event_page", "live_detail");
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS833S0100000_2(context, 90));
            C04QA.LIZ(containerLifecycle, new ALambdaS833S0100000_2(arrayList, (List<C0BC0<C1161304Zk, ?>>) 91));
            C04QA.LIZLLL(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(224));
        }
        return arrayList;
    }
}
