package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.jsbridge.methods.dto.Anchor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ak0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950810ak0 extends BaseStatefulMethod<C950820ak1, Object> {
    public WeakReference<Context> a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C950820ak1 c950820ak1, CallContext callContext) {
        boolean z;
        String json;
        C950820ak1 c950820ak12 = c950820ak1;
        if (!TextUtils.isEmpty(c950820ak12.LIZLLL) && c950820ak12.LIZLLL.equals("highlight")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            Context context = this.a.get();
            Intent intent = new Intent();
            intent.putExtra("video_id", c950820ak12.LIZ);
            intent.putExtra("video_url", c950820ak12.LIZIZ);
            intent.putExtra("video_thum_url", c950820ak12.LJ);
            intent.putExtra(MiPushMessage.KEY_TITLE, c950820ak12.LIZJ);
            intent.putExtra("type", "highlight");
            intent.putExtra("room_time", c950820ak12.LJI);
            intent.putExtra("room_id", c950820ak12.LJFF);
            intent.putExtra("start_time", c950820ak12.LJIIIZ);
            intent.putExtra("end_time", c950820ak12.LJIIJ);
            intent.putExtra("shoot_way", c950820ak12.LJII);
            intent.putExtra("fragment_id", c950820ak12.LJIIJJI);
            Anchor anchor = c950820ak12.LJIIL;
            if (anchor == null) {
                json = "{}";
            } else {
                json = GsonProtectorUtils.toJson(GsonHelper.get(), anchor);
            }
            intent.putExtra("shopping_extras", json);
            intent.putExtra("promotion_id", c950820ak12.LJIILIIL);
            iHostBusiness.startLightPublishActivity(context, intent, new C15BF() { // from class: X.0BUQ
                @Override // X.C15BF
                public final void response(int i, String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", i);
                        jSONObject.put("type", str);
                        jSONObject.put("status", str2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.PublishVideoMethod$1", "response", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).sendEventToAllJsBridges("H5_publishVideoStatusChange", jSONObject);
                }
            });
            return;
        }
        IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        Context context2 = this.a.get();
        Intent intent2 = new Intent();
        intent2.putExtra("live_id", c950820ak12.LJFF);
        intent2.putExtra("video_thum_url", c950820ak12.LJ);
        intent2.putExtra(MiPushMessage.KEY_TITLE, c950820ak12.LIZJ);
        intent2.putExtra("type", "live");
        intent2.putExtra("duration", c950820ak12.LJIIIIZZ);
        intent2.putExtra("shoot_way", c950820ak12.LJII);
        intent2.putExtra("fragment_id", c950820ak12.LJIIJJI);
        iHostBusiness2.startLivePublishActivity(context2, intent2, new InterfaceC950970akG() { // from class: X.0aiQ
            @Override // X.InterfaceC950970akG
            public final void LIZ(JSONObject jSONObject) {
                ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).sendEventToAllJsBridges("H5_publishVideoStatusChange", jSONObject);
            }
        });
    }
}
