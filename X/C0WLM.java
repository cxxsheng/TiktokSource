package X;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0WLM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLM {
    public static volatile C0WLM LJI;
    public C0WLG LIZ;
    public long LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public int LJ;
    public int LJFF;

    public static C0WLM LIZ() {
        if (LJI == null) {
            synchronized (C0WLM.class) {
                LJI = new C0WLM();
            }
        }
        return LJI;
    }

    public final String LIZIZ() {
        if (TextUtils.isEmpty(this.LIZJ)) {
            C825650WKi c825650WKi = C825650WKi.LIZ;
            String strLIZLLL = C825650WKi.LIZLLL("verify");
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                if (!strLIZLLL.startsWith("https://")) {
                    sb.append("https://");
                }
                sb.append(strLIZLLL);
                if (!strLIZLLL.endsWith("/")) {
                    sb.append("/");
                }
            }
            sb.append("nocaptcha/report");
            this.LIZJ = sb.toString();
        }
        return this.LIZJ;
    }

    public static void LIZLLL(final String str, final String str2, final InterfaceC825830WLa interfaceC825830WLa, long j) {
        if (j > 0) {
            if (!C0WBR.LIZ.LIZ(j, new Runnable() { // from class: X.0WLT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C436690Gxc.LIZIZ().LIZ(new C0WLW(str, System.currentTimeMillis(), "pre_collect", str2, interfaceC825830WLa));
                }
            }) && interfaceC825830WLa != null) {
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("errorMsg", "taskEnqueue fail", jSONObject);
                interfaceC825830WLa.onFail(jSONObject);
                return;
            }
            return;
        }
        C436690Gxc.LIZIZ().LIZ(new C0WLW(str, System.currentTimeMillis(), "pre_collect", str2, interfaceC825830WLa));
    }

    public final void LIZJ(final String str, final String str2, final InterfaceC825830WLa interfaceC825830WLa, long j) {
        if (j > 0) {
            if (!C0WBR.LIZ.LIZ(j, new Runnable() { // from class: X.0WLU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C436690Gxc.LIZIZ().LIZ(new C0WLW(str, this.d.LIZLLL, "async_collect", str2, interfaceC825830WLa));
                }
            }) && interfaceC825830WLa != null) {
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("errorMsg", "taskEnqueue fail", jSONObject);
                interfaceC825830WLa.onFail(jSONObject);
                return;
            }
            return;
        }
        C436690Gxc.LIZIZ().LIZ(new C0WLW(str, this.LIZLLL, "async_collect", str2, interfaceC825830WLa));
    }
}
