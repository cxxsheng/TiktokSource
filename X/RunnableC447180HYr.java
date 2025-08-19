package X;

import android.text.TextUtils;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC447180HYr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C447170HYq c;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C447170HYq c447170HYq = this.c;
        c447170HYq.add(jSONObject, "process", ToolUtils.LJIIJ(c447170HYq.c));
        C447170HYq c447170HYq2 = this.c;
        c447170HYq2.add(jSONObject, "opt_terminate_report", c447170HYq2.i);
        C447170HYq c447170HYq3 = this.c;
        c447170HYq3.add(jSONObject, "device_doze_duration", c447170HYq3.f);
        if (!TextUtils.isEmpty(this.a)) {
            this.c.add(jSONObject, "target_pkg", this.a);
        }
        if (!TextUtils.isEmpty(this.b)) {
            this.c.add(jSONObject, "target_uri", this.b);
        }
        this.c.monitorEvent("ud_start_event", jSONObject, null, null);
    }

    public RunnableC447180HYr(C447170HYq c447170HYq, String str, String str2) {
        this.c = c447170HYq;
        this.a = str;
        this.b = str2;
    }
}
