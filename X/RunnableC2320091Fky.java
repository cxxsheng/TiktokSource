package X;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Fky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2320091Fky implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final C2320111Fl0 b;

    @Override // java.lang.Runnable
    public final synchronized void run() {
        if (this.a && C2320111Fl0.LJ().LJIIIIZZ) {
            return;
        }
        if (System.currentTimeMillis() - this.b.LIZIZ < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return;
        }
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) C2319901Fkf.LIZJ.LJII().getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                    for (int i = 0; i < 2; i++) {
                        try {
                            String strLIZ = C2320121Fl1.LIZ(C2320121Fl1.LIZJ());
                            byte[] bytes = strLIZ.getBytes();
                            if (bytes != null) {
                                String strLJFF = C2319901Fkf.LIZJ.LJFF(bytes);
                                if (TextUtils.isEmpty(strLJFF)) {
                                    MiraLogger.LIZIZ("mira/morpheus", "Request plugin failed! response is empty!", null);
                                } else {
                                    JSONObject jSONObject = new JSONObject(strLJFF);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("request: ");
                                    sb.append(new String(strLIZ));
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("response: ");
                                    sb2.append(jSONObject);
                                    C596402Ed.LIZ("pluginSettingRequest", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                                    JSONObject jSONObjectOptJSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optJSONObject("config");
                                    if (jSONObjectOptJSONObject != null) {
                                        C2320111Fl0 c2320111Fl0 = this.b;
                                        c2320111Fl0.getClass();
                                        c2320111Fl0.LJIIIIZZ(jSONObjectOptJSONObject.optLong("auto_request_interval", 1800L));
                                    }
                                    JSONArray jSONArrayOptJSONArray = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optJSONArray("plugin");
                                    JSONArray jSONArrayOptJSONArray2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optJSONArray("pre_download_plugin");
                                    if (jSONArrayOptJSONArray != null) {
                                        this.b.LIZIZ = System.currentTimeMillis();
                                        this.b.LJFF(jSONArrayOptJSONArray, jSONArrayOptJSONArray2);
                                        this.b.getClass();
                                    }
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.ht.FetchPluginsTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            MiraLogger.LIZIZ("mira/morpheus", "Request plugin config failed!!!", e);
                        }
                    }
                    this.a = false;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.morpheus.mir.uti.net4", "isNetworkOn", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public RunnableC2320091Fky(C2320111Fl0 c2320111Fl0) {
        this.b = c2320111Fl0;
    }

    public RunnableC2320091Fky(C2320111Fl0 c2320111Fl0, int i) {
        this.a = true;
        this.b = c2320111Fl0;
    }
}
