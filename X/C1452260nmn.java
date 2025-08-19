package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.scope.BroadcastInteractionScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452260nmn extends ViewModel implements C063G {
    public final C1454000npb a;

    @Override // X.C063G
    public final void start() {
        C1454000npb c1454000npb = this.a;
        if (c1454000npb != null) {
            C1454220npx.LIZ(c1454000npb.c, "InteractionScope", "");
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C1454000npb c1454000npb = this.a;
        if (c1454000npb != null) {
            C1454220npx.LIZIZ(c1454000npb.c, "InteractionScope", "");
        }
    }

    @Override // X.C063G
    public final <T> T L41(Class<T> clazz) {
        BroadcastInteractionScope broadcastInteractionScope;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C1454000npb c1454000npb = this.a;
        if (c1454000npb != null && (broadcastInteractionScope = c1454000npb.c) != null) {
            ScopeManager.LIZ.getClass();
            return (T) ScopeManager.LJFF(broadcastInteractionScope, clazz);
        }
        return null;
    }

    public C1452260nmn(long j, DataCenter dataCenter) {
        Object objCreateFailure;
        InterfaceC1452270nmo interfaceC1452270nmoLIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionScope-code = ");
        sb.append(j);
        ALogger.i("LiveBroadcastSession", StringBuilderCache.release(sb));
        try {
            ScopeManager scopeManager = ScopeManager.LIZ;
            BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
            scopeManager.getClass();
            InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
            if (interfaceC1450020njB != null && (interfaceC1452270nmoLIZ = interfaceC1450020njB.LIZ(j)) != null) {
                this.a = new C1454000npb(interfaceC1452270nmoLIZ.LIZ(), dataCenter);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.sco.BroadcastInteractionScopeManager", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            this.a = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create BroadcastInteractionScopeManager Error ");
            sb2.append(thM1869exceptionOrNullimpl);
            ALogger.e("LiveBroadcastSession", StringBuilderCache.release(sb2));
        }
    }
}
