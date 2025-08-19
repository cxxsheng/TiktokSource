package X;

import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.dialog.FlsProfileAwemeListDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0i6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234090i6u {
    public WeakReference<Fragment> LIZ;
    public final TransmitHandler LIZIZ;

    public C1234090i6u() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedShareDialogController_<init>_handler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZ() {
        Fragment fragment;
        try {
            WeakReference<Fragment> weakReference = this.LIZ;
            if (weakReference != null) {
                fragment = weakReference.get();
            } else {
                fragment = null;
            }
            if (fragment instanceof FlsProfileAwemeListDialog) {
                ((FlsProfileAwemeListDialog) fragment).dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.di.fee345", "cloawprodi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
