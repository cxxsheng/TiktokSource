package Y;

import X.C0XNL;
import X.C1275304s8;
import X.C21379918ew;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class ACListenerS5S1201000_2 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static final void onClick$0(ACListenerS5S1201000_2 aCListenerS5S1201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S1201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1201000_2.class.getName());
            LIZ$0(aCListenerS5S1201000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS5S1201000_2 aCListenerS5S1201000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS5S1201000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1201000_2.class.getName());
            LIZ$1(aCListenerS5S1201000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS5S1201000_2 aCListenerS5S1201000_2, View view) {
        String simpleName;
        aCListenerS5S1201000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            C21379918ew.LIZJ(aCListenerS5S1201000_2.i3, (Boolean) aCListenerS5S1201000_2.l1, "home");
            SmartRouter.buildRoute((Context) aCListenerS5S1201000_2.l2, aCListenerS5S1201000_2.s0).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.ada.RedPacketReceivedAdapter$RedPacketReceivedVH$initListener$1", "com_ss_android_ugc_aweme_base_redpacket_adapter_RedPacketReceivedAdapter$RedPacketReceivedVH$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS5S1201000_2 aCListenerS5S1201000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS5S1201000_2.l1)) {
            ((C1275304s8) aCListenerS5S1201000_2.l2).c = Integer.valueOf(aCListenerS5S1201000_2.i3);
            Function2<? super String, ? super Integer, Unit> function2 = ((C1275304s8) aCListenerS5S1201000_2.l2).b;
            if (function2 != null) {
                function2.invoke(aCListenerS5S1201000_2.s0, Integer.valueOf(aCListenerS5S1201000_2.i3));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS5S1201000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.SuggestionAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_SuggestionAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS5S1201000_2(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
