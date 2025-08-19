package X;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0WDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnClickListenerC823980WDx implements View.OnClickListener {
    public final /* synthetic */ C0WG1 a;

    public ViewOnClickListenerC823980WDx(C0WG1 c0wg1) {
        this.a = c0wg1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC823980WDx.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.ViewOnClickListenerC823980WDx r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC823980WDx.LIZ(X.0WDx, android.view.View):void");
    }
}
