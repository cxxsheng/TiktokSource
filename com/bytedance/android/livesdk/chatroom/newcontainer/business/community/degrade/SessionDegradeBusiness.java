package com.bytedance.android.livesdk.chatroom.newcontainer.business.community.degrade;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.InterfaceC272730Afk;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.List;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SessionDegradeBusiness extends C04Q7<LiveContext> {
    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) context.LIZ(InterfaceC272730Afk.class);
        if (containerLifecycle != null) {
            C04QA.LIZ(containerLifecycle, new ALambdaS837S0100000_6(interfaceC272730Afk, 189));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(interfaceC272730Afk, BuildConfig.VERSION_CODE));
            return null;
        }
        return null;
    }
}
