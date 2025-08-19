package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;

/* renamed from: X.0qPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553060qPN {
    public final C1569680qqB LIZ;
    public InterfaceC1550590qLO LIZIZ;
    public Activity LIZJ;
    public Bundle LIZLLL;
    public Runnable LJ;

    public C1553060qPN(C1569680qqB c1569680qqB) {
        this.LIZ = c1569680qqB;
    }

    public final void LIZ(Context context, ViewGroup viewGroup, Bundle bundle) {
        KeyEvent.Callback callbackLJFF;
        InterfaceC1550590qLO interfaceC1550590qLO;
        View view;
        String string = bundle.getString("qpon_landing_bg_url");
        if (string == null) {
            return;
        }
        C1553090qPQ c1553090qPQ = new C1553090qPQ(context);
        c1553090qPQ.LIZIZ = bundle.getString("bundle_web_url");
        c1553090qPQ.LIZJ = bundle;
        c1553090qPQ.LJ = new C1554480qRf(new C1554000qQt(bundle.getStringArrayList("gecko_channel"), bundle.getStringArrayList("second_page_gecko_channel"), bundle.getString("lynx_scheme")), bundle.getString("bundle_app_data"), 4);
        c1553090qPQ.LJIIJ = C305420BrN.LIZ;
        c1553090qPQ.LJIIJJI = new C08MJ() { // from class: X.0qPO
            @Override // X.C08MJ
            public final void onClick(int i) {
                C1553060qPN c1553060qPN;
                Bundle bundle2;
                IAdContainerService iAdContainerServiceLIZIZ;
                InterfaceC1553080qPP depend;
                if (i != 3) {
                    if (i == 6 && (bundle2 = (c1553060qPN = this.LIZ).LIZLLL) != null) {
                        long j = bundle2.getLong("ad_id", 0L);
                        if (j > 0 && (iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ()) != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
                            depend.LIZLLL(c1553060qPN.LIZJ, String.valueOf(j));
                            return;
                        }
                        return;
                    }
                    return;
                }
                Runnable runnable = this.LIZ.LJ;
                if (runnable == null) {
                    return;
                }
                runnable.run();
            }
        };
        c1553090qPQ.LJIIL = bundle.getFloat("qpon_landing_head_height", 0.18f);
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        Activity activity = null;
        if (iAdContainerServiceLIZIZ != null) {
            callbackLJFF = iAdContainerServiceLIZIZ.LJFF(c1553090qPQ);
        } else {
            callbackLJFF = null;
        }
        if ((callbackLJFF instanceof InterfaceC1550590qLO) && (interfaceC1550590qLO = (InterfaceC1550590qLO) callbackLJFF) != null) {
            this.LIZIZ = interfaceC1550590qLO;
            interfaceC1550590qLO.LIZ(c1553090qPQ);
            InterfaceC1550590qLO interfaceC1550590qLO2 = this.LIZIZ;
            if (interfaceC1550590qLO2 != null && (view = interfaceC1550590qLO2.getView()) != null) {
                view.setId(R.id.v9c);
                SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.ad.container.bottomsheet.QponPopUpViewDelegate.initQponPopUpView()");
                viewGroup.addView(view);
            }
            if (!(context instanceof RifleContainerActivity)) {
                try {
                    String queryParameter = Uri.parse(string).getQueryParameter("should_full_screen");
                    if (queryParameter != null) {
                        if (Integer.parseInt(queryParameter) == 1) {
                            bundle.putBoolean("bundle_nav_bar_status_padding", false);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.qpo", "enimm3mod1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            this.LIZJ = activity;
            this.LIZLLL = bundle;
        }
    }
}
