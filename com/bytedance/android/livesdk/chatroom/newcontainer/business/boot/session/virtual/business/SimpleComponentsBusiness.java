package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business;

import X.C04Q7;
import X.C04QA;
import X.C04TA;
import X.C04TB;
import X.C0BC0;
import X.C0H23;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271520Adn;
import X.C272300Af3;
import X.C272570AfU;
import X.C272580AfV;
import X.C272600AfX;
import X.C272630Afa;
import X.C273060AgH;
import X.InterfaceC273690AhI;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SimpleComponentsBusiness extends C04Q7<C273060AgH> {
    public C0H23 b;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C273060AgH();
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.LIZJ(InterfaceC273690AhI.class, new C272580AfV());
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C0H23(context.LJIIJJI);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C271520Adn());
        arrayList.add(new C272300Af3());
        arrayList.add(new C272600AfX());
        arrayList.add(new C04TB(context.LJIILLIIL));
        arrayList.add(new C272570AfU());
        arrayList.add(new C272630Afa(this.b));
        arrayList.add(new C04TA());
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, new ALambdaS280S0300000_6(this, (SimpleComponentsBusiness) context, (C1161304Zk) arrayList, (List<C0BC0<C1161304Zk, ?>>) 2));
        }
        return arrayList;
    }
}
