package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.ss.android.ugc.aweme.minigame.merge.reenter.ReenterGameDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONArray;

/* renamed from: X.0JMC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMC implements C0JMF {
    public final /* synthetic */ C0JMH LIZ;
    public final /* synthetic */ BdpAppContext LIZIZ;
    public final /* synthetic */ Activity LIZJ;
    public final /* synthetic */ int LIZLLL;
    public final /* synthetic */ C0JMJ LJ;

    public C0JMC(C0JMJ c0jmj, C0JML c0jml, BdpAppContext bdpAppContext, Activity activity, int i) {
        this.LJ = c0jmj;
        this.LIZ = c0jml;
        this.LIZIZ = bdpAppContext;
        this.LIZJ = activity;
        this.LIZLLL = i;
    }

    public final void LIZ(final int i, final String str, final String str2, boolean z, boolean z2, final String str3) {
        final boolean z3;
        final boolean z4;
        if (!z) {
            ((C0JML) this.LIZ).LIZ(null, -1);
            return;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0JMJ c0jmj = this.LJ;
        BdpAppContext bdpAppContext = this.LIZIZ;
        c0jmj.getClass();
        AwemeService awemeService = (AwemeService) bdpAppContext.getService(AwemeService.class);
        if (awemeService == null || !awemeService.hasAwemeDepend()) {
            z3 = false;
        }
        if (z2 && !TextUtils.isEmpty(str3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z3) {
            if (!z4) {
                ((C0JML) this.LIZ).LIZ(null, -1);
                return;
            }
        } else {
            if (z4) {
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JMD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity = this.g.LIZJ;
                    if (activity != null && !activity.isFinishing()) {
                        C0JMC c0jmc = this.g;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ReenterGameDialog(c0jmc.LIZIZ, c0jmc.LIZJ, str, str2, z3, z4, str3, i, c0jmc.LIZLLL, c0jmc.LIZ));
                    }
                }
            });
        }
        final SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.LIZIZ.getService(SubscribeMsgService.class);
        if (subscribeMsgService == null) {
            BdpLogger.i("ReenterHelper", "subscribeMsgService is null");
        } else {
            BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0JC1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str3);
                    subscribeMsgService.initAuthShowInfo(jSONArray, null, null);
                }
            });
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JMD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity = this.g.LIZJ;
                if (activity != null && !activity.isFinishing()) {
                    C0JMC c0jmc = this.g;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ReenterGameDialog(c0jmc.LIZIZ, c0jmc.LIZJ, str, str2, z3, z4, str3, i, c0jmc.LIZLLL, c0jmc.LIZ));
                }
            }
        });
    }
}
