package X;

import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0gA2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class RunnableC1159150gA2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ IBridgeContext b;

    @Override // java.lang.Runnable
    public final void run() {
        LuckyCatConfigManager.getInstance().authAlipay(this.a, new InterfaceC1159920gBH() { // from class: X.0gA3
            @Override // X.InterfaceC1159920gBH
            public final void onSuccess(JSONObject jSONObject) {
                C1159330gAK.LIZIZ("alipay_auth");
                this.LIZ.b.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
            }
        });
    }

    public RunnableC1159150gA2(String str, IBridgeContext iBridgeContext) {
        this.a = str;
        this.b = iBridgeContext;
    }
}
