package Y;

import X.C0XNL;
import X.C19658411ox;
import X.C19658811p1;
import X.C19659311p6;
import X.C19660511pI;
import X.C19660711pK;
import X.C870250XyG;
import X.C877330YNc;
import X.InterfaceC2281771ECu;
import X.InterfaceC674520QRb;
import android.view.View;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ACListenerS12S0101000_16 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0101000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0101000_16.class.getName());
            LIZ$0(aCListenerS12S0101000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S0101000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0101000_16.class.getName());
            LIZ$1(aCListenerS12S0101000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS12S0101000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0101000_16.class.getName());
            LIZ$2(aCListenerS12S0101000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS12S0101000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0101000_16.class.getName());
            LIZ$3(aCListenerS12S0101000_16, view);
        }
    }

    public static void LIZ$3(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        String simpleName;
        InterfaceC674520QRb interfaceC674520QRb = ((C877330YNc) aCListenerS12S0101000_16.l0).b;
        if (interfaceC674520QRb != null) {
            Intrinsics.checkNotNull(view);
            interfaceC674520QRb.LIZ(aCListenerS12S0101000_16.i1, view);
        }
        EventBusWrapper.post(new C870250XyG("click_link"));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0101000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdVideoBrandExternalLinkAdapter$onBindViewHolder$2", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdVideoBrandExternalLinkAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        List<C19658811p1> list;
        C19659311p6 c19659311p6 = (C19659311p6) ((NavTabWidgetV4) aCListenerS12S0101000_16.l0).props();
        String simpleName = null;
        if (c19659311p6 != null && (list = c19659311p6.LIZJ) != null) {
            int i = aCListenerS12S0101000_16.i1;
            if ((!list.isEmpty()) && i < list.size()) {
                ((NavTabWidgetV4) aCListenerS12S0101000_16.l0).sendIntent(new C19658411ox(list.get(aCListenerS12S0101000_16.i1).LIZ));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0101000_16.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.nav2.NavTabWidgetV4$setOnTabClickListener$1$1$1", "com_bytedance_android_gamecp_business_gamedetail_component_nav_NavTabWidgetV4$setOnTabClickListener$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        List<C19660711pK> list;
        C19660511pI c19660511pI = (C19660511pI) ((GameTabWidget) aCListenerS12S0101000_16.l0).props();
        String simpleName = null;
        if (c19660511pI != null && (list = c19660511pI.LIZIZ) != null) {
            int i = aCListenerS12S0101000_16.i1;
            if ((!list.isEmpty()) && i < list.size()) {
                ((GameTabWidget) aCListenerS12S0101000_16.l0).sendIntent(new C19658411ox(list.get(aCListenerS12S0101000_16.i1).LIZ));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0101000_16.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tab.GameTabWidget$checkOnTabClick$1$1$1", "com_bytedance_android_gamecp_business_gamedetail_component_tab_GameTabWidget$checkOnTabClick$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS12S0101000_16 aCListenerS12S0101000_16, View view) {
        String simpleName;
        int count;
        InterfaceC2281771ECu pager;
        if (((DuxCarouselIndicator) aCListenerS12S0101000_16.l0).getDotsClickable()) {
            int i = aCListenerS12S0101000_16.i1;
            InterfaceC2281771ECu pager2 = ((DuxCarouselIndicator) aCListenerS12S0101000_16.l0).getPager();
            if (pager2 != null) {
                count = pager2.getCount();
            } else {
                count = 0;
            }
            if (i < count && (pager = ((DuxCarouselIndicator) aCListenerS12S0101000_16.l0).getPager()) != null) {
                pager.setCurrentItem(aCListenerS12S0101000_16.i1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0101000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.ind1.DuxCarouselIndicator$addDot$2", "com_bytedance_dux_indicator_DuxCarouselIndicator$addDot$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S0101000_16(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
