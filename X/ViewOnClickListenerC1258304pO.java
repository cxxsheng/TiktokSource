package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.widget.SearchCommentTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1258304pO implements View.OnClickListener {
    public final View.OnClickListener a;
    public boolean b;
    public final /* synthetic */ SearchCommentTextView c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1258304pO.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1258304pO(SearchCommentTextView searchCommentTextView, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.c = searchCommentTextView;
        this.a = onClickListener;
    }

    public static void LIZ(ViewOnClickListenerC1258304pO viewOnClickListenerC1258304pO, View view) {
        String simpleName;
        if (viewOnClickListenerC1258304pO.b) {
            viewOnClickListenerC1258304pO.b = false;
        } else {
            viewOnClickListenerC1258304pO.a.onClick(viewOnClickListenerC1258304pO.c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1258304pO.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchCommentTextView$OnClickListenerDelegate", "com_ss_android_ugc_aweme_discover_widget_SearchCommentTextView$OnClickListenerDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
