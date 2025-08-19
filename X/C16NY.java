package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;

/* renamed from: X.16NY, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16NY implements C16NZ {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C16NV LIZIZ;

    public final void LIZ() {
        final C16NV c16nv = this.LIZIZ;
        String str = this.LIZ;
        c16nv.getClass();
        if (TextUtils.isEmpty(str)) {
            c16nv.LIZ();
        } else {
            new C0L6U(c16nv.c, str).LIZ(new C0L6T() { // from class: X.16NX
                @Override // X.C0L6T
                public final void LIZIZ() {
                    c16nv.LIZ();
                }

                @Override // X.C0L6T
                public final void LIZ(String str2) throws JSONException {
                    if (!TextUtils.isEmpty(str2)) {
                        C16NV c16nv2 = c16nv;
                        c16nv2.LIZLLL(1, c16nv2.b);
                        try {
                            c16nv2.b.put("url", str2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fre15", "nosu", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        c16nv2.LIZIZ("downloadCardAD", c16nv2.b);
                        return;
                    }
                    c16nv.LIZ();
                }
            });
        }
    }

    public C16NY(C16NV c16nv, String str) {
        this.LIZIZ = c16nv;
        this.LIZ = str;
    }
}
