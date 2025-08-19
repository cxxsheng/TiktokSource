package com.bytedance.android.livesdk.chatroom.newcontainer.business.community.innerfeed;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C272640Afb;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.List;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SessionCheckLiveBusiness extends C04Q7<C272640Afb> {
    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomSessionTaskConst_live_room_check_live_data";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C272640Afb();
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, new ALambdaS531S0200000_6(context, this, 43));
            return null;
        }
        return null;
    }
}
