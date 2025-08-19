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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1230604kv implements View.OnClickListener {
    public final long a;
    public final Function1<? super View, Unit> b;
    public long c;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1230604kv.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1230604kv(long j, Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = j;
        this.b = block;
    }

    public static void LIZ(ViewOnClickListenerC1230604kv viewOnClickListenerC1230604kv, View v) {
        viewOnClickListenerC1230604kv.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - viewOnClickListenerC1230604kv.c > viewOnClickListenerC1230604kv.a) {
            viewOnClickListenerC1230604kv.c = jCurrentTimeMillis;
            viewOnClickListenerC1230604kv.b.invoke(v);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1230604kv.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.ThrottleClickListener", "com_bytedance_android_gamecp_common_utils_ThrottleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
