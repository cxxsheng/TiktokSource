package X;

import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905860ZYv implements Observer<String> {
    public final C905610ZXw a;
    public final Observer<? super String> b;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(String str) throws Exception {
        String name = this.b.getClass().getName();
        try {
            C905610ZXw c905610ZXw = this.a;
            if (c905610ZXw != null) {
                Intrinsics.checkNotNull(name);
                c905610ZXw.LJ(name, "sei");
            }
            this.b.onChanged(str);
            C905610ZXw c905610ZXw2 = this.a;
            if (c905610ZXw2 != null) {
                Intrinsics.checkNotNull(name);
                c905610ZXw2.LIZJ(name, "sei");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.log.pla99", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw e;
        }
    }

    public C905860ZYv(C905610ZXw c905610ZXw, Observer<? super String> wrapperObserver) {
        Intrinsics.checkNotNullParameter(wrapperObserver, "wrapperObserver");
        this.a = c905610ZXw;
        this.b = wrapperObserver;
    }
}
