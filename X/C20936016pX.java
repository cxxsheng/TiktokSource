package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.log.LogCommonInstance;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20936016pX {
    public final List<Object> LIZ = new ArrayList();

    public final void LIZ(Function1<? super InterfaceC1593060rRt, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        final C1588170rK0 c1588170rK0D0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).d0();
        builder.invoke(new InterfaceC1593060rRt(c1588170rK0D0) { // from class: X.1J6E
            public final C1J6F LIZ;

            @Override // X.InterfaceC1593060rRt
            public final void LIZ(String str) {
                this.LIZ.LIZ(str);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LIZIZ(String str) {
                this.LIZ.LIZIZ(str);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LIZJ(long j) {
                this.LIZ.LIZJ(j);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJI(int i) {
                this.LIZ.LJI(i);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJII(String str) {
                this.LIZ.LJII(str);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJIIIIZZ(int i) {
                this.LIZ.LJIIIIZZ(i);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJIIIZ(boolean z) {
                this.LIZ.LJIIIZ(z);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJIIJ(long j) {
                this.LIZ.LJIIJ(j);
            }

            @Override // X.InterfaceC1593060rRt
            public final void LJIIJJI(String str) {
                this.LIZ.LJIIJJI(str);
            }

            {
                Intrinsics.checkNotNullParameter(c1588170rK0D0, "linkCrossRoomLog");
                this.LIZ = c1588170rK0D0;
            }
        });
        ((ArrayList) this.LIZ).add(c1588170rK0D0.LIZ);
    }

    public final void LIZIZ(LogCommon log) {
        Intrinsics.checkNotNullParameter(log, "log");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20878216gD.class);
        if (objLJFF != null) {
            Class<?> clsLLZZLLIL = ((InterfaceC20878216gD) objLJFF).LLZZLLIL(log);
            if (clsLLZZLLIL == null) {
                return;
            }
            ((ArrayList) this.LIZ).add(clsLLZZLLIL);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ILogService");
    }

    public final void LIZJ(LogCommonInstance log) {
        Intrinsics.checkNotNullParameter(log, "log");
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20878216gD.class);
        if (objLJFF != null) {
            Object objZ1 = ((InterfaceC20878216gD) objLJFF).z1(log);
            if (objZ1 == null) {
                return;
            }
            ((ArrayList) this.LIZ).add(objZ1);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ILogService");
    }

    public final void LIZLLL(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (instance instanceof InterfaceC20935916pW) {
            ((ArrayList) this.LIZ).add(((InterfaceC20935916pW) instance).getInstance());
        } else if (instance instanceof InterfaceC21057517Lu) {
            ((ArrayList) this.LIZ).add(((InterfaceC21057517Lu) instance).getInstance());
        } else {
            if (instance instanceof C1J6F) {
                ((ArrayList) this.LIZ).add(((C1J6F) instance).getInstance());
                return;
            }
            ((ArrayList) this.LIZ).add(instance);
        }
    }
}
