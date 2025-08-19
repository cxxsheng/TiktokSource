package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11lF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19635411lF<R> {
    public static final /* synthetic */ int LJII = 0;
    public final C19632911kq LIZ;
    public AbstractC19636211lN LIZIZ;
    public Disposable LIZJ;
    public InterfaceC19635711lI<R> LIZLLL;
    public InterfaceC19636111lM<R> LJ;
    public R LJFF;
    public Throwable LJI;

    public abstract Disposable LIZLLL();

    public final void LJ() {
        Object objCreateFailure;
        try {
            InterfaceC19636111lM<R> interfaceC19636111lM = this.LJ;
            objCreateFailure = null;
            if (interfaceC19636111lM != null) {
                interfaceC19636111lM.LJFF(this.LIZ, this.LJFF);
                this.LIZIZ = C19636811lT.LIZ;
                this.LJFF = null;
                this.LJI = null;
                this.LJ = null;
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.GameDetailNetRequest", "sendResponseSuccess2Out", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZIZ(thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public AbstractC19635411lF(C19632911kq mRequestBean) {
        Intrinsics.checkNotNullParameter(mRequestBean, "mRequestBean");
        this.LIZ = mRequestBean;
        this.LIZIZ = C19636811lT.LIZ;
    }

    public static void LIZIZ(String str) throws JSONException {
        C19552811Vb.LJI("dygame_tech_type_net_res_error", new String[0], MapsKt__MapsKt.mutableMapOf(TuplesKt.to("message", String.valueOf(str)), TuplesKt.to("page", "promote_detail")));
        IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", "promote_detail");
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("message", String.valueOf(str));
        hostMonitorService.monitorEvent("dygame_tech_type_net_res_error", jSONObject, jSONObject2, jSONObject3);
    }

    public final void LIZ(InterfaceC19636111lM<R> listener) {
        InterfaceC19635711lI<R> interfaceC19635711lI;
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbstractC19636211lN abstractC19636211lN = this.LIZIZ;
        C19636911lU c19636911lU = C19636911lU.LIZ;
        if (Intrinsics.areEqual(abstractC19636211lN, c19636911lU)) {
            this.LJ = listener;
            return;
        }
        if (Intrinsics.areEqual(this.LIZIZ, C19637011lV.LIZ)) {
            this.LJ = listener;
            LJ();
        } else {
            if ((!Intrinsics.areEqual(this.LIZIZ, C19636811lT.LIZ) && !Intrinsics.areEqual(this.LIZIZ, C19636711lS.LIZ)) || (interfaceC19635711lI = this.LIZLLL) == null) {
                return;
            }
            this.LJ = listener;
            Intrinsics.checkNotNull(interfaceC19635711lI);
            this.LIZIZ = c19636911lU;
            this.LIZLLL = interfaceC19635711lI;
            interfaceC19635711lI.LIZJ(this.LIZ);
            this.LIZJ = LIZLLL();
        }
    }

    public final void LIZJ(Throwable th) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(th, "th");
        if (!Intrinsics.areEqual(this.LIZIZ, C19636611lR.LIZ)) {
            this.LIZIZ = C19636711lS.LIZ;
            this.LJI = th;
            InterfaceC19635711lI<R> interfaceC19635711lI = this.LIZLLL;
            if (interfaceC19635711lI != null) {
                interfaceC19635711lI.LIZIZ(this.LIZ, th);
            }
            try {
                InterfaceC19636111lM<R> interfaceC19636111lM = this.LJ;
                objCreateFailure = null;
                if (interfaceC19636111lM != null) {
                    interfaceC19636111lM.LIZIZ(this.LIZ, this.LJI);
                    this.LIZIZ = C19636811lT.LIZ;
                    this.LJFF = null;
                    this.LJI = null;
                    this.LJ = null;
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam2.pag.roo.GameDetailNetRequest", "sendResponseFailure2Out", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LIZIZ(thM1869exceptionOrNullimpl.getMessage());
            }
        }
    }
}
