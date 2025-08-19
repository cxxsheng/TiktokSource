package Y;

import X.C0XNL;
import X.C1438100nPx;
import X.C1578250r40;
import X.C1581730r9c;
import X.C1611930rwK;
import X.C262260A9l;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ACListenerS31S0300000_32 implements View.OnClickListener {
    public final int $t;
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
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS31S0300000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0300000_32.class.getName());
            LIZ$0(aCListenerS31S0300000_32, view);
        }
    }

    public static final void onClick$1(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS31S0300000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0300000_32.class.getName());
            LIZ$1(aCListenerS31S0300000_32, view);
        }
    }

    public static final void onClick$2(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS31S0300000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0300000_32.class.getName());
            LIZ$2(aCListenerS31S0300000_32, view);
        }
    }

    public static void LIZ$0(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        String str;
        String simpleName;
        if (!StringUtils.isEmpty(((C262260A9l) aCListenerS31S0300000_32.l0).LIZJ)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(((C1611930rwK) aCListenerS31S0300000_32.l1).a.getContext(), ((C262260A9l) aCListenerS31S0300000_32.l0).LIZJ);
        }
        C1611930rwK c1611930rwK = (C1611930rwK) aCListenerS31S0300000_32.l1;
        if (StringUtils.isEmpty(((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIIZZ)) {
            str = "livesdk_top_bubble_guide_click";
        } else {
            str = ((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIIZZ;
        }
        Intrinsics.checkNotNull(str);
        Map<String, String> map = ((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIZ;
        c1611930rwK.getClass();
        C1611930rwK.LJII(str, map);
        ((C1438100nPx) aCListenerS31S0300000_32.l2).LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0300000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.pre.UserInfoPopupPresenter$showBgAndTrianglePop$1$onSuccess$1$1", "com_bytedance_android_live_room_navi_userinfo_p_presenter_UserInfoPopupPresenter$showBgAndTrianglePop$1$onSuccess$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        String str;
        String simpleName;
        if (!StringUtils.isEmpty(((C262260A9l) aCListenerS31S0300000_32.l0).LIZJ)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(((C1611930rwK) aCListenerS31S0300000_32.l1).a.getContext(), ((C262260A9l) aCListenerS31S0300000_32.l0).LIZJ);
        }
        C1611930rwK c1611930rwK = (C1611930rwK) aCListenerS31S0300000_32.l1;
        if (StringUtils.isEmpty(((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIIZZ)) {
            str = "livesdk_top_bubble_guide_click";
        } else {
            str = ((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIIZZ;
        }
        Intrinsics.checkNotNull(str);
        Map<String, String> map = ((C262260A9l) aCListenerS31S0300000_32.l0).LJIIIZ;
        c1611930rwK.getClass();
        C1611930rwK.LJII(str, map);
        ((C1438100nPx) aCListenerS31S0300000_32.l2).LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0300000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.pre.UserInfoPopupPresenter$showPopup$1$1", "com_bytedance_android_live_room_navi_userinfo_p_presenter_UserInfoPopupPresenter$showPopup$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS31S0300000_32 aCListenerS31S0300000_32, View view) {
        String str;
        String simpleName;
        if (((ITabItem) aCListenerS31S0300000_32.l0).getStatus() != 0) {
            ToastUtil.centerToast(((ITabItem) aCListenerS31S0300000_32.l0).getToast());
            ((C1581730r9c) aCListenerS31S0300000_32.l1).LLLLJI((ITabItem) aCListenerS31S0300000_32.l0, "fail");
        } else {
            ((C1581730r9c) aCListenerS31S0300000_32.l1).e = ((RecyclerView.ViewHolder) aCListenerS31S0300000_32.l2).getAdapterPosition();
            ((C1581730r9c) aCListenerS31S0300000_32.l1).a.LIZ((ITabItem) aCListenerS31S0300000_32.l0);
            ((C1581730r9c) aCListenerS31S0300000_32.l1).LLLLJI((ITabItem) aCListenerS31S0300000_32.l0, "success");
        }
        if (((C1581730r9c) aCListenerS31S0300000_32.l1).b) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        C1578250r40.LIZIZ(Integer.valueOf(((ITabItem) aCListenerS31S0300000_32.l0).getStyle()), str, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0300000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.DanmakuTabAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_interactivity_comment_input_DanmakuTabAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS31S0300000_32(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
