package X;

import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1935407bJ implements InterfaceC1644590sn0, C07VH {
    public final InterfaceC1936107bQ a;
    public final Map<RevToolbarConstants, InterfaceC1940407c7> b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final IAnimationScheduler LIZ() {
        IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
        DataCenter dataCenter = (DataCenter) this.a.LIZ().LIZJ(C1936007bP.LIZLLL);
        companion.getClass();
        return IAnimationScheduler.Companion.LIZ(dataCenter);
    }

    public C1935407bJ(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
        this.b = new LinkedHashMap();
    }

    @Override // X.InterfaceC1644590sn0
    public final void Tj0(RevToolbarConstants constants) {
        IAnimationScheduler iAnimationSchedulerLIZ;
        Intrinsics.checkNotNullParameter(constants, "constants");
        InterfaceC1940407c7 interfaceC1940407c7 = (InterfaceC1940407c7) ((LinkedHashMap) this.b).get(constants);
        if (interfaceC1940407c7 != null && (iAnimationSchedulerLIZ = LIZ()) != null) {
            iAnimationSchedulerLIZ.F11(interfaceC1940407c7);
        }
        this.b.remove(constants);
    }

    @Override // X.InterfaceC1644590sn0
    public final void de(RevToolbarConstants constants) {
        C1935007bF c1935007bF;
        IAnimationScheduler iAnimationSchedulerLIZ;
        Intrinsics.checkNotNullParameter(constants, "constants");
        if (C1932807at.LIZ[constants.ordinal()] == 1 && (c1935007bF = C1935007bF.LIZIZ) != null && (iAnimationSchedulerLIZ = LIZ()) != null) {
            iAnimationSchedulerLIZ.Fk0(c1935007bF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.07bE, X.07c7, java.lang.Object] */
    @Override // X.InterfaceC1644590sn0
    public final void xr(final RevToolbarConstants constants, final Function1 scheduler) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        ?? r4 = new InterfaceC1940407c7() { // from class: X.07bE
            public final /* synthetic */ boolean LIZLLL = false;

            @Override // X.InterfaceC1940407c7
            public final boolean LIZJ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1940407c7
            public final ToolbarButton LIZIZ() {
                ToolbarButton toolbarButton;
                C1935407bJ c1935407bJ = this;
                RevToolbarConstants revToolbarConstants = constants;
                c1935407bJ.getClass();
                Intrinsics.checkNotNullParameter(revToolbarConstants, "<this>");
                if (C1932807at.LIZ[revToolbarConstants.ordinal()] == 1) {
                    toolbarButton = ToolbarButton.GIFT;
                } else {
                    toolbarButton = null;
                }
                Intrinsics.checkNotNull(toolbarButton);
                return toolbarButton;
            }

            @Override // X.InterfaceC1940407c7
            public final AbstractC1938307bm getInfo() {
                C1935007bF c1935007bF;
                C1935407bJ c1935407bJ = this;
                RevToolbarConstants revToolbarConstants = constants;
                c1935407bJ.getClass();
                Intrinsics.checkNotNullParameter(revToolbarConstants, "<this>");
                if (C1932807at.LIZ[revToolbarConstants.ordinal()] == 1) {
                    c1935007bF = C1935007bF.LIZIZ;
                } else {
                    c1935007bF = null;
                }
                Intrinsics.checkNotNull(c1935007bF);
                return c1935007bF;
            }

            @Override // X.InterfaceC1940407c7
            public final boolean LIZ(long j) {
                return scheduler.invoke(Long.valueOf(j)).booleanValue();
            }
        };
        this.b.put(constants, r4);
        IAnimationScheduler iAnimationSchedulerLIZ = LIZ();
        if (iAnimationSchedulerLIZ != 0) {
            iAnimationSchedulerLIZ.Yj(r4);
            return;
        }
        IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
        DataCenter dataCenter = (DataCenter) this.a.LIZ().LIZJ(C1936007bP.LIZLLL);
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3((C1934907bE) r4, 840);
        companion.getClass();
        IAnimationScheduler.Companion.LIZLLL(dataCenter, aLambdaS887S0100000_3);
    }
}
