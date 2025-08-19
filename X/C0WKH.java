package X;

import com.bytedance.bdturing.loginverify.LoginVerifyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0WKH, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WKH implements Runnable {
    public CallbackRunnable _d_p;
    public final C0WJB a;
    public boolean b;
    public final /* synthetic */ LoginVerifyService c;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b) {
            JSONObject jSONObject = new JSONObject();
            C01ZZ.LIZIZ("errorMsg", "login verify timeOut", jSONObject);
            this.c.noticeResult(false, jSONObject, this.a);
        }
    }

    public C0WKH(LoginVerifyService loginVerifyService, C0WJB c0wjb) {
        this.c = loginVerifyService;
        this.a = c0wjb;
    }
}
