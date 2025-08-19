package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.0HWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446500HWb implements C0HLI {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Pair<String, String> LIZLLL;
    public final Context LJ;
    public PassData LJFF;

    public final void LIZIZ() {
        if (this.LIZ && Utils.LJ) {
            boolean zLIZIZ = true;
            if (this.LJFF != null) {
                PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(this.LJ, PushOnlineSettings.class);
                int iLLIIII = pushOnlineSettings.LLIIII();
                String strLJIIIZ = pushOnlineSettings.LJIIIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("apiStrategy from  pushOnlineSettings is  ");
                sb.append(iLLIIII);
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                if (PushServiceManager.get().getPullExternalService().isUseNewApi(iLLIIII)) {
                    PassData passData = this.LJFF;
                    zLIZIZ = C446510HWc.LIZIZ(strLJIIIZ, passData.b, iLLIIII, null, passData.a);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("allowRequestOldApi is  ");
                sb2.append(zLIZIZ);
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
            }
            if (!this.LIZIZ && zLIZIZ) {
                long millis = TimeUnit.SECONDS.toMillis(new Random().nextInt(5));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestComposeData delayMillis=");
                sb3.append(millis);
                sb3.append("ms");
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb3));
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HWa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        C446500HWb c446500HWb = this.a;
                        synchronized (c446500HWb) {
                            long jLJFF = ToolUtils.LJFF();
                            C0HWX c0hwx = C443700HLh.LIZ;
                            long jLLLLLLL = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446500HWb.LJ).LLLLLLL();
                            long jLJIIIIZZ = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446500HWb.LJ).LJIIIIZZ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("requestComposeData: lastRequestTimeInMilliSecond=");
                            sb4.append(jLLLLLLL);
                            sb4.append(" minIntervalInSecond=");
                            sb4.append(jLJIIIIZZ);
                            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb4));
                            long j = jLJFF - jLLLLLLL;
                            long jAbs = Math.abs(j);
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            boolean z = false;
                            if (jAbs < timeUnit.toMillis(jLJIIIIZZ)) {
                                C0HWO.LIZIZ(c446500HWb.LJ, "failed", "request too frequent", true);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("requestComposeData is too frequent, interval =");
                                if (Math.abs(j) < timeUnit.toMillis(jLJIIIIZZ)) {
                                    z = true;
                                }
                                sb5.append(z);
                                sb5.append(", minIntervalInSecond=");
                                sb5.append(jLJIIIIZZ);
                                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb5));
                                return;
                            }
                            C0HTH.LIZ("BDAlliance", "doRequestCompose http request");
                            String strLIZ = C441170HBo.LIZ("/cloudpush/pull_compose_data/");
                            Map mapLIZLLL = Utils.LIZLLL(1, c446500HWb.LJ);
                            if (C0HZA.LIZ) {
                                mapLIZLLL.put("debug_mode", "true");
                            }
                            int iLLIIII2 = ((PushOnlineSettings) C0HTK.LIZ(c446500HWb.LJ, PushOnlineSettings.class)).LLIIII();
                            mapLIZLLL.put("api_strategy", String.valueOf(iLLIIII2));
                            if (ToolUtils.LJJIIZ(c446500HWb.LJ)) {
                                mapLIZLLL.put("process_doze_duration", String.valueOf(PushServiceManager.get().getIPushStatisticsExternalService().getValidDeviceDozeDuration(c446500HWb.LJ)));
                                mapLIZLLL.put("process_kill_duration", String.valueOf(PushServiceManager.get().getIPushStatisticsExternalService().getValidDeviceKillDuration(c446500HWb.LJ)));
                            }
                            String strLIZJ = ToolUtils.LIZJ(strLIZ, mapLIZLLL);
                            try {
                                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentRequest("get_compose", iLLIIII2, 0);
                                ((C446590HWk) c0hwx.LIZLLL()).LJFF.getClass();
                                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                                reqContext.addCommonParams = false;
                                String str2 = null;
                                String str3 = PushNetworkClient.getDefault().get(strLIZJ, ToolUtils.LIZ(ToolUtils.LIZ(null)), reqContext);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("doRequestComposeData response=");
                                sb6.append(str3);
                                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb6));
                                if (C0HZA.LIZ) {
                                    String strLIZJ2 = C0HGH.LIZJ(c446500HWb.LJ, "compose_data.json");
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("doRequestComposeData debugComposeData=");
                                    sb7.append(strLIZJ2);
                                    C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb7));
                                    if (!TextUtils.isEmpty(strLIZJ2)) {
                                        str3 = strLIZJ2;
                                    }
                                }
                                if (!StringUtils.isEmpty(str3)) {
                                    JSONObject jSONObject = new JSONObject(str3);
                                    if (jSONObject.optInt("code", -1) == 0) {
                                        int iOptInt = jSONObject.optInt("next_query_interval");
                                        String strOptString = jSONObject.optString("compose_data_sign", "");
                                        String strOptString2 = jSONObject.optString("compose_data", "");
                                        if (TextUtils.isEmpty(strOptString2)) {
                                            C0HWO.LIZIZ(c446500HWb.LJ, "failed", "response compose data empty", true);
                                            return;
                                        }
                                        Pair<String, String> pair = c446500HWb.LIZLLL;
                                        if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first) && !TextUtils.isEmpty((CharSequence) pair.second)) {
                                            str2 = (String) pair.first;
                                            str = (String) pair.second;
                                        } else {
                                            str = null;
                                        }
                                        if (C0HRF.LIZ(strOptString2, strOptString)) {
                                            C446510HWc.LIZ(c446500HWb.LJ, str2, str, strOptString2, true);
                                            C0HWO.LIZIZ(c446500HWb.LJ, "success", "success", true);
                                        } else {
                                            C0HWO.LIZIZ(c446500HWb.LJ, "failed", "verify sign failed", true);
                                        }
                                        long jLJFF2 = ToolUtils.LJFF();
                                        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446500HWb.LJ).LJJJJJ(jLJFF2);
                                        ((C0HWM) c0hwx.LJIIJJI()).LIZJ(c446500HWb.LJ).LLLIILIL(iOptInt);
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("requestComposeData: set lastRequestTimeInMilliSecond=");
                                        sb8.append(jLJFF2);
                                        sb8.append(" minIntervalInSecond=");
                                        sb8.append(iOptInt);
                                        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb8));
                                    } else {
                                        C0HWO.LIZIZ(c446500HWb.LJ, "failed", "response.data error", true);
                                    }
                                } else {
                                    C0HWO.LIZIZ(c446500HWb.LJ, "failed", "response is empty", true);
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.ComposeService", "doRequestComposeData", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HTH.LIZJ("BDAlliance", "doRequestComposeData error", th);
                                C0HWO.LIZIZ(c446500HWb.LJ, "failed", Log.getStackTraceString(th), true);
                            }
                        }
                    }
                }, millis);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("not request old pull_compose_data because mUseComposeData is ");
            sb4.append(this.LIZIZ);
            sb4.append(" and allowRequestOldApi is ");
            sb4.append(zLIZIZ);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb4));
        }
    }

    public C446500HWb(Context context) {
        this.LJ = context;
    }

    public final void LIZ(boolean z) {
        if (!this.LIZ) {
            this.LIZIZ = z;
            this.LIZ = true;
            LIZIZ();
        }
    }
}
