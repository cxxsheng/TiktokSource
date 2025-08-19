package Y;

import X.C0XNL;
import X.C1373705Jc;
import X.C1373905Je;
import X.C1374105Jg;
import X.C1374205Jh;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* loaded from: classes23.dex */
public class ACListenerS0S0301200_2 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0301200_2 aCListenerS0S0301200_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0301200_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0301200_2.class.getName());
            LIZ$0(aCListenerS0S0301200_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0301200_2 aCListenerS0S0301200_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0301200_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0301200_2.class.getName());
            LIZ$1(aCListenerS0S0301200_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0301200_2 aCListenerS0S0301200_2, View view) {
        String simpleName;
        Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> function4;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0301200_2.l0) && (function4 = ((C1374205Jh) aCListenerS0S0301200_2.l1).a) != null) {
            function4.invoke(Long.valueOf(aCListenerS0S0301200_2.j4), Long.valueOf(aCListenerS0S0301200_2.j5), Integer.valueOf(((C1374105Jg) aCListenerS0S0301200_2.l2).LIZLLL), Integer.valueOf(aCListenerS0S0301200_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0301200_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.segment.LVSegmentViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_panel_segment_LVSegmentViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0301200_2 aCListenerS0S0301200_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0301200_2.l0)) {
            Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> function4 = ((C1373705Jc) aCListenerS0S0301200_2.l1).a;
            if (function4 != null) {
                function4.invoke(Long.valueOf(aCListenerS0S0301200_2.j4), Long.valueOf(aCListenerS0S0301200_2.j5), Integer.valueOf(((C1373905Je) aCListenerS0S0301200_2.l2).LIZLLL), Integer.valueOf(aCListenerS0S0301200_2.i3));
            }
            ((C1373705Jc) aCListenerS0S0301200_2.l1).getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0301200_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.spl15.segment.CompilationSegmentViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longervideo_landscape_split_segment_CompilationSegmentViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0301200_2(Object obj, Object obj2, long j, long j2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.j4 = j;
        this.j5 = j2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
