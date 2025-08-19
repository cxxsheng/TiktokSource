package Y;

import X.C0XNL;
import X.C1032130crA;
import X.C1032140crB;
import X.C1032160crD;
import X.C1069070dok;
import X.C1089060eKz;
import X.C1428205bh;
import X.C20651915ko;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView;
import com.ss.android.ugc.aweme.feed.bottombar.novel.FQNovelBottomBarHelper;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemPresenter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ACListenerS0S0600000_24 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$0(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$1(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$2(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$3(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$3(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$4(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$4(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$5(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$5(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$6(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$6(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$7(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$7(aCListenerS0S0600000_24, view);
        }
    }

    public static final void onClick$8(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS0S0600000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0600000_24.class.getName());
            LIZ$8(aCListenerS0S0600000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032130crA.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$1$1$1", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$1$1$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032140crB.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032160crD.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$6$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showCoverDialog$6$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032130crA.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$1$1$1", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$1$1$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032140crB.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        String simpleName;
        FQNovelBottomBarHelper.LJIIIIZZ((VideoItemParams) aCListenerS0S0600000_24.l0, (BottomBarInfo) aCListenerS0S0600000_24.l1, (DirectlyDiversionInfo) aCListenerS0S0600000_24.l2, (AppCompatActivity) aCListenerS0S0600000_24.l3, (Ref.ObjectRef) aCListenerS0S0600000_24.l4, (Ref.ObjectRef) aCListenerS0S0600000_24.l5, C1032160crD.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.nov.FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$5$2", "com_ss_android_ugc_aweme_feed_bottombar_novel_FQNovelBottomBarHelper$showNovelDialog$showLogoDialog$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS0S0600000_24 aCListenerS0S0600000_24, View view) {
        LoopItemModel loopItemModel;
        aCListenerS0S0600000_24.getClass();
        String simpleName = null;
        if (!C1428205bh.LIZ(view, 1200L) && (loopItemModel = ((LoopItemPresenter) aCListenerS0S0600000_24.l1).c) != null && ((Ref.IntRef) aCListenerS0S0600000_24.l0).element == loopItemModel.g) {
            C1089060eKz.LIZ((ShareQrCodeParams) aCListenerS0S0600000_24.l4, (ShareQrcodeConfig) aCListenerS0S0600000_24.l2, (C1069070dok) aCListenerS0S0600000_24.l3, (LiveSharePackage) aCListenerS0S0600000_24.l5);
            ((LiveSharePackage) aCListenerS0S0600000_24.l5).getExtras().putString("qr_enter_method", "preview_click");
            ((LiveSharePackage) aCListenerS0S0600000_24.l5).getExtras().putString("panel_type", "one_level");
            ShareQrCodeParams shareQrCodeParamsLIZJ = C20651915ko.LIZJ((LiveSharePackage) aCListenerS0S0600000_24.l5);
            if (shareQrCodeParamsLIZJ != null) {
                shareQrCodeParamsLIZJ.LJ((LiveSharePackage) aCListenerS0S0600000_24.l5, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0600000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.loop.LoopItemPresenter$initLoopItemView$1$4", "com_ss_android_ugc_aweme_share_qrcode_loop_LoopItemPresenter$initLoopItemView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS0S0600000_24(Object obj, VideoItemParams videoItemParams, BottomBarInfo bottomBarInfo, DirectlyDiversionInfo directlyDiversionInfo, AppCompatActivity appCompatActivity, Ref.ObjectRef<DuxBasicPanel> objectRef, Ref.ObjectRef<DuxInfoPanelDoubleBtnWithCheckBoxActionView> objectRef2) {
        this.$t = objectRef2;
        this.l0 = obj;
        this.l1 = videoItemParams;
        this.l2 = bottomBarInfo;
        this.l3 = directlyDiversionInfo;
        this.l4 = appCompatActivity;
        this.l5 = objectRef;
    }
}
