package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1446105ea implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;

    public RunnableC1446105ea(View view) {
        this.a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            KeyboardUtils.openKeyboardImplicit(this.a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.gu.ageselect.TeenNewUserPasswordV3Fragment$showIme$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "teen_new_user_show_ime");
        }
    }
}
