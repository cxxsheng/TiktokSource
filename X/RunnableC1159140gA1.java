package X;

import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0gA1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1159140gA1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1151110fx4 a;

    public RunnableC1159140gA1(C1151110fx4 c1151110fx4) {
        this.a = c1151110fx4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyCatConfigManager.getInstance().authWechat(new InterfaceC1159920gBH() { // from class: X.0gA0
            @Override // X.InterfaceC1159920gBH
            public final void onSuccess(JSONObject jSONObject) {
                C1159330gAK.LIZIZ("wx_auth");
                this.LIZ.a.LIZ(1, jSONObject, "success");
            }
        });
    }
}
