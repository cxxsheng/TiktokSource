package X;

import Y.ACListenerS56S0100000_19;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.dialog.AccountButtonStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC801380VOz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C801150VOc a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C0VIO c;
    public final /* synthetic */ BaseApiResponse d;

    public RunnableC801380VOz(C801150VOc c801150VOc, int i, C801280VOp c801280VOp, BaseApiResponse baseApiResponse) {
        this.a = c801150VOc;
        this.b = i;
        this.c = c801280VOp;
        this.d = baseApiResponse;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C0VP3 c0vp3 = new C0VP3();
        c0vp3.LIZIZ = "为确保您的账号操作安全，请先完成身份核对";
        c0vp3.LIZJ = new C0VP4("取消", new ACListenerS56S0100000_19(this, 0), 4);
        c0vp3.LIZLLL = new C0VP4("去核对", new ACListenerS56S0100000_19(this, 1), AccountButtonStyle.BOLD);
        c0vp3.LJ = false;
        if (C0VP7.LIZ.LIZLLL(c0vp3.LIZ())) {
            int i = this.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", i);
            C804750Vao.LIZ("login_certification_window_popup", jSONObject);
            return;
        }
        C801130VOa.LIZ("", this.b, false, false, "show dialog fail", -101);
        ((C801280VOp) this.c).LIZ(null, false, false);
    }
}
