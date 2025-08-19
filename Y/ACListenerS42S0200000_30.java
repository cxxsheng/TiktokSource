package Y;

import X.AbstractC1432160nGN;
import X.C0XNL;
import X.C1425140n53;
import X.C1434140nJZ;
import X.C1435400nLb;
import X.C1437750nPO;
import X.C1437760nPP;
import X.C1440090nTA;
import X.C1441370nVE;
import X.C1441380nVF;
import X.C1452940nnt;
import X.C1457430nv8;
import X.C1461520o1j;
import X.C1461590o1q;
import X.C1461600o1r;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1846120y23;
import X.C1854550yFe;
import X.C1859907Ac;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C828130WTw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1431980nG5;
import X.InterfaceC1432320nGd;
import X.InterfaceC1441390nVG;
import X.InterfaceC824070WEg;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audiofocus.AccessibilityController;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.sellingpoint.ShelfManagementSellingPointSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.BaseAnchorShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel.BaseAnchorShelfDisplayViewModel;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVITabView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickSearchEntrance;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchConfigData;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.FansGroupMileStoneGroupOwnerVb;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS42S0200000_30 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$0(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$1(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$10(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$10(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$11(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$11(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$12(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$12(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$13(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$13(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$14(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$14(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$15(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$15(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$16(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$16(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$17(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$17(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$2(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$3(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$3(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$4(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$4(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$5(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$5(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$6(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$6(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$7(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$7(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$8(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$8(aCListenerS42S0200000_30, view);
        }
    }

    public static final void onClick$9(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS42S0200000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS42S0200000_30.class.getName());
            LIZ$9(aCListenerS42S0200000_30, view);
        }
    }

    public static void LIZ$13(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        ((C1846120y23) ((FansGroupMileStoneGroupOwnerVb) aCListenerS42S0200000_30.l0).e.getValue()).LIZ((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1);
        C1854550yFe.LLIILZL(((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1).getMileStoneType4Log(), "open_live");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneGroupOwnerVb$bind$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneGroupOwnerVb$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        ((C1846120y23) ((FansGroupMileStoneGroupOwnerVb) aCListenerS42S0200000_30.l0).e.getValue()).LIZ((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1);
        C1854550yFe.LLIILZL(((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1).getMileStoneType4Log(), "open_live");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneGroupOwnerVb$bind$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneGroupOwnerVb$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        ((C1846120y23) ((FansGroupMileStoneGroupOwnerVb) aCListenerS42S0200000_30.l0).e.getValue()).LIZ((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1);
        C1854550yFe.LLIILZL(((FansGroupMileStoneContent) aCListenerS42S0200000_30.l1).getMileStoneType4Log(), "open_live");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.car.FansGroupMileStoneGroupOwnerVb$bind$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_card_FansGroupMileStoneGroupOwnerVb$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        ((RoomCenterDialog) aCListenerS42S0200000_30.l0).dismiss();
        ((AccessibilityController) aCListenerS42S0200000_30.l1).LIZJ.al1(5);
        C1457430nv8 c1457430nv8 = ((AccessibilityController) aCListenerS42S0200000_30.l1).LJFF;
        String simpleName = null;
        if (c1457430nv8 != null) {
            c1457430nv8.LJI(1000, null, false);
        }
        C1452940nnt.LIZIZ(MessageSource.MIC_ACCESSIBILITY);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.aud53.AccessibilityController$showAccessibilityDialog$1$2$1$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_audiofocus_AccessibilityController$showAccessibilityDialog$1$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        C1457430nv8 c1457430nv8 = ((VolumeController) aCListenerS42S0200000_30.l0).LJ;
        String simpleName = null;
        if (c1457430nv8 != null) {
            c1457430nv8.LJI(1002, null, false);
        }
        C1452940nnt.LIZIZ(MessageSource.LOW_VOLUME);
        ((RoomCenterDialog) aCListenerS42S0200000_30.l1).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.vol.VolumeController$onLowVolume$1$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_volume_VolumeController$onLowVolume$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        aCListenerS42S0200000_30.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder((Context) aCListenerS42S0200000_30.l0, 7);
        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a8ea);
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a8e9);
        builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a8a6), new ACListenerS257S0200000_30((C1461520o1j) aCListenerS42S0200000_30.l1, (Context) aCListenerS42S0200000_30.l0, 0));
        builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a868), new ACListenerS554S0100000_30((C1461520o1j) aCListenerS42S0200000_30.l1, 5));
        builder.LJ(16.0f);
        builder.LIZLLL(0, true);
        builder.LJII();
        OpenPlatformContext openPlatformContextLIZ = ((C1461520o1j) aCListenerS42S0200000_30.l1).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String str = ((C1461520o1j) aCListenerS42S0200000_30.l1).b;
            if (str == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushShow(str, "settings");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.OffShelfSettingItemView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_OffShelfSettingItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        FragmentActivity fragmentActivity;
        C1461590o1q c1461590o1q;
        ShelfCardInfo shelfCardInfo;
        Context context = (Context) aCListenerS42S0200000_30.l0;
        String simpleName = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (shelfCardInfo = (c1461590o1q = (C1461590o1q) aCListenerS42S0200000_30.l1).a) != null) {
            C1461600o1r c1461600o1r = ShelfManagementSellingPointSettingDialog.Companion;
            int i = c1461590o1q.b;
            c1461600o1r.getClass();
            ShelfManagementSellingPointSettingDialog shelfManagementSellingPointSettingDialog = new ShelfManagementSellingPointSettingDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("card_info", shelfCardInfo);
            bundle.putInt("card_position", i);
            shelfManagementSellingPointSettingDialog.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(shelfManagementSellingPointSettingDialog, "ShelfManagementSellingPointSettingDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        OpenPlatformContext openPlatformContextLIZ = ((C1461590o1q) aCListenerS42S0200000_30.l1).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportCardMorePanelClick(str, "click_sell_point");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.SellingPointSettingItemView$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_SellingPointSettingItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        String str;
        BaseAnchorShelfDisplayViewModel shelfDisplayViewModel = ((BaseAnchorShelfDisplayDialog) aCListenerS42S0200000_30.l0).getShelfDisplayViewModel();
        String str2 = ((ShelfMicroAppInfo) aCListenerS42S0200000_30.l1).d;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        shelfDisplayViewModel.il1(str2, true);
        OpenPlatformContext openPlatformContextLIZ = ((BaseAnchorShelfDisplayDialog) aCListenerS42S0200000_30.l0).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null && (str = shelfMicroAppInfo.a) != null) {
                str3 = str;
            }
            anchorMiniAppAppLogContextService.reportMpClick(str3, "shelf_show_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.dis22.v.BaseAnchorShelfDisplayDialog$initTitleBar$2$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_display_view_BaseAnchorShelfDisplayDialog$initTitleBar$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        aCListenerS42S0200000_30.getClass();
        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        Context context = ((GiftMVITabView) aCListenerS42S0200000_30.l0).LJII;
        String schema = ((GiftSearchConfigData) aCListenerS42S0200000_30.l1).getSchema();
        if (schema == null) {
            schema = "";
        }
        interfaceC824070WEg.S(context, schema);
        if (((GiftSearchConfigData) aCListenerS42S0200000_30.l1).getCloseGiftPanel()) {
            ((GiftMVITabView) aCListenerS42S0200000_30.l0).LJIILJJIL(new ClickSearchEntrance(false, ((GiftSearchConfigData) aCListenerS42S0200000_30.l1).getCloseGiftPanel()));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVITabView$handleDiff$5$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVITabView$handleDiff$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        long pushStatus;
        InterfaceC1441390nVG interfaceC1441390nVG = ((C1441370nVE) aCListenerS42S0200000_30.l0).e;
        if (interfaceC1441390nVG != null) {
            String strLIZLLL = ((C1441380nVF) aCListenerS42S0200000_30.l1).LIZLLL();
            FollowInfo followInfoLIZIZ = ((C1441380nVF) aCListenerS42S0200000_30.l1).LIZIZ();
            if (followInfoLIZIZ != null) {
                pushStatus = followInfoLIZIZ.getPushStatus();
            } else {
                pushStatus = 2;
            }
            interfaceC1441390nVG.LIZ(strLIZLLL, pushStatus, ((C1441380nVF) aCListenerS42S0200000_30.l1).LIZJ(), ((C1441380nVF) aCListenerS42S0200000_30.l1).LIZ());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.no.notificationsetting.vie20.AnchorNotifyViewBinder$ViewHolder$bind$2", "com_bytedance_android_livesdk_notification_notificationsetting_viewbinder_AnchorNotifyViewBinder$ViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        aCListenerS42S0200000_30.getClass();
        Context context = ((RoomCenterDialog) aCListenerS42S0200000_30.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.se.acc12", "reser", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1457430nv8 c1457430nv8 = ((AccessibilityController) aCListenerS42S0200000_30.l1).LJFF;
        String simpleName = null;
        if (c1457430nv8 != null) {
            c1457430nv8.LJI(1000, null, false);
        }
        C1452940nnt.LIZIZ(MessageSource.MIC_ACCESSIBILITY);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.aud53.AccessibilityController$showAccessibilityDialog$1$2$1$2", "com_bytedance_android_live_broadcast_bgbroadcast_game_audiofocus_AccessibilityController$showAccessibilityDialog$1$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS42S0200000_30 r9, android.view.View r10) {
        /*
            java.lang.Object r0 = r9.l0
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = (com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem) r0
            java.lang.String r0 = r0.y
            if (r0 == 0) goto Lb
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        Lb:
            java.lang.Object r2 = r9.l0
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r2 = (com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem) r2
            boolean r0 = r2.x
            r7 = 0
            java.lang.String r5 = "c.b.a.l.bro.pre2.to.PreviewSimpleToolbarItemBinder$onBindViewHolder$1"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r0 == 0) goto L86
            int r1 = r2.k
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 != r0) goto L27
        L22:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.I
            r0.invoke()
        L27:
            java.lang.Object r0 = r9.l0
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = (com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem) r0
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem r0 = r0.h
            java.lang.String r1 = r0.a
            com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo r0 = r0.u
            X.C1443920nZL.LIZJ(r1, r0)
            X.07CD r0 = X.C07CD.LIZ     // Catch: java.lang.Exception -> L70
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L70
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L70
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L7f
            java.lang.Object r8 = r9.l0     // Catch: java.lang.Exception -> L70
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r8 = (com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem) r8     // Catch: java.lang.Exception -> L70
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo$ConfigItem r0 = r8.h     // Catch: java.lang.Exception -> L70
            java.lang.Integer r1 = r0.r     // Catch: java.lang.Exception -> L70
            if (r1 == 0) goto L7f
            java.lang.Object r0 = r9.l1     // Catch: java.lang.Exception -> L70
            X.0nZa r0 = (X.C1444070nZa) r0     // Catch: java.lang.Exception -> L70
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6e
            android.view.View r0 = r0.itemView     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6e
            android.content.Context r6 = r0.getContext()     // Catch: java.lang.Exception -> L70
        L5e:
            long r0 = (long) r1     // Catch: java.lang.Exception -> L70
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L70
            java.lang.String r1 = "live_take"
            X.0nZY r0 = new X.0nZY     // Catch: java.lang.Exception -> L70
            r0.<init>()     // Catch: java.lang.Exception -> L70
            com.bytedance.android.live.broadcast.utils.LiveToolbarPermissionCheckHelper.LIZ(r6, r2, r1, r0)     // Catch: java.lang.Exception -> L70
            goto L86
        L6e:
            r6 = r7
            goto L5e
        L70:
            r2 = move-exception
            java.lang.String r0 = "com_bytedance_android_live_broadcast_preview_toolbar_PreviewSimpleToolbarItemBinder$onBindViewHolder$1__onClick$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r3, r4)
            java.lang.String r1 = "PreviewToolbarMainViewHolder"
            java.lang.String r0 = r2.getMessage()
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
        L7f:
            java.lang.Object r0 = r9.l0
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = (com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem) r0
            r0.LJJIFFI()
        L86:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld2
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld2
            if (r0 == 0) goto Ld8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld2
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld2
            if (r0 == 0) goto Ld8
            java.lang.String r6 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld2
            r2.<init>()     // Catch: java.lang.Exception -> Ld2
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld2
            r2.append(r0)     // Catch: java.lang.Exception -> Ld2
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld2
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Exception -> Ld2
            r2.append(r0)     // Catch: java.lang.Exception -> Ld2
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld2
            if (r10 == 0) goto Lbf
            java.lang.Class r0 = r10.getClass()     // Catch: java.lang.Exception -> Ld2
            java.lang.String r7 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld2
        Lbf:
            r2.append(r7)     // Catch: java.lang.Exception -> Ld2
            r2.append(r1)     // Catch: java.lang.Exception -> Ld2
            r2.append(r6)     // Catch: java.lang.Exception -> Ld2
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld2
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld2
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld2
            return
        Ld2:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_live_broadcast_preview_toolbar_PreviewSimpleToolbarItemBinder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS42S0200000_30.LIZ$5(Y.ACListenerS42S0200000_30, android.view.View):void");
    }

    public static void LIZ$6(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String str;
        boolean z;
        String str2;
        aCListenerS42S0200000_30.getClass();
        RxBus.LIZJ().LIZ(new C1859907Ac("from_mini_card"));
        AudienceMiniGameIntroCardService.LIZ((AudienceMiniGameIntroCardService) aCListenerS42S0200000_30.l0, false, false, 3);
        TrackMiniGameCardService trackMiniGameCardService = (TrackMiniGameCardService) ((AudienceMiniGameIntroCardService) aCListenerS42S0200000_30.l0).a.getService(TrackMiniGameCardService.class);
        C828130WTw c828130WTw = (C828130WTw) aCListenerS42S0200000_30.l1;
        String simpleName = null;
        if (c828130WTw != null) {
            str = c828130WTw.LIZJ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        trackMiniGameCardService.getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(trackMiniGameCardService.LIZIZ());
        trackMiniGameCardService.LIZ(linkedHashMap);
        if (z) {
            str2 = "type1";
        } else {
            str2 = "type2";
        }
        linkedHashMap.put("ad_show_type", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_audience_ad_click", linkedHashMap, Room.class, C274780Aj3.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.se.AudienceMiniGameIntroCardService$createMineCardView$1$2", "com_bytedance_android_live_broadcastgame_opengame_service_AudienceMiniGameIntroCardService$createMineCardView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        int i;
        aCListenerS42S0200000_30.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click to (un)fold, animate=");
        sb.append(((XplayFloatWindowView.ViewHolder) aCListenerS42S0200000_30.l0).LJIILLIIL);
        XplayLog.LIZ("XplayFloatWindowView", StringBuilderCache.release(sb));
        XplayFloatWindowView.ViewHolder viewHolder = (XplayFloatWindowView.ViewHolder) aCListenerS42S0200000_30.l0;
        if (!viewHolder.LJIILLIIL) {
            XplayFloatWindowView.ViewState viewState = viewHolder.LIZIZ;
            if (viewState == null) {
                i = -1;
            } else {
                i = C1440090nTA.LIZ[viewState.ordinal()];
            }
            if (i != 1) {
                if (i == 2) {
                    ((XplayFloatWindowView.ViewHolder) aCListenerS42S0200000_30.l0).LIZJ(XplayFloatWindowView.ViewState.InteractiveExpanded);
                }
            } else {
                ((XplayFloatWindowView.ViewHolder) aCListenerS42S0200000_30.l0).LIZJ(XplayFloatWindowView.ViewState.InteractiveCollapsed);
            }
            ((XplayFloatWindowView) aCListenerS42S0200000_30.l1).H1(2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS42S0200000_30.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView$ViewHolder$2", "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowView$ViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS42S0200000_30 r4, android.view.View r5) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS42S0200000_30.LIZ$8(Y.ACListenerS42S0200000_30, android.view.View):void");
    }

    public static void LIZ$9(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        String simpleName;
        int adapterPosition = ((AbstractC1432160nGN) aCListenerS42S0200000_30.l0).getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < ((C1434140nJZ) aCListenerS42S0200000_30.l1).e.size()) {
            List<String> list = LiveEffectContext.LJII;
            if (C1435400nLb.LIZ(((C1434140nJZ) aCListenerS42S0200000_30.l1).b).LIZIZ().getLiveComposerPresenter().H4(((C1434140nJZ) aCListenerS42S0200000_30.l1).e.get(adapterPosition))) {
                C1434140nJZ c1434140nJZ = (C1434140nJZ) aCListenerS42S0200000_30.l1;
                c1434140nJZ.g = adapterPosition;
                InterfaceC1431980nG5 interfaceC1431980nG5 = c1434140nJZ.h;
                if (interfaceC1431980nG5 != null) {
                    interfaceC1431980nG5.LIZ(c1434140nJZ.e.get(adapterPosition));
                }
                ((C1434140nJZ) aCListenerS42S0200000_30.l1).notifyDataSetChanged();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS42S0200000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveSmallSubItemBeautyAdapter$onBindViewHolderReal$2", "com_bytedance_android_live_effect_beauty_smallitem_LiveSmallSubItemBeautyAdapter$onBindViewHolderReal$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS42S0200000_30 aCListenerS42S0200000_30, View view) {
        Long lValueOf;
        aCListenerS42S0200000_30.getClass();
        String simpleName = null;
        try {
            if (((C1437750nPO) aCListenerS42S0200000_30.l0).g != ((C1437760nPP) aCListenerS42S0200000_30.l1).getAdapterPosition()) {
                Sticker stickerLLLLIL = ((C1437750nPO) aCListenerS42S0200000_30.l0).LLLLIL();
                if (stickerLLLLIL != null) {
                    ((C1437750nPO) aCListenerS42S0200000_30.l0).LLLLJI(stickerLLLLIL, false);
                }
                ((C1437750nPO) aCListenerS42S0200000_30.l0).g = ((C1437760nPP) aCListenerS42S0200000_30.l1).getAdapterPosition();
                Sticker stickerLLLLIL2 = ((C1437750nPO) aCListenerS42S0200000_30.l0).LLLLIL();
                if (stickerLLLLIL2 != null) {
                    C1437750nPO c1437750nPO = (C1437750nPO) aCListenerS42S0200000_30.l0;
                    C1437760nPP c1437760nPP = (C1437760nPP) aCListenerS42S0200000_30.l1;
                    if (InterfaceC1432320nGd.LJJIZ.LIZ(c1437750nPO.a).booleanValue() && c1437750nPO.c != null && !LiveSoundEffectHelper.LIZ(stickerLLLLIL2)) {
                        c1437750nPO.LLLLL(c1437760nPP);
                    }
                    LiveEffectContextFactoryDelegate$Type type = c1437750nPO.a;
                    Intrinsics.checkNotNullParameter(type, "type");
                    C1425140n53.LIZIZ(stickerLLLLIL2, "live_take_voice_select", type, new HashMap());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sound viewHoler onclick, index:");
                    sb.append(c1437750nPO.g);
                    sb.append(" stickerId:");
                    Sticker stickerLLLLIL3 = c1437750nPO.LLLLIL();
                    if (stickerLLLLIL3 != null) {
                        lValueOf = Long.valueOf(stickerLLLLIL3.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    ALogger.d("LiveSoundAdapter", StringBuilderCache.release(sb));
                    LiveSoundEffectHelper liveSoundEffectHelper = c1437750nPO.c;
                    if (liveSoundEffectHelper != null) {
                        LiveSoundEffectHelper.LJFF(liveSoundEffectHelper, stickerLLLLIL2, null, c1437760nPP, 2);
                    }
                    if (!stickerLLLLIL2.isDownloaded()) {
                        c1437760nPP.e.setVisibility(8);
                        c1437760nPP.f.setVisibility(0);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.sou3.LiveSoundAdapter$onBindViewHolder$3", "com_bytedance_android_live_effect_soundeffect_LiveSoundAdapter$onBindViewHolder$3__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveSoundAdapter", "viewHolder onClick:", th);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS42S0200000_30.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.sou3.LiveSoundAdapter$onBindViewHolder$3", "com_bytedance_android_live_effect_soundeffect_LiveSoundAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS42S0200000_30 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS42S0200000_30.LIZ$17(Y.ACListenerS42S0200000_30, android.view.View):void");
    }

    public ACListenerS42S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
