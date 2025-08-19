package Y;

import X.C0XNL;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes52.dex */
public class ACListenerS20S2100000_6 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS20S2100000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S2100000_6.class.getName());
            LIZ$0(aCListenerS20S2100000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS20S2100000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S2100000_6.class.getName());
            LIZ$1(aCListenerS20S2100000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS20S2100000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S2100000_6.class.getName());
            LIZ$2(aCListenerS20S2100000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        String simpleName;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.bl1("enter_tablive", aCListenerS20S2100000_6.s0, aCListenerS20S2100000_6.s1);
        }
        ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).vV(aCListenerS20S2100000_6.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S2100000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tabliveguide.LiveInnerTabliveGuideFragment$onViewCreated$2", "com_bytedance_android_livesdk_chatroom_tabliveguide_LiveInnerTabliveGuideFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        String simpleName;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.bl1("live_cell", aCListenerS20S2100000_6.s0, aCListenerS20S2100000_6.s1);
        }
        ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).vV(aCListenerS20S2100000_6.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S2100000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tabliveguide.LiveInnerTabliveGuideFragment$onViewCreated$3", "com_bytedance_android_livesdk_chatroom_tabliveguide_LiveInnerTabliveGuideFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS20S2100000_6 aCListenerS20S2100000_6, View view) {
        String simpleName;
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV = ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).uV();
        if (liveInnerTabGuideManagerUV != null) {
            liveInnerTabGuideManagerUV.bl1("dislike", aCListenerS20S2100000_6.s0, aCListenerS20S2100000_6.s1);
        }
        LiveInnerTabGuideManager liveInnerTabGuideManagerUV2 = ((LiveInnerTabliveGuideFragment) aCListenerS20S2100000_6.l2).uV();
        if (liveInnerTabGuideManagerUV2 != null) {
            liveInnerTabGuideManagerUV2.el1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S2100000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tabliveguide.LiveInnerTabliveGuideFragment$onViewCreated$4", "com_bytedance_android_livesdk_chatroom_tabliveguide_LiveInnerTabliveGuideFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS20S2100000_6(LiveInnerTabliveGuideFragment liveInnerTabliveGuideFragment, String str, String str2, int i) {
        this.$t = i;
        this.l2 = liveInnerTabliveGuideFragment;
        this.s0 = str;
        this.s1 = str2;
    }
}
