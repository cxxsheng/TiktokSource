package Y;

import X.C0H29;
import X.C447970Hai;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mobsec.matrix.a;
import com.bytedance.mobsec.metasec.core.c;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import ms.bd.c.a1;
import ms.bd.c.e;
import ms.bd.c.r1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ARunnableS36S1200000_10 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException, InterruptedException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS36S1200000_10 aRunnableS36S1200000_10) {
        C0H29 c0h29 = (C0H29) aRunnableS36S1200000_10.l1;
        String str = aRunnableS36S1200000_10.s0;
        JSONObject jSONObject = (JSONObject) aRunnableS36S1200000_10.l2;
        LiveCore.Builder.ILogMonitor iLogMonitor = c0h29.b;
        if (iLogMonitor != null) {
            iLogMonitor.onLogMonitor(str, jSONObject);
        }
    }

    public static final void run$0(ARunnableS36S1200000_10 aRunnableS36S1200000_10) throws InterruptedException {
        Context context = (Context) aRunnableS36S1200000_10.l1;
        c cVar = (c) aRunnableS36S1200000_10.l2;
        String str = aRunnableS36S1200000_10.s0;
        a1.a(context);
        r1.a(context).b();
        e.f();
        while (cVar.LJIILL != null) {
            String str2 = cVar.LIZJ;
            if (str2 != null && !str2.isEmpty()) {
                return;
            }
            String strLIZ = cVar.LJIILL.LIZ();
            if (strLIZ != null && !strLIZ.isEmpty()) {
                Object objA = a.a(67108866, 0, 0L, str, null);
                if (objA != null) {
                    String str3 = cVar.LIZJ;
                    if (str3 != null && !str3.isEmpty()) {
                        return;
                    }
                    synchronized (cVar) {
                        cVar.LJIILLIIL = strLIZ;
                        cVar.LJIIZILJ = 1;
                    }
                    a.a(33554446, 0, ((Long) objA).longValue(), strLIZ, 0);
                    return;
                }
            } else {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static final void run$1(ARunnableS36S1200000_10 aRunnableS36S1200000_10) throws JSONException {
        C447970Hai c447970Hai = (C447970Hai) aRunnableS36S1200000_10.l1;
        String str = aRunnableS36S1200000_10.s0;
        Intent intent = (Intent) aRunnableS36S1200000_10.l2;
        c447970Hai.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String strOptString = jSONObject2.optString("rid64", "0");
            int intExtra = intent.getIntExtra("message_from", 0);
            try {
                jSONObject.put("client_time", String.valueOf(System.currentTimeMillis() / 1000));
                jSONObject.put("rid", jSONObject2.optString("id", ""));
                jSONObject.put("click_position", "notify");
                jSONObject.put("group_id", jSONObject2.optString("group_id_str", ""));
                jSONObject.put("rid64", Long.parseLong(strOptString));
                jSONObject.put("sender", intExtra);
                String dataString = intent.getDataString();
                if (!TextUtils.isEmpty(dataString)) {
                    jSONObject.put("o_url", dataString);
                    Uri data = intent.getData();
                    if (!data.isOpaque()) {
                        jSONObject.put("gd_label", data.getQueryParameter("gd_label"));
                    }
                }
                jSONObject.put("push_show_type", jSONObject2.optInt("push_show_type", 0));
                jSONObject.put("ttpush_sec_target_uid", jSONObject2.optString("ttpush_sec_target_uid"));
                jSONObject.put("ttpush_event_extra", jSONObject2.optString("ttpush_event_extra", ""));
                jSONObject.put("local_sec_uid", AccountProxyService.userService().getCurSecUserId());
                jSONObject.put("route_stage", "deeplink");
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.PushClickCallback", "lambda$callbackPushClick$0", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report exception");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(4, "PushClickTrack", StringBuilderCache.release(sb));
                String strLIZJ = ToolUtils.LIZJ("https://ib.snssdk.com/cloudpush/callback/client_click/", C447970Hai.LIZIZ());
                byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
                NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                reqContext.addCommonParams = false;
                HashMap map = new HashMap();
                map.put("Content-Type", "application/json");
                JSONObject jSONObject3 = new JSONObject(PushNetworkClient.getDefault().post(strLIZJ, bytes, ToolUtils.LIZ(map), reqContext));
                int iOptInt = jSONObject3.optInt("code");
                String strOptString2 = jSONObject3.optString(MiPushCommandMessage.KEY_REASON);
                String strOptString3 = jSONObject3.optString("err_msg");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("finished callback ,code:");
                sb2.append(iOptInt);
                sb2.append(" reason:");
                sb2.append(strOptString2);
                sb2.append(" errMsg:");
                sb2.append(strOptString3);
                CrashlyticsWrapper.log(4, "PushClickTrack", StringBuilderCache.release(sb2));
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            String strLIZJ2 = ToolUtils.LIZJ("https://ib.snssdk.com/cloudpush/callback/client_click/", C447970Hai.LIZIZ());
            byte[] bytes2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
            NetworkClient.ReqContext reqContext2 = new NetworkClient.ReqContext();
            reqContext2.addCommonParams = false;
            HashMap map2 = new HashMap();
            map2.put("Content-Type", "application/json");
            JSONObject jSONObject32 = new JSONObject(PushNetworkClient.getDefault().post(strLIZJ2, bytes2, ToolUtils.LIZ(map2), reqContext2));
            int iOptInt2 = jSONObject32.optInt("code");
            String strOptString22 = jSONObject32.optString(MiPushCommandMessage.KEY_REASON);
            String strOptString32 = jSONObject32.optString("err_msg");
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("finished callback ,code:");
            sb22.append(iOptInt2);
            sb22.append(" reason:");
            sb22.append(strOptString22);
            sb22.append(" errMsg:");
            sb22.append(strOptString32);
            CrashlyticsWrapper.log(4, "PushClickTrack", StringBuilderCache.release(sb22));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.PushClickCallback", "lambda$callbackPushClick$0", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error when callback  :");
            sb3.append(Log.getStackTraceString(th));
            CrashlyticsWrapper.log(6, "PushClickTrack", StringBuilderCache.release(sb3));
        }
    }

    public ARunnableS36S1200000_10(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
