package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC641290Oyq implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C641090OyW b;

    @Override // java.lang.Runnable
    public final void run() {
        C641090OyW c641090OyW = this.b;
        if (c641090OyW.LIZJ == null) {
            return;
        }
        try {
            if (this.a) {
                if (c641090OyW.LJLJJI != Client.ChorusRole.LEADER_SINGER && !c641090OyW.LJIJJ()) {
                    this.b.LIZJ.setRuntimeParameters(new JSONObject("{\"rtc.net_config\":{\"scenario\":1,\"audio\":{\"jitterbuffer\":{\"delay_mode\":\"normal\",\"target_delay_ms_min\":300,\"target_delay_ms_max\":4000}}}}"));
                    return;
                } else {
                    this.b.LIZJ.setRuntimeParameters(new JSONObject("{\"rtc.net_config\":{\"scenario\":2,\"audio\":{\"jitterbuffer\":{\"delay_mode\":\"extreme_low_delay\",\"target_delay_ms_min\":30,\"target_delay_ms_max\":60}}}}"));
                    return;
                }
            }
            this.b.LIZJ.setRuntimeParameters(new JSONObject("{\"rtc.net_config\":{\"scenario\":0}}"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$76", "ru", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public RunnableC641290Oyq(C641090OyW c641090OyW, boolean z) {
        this.b = c641090OyW;
        this.a = z;
    }
}
