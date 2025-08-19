package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JPX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JPX extends AbstractC496070JQs {
    public long LJFF;
    public String LJI;
    public String LJII;

    @Override // X.AbstractC496000JQl
    public final String LJ() {
        return "showToast";
    }

    @Override // X.AbstractC496000JQl
    public final String LIZ() {
        try {
            JSONObject jSONObject = new JSONObject(this.LIZIZ);
            this.LJFF = jSONObject.optLong("duration", 1500L);
            this.LJI = jSONObject.optString(MiPushMessage.KEY_TITLE);
            this.LJII = jSONObject.optString("icon");
            if (this.LJFF <= 0) {
                this.LJFF = 1500L;
            }
            if (TextUtils.isEmpty(this.LJI)) {
                LIZJ("title Can't be empty ");
                return "";
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0JPY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.LIZ.getCurrentActivity() != null || HostAppInfoUtil.getHostApplication() != null) {
                        C0JPX c0jpx = this.a;
                        ((BasicUiService) c0jpx.LIZ.getService(BasicUiService.class)).showToast(c0jpx.LJI, c0jpx.LJFF, c0jpx.LJII);
                    }
                    C0JPX c0jpx2 = this.a;
                    c0jpx2.invokeHandler(c0jpx2.LJII());
                }
            });
            return "";
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.web1.sy.sho57", "act1", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("WebEventHandler", e);
            invokeHandler(LJI(e));
            return "";
        }
    }

    public C0JPX(InterfaceC495850JPw interfaceC495850JPw, String str, int i) {
        super(interfaceC495850JPw, str, i);
    }
}
