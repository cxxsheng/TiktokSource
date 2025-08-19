package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qPM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553050qPM {
    public InterfaceC1547780qGr LIZ;
    public Activity LIZIZ;
    public Bundle LIZJ;

    public final InterfaceC1550590qLO LIZ(InterfaceC1547780qGr interfaceC1547780qGr, Context context, Bundle bundle) {
        String string;
        KeyEvent.Callback callbackLJFF;
        InterfaceC1550590qLO interfaceC1550590qLO;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = null;
        if (bundle == null || (string = bundle.getString("qpon_landing_bg_url")) == null) {
            return null;
        }
        this.LIZ = interfaceC1547780qGr;
        C1553090qPQ c1553090qPQ = new C1553090qPQ(context);
        c1553090qPQ.LIZIZ = bundle.getString("bundle_web_url");
        c1553090qPQ.LIZJ = bundle;
        c1553090qPQ.LJ = new C1554480qRf(new C1554000qQt(bundle.getStringArrayList("gecko_channel"), bundle.getStringArrayList("second_page_gecko_channel"), bundle.getString("lynx_scheme")), bundle.getString("bundle_app_data"), 4);
        c1553090qPQ.LJIIJ = C305420BrN.LIZ;
        c1553090qPQ.LJIIJJI = new C08MJ() { // from class: X.0qPL
            @Override // X.C08MJ
            public final void onClick(int i) {
                C1553050qPM c1553050qPM;
                Bundle bundle2;
                if (i != 3) {
                    if (i == 6 && (bundle2 = (c1553050qPM = this.LIZ).LIZJ) != null) {
                        long j = bundle2.getLong("ad_id", 0L);
                        if (j > 0) {
                            C1033090csi.LIZ.LIZ().LIZLLL(c1553050qPM.LIZIZ, String.valueOf(j));
                            return;
                        }
                        return;
                    }
                    return;
                }
                InterfaceC1547780qGr interfaceC1547780qGr2 = this.LIZ.LIZ;
                if (interfaceC1547780qGr2 == null) {
                    return;
                }
                interfaceC1547780qGr2.LIZ();
            }
        };
        c1553090qPQ.LJIIL = bundle.getFloat("qpon_landing_head_height", 0.18f);
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            callbackLJFF = iAdContainerServiceLIZIZ.LJFF(c1553090qPQ);
        } else {
            callbackLJFF = null;
        }
        if (!(callbackLJFF instanceof InterfaceC1550590qLO) || (interfaceC1550590qLO = (InterfaceC1550590qLO) callbackLJFF) == null) {
            return null;
        }
        interfaceC1550590qLO.LIZ(c1553090qPQ);
        if (interfaceC1547780qGr != null) {
            interfaceC1547780qGr.LIZJ(interfaceC1550590qLO);
        }
        if (!(context instanceof AbsBulletContainerActivity)) {
            try {
                String queryParameter = Uri.parse(string).getQueryParameter("should_full_screen");
                if (queryParameter != null) {
                    if (Integer.parseInt(queryParameter) == 1) {
                        bundle.putBoolean("bundle_nav_bar_status_padding", false);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.vie3.pro35.qpo", "enimm3mod1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        this.LIZIZ = activity;
        this.LIZJ = bundle;
        return interfaceC1550590qLO;
    }
}
