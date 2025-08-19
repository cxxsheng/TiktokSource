package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0kBN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1313740kBN {
    public final Class<? extends Fragment> LIZ;
    public final Bundle LIZIZ = new Bundle();

    public final Fragment LIZ() {
        try {
            Fragment fragmentNewInstance = this.LIZ.newInstance();
            if (!this.LIZIZ.isEmpty()) {
                fragmentNewInstance.setArguments(this.LIZIZ);
            }
            return fragmentNewInstance;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.com.ut.mob4.mak", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C1313740kBN(Class cls) {
        this.LIZ = cls;
    }
}
