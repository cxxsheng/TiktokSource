package X;

import Y.ACListenerS554S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426810n7k extends BaseStatefulMethod<C1426820n7l, Object> {
    public InterfaceC1426560n7L a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1426810n7k() {
        BrowserServiceImpl.Companion.getClass();
        this.a = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ().LIZ.LIZJ.get();
    }

    public final void LJIIIIZZ(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("action_type", Integer.valueOf(i));
            this.a.sendEventToAllJsBridges("H5_commercialComponentAlertAction", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.tra46", "senjse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1426820n7l c1426820n7l, CallContext callContext) {
        C1426820n7l c1426820n7l2 = c1426820n7l;
        RxBus.LIZJ().LIZ(new C1426830n7m(c1426820n7l2.LIZ));
        if (c1426820n7l2.LIZ == 4) {
            LiveDialog.Builder builder = new LiveDialog.Builder(callContext.getContext(), 4);
            builder.LJI(R.string.__res_0x7f11b073);
            builder.LJFF(R.string.__res_0x7f11a7c3);
            builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11ad75), new ACListenerS554S0100000_30(this, 42));
            builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11b10f), new ACListenerS554S0100000_30(this, 43));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
        }
    }
}
