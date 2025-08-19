package Y;

import X.C0XNL;
import X.C1373505Ja;
import X.C1726060uuP;
import X.InterfaceC1754250vds;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS51S1000000_2 implements View.OnClickListener {
    public final int $t;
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
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public ACListenerS51S1000000_2(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS51S1000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S1000000_2.class.getName());
            LIZ$0(aCListenerS51S1000000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS51S1000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S1000000_2.class.getName());
            LIZ$1(aCListenerS51S1000000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS51S1000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS51S1000000_2.class.getName());
            LIZ$2(aCListenerS51S1000000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        String simpleName;
        aCListenerS51S1000000_2.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1726060uuP.LIZJ(aCListenerS51S1000000_2.s0, "msg_publish_check", "smart_router");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S1000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pu.che1.GroupMsgPublishCheckItemBlock$initCommonData$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_publish_check_GroupMsgPublishCheckItemBlock$initCommonData$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        String simpleName;
        aCListenerS51S1000000_2.getClass();
        InterfaceC1754250vds legacy = PlatformAbility.LIZIZ.getLegacy();
        String str = aCListenerS51S1000000_2.s0;
        if (str == null) {
            str = "";
        }
        legacy.LJIIL(str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S1000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.SelfFansBatchFragment$initBusinessWeekly$clickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_SelfFansBatchFragment$initBusinessWeekly$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS51S1000000_2 aCListenerS51S1000000_2, View view) {
        String simpleName;
        ToastUtil.centerToast(aCListenerS51S1000000_2.s0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS51S1000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.lay.IMContactLayoutV2$setImButtonStyle$1$2", "com_bytedance_android_livesdk_dislike_layout_IMContactLayoutV2$setImButtonStyle$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
