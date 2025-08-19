package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalFrequencySettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC447740HaL extends BaseJson implements Runnable {
    public CallbackRunnable _d_p;
    public final Context a;
    public final InterfaceC447380HZl b;
    public final boolean c;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        long j;
        long j2;
        LocalFrequencySettings localFrequencySettings = (LocalFrequencySettings) C0HTK.LIZ(this.a, LocalFrequencySettings.class);
        int iLIZLLL = ToolUtils.LIZLLL(this.a);
        Map<String, String> mapLIZIZ = ((C0HZ3) this.b).LIZIZ();
        if (this.c) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        mapLIZIZ.put("notice", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iLIZLLL);
        sb.append("");
        mapLIZIZ.put("system_notify_status", StringBuilderCache.release(sb));
        String strLIZJ = ToolUtils.LIZJ(C441060HBd.LIZ("/service/1/app_notice_status/"), mapLIZIZ);
        try {
            JSONArray jSONArrayLIZJ = C447860HaX.LIZ.LIZJ(this.a);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("out_app_channel_notify", jSONArrayLIZJ.toString()));
            JSONObject jSONObject = new JSONObject();
            int iLLJL = localFrequencySettings.LLJL();
            if (iLLJL < 0) {
                j = -1;
            } else {
                j = iLLJL;
            }
            add(jSONObject, "last_status", j);
            add(jSONObject, "current_status", iLIZLLL);
            JSONObject jSONObject2 = new JSONObject();
            add(jSONObject2, "last_status", localFrequencySettings.LJJIJL());
            if (this.c) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            add(jSONObject2, "current_status", j2);
            arrayList.add(new Pair("out_app_status_change_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            arrayList.add(new Pair("in_app_status_change_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
            NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
            reqContext.addCommonParams = false;
            String strPost = PushNetworkClient.getDefault().post(strLIZJ, arrayList, ToolUtils.LIZ(null), reqContext);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendPushEnableToServer response = ");
            sb2.append(strPost);
            C0HZA.LIZIZ("NoticeSync", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(strPost)) {
                if ("success".equals(new JSONObject(strPost).optString("message"))) {
                    int i = 1;
                    localFrequencySettings.LLLLIL(true);
                    localFrequencySettings.LJLLL(iLIZLLL);
                    if (!this.c) {
                        i = 0;
                    }
                    localFrequencySettings.LLILII(i);
                    localFrequencySettings.LLILIL(jSONArrayLIZJ.toString());
                    localFrequencySettings.LJIILIIL(ToolUtils.LJFF());
                    C0HZ3.LJIIZILJ().LJIJJLI();
                    return;
                }
                ((C0HZ3) this.b).LJI().LIZIZ(302, strPost);
            } else {
                ((C0HZ3) this.b).LJI().LIZIZ(304, strPost);
            }
            localFrequencySettings.LLLLIL(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.no.SyncNotificationSwitchTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            localFrequencySettings.LLLLIL(false);
            C0HZ3.LJIIZILJ().LIZIZ(301, Log.getStackTraceString(e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (e instanceof IOException) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("network error : ");
                sb3.append(e.getMessage());
                StringBuilderCache.release(sb3);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("unknown error: ");
            sb4.append(e.getMessage());
            StringBuilderCache.release(sb4);
        }
    }

    public RunnableC447740HaL(Context context, InterfaceC447380HZl interfaceC447380HZl, boolean z) {
        this.a = context;
        this.b = interfaceC447380HZl;
        this.c = z;
    }
}
