package X;

import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class ViewOnClickListenerC2167908Uo implements View.OnClickListener, View.OnLongClickListener {
    public final /* synthetic */ ViewOnClickListenerC1040410d4W a;

    public ViewOnClickListenerC2167908Uo(ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W) {
        this.a = viewOnClickListenerC1040410d4W;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2167908Uo.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LIZIZ(this, view);
        }
        OperateMonitor.onLongClick(view, ViewOnClickListenerC2167908Uo.class.getName());
        return LIZIZ(this, view);
    }

    public static void LIZ(ViewOnClickListenerC2167908Uo viewOnClickListenerC2167908Uo, View v) {
        ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W;
        Comment comment;
        viewOnClickListenerC2167908Uo.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!viewOnClickListenerC2167908Uo.a.j2(4) && (comment = (viewOnClickListenerC1040410d4W = viewOnClickListenerC2167908Uo.a).d) != null) {
            C1039670d3K.LJII(viewOnClickListenerC1040410d4W.c, comment, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2167908Uo.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.CommentViewHolderOldStyle$OpenMenu", "com_ss_android_ugc_aweme_comment_adapter_CommentViewHolderOldStyle$OpenMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LIZIZ(ViewOnClickListenerC2167908Uo viewOnClickListenerC2167908Uo, View v) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(viewOnClickListenerC2167908Uo.toString());
                sb.append(',');
                if (v == null) {
                    simpleName = null;
                } else {
                    simpleName = v.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.CommentViewHolderOldStyle$OpenMenu", "com_ss_android_ugc_aweme_comment_adapter_CommentViewHolderOldStyle$OpenMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        viewOnClickListenerC2167908Uo.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W = viewOnClickListenerC2167908Uo.a;
        Comment comment = viewOnClickListenerC1040410d4W.d;
        if (comment != null) {
            C644350P9a c644350P9a = viewOnClickListenerC1040410d4W.c;
            Intrinsics.checkNotNull(comment);
            C1039670d3K.LJIIIZ(c644350P9a, comment, 0);
        }
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
