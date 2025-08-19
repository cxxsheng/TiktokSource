package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.ipc.HostProcessHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809660x5F implements InterfaceC1809870x5a {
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.liv158", "canh", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            MiniGameService.inst().getBaseLibDepend().catchException(new Exception(O.C(e.getMessage(), "schema is", str)));
        }
        if (!this.LIZIZ.getBooleanQueryParameter("from_live", false)) {
            return false;
        }
        if (MiniGameUtils.isAppBrandSchema(str)) {
            this.LIZ = this.LIZIZ.getQueryParameter("ad_params");
        }
        return !TextUtils.isEmpty(this.LIZ);
    }

    @Override // X.InterfaceC1809870x5a
    public final boolean handleAppbrandDisablePage(Context context, String str) throws JSONException, NumberFormatException {
        try {
            JSONObject jSONObject = new JSONObject(this.LIZ);
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("cid");
            String strOptString3 = jSONObject.optString("log_extra");
            boolean zOptBoolean = jSONObject.optBoolean("is_half_page");
            String queryParameter = this.LIZIZ.getQueryParameter("from");
            final JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_extra", strOptString3);
            jSONObject2.put("is_ad_event", 1);
            final long j = Long.parseLong(strOptString2);
            if (!zOptBoolean) {
                return true;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                if (TextUtils.equals(queryParameter, "open_url")) {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x5H
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "open_url_microapp_h5", j, 0L, jSONObject2);
                        }
                    });
                } else {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0x5I
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((MainHostIpcProvider) HostProcessHelper.getProvider(MainHostIpcProvider.class)).onV1AdEvent("umeng", "embeded_ad", "micro_app_h5", j, 0L, jSONObject2);
                        }
                    });
                }
            }
            C0J9U.LIZIZ(new Runnable() { // from class: X.0x5G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).handleAppbrandDisablePage(this.a.LIZ);
                }
            });
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.m.liv158", "happ4dis4pag", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e.getMessage());
            sb.append("schema is");
            sb.append(str);
            MiniGameService.inst().getBaseLibDepend().catchException(new Exception(StringBuilderCache.release(sb)));
            return false;
        }
    }
}
