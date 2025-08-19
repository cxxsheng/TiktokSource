package Y;

import X.C1442730nXQ;
import X.C20867316eS;
import X.C20901916k2;
import X.C20926516o0;
import X.C20939316q4;
import X.C21223317um;
import X.InterfaceC20891316iK;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkStateMachineController;
import com.bytedance.android.live.revlink.impl.multianchor.service.RevLinkPreloadService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS3S0100200_43 implements Function1 {
    public final int $t;
    public long j1;
    public long j2;
    public Object l0;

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

    public static final Object invoke$0(AObjectS3S0100200_43 aObjectS3S0100200_43, Object obj) {
        long j = aObjectS3S0100200_43.j1;
        long j2 = aObjectS3S0100200_43.j2;
        RevLinkPreloadService revLinkPreloadService = (RevLinkPreloadService) aObjectS3S0100200_43.l0;
        Throwable th = (Throwable) obj;
        C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
        if (c20939316q4LJJIIJZLJL != null) {
            c20939316q4LJJIIJZLJL.LJJIIZ(7, j, C20867316eS.LIZ(j2), "revlink_preload", th);
        }
        revLinkPreloadService.LJIIL = false;
        C21223317um.LIZJ(4, "ttlive_anchor_link_users_v2", th.toString(), null);
        InterfaceC20891316iK interfaceC20891316iK = revLinkPreloadService.LJIIIZ;
        if (interfaceC20891316iK != null) {
            interfaceC20891316iK.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS3S0100200_43 aObjectS3S0100200_43, Object obj) throws JSONException {
        C20926516o0 c20926516o0K2;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS3S0100200_43.l0;
        long j = aObjectS3S0100200_43.j1;
        long j2 = aObjectS3S0100200_43.j2;
        InterfaceC20901816k1 interfaceC20901816k1 = pkStateMachineController.LIZ;
        if (interfaceC20901816k1 != null && (c20926516o0K2 = interfaceC20901816k1.K2()) != null) {
            c20926516o0K2.LIZLLL(pkStateMachineController.LIZJ.invoke().intValue(), j, C20867316eS.LIZ(j2), null);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS3S0100200_43 aObjectS3S0100200_43, Object obj) throws JSONException {
        C20926516o0 c20926516o0K2;
        PkStateMachineController pkStateMachineController = (PkStateMachineController) aObjectS3S0100200_43.l0;
        long j = aObjectS3S0100200_43.j1;
        long j2 = aObjectS3S0100200_43.j2;
        Throwable th = (Throwable) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = pkStateMachineController.LIZ;
        if (interfaceC20901816k1 != null && (c20926516o0K2 = interfaceC20901816k1.K2()) != null) {
            c20926516o0K2.LIZLLL(pkStateMachineController.LIZJ.invoke().intValue(), j, C20867316eS.LIZ(j2), th);
        }
        C1442730nXQ.LIZLLL(th);
        PkStateMachineController.LIZLLL(pkStateMachineController, PkBaseStateMachine.Source.PunishTimeUp, null, 0L, 62);
        return Unit.INSTANCE;
    }

    public AObjectS3S0100200_43(long j, long j2, Object obj, int i) {
        this.$t = i;
        this.j1 = j;
        this.j2 = j2;
        this.l0 = obj;
    }
}
