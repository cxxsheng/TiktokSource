package com.bytedance.android.livesdk.chatroom.newcontainer.business.player.session;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class SessionPlayerBusiness extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.ArrayList] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LJII(containerLifecycle, new ALambdaS833S0100000_2(objectRef, (Ref.ObjectRef<List<C0BC0<C1161304Zk, ?>>>) 94));
            C04QA.LIZLLL(containerLifecycle, AFLambdaS298S0000000_2.get$arr$(55));
        }
        return (List) objectRef.element;
    }
}
