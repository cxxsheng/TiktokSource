package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.08Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2124308Du implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ JSONObject b;

    public RunnableC2124308Du(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C1530330poi.LJFF(this.a, this.b, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.pre1.HunterPreloadHelper$preloadResource$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
