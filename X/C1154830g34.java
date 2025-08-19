package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0g34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1154830g34 implements InterfaceC1154940g3F {
    public final /* synthetic */ C1154780g2z LIZ;

    public C1154830g34(C1154780g2z c1154780g2z, C1144150flq c1144150flq) {
        this.LIZ = c1154780g2z;
    }

    public final void LIZ(int i, String str, String str2) {
        if (this.LIZ.LIZ != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(str2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager$9$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
            this.LIZ.LIZ.LLJL(i);
        }
    }
}
