package X;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* renamed from: X.0VZD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0VZL a;
    public final /* synthetic */ C0VZ8 b;

    @Override // java.lang.Runnable
    public final void run() {
        C0VYY.LIZ();
        if (!C0VYY.LIZLLL) {
            this.a.onError("not enable token guard");
            return;
        }
        C0HCA c0hcaLJIIJ = this.b.LJIIJ();
        String strLIZIZ = c0hcaLJIIJ.LIZIZ("X-Tt-Token");
        if (TextUtils.isEmpty(strLIZIZ)) {
            this.a.onError("no token");
            return;
        }
        String strLIZIZ2 = c0hcaLJIIJ.LIZIZ("ts_sign");
        if (TextUtils.isEmpty(strLIZIZ2)) {
            this.a.onError("no ts_sign");
            return;
        }
        String strLIZIZ3 = c0hcaLJIIJ.LIZIZ("mfa_token");
        HashMap map = new HashMap();
        map.put("X-Tt-Token", strLIZIZ);
        if (!TextUtils.isEmpty(strLIZIZ3)) {
            map.put("x-tt-passport-mfa-token", strLIZIZ3);
        }
        this.b.getClass();
        map.put("sdk-version", "2");
        map.put("passport-sdk-version", String.valueOf(601138));
        this.b.LJJIII("group_one_login", new C0VZF(this, strLIZIZ2, strLIZIZ, map));
    }

    public C0VZD(C0VZ8 c0vz8, C0VZL c0vzl) {
        this.b = c0vz8;
        this.a = c0vzl;
    }
}
