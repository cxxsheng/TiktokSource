package com.bytedance.android.livesdk.chatroom.newcontainer.business.preview;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import java.util.List;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveEndSessionBackToPreviewBusiness extends C04Q7<LiveContext> {
    public boolean b;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LIZLLL(C1161304Zk context, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerScrollLifecycle != null) {
            C04QA.LJFF(containerScrollLifecycle, new ALambdaS527S0200000_2(c1128804Mx, this, 23));
            return null;
        }
        return null;
    }
}
