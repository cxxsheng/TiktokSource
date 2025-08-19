package X;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0dug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class ViewOnClickListenerC1072750dug implements View.OnClickListener {
    public final /* synthetic */ C1077430e2E a;

    public ViewOnClickListenerC1072750dug(C1077430e2E c1077430e2E) {
        this.a = c1077430e2E;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1072750dug.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0143, code lost:
    
        if (com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager.LIZ(r0.h, r0.g.LJJ().getEventType()) != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 865
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1072750dug.LIZ(android.view.View):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0563  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.ViewOnClickListenerC1072750dug r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 1508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1072750dug.LIZIZ(X.0dug, android.view.View):void");
    }
}
