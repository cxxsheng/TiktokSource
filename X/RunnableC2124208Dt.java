package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.08Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2124208Dt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map<String, String> b;
    public final /* synthetic */ JSONObject c;

    public RunnableC2124208Dt(String str, Map<String, String> map, JSONObject jSONObject) {
        this.a = str;
        this.b = map;
        this.c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String strValueOf = this.a;
            Map<String, String> map = this.b;
            if (strValueOf != null && strValueOf.length() != 0) {
                if (map != null) {
                    strValueOf = String.valueOf(C1530330poi.LJIIIIZZ(Uri.parse(strValueOf), map));
                }
            } else {
                strValueOf = null;
            }
            C1530330poi.LJFF(strValueOf, this.c, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.pre1.HunterPreloadHelper$preload$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
