package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485730IuW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ JSONObject c;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        bundle.putString("appid", this.a);
        bundle.putInt("statusCode", this.b);
        Iterator<String> itKeys = this.c.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                bundle.putString(next, JSONObjectProtectorUtils.getString(this.c, next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.HostProcessBridge$16", "ru", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C485620IuL.LIZLLL().minigameStatusChange(bundle);
    }

    public RunnableC485730IuW(int i, String str, JSONObject jSONObject) {
        this.a = str;
        this.b = i;
        this.c = jSONObject;
    }
}
