package com.bytedance.android.livesdk.chatroom.newcontainer.business.anchor;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C1772406q7;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AnchorRoomContainerBusiness extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ExternalFunctionInjectorService.Companion.getClass();
        C1772406q7.LIZLLL(false);
        AnchorMainPostOptUtils.clear();
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(221));
            C04QA.LJII(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(222));
            return null;
        }
        return null;
    }
}
