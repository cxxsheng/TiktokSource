package Y;

import X.C04YG;
import X.C059H;
import X.C059N;
import X.C06VI;
import X.C0XNL;
import X.C1093160eRb;
import X.C1139804Rd;
import X.C1373505Ja;
import X.C1489905le;
import X.C1506605oL;
import X.C1669160tQd;
import X.C1674706aM;
import X.C1697606e3;
import X.C1740710vI2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1297404vh;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1741420vJB;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.ktv.common.search.view.CommonHotWordHistoryView;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceControlDialog;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceControlDialogLandscape;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.NotMeetCreatePublicGroupConditionsDialog;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo.HuolongguoChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pinch.ui.PinchSpeedView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ui.SettingPIPActivity;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class ACListenerS6S0110000_2 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
        }
    }

    public ACListenerS6S0110000_2(SearchResultFragment searchResultFragment, int i) {
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z1 = false;
    }

    public static final void onClick$0(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$0(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$1(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$10(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$11(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$12(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$13(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$14(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$15(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$16(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$17(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$18(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$18(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$19(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$19(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$2(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$20(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$20(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$21(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$21(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$22(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$22(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$23(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$23(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$24(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$24(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$25(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$25(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$26(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$26(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$3(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$4(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$5(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$6(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$7(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$8(aCListenerS6S0110000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS6S0110000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0110000_2.class.getName());
            LIZ$9(aCListenerS6S0110000_2, view);
        }
    }

    public static void LIZ$15(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) throws JSONException {
        String simpleName;
        aCListenerS6S0110000_2.getClass();
        BdpLogger.i("KeyboardDialog", "Keyboard Confirmation Button Clicked");
        ((KeyboardDialog) aCListenerS6S0110000_2.l0).LIZLLL();
        if (!aCListenerS6S0110000_2.z1) {
            ((KeyboardDialog) aCListenerS6S0110000_2.l0).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ime1.KeyboardDialog$setConfirmText$1$1", "com_bytedance_bdp_app_interactgame_biz_ime_KeyboardDialog$setConfirmText$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        aCListenerS6S0110000_2.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_session_finish", new EventMapBuilder().builder(), "com.ss.android.ugc.aweme.discover.ui.SearchResultFragment", "com.ss.android.ugc.aweme.discover.ui.SearchResultFragment$handleViewClick$1", "com_ss_android_ugc_aweme_discover_ui_SearchResultFragment$handleViewClick$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        ((SearchResultFragment) aCListenerS6S0110000_2.l0).WV(aCListenerS6S0110000_2.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchResultFragment$handleViewClick$1", "com_ss_android_ugc_aweme_discover_ui_SearchResultFragment$handleViewClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        ((InterfaceC1741420vJB) aCListenerS6S0110000_2.l0).LIZ(aCListenerS6S0110000_2.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.ind1.IndicatorAdapter$IndicatorHolder$bind$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_indicator_IndicatorAdapter$IndicatorHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        FragmentActivity activity = ((HuolongguoChatSearchShareFragment) aCListenerS6S0110000_2.l0).getActivity();
        if (activity != null) {
            PlatformAbility.LIZIZ.getFriends().LJJIL(activity, aCListenerS6S0110000_2.z1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.huo.HuolongguoChatSearchShareFragment$initWechat$1", "com_ss_android_ugc_aweme_im_sdk_searchshare_huolongguo_HuolongguoChatSearchShareFragment$initWechat$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        if (aCListenerS6S0110000_2.z1) {
            ((PinchSpeedView) aCListenerS6S0110000_2.l0).performHapticFeedback(0, 1);
        }
        ((PinchSpeedView) aCListenerS6S0110000_2.l0).LJIIIIZZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.ui.PinchSpeedView$initSpeedView$1", "com_ss_android_ugc_aweme_pinch_ui_PinchSpeedView$initSpeedView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        if (aCListenerS6S0110000_2.z1) {
            ((InterfaceC1297404vh) aCListenerS6S0110000_2.l0).LIZ();
        } else {
            ((InterfaceC1297404vh) aCListenerS6S0110000_2.l0).deleteAll();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.vie.LiveSearchSugHistoryMoreViewHolder$bind$1", "com_bytedance_android_live_search_impl_search_viewholder_LiveSearchSugHistoryMoreViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape = (VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0;
        vrAudienceControlDialogLandscape.dismissForOrientationChange = true;
        vrAudienceControlDialogLandscape.logDialogClick("landscape", true ^ aCListenerS6S0110000_2.z1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("landscape_type", "2")));
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialogLandscape$initView$5", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialogLandscape$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        Object tag;
        Object tag2;
        aCListenerS6S0110000_2.getClass();
        String simpleName = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if (tag instanceof String) {
            tag2 = view.getTag();
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.String");
        } else {
            tag2 = "";
        }
        Function2<? super String, ? super Boolean, Unit> function2 = ((CommonHotWordHistoryView) aCListenerS6S0110000_2.l0).c;
        if (function2 != null) {
            function2.invoke(tag2, Boolean.valueOf(aCListenerS6S0110000_2.z1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonHotWordHistoryView$createItemView$1$1", "com_bytedance_android_live_ktv_common_search_view_CommonHotWordHistoryView$createItemView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        int i;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI vrContext = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null && (interfaceC1162204ZtAw0 = vrContext.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        C06VI vrContext2 = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext2 != null) {
            vrContext2.openVrSensor(i ^ 1);
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.setGyroStatusInitial(i);
        }
        if (i != 0) {
            ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).tryShowSensorCloseToast();
        } else {
            ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).tryShowSensorOpenToast();
        }
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).dismiss();
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logDialogClick("gyroscope", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialog$initView$1", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        int i;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI c06vi = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        C06VI c06vi2 = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
        if (c06vi2 != null) {
            c06vi2.openVrSensor(i ^ 1);
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.setGyroStatusInitial(i);
        }
        ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).LJJJJI("gyroscope", MapsKt__MapsKt.emptyMap(), true ^ aCListenerS6S0110000_2.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrModeAudienceTetris$onViewCreated$12$1", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrModeAudienceTetris$onViewCreated$12$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        boolean zBooleanValue;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtKh0;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI c06vi = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
        if (c06vi != null) {
            c06vi.cC0();
        }
        C06VI c06vi2 = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
        boolean zBooleanValue2 = false;
        if (c06vi2 != null && (interfaceC1162204ZtAw0 = c06vi2.aw0()) != null) {
            zBooleanValue = interfaceC1162204ZtAw0.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        C06VI c06vi3 = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
        if (c06vi3 != null && (interfaceC1162204ZtKh0 = c06vi3.kh0()) != null) {
            zBooleanValue2 = interfaceC1162204ZtKh0.getValue().booleanValue();
        }
        C059H.LIZIZ("restting", zBooleanValue, zBooleanValue2);
        ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).LJJJJI("restting", MapsKt__MapsKt.emptyMap(), !aCListenerS6S0110000_2.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrModeAudienceTetris$onViewCreated$13$1", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrModeAudienceTetris$onViewCreated$13$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        if (!C1697606e3.LIZLLL(6, ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).getDataCenter())) {
            C06VI c06vi = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
            if (c06vi != null) {
                c06vi.exitVrMode();
            }
            ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).LJJJJI("exit_vr_model", MapsKt__MapsKt.emptyMap(), !aCListenerS6S0110000_2.z1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrModeAudienceTetris$onViewCreated$2", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrModeAudienceTetris$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        if (!C1697606e3.LIZLLL(6, ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).getDataCenter())) {
            C06VI c06vi = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).H;
            if (c06vi != null) {
                c06vi.exitVrMode();
            }
            ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).LJJJJI("exit_vr_model", MapsKt__MapsKt.emptyMap(), !aCListenerS6S0110000_2.z1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrModeAudienceTetris$onViewCreated$3", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrModeAudienceTetris$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn1;
        RoomContext roomContext = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).G;
        if (roomContext != null && (interfaceC1162204ZtLn1 = roomContext.ln1()) != null) {
            interfaceC1162204ZtLn1.setValue(Boolean.TRUE);
        }
        DataCenter dataCenter = ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).getDataCenter();
        String simpleName = null;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            i = 2;
        } else {
            i = 1;
        }
        RxBus.LIZJ().LIZ(new C1139804Rd(i, 1));
        ((VrModeAudienceTetris) aCListenerS6S0110000_2.l0).LJJJJI("landscape", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("landscape_type", String.valueOf(i))), true ^ aCListenerS6S0110000_2.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrModeAudienceTetris$onViewCreated$5", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrModeAudienceTetris$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS6S0110000_2.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        if (aCListenerS6S0110000_2.z1) {
            AutoPlayRepo.LIZIZ().storeInt("ap_guide_close_times", AutoPlayRepo.LIZIZ().getInt("ap_guide_close_times", 0) + 1);
            C1093160eRb.LIZ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.autoplay.gu.AutoPlayGuideTask$buildToastGuideView$1$3$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_autoplay_guide_AutoPlayGuideTask$buildToastGuideView$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        Function0<Unit> function0;
        aCListenerS6S0110000_2.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            DuxTextView duxTextView = ((NotMeetCreatePublicGroupConditionsDialog) aCListenerS6S0110000_2.l0).mConfirmBtn;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
                duxTextView = null;
            }
            if (duxTextView.isEnabled()) {
                if (aCListenerS6S0110000_2.z1 && (function0 = ((NotMeetCreatePublicGroupConditionsDialog) aCListenerS6S0110000_2.l0).openPublicGroupPageAction) != null) {
                    function0.invoke();
                }
                NotMeetCreatePublicGroupConditionsDialog notMeetCreatePublicGroupConditionsDialog = (NotMeetCreatePublicGroupConditionsDialog) aCListenerS6S0110000_2.l0;
                DuxTextView duxTextView2 = notMeetCreatePublicGroupConditionsDialog.mConfirmBtn;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConfirmBtn");
                    duxTextView2 = null;
                }
                notMeetCreatePublicGroupConditionsDialog.mobEvent("click", duxTextView2.getText().toString());
                ((NotMeetCreatePublicGroupConditionsDialog) aCListenerS6S0110000_2.l0).dismissAllowingStateLoss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.NotMeetCreatePublicGroupConditionsDialog$updateConfirmBtnStatus$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_create_publc_NotMeetCreatePublicGroupConditionsDialog$updateConfirmBtnStatus$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        boolean zBooleanValue;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtKh0;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI vrContext = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null) {
            vrContext.cC0();
        }
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logDialogClick("restting", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).dismiss();
        C06VI vrContext2 = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        boolean zBooleanValue2 = false;
        if (vrContext2 != null && (interfaceC1162204ZtAw0 = vrContext2.aw0()) != null) {
            zBooleanValue = interfaceC1162204ZtAw0.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        C06VI vrContext3 = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext3 != null && (interfaceC1162204ZtKh0 = vrContext3.kh0()) != null) {
            zBooleanValue2 = interfaceC1162204ZtKh0.getValue().booleanValue();
        }
        C059H.LIZIZ("restting", zBooleanValue, zBooleanValue2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialog$initView$2", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        Object tag;
        int iIntValue;
        Integer num;
        String simpleName = null;
        if (!((SearchShareFragment) aCListenerS6S0110000_2.l0).getMAnimRunning() && !C1373505Ja.LIZIZ(view, 1200)) {
            View mHeaderView = ((SearchShareFragment) aCListenerS6S0110000_2.l0).getMHeaderView();
            if (mHeaderView != null) {
                tag = mHeaderView.getTag(R.id.lbl);
            } else {
                tag = null;
            }
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Function2<? super Integer, ? super Integer, Boolean> function2 = ((SearchShareFragment) aCListenerS6S0110000_2.l0).clickCallback;
            if (function2 != null) {
                function2.invoke(2147483641, Integer.valueOf(iIntValue));
            }
            if (aCListenerS6S0110000_2.z1) {
                ((SearchShareFragment) aCListenerS6S0110000_2.l0).dismissAllowingStateLoss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sea7.SearchShareFragment$getWechatEntryClickListener$1", "com_ss_android_ugc_aweme_im_sdk_searchshare_SearchShareFragment$getWechatEntryClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS6S0110000_2.l0)) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FlamePetElfCardViewHolder click isInvalid");
            sb.append(aCListenerS6S0110000_2.z1);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            DuxToast.showToast(C1740710vI2.LIZJ(), "该功能暂不支持使用", (Drawable) null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.vh.FlamePetElfCardViewHolder$setActionClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_streak_pet_vh_FlamePetElfCardViewHolder$setActionClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        CommonItemView commonItemView = ((SettingPIPActivity) aCListenerS6S0110000_2.l0).b;
        if (commonItemView != null && commonItemView.LJIIIZ()) {
            CommonItemView commonItemView2 = ((SettingPIPActivity) aCListenerS6S0110000_2.l0).b;
            if (commonItemView2 != null) {
                commonItemView2.setChecked(false);
            }
        } else if (!aCListenerS6S0110000_2.z1) {
            FeedPinchService.INSTANCE.getPIPService().saveFeedPIPSwitch(true);
            if (!C1669160tQd.LIZ((SettingPIPActivity) aCListenerS6S0110000_2.l0)) {
                SettingPIPActivity settingPIPActivity = (SettingPIPActivity) aCListenerS6S0110000_2.l0;
                settingPIPActivity.getClass();
                DmtDialog.Builder builder = new DmtDialog.Builder(settingPIPActivity);
                builder.setMessage("请前往设置页授予抖音悬浮窗权限");
                builder.setPositiveButton(R.string.__res_0x7f111e60, new DialogInterface.OnClickListener() { // from class: X.05ZG
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.create().showDefaultDialog();
            }
        } else {
            CommonItemView commonItemView3 = ((SettingPIPActivity) aCListenerS6S0110000_2.l0).b;
            if (commonItemView3 != null) {
                commonItemView3.setChecked(true);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingPIPActivity$initFeedPIP$1", "com_ss_android_ugc_aweme_setting_ui_SettingPIPActivity$initFeedPIP$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String simpleName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1506605oL c1506605oL = (C1506605oL) aCListenerS6S0110000_2.l0;
        Intrinsics.checkNotNull(view);
        if (aCListenerS6S0110000_2.z1) {
            if (!Intrinsics.areEqual(c1506605oL.h, view)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhz).setActivated(true);
                View view2 = c1506605oL.h;
                if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nhz)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setActivated(false);
                }
                c1506605oL.h = view;
                TextView textView = c1506605oL.d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                C1489905le.e.clear();
                c1506605oL.wV();
            }
        } else if (!Intrinsics.areEqual(c1506605oL.j, view)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nhz).setActivated(true);
            View view3 = c1506605oL.j;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.nhz)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setActivated(false);
            }
            c1506605oL.j = view;
            c1506605oL.wV();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.fee2.PlayIssuesFragment$initItems$1$1", "com_ss_android_ugc_playerkit_feedback_PlayIssuesFragment$initItems$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        C06VI vrContext = ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null) {
            vrContext.zw();
        }
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).dismiss();
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logDialogClick("immersion", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialog$initView$3", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn1;
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logDialogClick("landscape", !aCListenerS6S0110000_2.z1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("landscape_type", ProfileManager.VERSION)));
        String simpleName = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtLn1 = roomContextLIZLLL.ln1()) != null) {
            interfaceC1162204ZtLn1.setValue(Boolean.TRUE);
        }
        RxBus.LIZJ().LIZ(new C1139804Rd(2, 1));
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialog$initView$4", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        InterfaceC1162704Zy<C059N> interfaceC1162704ZyG5;
        C059N value;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).getDataCenter(), null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1162704ZyG5 = interfaceC1583400rCJLIZ.g5()) != null && (value = interfaceC1162704ZyG5.getValue()) != null) {
            value.Wc();
        }
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).dismiss();
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logDialogClick("exit_vr_model", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        ((VrAudienceControlDialog) aCListenerS6S0110000_2.l0).logVrModeExit();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialog$initView$5", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        int i;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI vrContext = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null && (interfaceC1162204ZtAw0 = vrContext.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        C06VI vrContext2 = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext2 != null) {
            vrContext2.openVrSensor(i ^ 1);
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentClient.setGyroStatusInitial(i);
        }
        if (i != 0) {
            ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).tryShowSensorCloseToast();
        } else {
            ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).tryShowSensorOpenToast();
        }
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).dismiss();
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).logDialogClick("gyroscope", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialogLandscape$initView$1", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialogLandscape$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        boolean zBooleanValue;
        String simpleName;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtKh0;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI vrContext = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null) {
            vrContext.cC0();
        }
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).logDialogClick("restting", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).dismiss();
        C06VI vrContext2 = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        boolean zBooleanValue2 = false;
        if (vrContext2 != null && (interfaceC1162204ZtAw0 = vrContext2.aw0()) != null) {
            zBooleanValue = interfaceC1162204ZtAw0.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        C06VI vrContext3 = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext3 != null && (interfaceC1162204ZtKh0 = vrContext3.kh0()) != null) {
            zBooleanValue2 = interfaceC1162204ZtKh0.getValue().booleanValue();
        }
        C059H.LIZIZ("restting", zBooleanValue, zBooleanValue2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialogLandscape$initView$3", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialogLandscape$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS6S0110000_2 aCListenerS6S0110000_2, View view) {
        String simpleName;
        C06VI vrContext = ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).getVrContext();
        if (vrContext != null) {
            vrContext.zw();
        }
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).dismiss();
        ((VrAudienceControlDialogLandscape) aCListenerS6S0110000_2.l0).logDialogClick("immersion", !aCListenerS6S0110000_2.z1, MapsKt__MapsKt.emptyMap());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0110000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.VrAudienceControlDialogLandscape$initView$4", "com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialogLandscape$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S0110000_2(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
