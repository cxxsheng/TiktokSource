package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310011FNk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, long j2, long j3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current_gecko_version", j);
        jSONObject.put("target_gecko_version", j2);
        jSONObject.put("refresh_type", i);
        jSONObject.put("trigger_version", j3);
        ApmAgent.monitorEvent("activity_tab_hot_reload", jSONObject, null, null);
    }

    public static void LIZIZ(final InterfaceC2310091FNs interfaceC2310091FNs, JSONObject jSONObject, String currentChannel, long j, boolean z, Long l) {
        long jLongValue;
        JSONObject jSONObject2;
        boolean z2;
        Intrinsics.checkNotNullParameter(currentChannel, "currentChannel");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("luckycat_gecko_root_dir", "5732db7721bbec6f51a3dde6714837a2", currentChannel);
            if (latestChannelVersion != null) {
                jLongValue = latestChannelVersion.longValue();
            } else {
                jLongValue = 0;
            }
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try2RefreshPage channel=");
        sb.append(currentChannel);
        sb.append(" current=");
        sb.append(j);
        sb.append(" new=");
        sb.append(jLongValue);
        campaignLogger.i("PageHotReloadManager", StringBuilderCache.release(sb));
        Object objOpt = null;
        if (jSONObject != null) {
            objOpt = jSONObject.opt(currentChannel);
        }
        if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
            long jOptLong = jSONObject2.optLong("p0");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("p0=");
            sb2.append(jOptLong);
            campaignLogger.i("PageHotReloadManager", StringBuilderCache.release(sb2));
            if (j <= jOptLong && jOptLong < jLongValue) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (z) {
                    campaignLogger.i("PageHotReloadManager", "refresh now");
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FNl
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC2310091FNs interfaceC2310091FNs2 = interfaceC2310091FNs;
                            if (interfaceC2310091FNs2 != null) {
                                interfaceC2310091FNs2.LJIILIIL(true);
                            }
                        }
                    });
                    LIZ(1, j, jLongValue, jOptLong);
                    return;
                } else {
                    campaignLogger.i("PageHotReloadManager", "refresh next time");
                    if (interfaceC2310091FNs != null) {
                        interfaceC2310091FNs.LJIIJ();
                    }
                    LIZ(2, j, jLongValue, jOptLong);
                    return;
                }
            }
            long jOptLong2 = jSONObject2.optLong("p1");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("p1=");
            sb3.append(jOptLong2);
            campaignLogger.i("PageHotReloadManager", StringBuilderCache.release(sb3));
            if (j <= jOptLong2 && jOptLong2 < jLongValue) {
                campaignLogger.i("PageHotReloadManager", "refresh next time");
                if (interfaceC2310091FNs != null) {
                    interfaceC2310091FNs.LJIIJ();
                }
                LIZ(3, j, jLongValue, jOptLong2);
                return;
            }
        } else {
            campaignLogger.i("PageHotReloadManager", "settings is null");
        }
        campaignLogger.i("PageHotReloadManager", "no need to refresh");
    }
}
