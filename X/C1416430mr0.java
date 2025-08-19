package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.base.DoLiveCertResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416430mr0 extends AbstractC1411980mjp<C1416440mr1, DoLiveCertResultModel> {
    public final String a = "OpenLiveFaceCert";
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.b.clear();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1416440mr1 params = (C1416440mr1) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        if (context2 instanceof Activity) {
            C1416450mr2 c1416450mr2 = new C1416450mr2();
            c1416450mr2.LIZ = context2;
            Boolean boolLIZJ = params.LIZJ();
            if (boolLIZJ != null) {
                c1416450mr2.LIZLLL = boolLIZJ.booleanValue();
            }
            String strLJ = params.LJ();
            if (strLJ != null) {
                c1416450mr2.LIZJ.put("identity_code", strLJ);
            }
            String strLJFF = params.LJFF();
            if (strLJFF != null) {
                c1416450mr2.LIZJ.put("identity_name", strLJFF);
            }
            String strLJI = params.LJI();
            if (strLJI != null) {
                c1416450mr2.LIZ(Scene.SCENE_SERVICE, strLJI);
            }
            String strLIZLLL = params.LIZLLL();
            if (strLIZLLL != null) {
                c1416450mr2.LIZ("flow", strLIZLLL);
            }
            String strLJII = params.LJII();
            if (strLJII != null) {
                c1416450mr2.LIZ("ticket", strLJII);
            }
            String strLIZ = params.LIZ();
            if (strLIZ != null) {
                c1416450mr2.LIZ("cert_app_id", strLIZ);
            }
            JSONObject jSONObjectLIZIZ = params.LIZIZ();
            if (jSONObjectLIZIZ != null) {
                c1416450mr2.LJ = jSONObjectLIZIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("， flow = ");
            sb.append(params.LIZLLL());
            sb.append(", scene = ");
            sb.append(params.LJI());
            sb.append("， face_Only = ");
            sb.append(params.LIZJ());
            ALogger.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
            c1416450mr2.LIZIZ = new InterfaceC1416530mrA() { // from class: X.0msK
                @Override // X.InterfaceC1416530mrA
                public final void LIZ(C1417240msJ c1417240msJ) {
                    C1416430mr0 c1416430mr0 = this.LIZ;
                    DoLiveCertResultModel doLiveCertResultModel = new DoLiveCertResultModel();
                    doLiveCertResultModel.LIZJ(DoLiveCertResultModel.Code.Success);
                    doLiveCertResultModel.LJII("");
                    doLiveCertResultModel.LIZLLL(Integer.valueOf(c1417240msJ.LIZIZ));
                    doLiveCertResultModel.LJ(c1417240msJ.LIZJ);
                    doLiveCertResultModel.LJIIIIZZ(c1417240msJ.LIZLLL);
                    doLiveCertResultModel.LJFF(c1417240msJ.LJ);
                    C1417220msH c1417220msH = c1417240msJ.LIZ;
                    if (c1417220msH != null) {
                        doLiveCertResultModel.LIZIZ(Integer.valueOf(c1417220msH.LIZ));
                        doLiveCertResultModel.LJI(Integer.valueOf(c1417220msH.LIZIZ));
                        doLiveCertResultModel.LIZ(Integer.valueOf(c1417220msH.LIZJ));
                    }
                    c1416430mr0.finishWithResult(doLiveCertResultModel);
                }
            };
            C1416480mr5.LIZ(3).LIZ(c1416450mr2);
            return;
        }
        finishWithFailure(new Throwable("context is not Activity instance."));
    }
}
