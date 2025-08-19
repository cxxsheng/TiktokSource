package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.ar.core.InstallActivity;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0QQN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQN implements View.OnClickListener {
    public final /* synthetic */ InstallActivity a;
    public final /* synthetic */ int b;

    public C0QQN(InstallActivity installActivity) {
        this.a = installActivity;
    }

    public C0QQN(InstallActivity installActivity, int i) {
        this.b = 1;
        this.a = installActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0QQN.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(C0QQN c0qqn, View view) {
        String simpleName;
        if (c0qqn.b != 0) {
            c0qqn.a.finishWithFailure(new UnavailableUserDeclinedInstallationException());
        } else {
            c0qqn.a.animateToSpinner();
            c0qqn.a.startInstaller();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0qqn.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }
}
