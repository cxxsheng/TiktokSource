package X;

import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0g9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class RunnableC1159090g9w implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IBridgeContext a;

    @Override // java.lang.Runnable
    public final void run() {
        LuckyCatConfigManager.getInstance().authWechat(new InterfaceC1159920gBH() { // from class: X.0g9x
            @Override // X.InterfaceC1159920gBH
            public final void onSuccess(JSONObject jSONObject) {
                C1159330gAK.LIZIZ("wx_auth");
                this.LIZ.a.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
            }
        });
    }

    public RunnableC1159090g9w(IBridgeContext iBridgeContext) {
        this.a = iBridgeContext;
    }
}
