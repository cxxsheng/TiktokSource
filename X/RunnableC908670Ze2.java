package X;

import android.text.TextUtils;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ze2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class RunnableC908670Ze2 implements Runnable {
    public CallbackRunnable _d_p;
    public String a = "";
    public final /* synthetic */ C908680Ze3 b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("room_id", this.a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.los.roo45", "exeinba", "java/lang/Exception", ProfileManager.VERSION);
        }
        AlgorithmServiceRegistry.LIZ(new C908640Zdz(System.currentTimeMillis() + "", jSONObject, this.b));
        if (TextUtils.equals(this.a, this.b.f)) {
            this.b.LIZJ();
        }
    }

    public RunnableC908670Ze2(C908680Ze3 c908680Ze3) {
        this.b = c908680Ze3;
    }
}
