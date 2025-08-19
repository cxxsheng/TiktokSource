package X;

import Y.AObjectS133S0300000_31;
import Y.AObjectS168S0100000_31;
import Y.AObjectS86S0200000_31;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568580qoP extends AbstractC1568480qoF {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "subscribe_app_ad";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, final JSONObject params, final InterfaceC1565110qio iReturn) {
        IJsAppDownloadManager iJsAppDownloadManager;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null && c1567810qnA.LJII != null) {
            if (c1567810qnA != null && (iJsAppDownloadManager = c1567810qnA.LJII) != null) {
                iJsAppDownloadManager.subscribe(LIZLLL(), params);
                iReturn.onSuccess(new JSONObject());
                return;
            } else {
                iReturn.onFailed(0, "jsdownload manager missing");
                return;
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0qoQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IJsAppDownloadManager iJsAppDownloadManager2;
                Context contextLIZJ;
                Fragment fragmentLIZLLL;
                FragmentActivity activity;
                final C1568580qoP c1568580qoP = this.a;
                C1567810qnA c1567810qnA2 = c1568580qoP.LIZ;
                if (c1567810qnA2 != null && (contextLIZJ = c1567810qnA2.LIZJ()) != null) {
                    C1567810qnA c1567810qnA3 = c1568580qoP.LIZ;
                    IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
                    if (c1567810qnA3 != null) {
                        IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
                        if (impl != null) {
                            iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(contextLIZJ, new JsDownloadListener() { // from class: X.0qoR
                                @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
                                public final void sendJsMsg(String str, JSONObject jSONObject) {
                                    ILokiBus iLokiBusLJFF;
                                    C1567810qnA c1567810qnA4 = c1568580qoP.LIZ;
                                    if (c1567810qnA4 != null && (iLokiBusLJFF = c1567810qnA4.LJFF()) != null) {
                                        Intrinsics.checkNotNull(str);
                                        iLokiBusLJFF.LJ(str, jSONObject);
                                    }
                                }
                            });
                        }
                        c1567810qnA3.LJII = iJsAppDownloadManagerCreateBridgeDownloadHandler;
                    }
                    C1567810qnA c1567810qnA4 = c1568580qoP.LIZ;
                    if (c1567810qnA4 != null && (fragmentLIZLLL = c1567810qnA4.LIZLLL()) != null && fragmentLIZLLL.getActivity() != null && (activity = fragmentLIZLLL.getActivity()) != null && activity.getApplication() != null) {
                        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(fragmentLIZLLL, 6);
                        AObjectS86S0200000_31 aObjectS86S0200000_31 = new AObjectS86S0200000_31(fragmentLIZLLL, c1568580qoP, 4);
                        AObjectS168S0100000_31 aObjectS168S0100000_31 = new AObjectS168S0100000_31(c1568580qoP, 84);
                        AObjectS133S0300000_31 aObjectS133S0300000_31 = new AObjectS133S0300000_31(c1673740tY1LIZ, aObjectS86S0200000_31, aObjectS168S0100000_31, 1);
                        if (c1673740tY1LIZ != null) {
                            C1673830tYA<C929260aBF> c1673830tYA = c1673740tY1LIZ.g;
                            if (c1673830tYA != null) {
                                c1673830tYA.observe(fragmentLIZLLL, aObjectS86S0200000_31, false);
                            }
                            C1673830tYA<Boolean> c1673830tYA2 = c1673740tY1LIZ.h;
                            if (c1673830tYA2 != null) {
                                c1673830tYA2.observe(fragmentLIZLLL, aObjectS168S0100000_31, false);
                            }
                            C1673830tYA<Boolean> c1673830tYA3 = c1673740tY1LIZ.d;
                            if (c1673830tYA3 != null) {
                                c1673830tYA3.observe(fragmentLIZLLL, aObjectS133S0300000_31, false);
                            }
                        }
                    }
                }
                C1568580qoP c1568580qoP2 = this.a;
                C1567810qnA c1567810qnA5 = c1568580qoP2.LIZ;
                if (c1567810qnA5 != null && (iJsAppDownloadManager2 = c1567810qnA5.LJII) != null) {
                    JSONObject jSONObject = params;
                    InterfaceC1565110qio interfaceC1565110qio = iReturn;
                    iJsAppDownloadManager2.subscribe(c1568580qoP2.LIZLLL(), jSONObject);
                    interfaceC1565110qio.onSuccess(new JSONObject());
                }
            }
        });
    }
}
