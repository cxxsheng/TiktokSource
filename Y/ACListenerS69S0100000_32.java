package Y;

import X.AbstractC1582200rAN;
import X.AbstractC1603240riJ;
import X.C06KL;
import X.C0AGY;
import X.C0AXZ;
import X.C0BHO;
import X.C0BZU;
import X.C0XNL;
import X.C1419620mw9;
import X.C1486800ogV;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1577630r30;
import X.C1583640rCh;
import X.C1585050rEy;
import X.C1585350rFS;
import X.C1585400rFX;
import X.C1588720rKt;
import X.C1603280riN;
import X.C1604930rl2;
import X.C1604940rl3;
import X.C1610470rty;
import X.C1612010rwS;
import X.C1612090rwa;
import X.C1612430rx8;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1636310sZe;
import X.C1636340sZh;
import X.C1641710siM;
import X.C1644290smW;
import X.C1644670sn8;
import X.C1646450sq0;
import X.C1650120svv;
import X.C1652030sz0;
import X.C1689206ch;
import X.C17PT;
import X.C1963307fo;
import X.C21198317qk;
import X.C21232417wF;
import X.C2323751Fqs;
import X.C274780Aj3;
import X.C280530AsK;
import X.C300170Biu;
import X.C658270Pl8;
import X.C787120UnT;
import X.C944170aZI;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1576870r1m;
import X.InterfaceC1581650r9U;
import X.InterfaceC1585370rFU;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1614080rzn;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644100smD;
import X.InterfaceC1703006ev;
import X.InterfaceC21236817wx;
import X.InterfaceC824070WEg;
import X.InterfaceC957220auL;
import X.ViewOnClickListenerC1603230riI;
import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.debug.DebugGiftPreviewDebugWidget;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPKTimeDialogFragment;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIFanClubTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickFanClubView;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolAdapter;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleAdapter;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.input.InputDialogFragmentSwitchType;
import com.bytedance.android.livesdk.interactivity.barrage.setting.vs.VSLiveLandscapeBarrageSettingDialog;
import com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatSecondaryFragment;
import com.bytedance.android.livesdk.interactivity.comment.highlight.HighlightData;
import com.bytedance.android.livesdk.interactivity.comment.input.LiveCommonInputDialog;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment;
import com.bytedance.android.livesdk.interactivity.comment.input.framework.InputPanelLayout;
import com.bytedance.android.livesdk.interactivity.comment.input.framework.PanelType;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider;
import com.bytedance.android.livesdk.interactivity.common.business.quickcomment.QuickCommentView;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppbrandHostConstants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ACListenerS69S0100000_32 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$11(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ((LiveInputDialogFragment) aCListenerS69S0100000_32.l0).lambda$new$0(view);
    }

    public static final void onClick$2(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ((SimpleInputDialogFragment) aCListenerS69S0100000_32.l0).lambda$onViewCreated$1(view);
    }

    public static final void onClick$22(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ((InteractPKTimeDialogFragment) aCListenerS69S0100000_32.l0).dismiss();
    }

    public static final void onClick$23(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        InteractPKTimeDialogFragment.initView$lambda$5((InteractPKTimeDialogFragment) aCListenerS69S0100000_32.l0, view);
    }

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
        }
    }

    public ACListenerS69S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$21(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        InterfaceC1581650r9U interfaceC1581650r9U = ((C1583640rCh) aCListenerS69S0100000_32.l0).b;
        if (interfaceC1581650r9U != null) {
            interfaceC1581650r9U.LIZ();
        }
    }

    public static final void onClick$24(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        QuickCommentView quickCommentView = (QuickCommentView) aCListenerS69S0100000_32.l0;
        InterfaceC1576870r1m interfaceC1576870r1m = quickCommentView.c;
        if (interfaceC1576870r1m != null) {
            interfaceC1576870r1m.LIZ(quickCommentView);
        }
    }

    public static final void onClick$0(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$0(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$1(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$1(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$10(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$8(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$12(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$9(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$13(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$10(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$14(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$11(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$15(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$12(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$16(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$13(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$17(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$14(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$18(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$15(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$19(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        TextMessageWidget textMessageWidget = (TextMessageWidget) aCListenerS69S0100000_32.l0;
        if (textMessageWidget.isViewValid()) {
            MobLogger.with(textMessageWidget.context).send("audience_live_message_new_notice", "click");
            textMessageWidget.wh(TextMessageWidget.ListScrollState.NORMAL);
        }
    }

    public static final void onClick$20(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$16(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$25(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$17(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$3(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$2(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$4(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        C1652030sz0 c1652030sz0 = (C1652030sz0) aCListenerS69S0100000_32.l0;
        AbsPanel absPanel = c1652030sz0.b;
        if (absPanel != null && !absPanel.LJII()) {
            C1644670sn8.LJFF(new C1650120svv(c1652030sz0.b, AbsPanel.GiftPanelSelectType.NORMAL_SELECTED, false, false));
        }
    }

    public static final void onClick$5(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$3(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$6(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$4(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$7(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$5(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$8(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$6(aCListenerS69S0100000_32, view);
        }
    }

    public static final void onClick$9(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS69S0100000_32, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS69S0100000_32.class.getName());
            LIZ$7(aCListenerS69S0100000_32, view);
        }
    }

    public static void LIZ$11(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        if (((VideoCommentPreviewFragment) aCListenerS69S0100000_32.l0).bridges != null) {
            InputDialogFragmentSwitchType switchType = InputDialogFragmentSwitchType.SLIDE_RIGHT;
            Intrinsics.checkNotNullParameter(switchType, "switchType");
        }
        VideoCommentPreviewFragment videoCommentPreviewFragment = (VideoCommentPreviewFragment) aCListenerS69S0100000_32.l0;
        AbstractC1582200rAN abstractC1582200rAN = videoCommentPreviewFragment.inputBridge;
        if (abstractC1582200rAN != null) {
            abstractC1582200rAN.LJJI(InputDialogFragmentSwitchType.SLIDE_RIGHT, videoCommentPreviewFragment);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.VideoCommentPreviewFragment$onCreateView$3", "com_bytedance_android_livesdk_interactivity_comment_input_VideoCommentPreviewFragment$onCreateView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String str;
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL;
        AbstractC1582200rAN abstractC1582200rAN = ((ContentSectionProvider) aCListenerS69S0100000_32.l0).LIZ;
        String simpleName = null;
        if (abstractC1582200rAN != null && (c1575450qzULJJJI = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
            str = c1575360qzL.LJ;
        } else {
            str = null;
        }
        ToastUtil.centerToast(str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$ContentSectionController$initBarrageView$3", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_ContentSectionProvider$ContentSectionController$initBarrageView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String str;
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL;
        AbstractC1582200rAN abstractC1582200rAN = ((ContentSectionProvider) aCListenerS69S0100000_32.l0).LIZ;
        String simpleName = null;
        if (abstractC1582200rAN != null && (c1575450qzULJJJI = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
            str = c1575360qzL.LJ;
        } else {
            str = null;
        }
        ToastUtil.centerToast(str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$ContentSectionController$initDanmakuSwitchView$1", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_ContentSectionProvider$ContentSectionController$initDanmakuSwitchView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        ViewOnClickListenerC1603230riI viewOnClickListenerC1603230riI = (ViewOnClickListenerC1603230riI) aCListenerS69S0100000_32.l0;
        ImageView imageView = viewOnClickListenerC1603230riI.f;
        if (imageView != null) {
            boolean z = !imageView.isSelected();
            imageView.setSelected(z);
            viewOnClickListenerC1603230riI.a.setCarnivalBarrageOpen(z);
            viewOnClickListenerC1603230riI.b.storeLocal(viewOnClickListenerC1603230riI.a);
            viewOnClickListenerC1603230riI.Ig();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.set.vs.BarrageSettingBlockWidget$initCarnivalBarrage$1", "com_bytedance_android_livesdk_interactivity_barrage_setting_vs_BarrageSettingBlockWidget$initCarnivalBarrage$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        InputPanelLayout inputPanelLayout = ((LiveCommonInputDialog) aCListenerS69S0100000_32.l0).bottomInputPanelLayout;
        String simpleName = null;
        if (inputPanelLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
            inputPanelLayout = null;
        }
        PanelType currentPanelType = inputPanelLayout.getCurrentPanelType();
        PanelType panelType = PanelType.EMOJI;
        if (currentPanelType == panelType) {
            InputPanelLayout inputPanelLayout2 = ((LiveCommonInputDialog) aCListenerS69S0100000_32.l0).bottomInputPanelLayout;
            if (inputPanelLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                inputPanelLayout2 = null;
            }
            PanelType panelType2 = PanelType.KEYBOARD;
            EditText editText = ((LiveCommonInputDialog) aCListenerS69S0100000_32.l0).inputEditText;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                editText = null;
            }
            inputPanelLayout2.LIZIZ(panelType2, editText);
        } else {
            InputPanelLayout inputPanelLayout3 = ((LiveCommonInputDialog) aCListenerS69S0100000_32.l0).bottomInputPanelLayout;
            if (inputPanelLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomInputPanelLayout");
                inputPanelLayout3 = null;
            }
            EditText editText2 = ((LiveCommonInputDialog) aCListenerS69S0100000_32.l0).inputEditText;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputEditText");
                editText2 = null;
            }
            inputPanelLayout3.LIZIZ(panelType, editText2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.LiveCommonInputDialog$onViewCreated$3", "com_bytedance_android_livesdk_interactivity_comment_input_LiveCommonInputDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$15(Y.ACListenerS69S0100000_32 r4, android.view.View r5) {
        /*
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r1 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r1
            boolean r0 = r1.j
            if (r0 != 0) goto L50
            boolean r2 = r1.LJIILIIL()
            r0 = -2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "landscape"
            X.C1578250r40.LIZIZ(r1, r0, r2)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r0 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r0
            boolean r0 = r0.LJIIJJI()
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r1 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r1
            boolean r0 = r1.p
            if (r0 == 0) goto L2c
            r1.LJII()
            goto L50
        L2c:
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r1 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r1
            boolean r0 = r1.p
            if (r0 == 0) goto L3e
            com.bytedance.android.live.core.widget.HSImageView r1 = r1.c
            if (r1 == 0) goto L3e
            r0 = 2131258702(0x7f086d4e, float:1.8134255E38)
            r1.setActualImageResource(r0)
        L3e:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r0 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r0
            X.0sYi r0 = r0.i
            if (r0 == 0) goto L49
            r0.ya0()
        L49:
            java.lang.Object r1 = r4.l0
            com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider$ContentSectionController r1 = (com.bytedance.android.livesdk.interactivity.comment.newinput.provider.ContentSectionProvider.ContentSectionController) r1
            r0 = 1
            r1.j = r0
        L50:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L9f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9f
            r2.<init>()     // Catch: java.lang.Exception -> L9f
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L9f
            r2.append(r0)     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L9f
            r2.append(r0)     // Catch: java.lang.Exception -> L9f
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L9f
            if (r5 == 0) goto L82
            goto L84
        L82:
            r0 = 0
            goto L8c
        L84:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L9f
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L9f
        L8c:
            r2.append(r0)     // Catch: java.lang.Exception -> L9f
            r2.append(r1)     // Catch: java.lang.Exception -> L9f
            r2.append(r3)     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L9f
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L9f
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L9f
            return
        L9f:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.int.com4.new18.pro4.ContentSectionProvider$ContentSectionController$initDanmakuSwitchView$3"
            java.lang.String r2 = "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_ContentSectionProvider$ContentSectionController$initDanmakuSwitchView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS69S0100000_32.LIZ$15(Y.ACListenerS69S0100000_32, android.view.View):void");
    }

    public static void LIZ$16(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        AudioChatTextMessage audioChatTextMessageInvoke = ((C1588720rKt) aCListenerS69S0100000_32.l0).f.invoke();
        String simpleName = null;
        if (audioChatTextMessageInvoke != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Audio Message Send Failed Click Audio Path Empty: ");
            sb.append(TextUtils.isEmpty(((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioPath()));
            C944170aZI.LIZJ(StringBuilderCache.release(sb));
            String audioPath = ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioPath();
            if (audioPath != null && audioPath.length() > 0) {
                RxBus.LIZJ().LIZ(new C300170Biu(audioPath, ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).getAudioDuration(), ((IAudioChatMessage) audioChatTextMessageInvoke.LIZIZ).isAnchorAsrResult()));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.vie.AudioTextMessageViewHolderV2$onFailureClickListener$2$1", "com_bytedance_android_livesdk_interactivity_textmessage_viewholder_AudioTextMessageViewHolderV2$onFailureClickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        IRoom iRoom;
        InterfaceC1644100smD paidLiveService;
        String gift;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus.IOffReason offReason;
        DataCenter dataCenter = ((FastGiftViewV3) aCListenerS69S0100000_32.l0).x;
        String simpleName = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        } else {
            iRoom = null;
        }
        if (((FastGiftViewV3) aCListenerS69S0100000_32.l0).w.Zk1() || ((iRoom != null && iRoom.isMediaRoom()) || (paidLiveService = ((FastGiftViewV3) aCListenerS69S0100000_32.l0).getPaidLiveService()) == null || !paidLiveService.fq())) {
            ((FastGiftViewV3) aCListenerS69S0100000_32.l0).LJI(1);
        } else {
            FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aCListenerS69S0100000_32.l0;
            if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && (offReason = roomAuthStatus.getOffReason()) != null) {
                gift = offReason.getGift();
            } else {
                gift = null;
            }
            fastGiftViewV3.getClass();
            if (gift != null) {
                C21198317qk.LIZIZ(gift, 0);
            }
            FastGiftViewV3 fastGiftViewV32 = (FastGiftViewV3) aCListenerS69S0100000_32.l0;
            boolean z = fastGiftViewV32.k;
            long jBl1 = fastGiftViewV32.w.bl1();
            GiftManagerKt.LIZ.getClass();
            C1644290smW.LJ(z, jBl1, GiftManagerKt.LJIL(), 1, ((FastGiftViewV3) aCListenerS69S0100000_32.l0).w.f6455m);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fas2.FastGiftViewV3$initView$1", "com_bytedance_android_livesdk_gift_fastgift_FastGiftViewV3$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        FansClubEntranceParams.Page page;
        InterfaceC957220auL interfaceC957220auLSD;
        String simpleName;
        GiftMVIFanClubTopView giftMVIFanClubTopView = (GiftMVIFanClubTopView) aCListenerS69S0100000_32.l0;
        InterfaceC1614080rzn interfaceC1614080rzn = giftMVIFanClubTopView.LJIJJLI;
        if (interfaceC1614080rzn != null && interfaceC1614080rzn.Cp() == FansClubUserStatus.Inactive.getValue() && C1419620mw9.LIZ(giftMVIFanClubTopView.LJIJJ.LIZLLL())) {
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(giftMVIFanClubTopView.LJII, giftMVIFanClubTopView.LJIJJ.LIZLLL());
        } else {
            if (C1646450sq0.LIZJ()) {
                page = FansClubEntranceParams.Page.FansClub;
            } else {
                page = FansClubEntranceParams.Page.Default;
            }
            InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
            if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "bar_guide", (String) null, (FansClubEntranceParams.Entrance) null, false, (String) null, 250))) != null) {
                interfaceC957220auLSD.show();
            }
            giftMVIFanClubTopView.LJIILJJIL(new ClickFanClubView());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.top.GiftMVIFanClubTopView$delayInit$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_topview_GiftMVIFanClubTopView$delayInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        List<Widget> list;
        BarrageSetting defaultSetting = ((VSLiveLandscapeBarrageSettingDialog) aCListenerS69S0100000_32.l0).getDefaultSetting();
        VSLiveLandscapeBarrageSettingDialog vSLiveLandscapeBarrageSettingDialog = (VSLiveLandscapeBarrageSettingDialog) aCListenerS69S0100000_32.l0;
        vSLiveLandscapeBarrageSettingDialog.mSetting = defaultSetting;
        vSLiveLandscapeBarrageSettingDialog.storeLocal(defaultSetting);
        WidgetManager widgetManager = ((VSLiveLandscapeBarrageSettingDialog) aCListenerS69S0100000_32.l0).widgetManager;
        if (widgetManager != null && (list = widgetManager.widgets) != null) {
            for (Widget widget : list) {
                if (widget instanceof AbstractC1603240riJ) {
                    ((AbstractC1603240riJ) widget).Jg(defaultSetting);
                }
            }
        }
        RxBus.LIZJ().LIZ(new C1603280riN(defaultSetting));
        ToastUtil.centerToast("已恢复默认设置");
        ((VSLiveLandscapeBarrageSettingDialog) aCListenerS69S0100000_32.l0).sendBarrageSettingDefaultClick();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.set.vs.VSLiveLandscapeBarrageSettingDialog$initView$3", "com_bytedance_android_livesdk_interactivity_barrage_setting_vs_VSLiveLandscapeBarrageSettingDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        C1585350rFS c1585350rFS = ((C1585400rFX) aCListenerS69S0100000_32.l0).f;
        if (c1585350rFS != null) {
            c1585350rFS.LIZLLL = true;
            InterfaceC1585370rFU interfaceC1585370rFU = c1585350rFS.LJFF;
            if (interfaceC1585370rFU != null) {
                interfaceC1585370rFU.ig(c1585350rFS);
            }
        }
        ((C1585400rFX) aCListenerS69S0100000_32.l0).e.setChecked(true);
        C1585400rFX c1585400rFX = (C1585400rFX) aCListenerS69S0100000_32.l0;
        c1585400rFX.c.setPivotX(r1.getWidth());
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(c1585400rFX, 671);
        ManyAnimator.Companion.getClass();
        ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS916S0100000_32, C1610470rty.LIZ());
        c1585400rFX.g = controllerLIZIZ;
        controllerLIZIZ.LIZJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.w.inv.ada.InviteeUserRecommendItemViewBinder$ItemViewHolder$3", "com_bytedance_android_livesdk_interactivity_chatchannel_widget_invite_adapter_InviteeUserRecommendItemViewBinder$ItemViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        if (!((FrequentChatSecondaryFragment) aCListenerS69S0100000_32.l0).callback.LJJJJI()) {
            ((FrequentChatSecondaryFragment) aCListenerS69S0100000_32.l0).trySaveChatContent();
            C1577630r30.LIZ("livesdk_common_comment_edit_panel_click", Boolean.valueOf(((FrequentChatSecondaryFragment) aCListenerS69S0100000_32.l0).panelBridge.LJJJLZIJ()), MapsKt__MapsKt.mapOf(TuplesKt.to("status", "save"), TuplesKt.to("edit_status", ((FrequentChatSecondaryFragment) aCListenerS69S0100000_32.l0).getEditStatus())));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.fre16.v.FrequentChatSecondaryFragment$textWatcher$1$afterTextChanged$1", "com_bytedance_android_livesdk_interactivity_comment_frequentchat_view_FrequentChatSecondaryFragment$textWatcher$1$afterTextChanged$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.bytedance.android.live.core.resources.IAssetsModel] */
    public static void LIZ$0(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String string;
        boolean z;
        C0BHO c0bho;
        IAssetsModel iAssetsModel;
        InputMethodManager inputMethodManager;
        Editable text;
        EditText editText = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).b;
        String simpleName = null;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        ?? Wa = 1;
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C21198317qk.LIZIZ("请填写正确的资源ID", 0);
        } else {
            try {
                Wa = C1636310sZe.LIZ().Wa(Long.parseLong(string));
                iAssetsModel = Wa;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.deb.DebugGiftPreviewDebugWidget$onInit$3", "com_bytedance_android_debug_DebugGiftPreviewDebugWidget$onInit$3__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C0BHO c0bho2 = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).f;
                if (c0bho2 != null && c0bho2.getItemCount() == Wa && (c0bho = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).f) != null && ((ArrayList) c0bho.b).size() > 0) {
                    iAssetsModel = (IAssetsModel) ((ArrayList) c0bho.b).get(0);
                }
            }
            if (iAssetsModel != null) {
                DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget = (DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0;
                EditText editText2 = debugGiftPreviewDebugWidget.b;
                if (editText2 != null) {
                    Context context = debugGiftPreviewDebugWidget.k;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context = null;
                    }
                    Object systemService = context.getSystemService("input_method");
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    }
                }
                RadioGroup radioGroup = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).a;
                if (radioGroup != null && radioGroup.getCheckedRadioButtonId() == R.id.kgg) {
                    InterfaceC21236817wx interfaceC21236817wxLIZ = C1636310sZe.LIZ();
                    DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget2 = (DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0;
                    debugGiftPreviewDebugWidget2.getClass();
                    interfaceC21236817wxLIZ.Hc0(iAssetsModel, new C1636340sZh(debugGiftPreviewDebugWidget2), 10);
                } else {
                    RadioGroup radioGroup2 = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).a;
                    if (radioGroup2 != null && radioGroup2.getCheckedRadioButtonId() == R.id.kgh) {
                        InterfaceC21236817wx interfaceC21236817wxLIZ2 = C1636310sZe.LIZ();
                        DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget3 = (DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0;
                        debugGiftPreviewDebugWidget3.getClass();
                        interfaceC21236817wxLIZ2.Hc0(iAssetsModel, new C1636340sZh(debugGiftPreviewDebugWidget3), 20);
                    } else {
                        RadioGroup radioGroup3 = ((DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0).a;
                        if (radioGroup3 != null && radioGroup3.getCheckedRadioButtonId() == R.id.kgi) {
                            InterfaceC21236817wx interfaceC21236817wxLIZ3 = C1636310sZe.LIZ();
                            DebugGiftPreviewDebugWidget debugGiftPreviewDebugWidget4 = (DebugGiftPreviewDebugWidget) aCListenerS69S0100000_32.l0;
                            debugGiftPreviewDebugWidget4.getClass();
                            interfaceC21236817wxLIZ3.Hc0(iAssetsModel, new C1636340sZh(debugGiftPreviewDebugWidget4), 30);
                        } else {
                            C21198317qk.LIZIZ("请选择编码格式", 0);
                        }
                    }
                }
            } else {
                C21198317qk.LIZIZ("请填写正确的资源ID", 0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.deb.DebugGiftPreviewDebugWidget$onInit$3", "com_bytedance_android_debug_DebugGiftPreviewDebugWidget$onInit$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String userId;
        String strLIZIZ;
        Integer value;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value2;
        IRoom room;
        RoomAvator roomAvatorLIZJ;
        IBaseUser owner;
        InterfaceC1703006ev border;
        IBaseUser owner2;
        IRoom room2 = ((C1612090rwa) aCListenerS69S0100000_32.l0).getRoom();
        if (room2 == null || (owner2 = room2.getOwner()) == null || (userId = owner2.getIdString()) == null) {
            userId = "0";
        }
        IRoom room3 = ((C1612090rwa) aCListenerS69S0100000_32.l0).getRoom();
        if (room3 == null || (owner = room3.getOwner()) == null || (border = owner.getBorder()) == null || (strLIZIZ = ((C0AXZ) border).LIZIZ()) == null) {
            strLIZIZ = "";
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, ((C1612090rwa) aCListenerS69S0100000_32.l0).getDataCenter());
        if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value2 = templateContext.getValue()) != null && value2.canTemplateElementLoad("anchor_avatar") && ((room = ((C1612090rwa) aCListenerS69S0100000_32.l0).getRoom()) == null || (roomAvatorLIZJ = C0AGY.LIZJ(room)) == null || (userId = roomAvatorLIZJ.getUserId()) == null)) {
            userId = "0";
        }
        C1612430rx8 c1612430rx8 = ((C1612090rwa) aCListenerS69S0100000_32.l0).e;
        String simpleName = null;
        if (c1612430rx8 != null && C280530AsK.LIZIZ(userId)) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(userId);
            userProfileEvent.mSource = "anchor_profile";
            userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
            userProfileEvent.setReportType("data_card_anchor");
            userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_USER_INFO));
            userProfileEvent.wearId = strLIZIZ;
            ElementMiddleVM elementMiddleVMNg0 = c1612430rx8.a.LIZ().ng0();
            if (((Boolean) ((InterfaceC1162304Zu) elementMiddleVMNg0.k.LIZ(elementMiddleVMNg0, ElementMiddleVM.n[9])).getValue()).booleanValue()) {
                userProfileEvent.addProfileClickUserExtraLog("is_announce_show", ProfileManager.VERSION);
            } else {
                userProfileEvent.addProfileClickUserExtraLog("is_announce_show", "0");
            }
            RxBus.LIZJ().LIZ(userProfileEvent);
            ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).userInfoAutoAntiDeterioration();
            Integer value3 = C0BZU.LIZ.getValue();
            if (value3 != null && value3.intValue() == 2 && (value = C1612010rwS.LIZ.getValue()) != null && value.intValue() == 1) {
                String str = C787120UnT.LIZ;
                Intrinsics.checkNotNull(str);
                C2323751Fqs c2323751Fqs = new C2323751Fqs("shop_card_slice", str);
                IDSLManagerService iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class);
                if (iDSLManagerService != null && !iDSLManagerService.hasLocalGlobalCache(c2323751Fqs)) {
                    ALogger.i("Live_LynxAir", "start preload.");
                    AnnieXApi.INSTANCE.preloadTemplate(str, false, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.el.UserInfoBasicElement$onInit$1", "com_bytedance_android_live_room_navi_userinfo_p_element_UserInfoBasicElement$onInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String userId;
        final FragmentActivity fragmentActivityLJJIJIIJIL;
        ((C1585050rEy) aCListenerS69S0100000_32.l0).LJIIIZ(true);
        List<HighlightData> list = ((C1585050rEy) aCListenerS69S0100000_32.l0).r;
        String simpleName = null;
        if (list != null && (!list.isEmpty())) {
            final C1585050rEy c1585050rEy = (C1585050rEy) aCListenerS69S0100000_32.l0;
            HighlightData highlightData = list.get(c1585050rEy.f3463m.a);
            String strValueOf = String.valueOf(highlightData.b);
            IBaseUser iBaseUserLJII = c1585050rEy.LJII();
            if (iBaseUserLJII == null || (userId = iBaseUserLJII.getUserId()) == null) {
                userId = "";
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_comment_highlight_publish_click", MapsKt__MapsKt.mapOf(TuplesKt.to("highlights_content_id", strValueOf), TuplesKt.to("click_area", "btn"), TuplesKt.to("anchor_id", userId), TuplesKt.to("tag_name", String.valueOf(highlightData.i))), IRoom.class, C274780Aj3.class);
            final HighlightData highlightData2 = list.get(c1585050rEy.f3463m.a);
            List<String> list2 = highlightData2.d;
            if (list2 != null && (fragmentActivityLJJIJIIJIL = c1585050rEy.c.LJJIJIIJIL()) != null) {
                ArrayList arrayList = new ArrayList();
                int size = list2.size();
                String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = "";
                }
                ((ArrayList) c1585050rEy.f3464t).clear();
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = list2.get(i2);
                    if (str != null && str.length() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1585050rEy.v);
                        sb.append(File.separator);
                        sb.append(i2);
                        sb.append('_');
                        sb.append(Uri.parse(str).getLastPathSegment());
                        String strRelease = StringBuilderCache.release(sb);
                        arrayList.add(new Pair(str, strRelease));
                        strArr[i2] = strRelease;
                        ((ArrayList) c1585050rEy.f3464t).add(i2, strRelease);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1585050rEy.v);
                sb2.append(File.separator);
                sb2.append(System.currentTimeMillis());
                sb2.append("_highlight.mp4");
                final String strRelease2 = StringBuilderCache.release(sb2);
                ((ArrayList) c1585050rEy.f3464t).add(strRelease2);
                Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(arrayList, 2));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                Observable observableSubscribeOn = Observable.create(new AOSubscribeS80S1100000_3(strArr, strRelease2, 1)).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                c1585050rEy.o = Observable.concat(observableCreate, observableSubscribeOn).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(262), 312), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1585050rEy, 697), 312), new Action() { // from class: X.0rEz
                    /* JADX WARN: Type inference failed for: r13v0, types: [X.0rF0] */
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        String nickName;
                        String userId2;
                        IMiddlewareUserCenter iMiddlewareUserCenterUser;
                        IBaseUser currentUser;
                        IBaseUser iBaseUserLJII2 = c1585050rEy.LJII();
                        String str2 = "";
                        if (iBaseUserLJII2 == null || (nickName = iBaseUserLJII2.getNickName()) == null) {
                            nickName = "";
                        }
                        ALogger.d("HighlightBacktrackUtil", "下载完成，正在吊起编辑页");
                        c1585050rEy.LJIIIIZZ(true);
                        String strRelease3 = highlightData2.i;
                        String idString = null;
                        if (strRelease3 == null || strRelease3.length() <= 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(nickName);
                            sb3.append("的高光瞬间");
                            strRelease3 = StringBuilderCache.release(sb3);
                        }
                        IBaseUser iBaseUserLJII3 = c1585050rEy.LJII();
                        if (iBaseUserLJII3 == null || (userId2 = iBaseUserLJII3.getUserId()) == null) {
                            userId2 = "";
                        }
                        String strValueOf2 = String.valueOf(c1585050rEy.b.LJJJJIZL());
                        String strValueOf3 = String.valueOf(highlightData2.b);
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                            idString = currentUser.getIdString();
                        }
                        String strValueOf4 = String.valueOf(idString);
                        String str3 = highlightData2.g;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        final C1585050rEy c1585050rEy2 = c1585050rEy;
                        C0KK3 c0kk3 = new C0KK3(strRelease2, fragmentActivityLJJIJIIJIL, userId2, nickName, strValueOf3, strValueOf2, strValueOf4, strRelease3, str2, new InterfaceC500250Jcq() { // from class: X.0rF0
                            @Override // X.InterfaceC500250Jcq
                            public final void LIZ(int i3) {
                                if (i3 == 1) {
                                    ToastUtil.centerToast("发布失败");
                                }
                                c1585050rEy2.LJIIIIZZ(false);
                                C0HR4.LIZ(c1585050rEy2.f3464t);
                            }
                        });
                        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                        if (iMiddlewareHostBusiness != null) {
                            iMiddlewareHostBusiness.openEditAndPublishPage(c0kk3);
                        }
                        c1585050rEy.LJIIIZ(false);
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS69S0100000_32.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.pro4.MarkHighlightController$init$1", "com_bytedance_android_livesdk_interactivity_comment_newinput_provider_MarkHighlightController$init$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        DataCenter dataCenter;
        IRoom iRoom;
        IRoom iRoom2;
        InterfaceC1613830rzO roomExpService;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJIJL;
        aCListenerS69S0100000_32.getClass();
        if (view.getTag() != null && (view.getTag() instanceof C1604930rl2)) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomExpService = iRoomContextService.getRoomExpService(((C1604940rl3) aCListenerS69S0100000_32.l0).a, 0L)) != null && (interfaceC1162704ZyLJJIJL = roomExpService.LJJIJL()) != null && interfaceC1162704ZyLJJIJL.getValue() != null && interfaceC1162704ZyLJJIJL.getValue().booleanValue()) {
                ALogger.i("AudienceListAdapter", "主播昵称正在临态模式展示，在线人数头像不可点击");
            } else {
                C1604940rl3 c1604940rl3 = (C1604940rl3) aCListenerS69S0100000_32.l0;
                if (c1604940rl3.d != null && C06KL.LIZIZ(c1604940rl3.a)) {
                    ((C1604940rl3) aCListenerS69S0100000_32.l0).d.onShow();
                } else {
                    if (((C1604940rl3) aCListenerS69S0100000_32.l0).g) {
                        HashMap map = new HashMap();
                        map.put("event_belong", "live_take");
                        map.put("event_type", "click");
                        map.put("event_page", "live_take_detail");
                        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "top_online_pic");
                        MiddlewareLiveLogger.inst().sendLog("pm_live_take_anchor_c_audience", map, new RemoveStagingFlagLog());
                    }
                    DataCenter dataCenter2 = ((C1604940rl3) aCListenerS69S0100000_32.l0).a;
                    if ((dataCenter2 == null || (iRoom2 = (IRoom) dataCenter2.get("data_room", (String) null)) == null || !iRoom2.isKoiRoom()) && ((dataCenter = ((C1604940rl3) aCListenerS69S0100000_32.l0).a) == null || (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) == null || !iRoom.isStar())) {
                        C1604930rl2 c1604930rl2 = (C1604930rl2) view.getTag();
                        if (c1604930rl2.LIZJ) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a7c6));
                        } else {
                            UserProfileEvent userProfileEvent = new UserProfileEvent(c1604930rl2.LIZ.getIdString());
                            userProfileEvent.mSource = "top_single_room_rank";
                            userProfileEvent.setClickUserPosition("top_single_room_rank");
                            userProfileEvent.order = c1604930rl2.LIZIZ;
                            if (c1604930rl2.LIZ.getBorder() != null && ((C0AXZ) c1604930rl2.LIZ.getBorder()).LIZIZ() != null) {
                                userProfileEvent.wearId = ((C0AXZ) c1604930rl2.LIZ.getBorder()).LIZIZ();
                            }
                            RxBus.LIZJ().LIZ(userProfileEvent);
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS69S0100000_32.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.ada.AudienceListAdapter$1", "com_bytedance_android_live_room_adapter_AudienceListAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        String str;
        IRoom room;
        UgcGiftPoolAdapter.InteractGiftViewHolder interactGiftViewHolder = (UgcGiftPoolAdapter.InteractGiftViewHolder) aCListenerS69S0100000_32.l0;
        UgcGiftPoolAdapter ugcGiftPoolAdapter = interactGiftViewHolder.g;
        Iterator it = ((ArrayList) ugcGiftPoolAdapter.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C21232417wF c21232417wF = (C21232417wF) next;
            if (c21232417wF.LJFF) {
                c21232417wF.LJFF = false;
                ugcGiftPoolAdapter.notifyItemChanged(i);
            }
            i = i2;
        }
        C21232417wF c21232417wF2 = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(interactGiftViewHolder.g.c, interactGiftViewHolder.getAdapterPosition());
        if (c21232417wF2 != null) {
            UgcGiftPoolAdapter ugcGiftPoolAdapter2 = interactGiftViewHolder.g;
            interactGiftViewHolder.h2(true, c21232417wF2);
            C1641710siM c1641710siM = C1641710siM.LIZ;
            int i3 = ugcGiftPoolAdapter2.g;
            String request_page = ugcGiftPoolAdapter2.h;
            long j = c21232417wF2.LIZ;
            int adapterPosition = interactGiftViewHolder.getAdapterPosition();
            c1641710siM.getClass();
            Intrinsics.checkNotNullParameter(request_page, "request_page");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i4 = (adapterPosition / 4) + 1;
            int i5 = (adapterPosition % 4) + 1;
            if (i3 == 1) {
                str = "live_take_page";
            } else {
                str = "live";
            }
            linkedHashMap.put("event_page", str);
            linkedHashMap.put("request_page", request_page);
            linkedHashMap.put("gift_id", String.valueOf(j));
            linkedHashMap.put("row_location", String.valueOf(i4));
            linkedHashMap.put("column_location", String.valueOf(i5));
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ != null && (room = interfaceC1642330sjMLJIIIZ.getRoom()) != null) {
                linkedHashMap.put("anchor_id", room.getAnchorId());
                linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
                C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_library_gift_click", linkedHashMap);
            } else {
                linkedHashMap.put("live_type", "video_live");
                linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
                C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_library_gift_click", linkedHashMap);
            }
        }
        RecyclerView.LayoutManager layoutManager = interactGiftViewHolder.g.a.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            layoutManager.smoothScrollToPosition(interactGiftViewHolder.g.a, new RecyclerView.State(), interactGiftViewHolder.getAdapterPosition());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.v.UgcGiftPoolAdapter$InteractGiftViewHolder$1", "com_bytedance_android_livesdk_gift_platform_core_preview_view_UgcGiftPoolAdapter$InteractGiftViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS69S0100000_32 aCListenerS69S0100000_32, View view) {
        String simpleName;
        String str;
        IRoom room;
        UgcGiftSaleAdapter.InteractGiftViewHolder interactGiftViewHolder = (UgcGiftSaleAdapter.InteractGiftViewHolder) aCListenerS69S0100000_32.l0;
        UgcGiftSaleAdapter ugcGiftSaleAdapter = interactGiftViewHolder.g;
        Iterator it = ((ArrayList) ugcGiftSaleAdapter.d).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C21232417wF c21232417wF = (C21232417wF) next;
            if (c21232417wF.LJFF) {
                c21232417wF.LJFF = false;
                ugcGiftSaleAdapter.notifyItemChanged(i);
            }
            i = i2;
        }
        C21232417wF c21232417wF2 = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(interactGiftViewHolder.g.d, interactGiftViewHolder.getAdapterPosition());
        if (c21232417wF2 != null) {
            UgcGiftSaleAdapter ugcGiftSaleAdapter2 = interactGiftViewHolder.g;
            interactGiftViewHolder.h2(true, c21232417wF2);
            C1641710siM c1641710siM = C1641710siM.LIZ;
            int i3 = ugcGiftSaleAdapter2.g;
            String request_page = ugcGiftSaleAdapter2.h;
            long j = c21232417wF2.LIZ;
            int adapterPosition = interactGiftViewHolder.getAdapterPosition();
            c1641710siM.getClass();
            Intrinsics.checkNotNullParameter(request_page, "request_page");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i4 = (adapterPosition / 4) + 1;
            int i5 = (adapterPosition % 4) + 1;
            if (i3 == 1) {
                str = "live_take_page";
            } else {
                str = "live";
            }
            linkedHashMap.put("event_page", str);
            linkedHashMap.put("request_page", request_page);
            linkedHashMap.put("gift_id", String.valueOf(j));
            linkedHashMap.put("row_location", String.valueOf(i4));
            linkedHashMap.put("column_location", String.valueOf(i5));
            InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
            if (interfaceC1642330sjMLJIIIZ != null && (room = interfaceC1642330sjMLJIIIZ.getRoom()) != null) {
                linkedHashMap.put("anchor_id", room.getAnchorId());
                linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
                C1641710siM.LIZJ("livesdk_interactive_gift_panel_gift_click", linkedHashMap);
            } else {
                linkedHashMap.put("live_type", "video_live");
                linkedHashMap.put("anchor_id", ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
                C1641710siM.LIZLLL("livesdk_interactive_gift_panel_gift_click", linkedHashMap);
            }
        }
        RecyclerView.LayoutManager layoutManager = interactGiftViewHolder.g.b.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && interactGiftViewHolder.getAdapterPosition() != -1) {
            layoutManager.smoothScrollToPosition(interactGiftViewHolder.g.b, new RecyclerView.State(), interactGiftViewHolder.getAdapterPosition());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS69S0100000_32.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.pre2.v.UgcGiftSaleAdapter$InteractGiftViewHolder$1", "com_bytedance_android_livesdk_gift_platform_core_preview_view_UgcGiftSaleAdapter$InteractGiftViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
