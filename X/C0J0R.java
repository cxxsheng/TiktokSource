package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.monitor.MiniAppPerformanceDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0J0R, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J0R implements View.OnClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C0J0Q b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0J0R.class.getName());
            LIZ(this, view);
        }
    }

    public C0J0R(C0J0Q c0j0q, boolean z) {
        this.b = c0j0q;
        this.a = z;
    }

    public static void LIZ(C0J0R c0j0r, View view) {
        String simpleName;
        C483600Ir5.LIZ(c0j0r.b.getAppContext(), "mp_performance_data_show_click");
        if (!c0j0r.a) {
            ((MiniAppPerformanceDialog) c0j0r.b.getAppContext().getService(MiniAppPerformanceDialog.class)).showPerformanceDialog(c0j0r.b.b, new C0J0S(c0j0r));
        } else {
            ((MiniAppPerformanceDialog) c0j0r.b.getAppContext().getService(MiniAppPerformanceDialog.class)).dismissDialog();
        }
        c0j0r.b.dismissMenuDialog();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0j0r.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.it.SeeProfileMenuItem$1", "com_minigame_merge_miniapp_titlemenu_item_SeeProfileMenuItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
