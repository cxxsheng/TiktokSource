package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business;

import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271470Adi;
import X.C271890AeO;
import X.C272320Af5;
import X.InterfaceC272660Afd;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VirtualContainerInitBusiness extends SessionContainerContextInitBusiness {
    public final boolean b;

    public VirtualContainerInitBusiness(boolean z) {
        this.b = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness, X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.LJIILLIIL = this.b;
        C271890AeO c271890AeO = (C271890AeO) this.a;
        C271470Adi c271470Adi = new C271470Adi(c271890AeO, context);
        if (c271890AeO != null) {
            c271890AeO.LJJIIJZLJL = c271470Adi;
        }
        context.LIZJ(InterfaceC272660Afd.class, new C272320Af5());
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.SessionContainerContextInitBusiness, X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LIZJ(containerLifecycle, new ALambdaS531S0200000_6((List) arrayList, (List<C0BC0<C1161304Zk, ?>>) this, (VirtualContainerInitBusiness) 38));
            C04QA.LIZ(containerLifecycle, new ALambdaS280S0300000_6(this, (VirtualContainerInitBusiness) context, (C1161304Zk) arrayList, (List<C0BC0<C1161304Zk, ?>>) 3));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS531S0200000_6((List) arrayList, (List<C0BC0<C1161304Zk, ?>>) context, (C1161304Zk) 39));
        }
        return arrayList;
    }
}
