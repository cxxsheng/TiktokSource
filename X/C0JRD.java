package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.WebViewManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* renamed from: X.0JRD, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JRD extends AbstractC496070JQs {
    public final void LJIIIZ(String str) {
        AppBrandLogger.d("tmg_BasePickerEventHandler", "timePicker onCancel");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, LIZIZ(str, "cancel"));
            ((WebViewManager) this.LIZ.getService(WebViewManager.class)).invokeHandler(this.LJ.getWebViewId(), this.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.web1.sy.bas204", "makcan1ms", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_BasePickerEventHandler", e.getStackTrace());
        }
    }

    public C0JRD(InterfaceC495850JPw interfaceC495850JPw, String str, int i) {
        super(interfaceC495850JPw, str, i);
    }
}
