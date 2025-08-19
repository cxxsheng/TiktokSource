package Y;

import X.C0XNL;
import X.C1594760rUd;
import X.C1594770rUe;
import X.C1595000rV1;
import X.C1595010rV2;
import X.C1595050rV6;
import X.C1595190rVK;
import X.C2426109Vw;
import X.C2496909jg;
import X.C2497109ji;
import X.C2497309jk;
import X.C2497509jm;
import X.C309320Bxf;
import X.C684680Qmd;
import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.scan.scanguide.ScanGuideScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes9.dex */
public class ACListenerS9S0110000_16 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$0(aCListenerS9S0110000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$1(aCListenerS9S0110000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$2(aCListenerS9S0110000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$3(aCListenerS9S0110000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$4(aCListenerS9S0110000_16, view);
        }
    }

    public static final void onClick$5(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS9S0110000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0110000_16.class.getName());
            LIZ$5(aCListenerS9S0110000_16, view);
        }
    }

    public static void LIZ$0(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS9S0110000_16.z1)) {
            C1594770rUe c1594770rUe = new C1594770rUe((C2496909jg) aCListenerS9S0110000_16.l0);
            c1594770rUe.LIZLLL = true;
            C1594760rUd.LIZ(c1594770rUe);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.PinCommentHighlightPageItemView$doBindView$4", "com_bytedance_android_livesdk_interactivity_pin_business_comment_PinCommentHighlightPageItemView$doBindView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS9S0110000_16.z1)) {
            C1595050rV6 c1595050rV6 = new C1595050rV6((C2497309jk) aCListenerS9S0110000_16.l0);
            c1595050rV6.LIZLLL = true;
            C1594760rUd.LIZ(c1595050rV6);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.qa.PinAnswerHighlightPageItemView$doBindView$4", "com_bytedance_android_livesdk_interactivity_pin_business_qa_PinAnswerHighlightPageItemView$doBindView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS9S0110000_16.z1)) {
            C1595190rVK c1595190rVK = new C1595190rVK((C2426109Vw) aCListenerS9S0110000_16.l0);
            c1595190rVK.LIZLLL = true;
            C1594760rUd.LIZ(c1595190rVK);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.i.PinImHighlightPageItemView$doBindView$5", "com_bytedance_android_livesdk_interactivity_pin_business_im_PinImHighlightPageItemView$doBindView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS9S0110000_16.z1)) {
            C1595010rV2 c1595010rV2 = new C1595010rV2((C2497109ji) aCListenerS9S0110000_16.l0);
            c1595010rV2.LIZLLL = true;
            C1594760rUd.LIZ(c1595010rV2);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppHighlightPageItemView$doBindView$5", "com_bytedance_android_livesdk_interactivity_pin_business_microapp_PinMicroAppHighlightPageItemView$doBindView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        if (C309320Bxf.LIZIZ(aCListenerS9S0110000_16.z1)) {
            C1595000rV1 c1595000rV1 = new C1595000rV1((C2497509jm) aCListenerS9S0110000_16.l0);
            c1595000rV1.LIZLLL = true;
            C1594760rUd.LIZ(c1595000rV1);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11aa44);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.vi.PinVideoHighlightPageItemView$doBindView$4", "com_bytedance_android_livesdk_interactivity_pin_business_video_PinVideoHighlightPageItemView$doBindView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S0110000_16 aCListenerS9S0110000_16, View view) {
        String simpleName;
        ((ScanGuideScene) aCListenerS9S0110000_16.l0).LLJJJ();
        C684680Qmd c684680Qmd = new C684680Qmd();
        c684680Qmd.LIZIZ.put("hide_type", "click_btn");
        c684680Qmd.LIZJ(Integer.valueOf(((ScanGuideScene) aCListenerS9S0110000_16.l0).g));
        c684680Qmd.LIZIZ(aCListenerS9S0110000_16.z1);
        c684680Qmd.LIZLLL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0110000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.sca4.ScanGuideScene$getCloseListener$1", "com_ss_android_ugc_aweme_shortvideo_scan_scanguide_ScanGuideScene$getCloseListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS9S0110000_16(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
