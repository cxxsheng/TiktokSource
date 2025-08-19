package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.04lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1235604lj implements View.OnClickListener {
    public static final /* synthetic */ int a = 0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1235604lj.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC1235604lj viewOnClickListenerC1235604lj, View view) {
        viewOnClickListenerC1235604lj.getClass();
        Object tag = view.getTag(R.id._1d__res_0x7f0ab26b);
        if (tag instanceof AbstractC1587520rIx) {
            ((AbstractC1587520rIx) tag).LJJIJIIJI();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1235604lj.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.vie.TextMessageRenderViewHolder$2", "com_bytedance_android_livesdk_interactivity_textmessage_viewholder_TextMessageRenderViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
