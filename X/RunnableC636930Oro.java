package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC636930Oro implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ C640610Oxk b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObjectLIZ = this.b.LIZ(this.a, "call_join_channel");
        if (jSONObjectLIZ == null) {
            return;
        }
        this.b.LJIIZILJ(jSONObjectLIZ);
    }

    public RunnableC636930Oro(C640610Oxk c640610Oxk, long j) {
        this.b = c640610Oxk;
        this.a = j;
    }
}
