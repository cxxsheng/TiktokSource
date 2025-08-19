package Y;

import X.C0XNL;
import X.C1373505Ja;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuUI;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.MenuItemOtherStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ACListenerS0S0402000_4 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0402000_4 aCListenerS0S0402000_4, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0402000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0402000_4.class.getName());
            LIZ$0(aCListenerS0S0402000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0402000_4 aCListenerS0S0402000_4, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0402000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0402000_4.class.getName());
            LIZ$1(aCListenerS0S0402000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0402000_4 aCListenerS0S0402000_4, View view) throws Throwable {
        String simpleName;
        aCListenerS0S0402000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            ((InputMenuUI) aCListenerS0S0402000_4.l0).clickMenuItem((ItemInputMenu) aCListenerS0S0402000_4.l1, (ServiceComponentSingleConf) aCListenerS0S0402000_4.l2, (MenuItemOtherStruct) aCListenerS0S0402000_4.l3, "second", aCListenerS0S0402000_4.i4, aCListenerS0S0402000_4.i5);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0402000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.men.InputMenuUI$showPopWindow$1$1", "com_ss_android_ugc_aweme_im_business_chat_feature_menu_InputMenuUI$showPopWindow$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0402000_4 aCListenerS0S0402000_4, View view) throws Throwable {
        String simpleName;
        aCListenerS0S0402000_4.getClass();
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            ((InputMenuManagerNew) aCListenerS0S0402000_4.l0).LIZ((ItemInputMenu) aCListenerS0S0402000_4.l1, (ServiceComponentSingleConf) aCListenerS0S0402000_4.l2, (MenuItemOtherStruct) aCListenerS0S0402000_4.l3, "second", aCListenerS0S0402000_4.i4, aCListenerS0S0402000_4.i5);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0402000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.men.InputMenuManagerNew$showPopWindow$1$1", "com_ss_android_ugc_aweme_im_sdk_chat_menu_InputMenuManagerNew$showPopWindow$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0402000_4(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.i4 = i;
        this.i5 = i2;
    }
}
