package X;

import com.bytedance.android.livesdk.performance.biz.LiveMessageWithPerf;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1117104Ik extends AbstractC1132304Og<LiveContext> {
    public final LiveMessageWithPerf b = new LiveMessageWithPerf();
    public final C944350aZa c = new C944350aZa();

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJIILIIL(C1116204Ib context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DataCenter dataCenter = context.LJIIZILJ;
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C944350aZa c944350aZa = this.c;
        c944350aZa.getClass();
        if (C944350aZa.LIZLLL.LIZIZ()) {
            c944350aZa.LIZ.clear();
            c944350aZa.LIZJ = false;
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib context, C04JK c04jk) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.LIZ(C04IU.LIZLLL(context));
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c.LIZ(C04IU.LIZLLL(context));
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, new ALambdaS833S0100000_2(this, 92));
        }
    }
}
