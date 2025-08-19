package X;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC1256150igU implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final String a;
    public final boolean b;
    public final String c;
    public final WeakReference<Activity> d;

    public final void LIZ() {
        View viewFindViewById;
        ViewTreeObserver viewTreeObserver;
        Activity activity = this.d.get();
        if (activity != null && (viewFindViewById = activity.findViewById(R.id.content)) != null && (viewTreeObserver = viewFindViewById.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (!AppLaunchFpsReportHelp.LIZLLL && z) {
            AppLaunchFpsReportHelp.LIZLLL = true;
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("system_launch");
            fpsMonitorCreate.LIZ(Integer.valueOf(this.b ? 1 : 0), "is_main");
            fpsMonitorCreate.LIZ(this.a, "activity_name");
            String str = this.c;
            if (str != null && str.length() != 0) {
                fpsMonitorCreate.LIZ(this.c, "sec_activity_name");
            }
            fpsMonitorCreate.LIZ(Long.valueOf(System.currentTimeMillis() - AppLaunchFpsReportHelp.LIZ()), "window_focus_cost");
            fpsMonitorCreate.start();
            ThreadUtils.LIZJ(6000L, AppLaunchFpsReportHelp.LJIIJ);
            LIZ();
        }
    }

    public ViewTreeObserverOnWindowFocusChangeListenerC1256150igU(Activity activity, String activityName, String str, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.a = activityName;
        this.b = z;
        this.c = str;
        this.d = new WeakReference<>(activity);
    }
}
