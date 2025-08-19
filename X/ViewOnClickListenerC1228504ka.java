package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1228504ka implements View.OnClickListener {
    public final long a;
    public final View.OnClickListener b;
    public long c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1228504ka.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1228504ka(long j, View.OnClickListener origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.a = j;
        this.b = origin;
    }

    public static void LIZ(ViewOnClickListenerC1228504ka viewOnClickListenerC1228504ka, View view) {
        String simpleName;
        viewOnClickListenerC1228504ka.getClass();
        if (System.currentTimeMillis() - viewOnClickListenerC1228504ka.c >= viewOnClickListenerC1228504ka.a) {
            viewOnClickListenerC1228504ka.c = System.currentTimeMillis();
            viewOnClickListenerC1228504ka.b.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1228504ka.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.uti.PreventJitterClickProxy", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_previewvideo_util_PreventJitterClickProxy_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
