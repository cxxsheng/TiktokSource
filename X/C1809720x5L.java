package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.ipc.HostProcessHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809720x5L implements InterfaceC1809870x5a {
    public String LIZ;
    public Uri LIZIZ;

    @Override // X.InterfaceC1809870x5a
    public final boolean canHandle(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.LIZIZ = Uri.parse(str);
        try {
            str = URLDecoder.decode(str, "UTF-8");
            if (MiniGameUtils.isMicroAppSchema(str)) {
                this.LIZ = Uri.parse(O.C("start_page://", this.LIZIZ.getQueryParameter("start_page"))).getQueryParameter("ad_params");
            } else if (MiniGameUtils.isMicroGameSchema(str)) {
                String queryParameter = this.LIZIZ.getQueryParameter("query");
                if (!TextUtils.isEmpty(queryParameter)) {
                    String strOptString = new JSONObject(queryParameter).optString("ad_params");
                    this.LIZ = strOptString;
                    this.LIZ = URLDecoder.decode(strOptString, "UTF-8");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.add7", "decadp", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            MiniGameService.inst().getBaseLibDepend().catchException(new Exception(O.C(e.getMessage(), "schema is", str)));
        }
        return !TextUtils.isEmpty(this.LIZ);
    }

    @Override // X.InterfaceC1809870x5a
    public final boolean handleAppbrandDisablePage(Context context, String str) throws JSONException, NumberFormatException {
        long j;
        try {
            JSONObject jSONObject = new JSONObject(this.LIZ);
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("cid");
            String strOptString3 = jSONObject.optString("log_extra");
            String strOptString4 = jSONObject.optString("web_title");
            boolean zOptBoolean = jSONObject.optBoolean("is_half_page");
            String queryParameter = this.LIZIZ.getQueryParameter("from");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_extra", strOptString3);
            jSONObject2.put("is_ad_event", 1);
            try {
                j = Long.parseLong(strOptString2);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.add7", "happ4dis4pag", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j = 0;
            }
            if (zOptBoolean) {
                if (!TextUtils.isEmpty(strOptString)) {
                    LIZ(j, queryParameter, jSONObject2);
                }
                C0J9U.LIZIZ(new Runnable() { // from class: X.0x5M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).handleAppbrandDisablePage(this.a.LIZ);
                    }
                });
                return true;
            }
            if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString)) {
                LIZ(j, queryParameter, jSONObject2);
                String str2 = strOptString + "&launch_mode=standard";
                String str3 = C12XN.LIZ;
                if (context != null) {
                    MiniGameServiceProxy.inst().getService();
                    MiniGameService.inst().getRouterDepend().openAdWebUrl(context, C12XN.LIZ(context, str2), strOptString4);
                }
            }
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.bd.se.m.add7", "happ4dis4pag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e2.getMessage());
            sb.append("schema is");
            sb.append(str);
            MiniGameService.inst().getBaseLibDepend().catchException(new Exception(StringBuilderCache.release(sb)));
            return false;
        }
    }

    public final void LIZ(final long j, String str, final JSONObject jSONObject) {
        if (TextUtils.equals(str, "open_url")) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x5J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "open_url_microapp_h5", j, 0L, jSONObject);
                }
            });
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x5K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "micro_app_h5", j, 0L, jSONObject);
                }
            });
        }
    }
}
