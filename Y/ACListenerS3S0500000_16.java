package Y;

import X.C0XAI;
import X.C0XNL;
import X.C830600WbP;
import X.InterfaceC2243381CkX;
import X.InterfaceC677120QaR;
import X.InterfaceC830620WbR;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuEventDelegate;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.popview.dialog.bottom.BottomPopViewBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ACListenerS3S0500000_16 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static final void onClick$0(ACListenerS3S0500000_16 aCListenerS3S0500000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0500000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0500000_16.class.getName());
            LIZ$0(aCListenerS3S0500000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0500000_16 aCListenerS3S0500000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0500000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0500000_16.class.getName());
            LIZ$1(aCListenerS3S0500000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0500000_16 aCListenerS3S0500000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS3S0500000_16.l0)) {
            C0XAI c0xaiLIZIZ = ((IDanmakuController) aCListenerS3S0500000_16.l1).LIZIZ();
            Set set = (Set) ((DanmakuActionBubble) aCListenerS3S0500000_16.l2).LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(set, "access$getDanmakuEventDelegates(...)");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((IDanmakuEventDelegate) it.next()).LIZIZ(new C830600WbP((InterfaceC830620WbR) aCListenerS3S0500000_16.l3, (Aweme) aCListenerS3S0500000_16.l4, c0xaiLIZIZ));
            }
            ((DanmakuActionBubble) aCListenerS3S0500000_16.l2).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0500000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initSearchAction$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initSearchAction$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0500000_16 aCListenerS3S0500000_16, View view) {
        String simpleName;
        InterfaceC677120QaR interfaceC677120QaR = (InterfaceC677120QaR) aCListenerS3S0500000_16.l0;
        if (interfaceC677120QaR == null || !interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS3S0500000_16.l1, (PopViewClickType) aCListenerS3S0500000_16.l2)) {
            ((BottomPopViewBuilder) aCListenerS3S0500000_16.l3).LJIIJ(PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
            ((DuxBasicPanel) aCListenerS3S0500000_16.l4).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0500000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.bot.BottomPopViewBuilder$configSingleActionView$1", "com_ss_android_ugc_aweme_homepage_popview_dialog_bottom_BottomPopViewBuilder$configSingleActionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S0500000_16(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
