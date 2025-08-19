package X;

import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1EyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2302821EyD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;

    public RunnableC2302821EyD(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BtmThreadExecutor.DefaultImpls.submitIOTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.1EyE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3("bcm_report", this.a.a));
            }
        }, false, 2, null);
    }
}
