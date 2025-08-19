package com.bytedance.android.ec.yata.event.ability.uplink;

import X.C0E3E;
import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C0E6A;
import X.C0E6B;
import X.C358600Dux;
import X.C363190E5q;
import X.C363210E5s;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataUplinkPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.frontier.YataFrontierMessageDispatcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.ALambdaS47S0500000_7;

/* loaded from: classes53.dex */
public final class UplinkEventSubscribe extends AbsASyncHandleFunction {
    public final IYaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"query", "body"}));
    }

    public UplinkEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Dkj] */
    public final C363190E5q LIZLLL(YataUplinkPerfMonitor yataUplinkPerfMonitor, final C0E62 c0e62) {
        yataUplinkPerfMonitor.setOperatorType(c0e62.LJIIZILJ());
        AbsPerfMonitor.recodeStart$default(yataUplinkPerfMonitor, YataPerfNode.LJI, 0L, 2, null);
        C358600Dux c358600Dux = new C358600Dux(c0e62.LJIJI(), c0e62.LJIJ(), c0e62.LJIIZILJ());
        YataPerfNode yataPerfNode = YataPerfNode.LJII;
        AbsPerfMonitor.recodeStart$default(yataUplinkPerfMonitor, yataPerfNode, 0L, 2, null);
        C0E3E c0e3eLIZIZ = C363210E5s.LIZIZ(this.LIZ, c0e62);
        AbsPerfMonitor.recodeEnd$default(yataUplinkPerfMonitor, yataPerfNode, 0L, 2, null);
        return new C363190E5q(c358600Dux, c0e3eLIZIZ, this.LIZ.LJIILL.LIZ(), this.LIZ.LJ().LJFF().LIZ(new Object(c0e62) { // from class: X.0Dkj
            public final C0E62 LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("YataUpdateApiInfo:%s", this.LIZ);
            }

            {
                this.LIZ = c0e62;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C352260Dkj)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C352260Dkj) obj).LIZ}, new Object[]{this.LIZ});
            }
        }));
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        Object objCreateFailure;
        Object obj;
        YataUplinkPerfMonitor yataUplinkPerfMonitor = new YataUplinkPerfMonitor(c0e62.LJJ());
        yataUplinkPerfMonitor.updateEventInfo(c0e62);
        try {
            objCreateFailure = LIZLLL(yataUplinkPerfMonitor, c0e62);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.ev.abi.upl3.UplinkEventSubscribe", "oexeas", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj = null;
        } else {
            obj = objCreateFailure;
        }
        C363190E5q c363190E5q = (C363190E5q) obj;
        if (Result.m1873isSuccessimpl(objCreateFailure) && c363190E5q != null) {
            this.LIZ.LJ().LIZIZ().LJIILIIL(c363190E5q.LIZ);
            this.LIZ.LJIIJJI().LJFF().LIZJ("execute-event-uplink", new ALambdaS47S0500000_7(this, c363190E5q, yataUplinkPerfMonitor, c0e62, function1, 0));
            return;
        }
        YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
        C363660E7l c363660E7lLJ = C363640E7j.LJ();
        c363660E7lLJ.LIZ("compose_uplink_crash");
        C363340E6f.LIZ(c363660E7lLJ, c0e62);
        c363660E7lLJ.LJ(Result.m1869exceptionOrNullimpl(objCreateFailure));
        c363660E7lLJ.LJIIIZ = true;
        c363660E7lLJ.LJIIJ = "组装Uplink请求参数Crash";
        yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJ);
        LJ(function1, "组装Uplink请求参数Crash", Result.m1869exceptionOrNullimpl(objCreateFailure));
    }

    public final void LJ(Function1<? super C0E66, Unit> function1, String str, Throwable th) {
        YataFrontierMessageDispatcher yataFrontierMessageDispatcher;
        String strLJIILIIL;
        String strLJIIIIZZ;
        IYaTaInstance iYaTaInstance = this.LIZ;
        if (iYaTaInstance.LJIILL.LJ) {
            yataFrontierMessageDispatcher = YataFrontierMessageDispatcher.LIZLLL;
        } else {
            yataFrontierMessageDispatcher = null;
        }
        if (yataFrontierMessageDispatcher != null) {
            YataProtocol yataProtocolLIZIZ = iYaTaInstance.LJIJJ().LIZIZ();
            if (yataProtocolLIZIZ != null) {
                strLJIILIIL = yataProtocolLIZIZ.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            YataProtocol yataProtocolLIZIZ2 = this.LIZ.LJIJJ().LIZIZ();
            if (yataProtocolLIZIZ2 != null) {
                strLJIIIIZZ = yataProtocolLIZIZ2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            List listLIZLLL = YataFrontierMessageDispatcher.LIZLLL(strLJIILIIL, strLJIIIIZZ, false);
            if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                IYaTaInstance iYaTaInstance2 = this.LIZ;
                iYaTaInstance2.LIZJ(new YataStoreData(iYaTaInstance2, null, C0E6B.LIZIZ, YataStoreData.StoreType.MERGE, null, null, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_patch_when_uplink_failed"), new C0E6A(null, null, "biz_patch_when_uplink_failed", "patch"), new ALambdaS136S1200000_7(function1, str, th, 4), null, 560));
                return;
            }
        }
        function1.invoke(C0E67.LIZIZ(false, false, str, th, 51));
    }
}
