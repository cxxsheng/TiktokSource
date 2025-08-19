package X;

import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0gA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1159180gA5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C1151110fx4 b;

    public RunnableC1159180gA5(String str, C1151110fx4 c1151110fx4) {
        this.a = str;
        this.b = c1151110fx4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyCatConfigManager.getInstance().authAlipay(this.a, new InterfaceC1159920gBH() { // from class: X.0gA4
            @Override // X.InterfaceC1159920gBH
            public final void onSuccess(JSONObject jSONObject) {
                C1159330gAK.LIZIZ("alipay_auth");
                this.LIZ.b.LIZ(1, jSONObject, "success");
            }
        });
    }
}
