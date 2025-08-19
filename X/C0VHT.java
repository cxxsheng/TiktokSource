package X;

import android.app.Activity;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.model.InterceptResult;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VHT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHT implements C0VOG {
    public boolean a;
    public final CountDownLatch b = new CountDownLatch(1);

    @Override // X.C0VOG
    public final /* synthetic */ InterceptResult LIZIZ(String str, String str2, int i, Map map) {
        return C0VOP.LIZ(this, str, null, str2, i, map);
    }

    @Override // X.C0VOG
    public final Map<String, String> LIZ(String str, Request request, String str2, int i, Map<String, String> map) throws InterruptedException {
        JSONObject jSONObject;
        Activity currentActivity;
        boolean zLIZ;
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        if (str.contains("auth/login")) {
            this.a = true;
        } else if (str.contains("auth/bind")) {
            this.a = false;
        } else {
            return renamedArrayMap;
        }
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.int2.saf12", "trtint", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            jSONObject = null;
        }
        if (jSONObject == null || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return renamedArrayMap;
        }
        if (this.a) {
            zLIZ = C0H79.LIZ(jSONObject, currentActivity, 2);
        } else {
            zLIZ = C0H79.LIZ(jSONObject, currentActivity, 0);
        }
        if (!zLIZ) {
            return renamedArrayMap;
        }
        C0VHW c0vhwLIZ = C0VHW.LIZ();
        C0VHS c0vhs = new C0VHS(this, jSONObject, renamedArrayMap);
        c0vhwLIZ.getClass();
        synchronized (C0VHW.LIZJ) {
            c0vhwLIZ.LIZ = c0vhs;
        }
        try {
            this.b.await();
            return renamedArrayMap;
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.se.int2.saf12", "trtint", "java/lang/InterruptedException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
            return renamedArrayMap;
        }
    }
}
