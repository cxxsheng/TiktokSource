package Y;

import X.C06RF;
import X.C0XNL;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes34.dex */
public class ACListenerS1S1300000_3 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static final void onClick$0(ACListenerS1S1300000_3 aCListenerS1S1300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S1300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1300000_3.class.getName());
            LIZ$0(aCListenerS1S1300000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS1S1300000_3 aCListenerS1S1300000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S1300000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1300000_3.class.getName());
            LIZ$1(aCListenerS1S1300000_3, view);
        }
    }

    public static void LIZ$0(ACListenerS1S1300000_3 aCListenerS1S1300000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadView) aCListenerS1S1300000_3.l1).LJ;
        if (c06rf != null) {
            c06rf.LJIILJJIL(1, (FrameLayout) aCListenerS1S1300000_3.l2, (Music) aCListenerS1S1300000_3.l3, aCListenerS1S1300000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadView$adjustRightButton$1$1", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadView$adjustRightButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S1300000_3 aCListenerS1S1300000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadView) aCListenerS1S1300000_3.l1).LJ;
        if (c06rf != null) {
            c06rf.LJIILJJIL(2, (FrameLayout) aCListenerS1S1300000_3.l2, (Music) aCListenerS1S1300000_3.l3, aCListenerS1S1300000_3.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1300000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadView$adjustRightButton$2$1", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadView$adjustRightButton$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S1300000_3(LunaMusicDetailHeadView lunaMusicDetailHeadView, FrameLayout frameLayout, Music music, String str, int i) {
        this.$t = i;
        this.l1 = lunaMusicDetailHeadView;
        this.l2 = frameLayout;
        this.l3 = music;
        this.s0 = str;
    }
}
