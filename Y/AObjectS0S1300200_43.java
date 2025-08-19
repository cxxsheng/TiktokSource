package Y;

import X.C1442730nXQ;
import X.C1635610sYW;
import X.C20867316eS;
import X.C20899316jc;
import X.C20902916kC;
import X.C20912516lk;
import X.C20912616ll;
import X.C20918216mf;
import X.C20926516o0;
import X.C20926716o2;
import X.C21223317um;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20928816oN;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS0S1300200_43 implements Function1 {
    public final int $t;
    public long j4;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1300200_43 aObjectS0S1300200_43, Object obj) throws JSONException {
        InterfaceC20908616l7 interfaceC20908616l7Q;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1300200_43.l1;
        InterfaceC20928816oN interfaceC20928816oN = (InterfaceC20928816oN) aObjectS0S1300200_43.l2;
        C20926716o2 c20926716o2 = (C20926716o2) aObjectS0S1300200_43.l3;
        long j = aObjectS0S1300200_43.j4;
        long j2 = aObjectS0S1300200_43.j5;
        String str = aObjectS0S1300200_43.s0;
        InterfaceC20901816k1 interfaceC20901816k1 = pkAnchorLauncher.LJFF;
        if (interfaceC20901816k1 != null && (interfaceC20908616l7Q = interfaceC20901816k1.Q()) != null) {
            interfaceC20908616l7Q.OF(true);
        }
        if (interfaceC20928816oN != null) {
            interfaceC20928816oN.LIZ(c20926716o2);
        }
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LJ("linkmic/battle/open/", PkAnchorLauncher.LJIILJJIL(c20926716o2), C20867316eS.LIZ(j));
        }
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJFF(j2, str, c20926716o2, C20867316eS.LIZ(j), pkAnchorLauncher.LIZ.invoke().intValue(), null);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1300200_43 aObjectS0S1300200_43, Object obj) throws JSONException {
        InterfaceC20928816oN interfaceC20928816oN = (InterfaceC20928816oN) aObjectS0S1300200_43.l1;
        C20926716o2 c20926716o2 = (C20926716o2) aObjectS0S1300200_43.l2;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1300200_43.l3;
        long j = aObjectS0S1300200_43.j4;
        long j2 = aObjectS0S1300200_43.j5;
        String str = aObjectS0S1300200_43.s0;
        Throwable th = (Throwable) obj;
        if (interfaceC20928816oN != null) {
            interfaceC20928816oN.LIZIZ(c20926716o2, th);
        }
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LIZJ("linkmic/battle/open/", PkAnchorLauncher.LJIILJJIL(c20926716o2), th, C20867316eS.LIZ(j));
        }
        C1635610sYW.LIZ(th);
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJFF(j2, str, c20926716o2, C20867316eS.LIZ(j), pkAnchorLauncher.LIZ.invoke().intValue(), th);
        }
        C1442730nXQ.LIZLLL(th);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S1300200_43 aObjectS0S1300200_43, Object obj) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20902916kC c20902916kCN;
        ApiException apiException;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS0S1300200_43.l1;
        long j = aObjectS0S1300200_43.j4;
        PkBaseStateMachine.Source source = (PkBaseStateMachine.Source) aObjectS0S1300200_43.l2;
        String str = aObjectS0S1300200_43.s0;
        Function1 function1 = (Function1) aObjectS0S1300200_43.l3;
        long j2 = aObjectS0S1300200_43.j5;
        Throwable th = (Throwable) obj;
        C20912616ll c20912616llLJFF = pkStateMachineController.LJFF();
        if (c20912616llLJFF != null) {
            c20912616llLJFF.LJIILJJIL(pkStateMachineController.LIZJ.invoke().intValue(), j, null, source.toString(), str, th);
        }
        if (function1 != null) {
            function1.invoke(Long.valueOf(j2));
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "_retry", false, 2, (Object) null) || (interfaceC20901816k1 = pkStateMachineController.LIZ) == null || (c20902916kCN = interfaceC20901816k1.n()) == null || !c20902916kCN.LIZ() || ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null && apiException.getErrorCode() == 31001)) {
            Intrinsics.checkNotNull(th);
            C21223317um.LIZJ(4, "ttlive_PkStateMachine", "getBattleState failure", null);
            pkStateMachineController.LJIILL.LIZ(new C20918216mf(new C20912516lk(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, 32767), source, false));
            C1442730nXQ.LIZLLL(th);
            return Unit.INSTANCE;
        }
        PkStateMachineController.LIZLLL(pkStateMachineController, source, "finish_pk_retry", 0L, 60);
        return Unit.INSTANCE;
    }

    public AObjectS0S1300200_43(PkStateMachineController pkStateMachineController, long j, PkBaseStateMachine.Source source, String str, Function1 function1, long j2, int i) {
        this.$t = i;
        this.l1 = pkStateMachineController;
        this.j4 = j;
        this.l2 = source;
        this.s0 = str;
        this.l3 = function1;
        this.j5 = j2;
    }

    public AObjectS0S1300200_43(long j, long j2, InterfaceC20928816oN interfaceC20928816oN, C20926716o2 c20926716o2, PkAnchorLauncher pkAnchorLauncher, String str, int i) {
        this.$t = i;
        if (i != 0) {
            this.l1 = interfaceC20928816oN;
            this.l2 = c20926716o2;
            this.l3 = pkAnchorLauncher;
            this.j4 = j;
            this.j5 = j2;
            this.s0 = str;
            return;
        }
        this.l1 = pkAnchorLauncher;
        this.l2 = interfaceC20928816oN;
        this.l3 = c20926716o2;
        this.j4 = j;
        this.j5 = j2;
        this.s0 = str;
    }
}
