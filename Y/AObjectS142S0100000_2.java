package Y;

import X.C04AB;
import X.C04MS;
import X.C04QQ;
import X.C04QX;
import X.C04WM;
import X.C04WN;
import X.C04WQ;
import X.C04ZP;
import X.C05M4;
import X.C05OK;
import X.C0B8F;
import X.C0B8J;
import X.C0XX7;
import X.C0YN2;
import X.C1022690cbw;
import X.C1114804Hn;
import X.C1114904Ho;
import X.C1115404Ht;
import X.C1116204Ib;
import X.C1116504Ie;
import X.C1121804Kf;
import X.C1125804Lt;
import X.C1141704Rw;
import X.C1141904Ry;
import X.C1365405Fx;
import X.C1373805Jd;
import X.C1373905Je;
import X.C1384470m1S;
import X.C1393005Qn;
import X.C1393305Qq;
import X.C1403605Up;
import X.C1412505Ya;
import X.C1412605Yb;
import X.C1417705a0;
import X.C1417905a2;
import X.C1462205hB;
import X.C1477205jb;
import X.C1494905mS;
import X.C1498605n3;
import X.C1499105n8;
import X.C1620306Fy;
import X.C1621630sBy;
import X.C1720320ul9;
import X.C1745020vOz;
import X.C17M1;
import X.C1808506vw;
import X.C1836570xme;
import X.C1B9D;
import X.C2359291HGy;
import X.C270180Abd;
import X.C289910BHu;
import X.C342750DPa;
import X.C357840Dtj;
import X.C430550Gni;
import X.C564870Lys;
import X.C565300LzZ;
import X.C568660MBx;
import X.C782980Ugn;
import X.RunnableC564970Lz2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCaller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.presenter.HeaderPresenter;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBgBroadcastShellFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomMetrics;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.widget.RevFeedViewHandleWidget;
import com.bytedance.android.livesdk.commerce.LiveGoodsDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchDialogFragment;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.select.LiveFlashMultiSelectDialogFragment;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.ResolutionServiceWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.SwitchResolutionResult;
import com.bytedance.android.ui.ec.widget.titlebar.ECTitleBar;
import com.bytedance.commerce.base.util.KeyboardUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionDialogV2;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiState;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingPanelFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dialog.EditFastReplyDialogActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.view.ActionBarCountDownTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard.RecommendGroupInviteCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.RecommendGroupInviteCardViewHolder;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.longervideo.landscape.split.module.SpiltRelatedVideoListPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.LandscapeSplitMixTabPresenter;
import com.ss.android.ugc.aweme.modules.videoInfo.panel.LongVideoSeriesDialogPanel;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiSingleFeedCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentCommitResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentActivity;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import com.ss.android.ugc.aweme.profile.api.AuditExtraInfoResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseSupplementaryFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationMultiLoraChooseActivity;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.PlayProgressStruct;
import io.reactivex.ObservableEmitter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class AObjectS142S0100000_2 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$23(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((LivePlayFragment) aObjectS142S0100000_2.l0).lambda$onViewCreated$38((KVData) obj);
    }

    public static final void onChanged$35(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((LivePlayFragment) aObjectS142S0100000_2.l0).lambda$onViewCreated$39((KVData) obj);
    }

    public static final void onChanged$36(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((LivePlayFragment) aObjectS142S0100000_2.l0).lambda$observeHideInteractionEventHub$32(obj);
    }

    public static final void onChanged$41(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((LivePlayFragment) aObjectS142S0100000_2.l0).lambda$onEvent$102((KVData) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
            case 65:
                onChanged$65(this, obj);
                break;
            case 66:
                onChanged$66(this, obj);
                break;
            case 67:
                onChanged$67(this, obj);
                break;
            case 68:
                onChanged$68(this, obj);
                break;
            case 69:
                onChanged$69(this, obj);
                break;
            case 70:
                onChanged$70(this, obj);
                break;
            case 71:
                onChanged$71(this, obj);
                break;
            case 72:
                onChanged$72(this, obj);
                break;
            case 73:
                onChanged$73(this, obj);
                break;
            case 74:
                onChanged$74(this, obj);
                break;
            case 75:
                onChanged$75(this, obj);
                break;
            case 76:
                onChanged$76(this, obj);
                break;
            case 77:
                onChanged$77(this, obj);
                break;
            case 78:
                onChanged$78(this, obj);
                break;
            case 79:
                onChanged$79(this, obj);
                break;
            case 80:
                onChanged$80(this, obj);
                break;
            case 81:
                onChanged$81(this, obj);
                break;
            case 82:
                onChanged$82(this, obj);
                break;
            case 83:
                onChanged$83(this, obj);
                break;
            case 84:
                onChanged$84(this, obj);
                break;
            case 85:
                onChanged$85(this, obj);
                break;
            case 86:
                onChanged$86(this, obj);
                break;
            case 87:
                onChanged$87(this, obj);
                break;
            case 88:
                onChanged$88(this, obj);
                break;
            case 89:
                onChanged$89(this, obj);
                break;
            case 90:
                onChanged$90(this, obj);
                break;
            case 91:
                onChanged$91(this, obj);
                break;
            case 92:
                onChanged$92(this, obj);
                break;
            case 93:
                onChanged$93(this, obj);
                break;
            case 94:
                onChanged$94(this, obj);
                break;
            case 95:
                onChanged$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onChanged$96(this, obj);
                break;
            case 97:
                onChanged$97(this, obj);
                break;
            case 98:
                onChanged$98(this, obj);
                break;
            case 99:
                onChanged$99(this, obj);
                break;
            case 100:
                onChanged$100(this, obj);
                break;
            case 101:
                onChanged$101(this, obj);
                break;
            case 102:
                onChanged$102(this, obj);
                break;
            case 103:
                onChanged$103(this, obj);
                break;
            case 104:
                onChanged$104(this, obj);
                break;
            case 105:
                onChanged$105(this, obj);
                break;
            case 106:
                onChanged$106(this, obj);
                break;
            case 107:
                onChanged$107(this, obj);
                break;
            case 108:
                onChanged$108(this, obj);
                break;
            case 109:
                onChanged$109(this, obj);
                break;
            case 110:
                onChanged$110(this, obj);
                break;
            case 111:
                onChanged$111(this, obj);
                break;
            case 112:
                onChanged$112(this, obj);
                break;
            case 113:
                onChanged$113(this, obj);
                break;
            case 114:
                onChanged$114(this, obj);
                break;
            case 115:
                onChanged$115(this, obj);
                break;
            case 116:
                onChanged$116(this, obj);
                break;
            case 117:
                onChanged$117(this, obj);
                break;
            case 118:
                onChanged$118(this, obj);
                break;
        }
    }

    public static final void onChanged$117(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((C1114804Hn) aObjectS142S0100000_2.l0).LJIJJ();
    }

    public static final void onChanged$4(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((PreviewCategoryDialog) aObjectS142S0100000_2.l0).backToSelectFragment();
    }

    public static final void onChanged$54(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((ObservableEmitter) aObjectS142S0100000_2.l0).onNext(obj);
    }

    public static final void onChanged$55(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((ObservableEmitter) aObjectS142S0100000_2.l0).onNext(obj);
    }

    public static final void onChanged$6(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((KtvMusicFeedbackDialog) aObjectS142S0100000_2.l0).dismissWithoutBack();
    }

    public static final void onChanged$89(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((LongVideoSeriesDialogPanel) aObjectS142S0100000_2.l0).dismissAllowingStateLoss();
    }

    public static final void onChanged$91(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((C1477205jb) aObjectS142S0100000_2.l0).LLLILZ();
    }

    public AObjectS142S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((Function2) aObjectS142S0100000_2.l0).invoke("resume", null);
    }

    public static final void onChanged$10(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        DataCenter dataCenter = ((LivePlayerWidget) aObjectS142S0100000_2.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_is_current_in_background", Boolean.TRUE);
        }
    }

    public static final void onChanged$102(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String str = (String) obj;
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(str);
        abstractSearchViewContainer.N = str;
    }

    public static final void onChanged$11(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        DataCenter dataCenter = ((LivePlayerWidget) aObjectS142S0100000_2.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_is_current_in_background", Boolean.FALSE);
        }
    }

    public static final void onChanged$19(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C04QQ) aObjectS142S0100000_2.l0).LIZIZ();
        }
    }

    public static final void onChanged$2(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((Function2) aObjectS142S0100000_2.l0).invoke("ended", null);
    }

    public static final void onChanged$3(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        PreviewCategoryDialog previewCategoryDialog = (PreviewCategoryDialog) aObjectS142S0100000_2.l0;
        previewCategoryDialog.goToFragment(previewCategoryDialog.getMCategorySearchFragment());
    }

    public static final void onChanged$37(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ViewGroup viewGroup;
        if (obj != null && (viewGroup = ((C1808506vw) aObjectS142S0100000_2.l0).j) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public static final void onChanged$5(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        PreviewCategoryDialog previewCategoryDialog = (PreviewCategoryDialog) aObjectS142S0100000_2.l0;
        previewCategoryDialog.goToFragment(previewCategoryDialog.getMCategoryEditFragment());
    }

    public static final void onChanged$52(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LiveFlashMultiSelectDialogFragment) aObjectS142S0100000_2.l0).dismiss();
        }
    }

    public static final void onChanged$56(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).Jg();
        }
    }

    public static final void onChanged$57(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).Jg();
        }
    }

    public static final void onChanged$7(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ShelfManagementActivity) aObjectS142S0100000_2.l0).finish();
        }
    }

    public static final void onChanged$77(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C1417905a2) aObjectS142S0100000_2.l0).h2();
        }
    }

    public static final void onChanged$8(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ShelfManagementActivityV2) aObjectS142S0100000_2.l0).finish();
        }
    }

    public AObjectS142S0100000_2(C1114804Hn c1114804Hn, int i) {
        this.$t = i;
        switch (i) {
            case 115:
            case 117:
                this.l0 = c1114804Hn;
                break;
            case 116:
            default:
                this.l0 = c1114804Hn;
                break;
        }
    }

    public static final void onChanged$0(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((TextView) ((HeaderPresenter) aObjectS142S0100000_2.l0).getQuery().find(R.id._2_3_res_0x7f0abe33).view()).setText((String) obj);
    }

    public static final void onChanged$107(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        DuxCheckBox duxCheckBox = ((C1498605n3) aObjectS142S0100000_2.l0).k;
        if (duxCheckBox != null) {
            Intrinsics.checkNotNull(bool);
            duxCheckBox.setChecked(bool.booleanValue());
        }
    }

    public static final void onChanged$109(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ActivityResultCaller activityResultCaller = ((C1116204Ib) aObjectS142S0100000_2.l0).LJII;
        if (activityResultCaller != null) {
            ((C04MS) activityResultCaller).U3().QO(WidgetLevel.P0);
        }
    }

    public static final void onChanged$110(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ActivityResultCaller activityResultCaller = ((C1116204Ib) aObjectS142S0100000_2.l0).LJII;
        if (activityResultCaller != null) {
            ((C04MS) activityResultCaller).U3().QO(WidgetLevel.P1);
        }
    }

    public static final void onChanged$111(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ActivityResultCaller activityResultCaller = ((C1116204Ib) aObjectS142S0100000_2.l0).LJII;
        if (activityResultCaller != null) {
            ((C04MS) activityResultCaller).U3().QO(WidgetLevel.ALL);
        }
    }

    public static final void onChanged$116(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C04QX c04qx;
        String str = (String) obj;
        if (C1125804Lt.LIZ.getValue().booleanValue() && (c04qx = ((C1121804Kf) ((C1114804Hn) aObjectS142S0100000_2.l0).a).LIZJ) != null) {
            c04qx.notifySeiForMonitor(str);
        }
    }

    public static final void onChanged$14(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LivePlayerWidget) aObjectS142S0100000_2.l0).hideBackground("show replay generating", false);
        }
    }

    public static final void onChanged$15(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LivePlayerWidget) aObjectS142S0100000_2.l0).hideBackground("media first frame", false);
        }
    }

    public static final void onChanged$21(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (!((Boolean) ((KVData) obj).getData(Boolean.FALSE)).booleanValue()) {
            ((C1115404Ht) aObjectS142S0100000_2.l0).LJIILL("event");
        }
    }

    public static final void onChanged$26(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C2359291HGy.LIZLLL().sendLog("live_block_start", LiveRoomMetrics.getPlayerEventMap$default((LiveRoomMetrics) aObjectS142S0100000_2.l0, false, 1, null), Room.class);
    }

    public static final void onChanged$27(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C2359291HGy.LIZLLL().sendLog("live_block_end", LiveRoomMetrics.getPlayerEventMap$default((LiveRoomMetrics) aObjectS142S0100000_2.l0, false, 1, null), Room.class);
    }

    public static final void onChanged$28(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getClass();
            } else {
                ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getClass();
            }
        }
    }

    public static final void onChanged$29(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getClass();
            } else {
                ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getClass();
            }
        }
    }

    public static final void onChanged$30(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getRoomLogger().LIZJ(1);
        }
    }

    public static final void onChanged$32(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getRoomLogger().LIZJ(2);
        }
    }

    public static final void onChanged$33(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((LiveRoomMetrics) aObjectS142S0100000_2.l0).getRoomLogger().LIZJ(3);
        }
    }

    public static final void onChanged$38(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ILivePlayerClient) aObjectS142S0100000_2.l0).seekBy(0);
            ((ILivePlayerClient) aObjectS142S0100000_2.l0).getEventHub().getFirstFrame().removeObserver(aObjectS142S0100000_2);
        }
    }

    public static final void onChanged$43(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C0B8J) aObjectS142S0100000_2.l0).c.setVisibility(4);
        }
    }

    public static final void onChanged$44(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C0B8J) aObjectS142S0100000_2.l0).c.setVisibility(0);
        }
    }

    public static final void onChanged$47(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C0B8F) aObjectS142S0100000_2.l0).e.setVisibility(0);
        }
    }

    public static final void onChanged$51(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        List list = (List) obj;
        C1365405Fx c1365405Fx = ((LiveFlashMultiSelectDialogFragment) aObjectS142S0100000_2.l0).adapter;
        if (c1365405Fx != null) {
            ((ArrayList) c1365405Fx.b).clear();
            if (list != null) {
                ((ArrayList) c1365405Fx.b).addAll(list);
            }
            c1365405Fx.notifyDataSetChanged();
        }
    }

    public static final void onChanged$63(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        EditText editText;
        String str = (String) obj;
        if (str != null && str.length() > 0 && (editText = ((C1393305Qq) aObjectS142S0100000_2.l0).c) != null) {
            editText.setHint(str);
        }
    }

    public static final void onChanged$64(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        EditText editText;
        String str = (String) obj;
        if (str != null && str.length() > 0 && (editText = ((C1393305Qq) aObjectS142S0100000_2.l0).c) != null) {
            editText.setText(str);
        }
    }

    public static final void onChanged$66(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        EditText editText;
        String str = (String) obj;
        if (str != null && str.length() > 0 && (editText = ((C1393005Qn) aObjectS142S0100000_2.l0).c) != null) {
            editText.setHint(str);
        }
    }

    public static final void onChanged$69(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((SearchResultFragment) aObjectS142S0100000_2.l0).AV("sug_action");
        }
    }

    public static final void onChanged$70(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Context context = ((FollowVideoUpdateSettingPanelFragment) aObjectS142S0100000_2.l0).getContext();
        if (context != null) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11327d, 1).show();
        }
    }

    public static final void onChanged$71(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        C1462205hB c1462205hB = (C1462205hB) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(bool);
        c1462205hB.D1(bool.booleanValue());
    }

    public static final void onChanged$72(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        List list = (List) obj;
        if (list != null) {
            C1417705a0 c1417705a0 = ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).b;
            c1417705a0.getClass();
            ((ArrayList) c1417705a0.a).clear();
            ((ArrayList) c1417705a0.a).addAll(list);
            c1417705a0.notifyDataSetChanged();
        }
    }

    public static final void onChanged$76(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String str = (String) obj;
        if (str != null && str.length() > 0) {
            C1745020vOz.LJIIIIZZ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0, str, 0, 12);
        }
    }

    public static final void onChanged$82(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        int i;
        View view_$_findCachedViewById = ((SelfFansGroupActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.u2a);
        if (((Boolean) obj).booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        view_$_findCachedViewById.setVisibility(i);
    }

    public static final void onChanged$86(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 6) {
            SpiltRelatedVideoListPresenter spiltRelatedVideoListPresenter = (SpiltRelatedVideoListPresenter) aObjectS142S0100000_2.l0;
            spiltRelatedVideoListPresenter.U(spiltRelatedVideoListPresenter.f);
        }
    }

    public static final void onChanged$87(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        LandscapeSplitMixTabPresenter landscapeSplitMixTabPresenter;
        RecyclerView recyclerView;
        if (((Boolean) obj).booleanValue() && (recyclerView = (landscapeSplitMixTabPresenter = (LandscapeSplitMixTabPresenter) aObjectS142S0100000_2.l0).c) != null) {
            recyclerView.smoothScrollToPosition(landscapeSplitMixTabPresenter.f.LJFF);
        }
    }

    public static final void onChanged$9(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ILivePlayerClient iLivePlayerClientSh = ((LivePlayerWidget) aObjectS142S0100000_2.l0).Sh();
            if (iLivePlayerClientSh != null) {
                iLivePlayerClientSh.setImageLayout(bool.booleanValue() ? 1 : 0);
            }
        }
    }

    public static final void onChanged$90(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        PoiCoiSingleFeedCard poiCoiSingleFeedCard = (PoiCoiSingleFeedCard) aObjectS142S0100000_2.l0;
        if (poiCoiSingleFeedCard.f11432J.getVisibility() == 0) {
            poiCoiSingleFeedCard.f11432J.setVisibility(8);
        }
    }

    public static final void onChanged$103(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            View viewRequireViewById = ((EditRootScene) aObjectS142S0100000_2.l0).requireViewById(R.id.ojy);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
            ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRequireViewById, marginLayoutParams);
        }
    }

    public static final void onChanged$104(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        View view;
        Aweme aweme = (Aweme) obj;
        if (aweme != null && !((BasePanelFragment) aObjectS142S0100000_2.l0).isResumed()) {
            BasePanelFragment basePanelFragment = (BasePanelFragment) aObjectS142S0100000_2.l0;
            String aid = aweme.getAid();
            basePanelFragment.getClass();
            if (aid != null) {
                basePanelFragment.e = new RunnableC564970Lz2(basePanelFragment, aid);
            }
            BasePanelFragment basePanelFragment2 = (BasePanelFragment) aObjectS142S0100000_2.l0;
            RunnableC564970Lz2 runnableC564970Lz2 = basePanelFragment2.e;
            if (runnableC564970Lz2 != null && (view = basePanelFragment2.getView()) != null) {
                TimonTransmit.android_view_View_post(view, runnableC564970Lz2);
            }
        }
    }

    public static final void onChanged$108(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        boolean zBooleanValue;
        Pair<Boolean, Boolean> value = ((C0XX7) aObjectS142S0100000_2.l0).j.getValue();
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData = ((C0XX7) aObjectS142S0100000_2.l0).j;
        if (value != null) {
            zBooleanValue = value.getFirst().booleanValue();
        } else {
            zBooleanValue = false;
        }
        mutableLiveData.setValue(new Pair<>(Boolean.valueOf(zBooleanValue), obj));
    }

    public static final void onChanged$113(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ImageView imageView;
        C1114904Ho c1114904Ho = (C1114904Ho) aObjectS142S0100000_2.l0;
        KVData kVData = (KVData) obj;
        c1114904Ho.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[smoothEnterRoom] receive show frame view mock ");
        sb.append(kVData.getData());
        ALogger.d("LinkRoomBusiness", StringBuilderCache.release(sb));
        if ((kVData.getData() instanceof Bitmap) && (imageView = c1114904Ho.d) != null) {
            imageView.setImageBitmap((Bitmap) kVData.getData());
        }
        c1114904Ho.LJIILLIIL("user_leave_room");
    }

    public static final void onChanged$114(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C1116504Ie c1116504Ie = (C1116504Ie) aObjectS142S0100000_2.l0;
        Object data = ((KVData) obj).getData();
        if (c1116504Ie.LIZJ != null && (data instanceof Boolean) && !((Boolean) data).booleanValue()) {
            c1116504Ie.LIZJ.TP(false);
        }
    }

    public static final void onChanged$115(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aObjectS142S0100000_2.l0;
        if (c1114804Hn.o != null) {
            ((IRoomService) ServiceManager.getService(IRoomService.class)).actionHandler().handle(c1114804Hn.b.LJIIJ, c1114804Hn.o);
            c1114804Hn.o = null;
        }
        c1114804Hn.b.LIZLLL();
    }

    public static final void onChanged$118(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        char c;
        float f;
        C05OK c05ok = (C05OK) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(obj);
        c05ok.getClass();
        boolean z = false;
        if (obj == MineEmojiState.NORMAL) {
            c = '\b';
        } else {
            c = 0;
        }
        ConstraintLayout constraintLayout = c05ok.d;
        if (c == '\b') {
            z = true;
        }
        constraintLayout.setClickable(z);
        ConstraintLayout constraintLayout2 = c05ok.d;
        if (c == '\b') {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        constraintLayout2.setAlpha(f);
    }

    public static final void onChanged$12(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LivePlatformPlayerManager.setCurInfo(((LivePlayerWidget) aObjectS142S0100000_2.l0).Xh().LJJJI(), ((LivePlayerWidget) aObjectS142S0100000_2.l0).Xh().LJJLIIIIJ);
        }
    }

    public static final void onChanged$13(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ILivePlayerClient iLivePlayerClientSh;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (!bool.booleanValue() && (iLivePlayerClientSh = ((LivePlayerWidget) aObjectS142S0100000_2.l0).Sh()) != null && (eventHub = iLivePlayerClientSh.getEventHub()) != null && (playing = eventHub.getPlaying()) != null && Intrinsics.areEqual(playing.getValue(), Boolean.TRUE)) {
                ((LivePlayerWidget) aObjectS142S0100000_2.l0).hideBackground("recover from illegal status", false);
            }
        }
    }

    public static final void onChanged$16(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num;
        KVData kVData = (KVData) obj;
        if (Intrinsics.areEqual(kVData.getKey(), "data_link_state") && (num = (Integer) kVData.getData()) != null && num.intValue() > 2) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            View view = ((LiveBgBroadcastShellFragment) aObjectS142S0100000_2.l0).c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04SU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f84));
                }
            });
        }
    }

    public static final void onChanged$17(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num;
        KVData kVData = (KVData) obj;
        if (Intrinsics.areEqual(kVData.getKey(), "data_link_state") && (num = (Integer) kVData.getData()) != null && num.intValue() > 2) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            View view = ((LiveBroadcastShellFragment) aObjectS142S0100000_2.l0).c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04SY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118f84));
                }
            });
        }
    }

    public static final void onChanged$18(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool;
        KVData kVData = (KVData) obj;
        if (kVData != null && (bool = (Boolean) kVData.getData()) != null && !bool.booleanValue()) {
            FrameLayout frameLayout = (FrameLayout) aObjectS142S0100000_2.l0;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = (FrameLayout) aObjectS142S0100000_2.l0;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setVisibility(0);
    }

    public static final void onChanged$22(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        C1115404Ht c1115404Ht = (C1115404Ht) aObjectS142S0100000_2.l0;
        if (((Boolean) ((KVData) obj).getData(Boolean.FALSE)).booleanValue()) {
            c1115404Ht.getClass();
            c1115404Ht.d = System.currentTimeMillis();
        } else {
            if (c1115404Ht.d <= 0) {
                return;
            }
            c1115404Ht.e += System.currentTimeMillis() - c1115404Ht.d;
            c1115404Ht.d = 0L;
        }
    }

    public static final void onChanged$31(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) throws JSONException {
        long j;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ((LiveRoomMetrics) aObjectS142S0100000_2.l0).initLoggers();
            LiveStartRoomOptUtils.traceTime("init room task start ");
            LiveRoomMetrics liveRoomMetrics = (LiveRoomMetrics) aObjectS142S0100000_2.l0;
            RoomSession roomSession = liveRoomMetrics.session;
            if (roomSession != null) {
                j = roomSession.LJIIL;
            } else {
                j = 0;
            }
            liveRoomMetrics.notifyMkInitRoom(j);
        }
    }

    public static final void onChanged$42(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() > 0) {
            TextView textView = ((LiveGoodsDialogFragment) aObjectS142S0100000_2.l0).countView;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = ((LiveGoodsDialogFragment) aObjectS142S0100000_2.l0).countView;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a4ce, num));
                return;
            }
            return;
        }
        TextView textView3 = ((LiveGoodsDialogFragment) aObjectS142S0100000_2.l0).countView;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    public static final void onChanged$46(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            final HSImageView hSImageView = ((C0B8F) aObjectS142S0100000_2.l0).e;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hSImageView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04Wl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    hSImageView.setVisibility(4);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public static final void onChanged$49(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        SpannableString spannableString = (SpannableString) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinGroupTips:");
        sb.append((Object) spannableString);
        ALogger.i("KtvGroupViewModel", StringBuilderCache.release(sb));
        if (spannableString != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS142S0100000_2.l0, R.id.nz__res_0x7f0a5d99)).setText(spannableString);
        }
    }

    public static final void onChanged$50(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        View view_$_findCachedViewById = ((LiveFlashSearchDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.sv9);
        int i2 = 0;
        if (view_$_findCachedViewById != null) {
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            view_$_findCachedViewById.setVisibility(i);
        }
        View view_$_findCachedViewById2 = ((LiveFlashSearchDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.ldx);
        if (view_$_findCachedViewById2 != null) {
            if (!bool.booleanValue()) {
                i2 = 4;
            }
            view_$_findCachedViewById2.setVisibility(i2);
        }
    }

    public static final void onChanged$62(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String str = (String) obj;
        if (str != null) {
            C1393305Qq c1393305Qq = (C1393305Qq) aObjectS142S0100000_2.l0;
            EditText editText = c1393305Qq.c;
            Editable text = null;
            if (editText != null) {
                text = editText.getText();
            }
            if (!Intrinsics.areEqual(str, String.valueOf(text)) && !c1393305Qq.g) {
                C1393305Qq c1393305Qq2 = (C1393305Qq) aObjectS142S0100000_2.l0;
                EditText editText2 = c1393305Qq2.c;
                if (editText2 != null) {
                    editText2.setText(str);
                }
                EditText editText3 = c1393305Qq2.c;
                if (editText3 != null) {
                    editText3.setSelection(str.length());
                }
            }
        }
        ((C1393305Qq) aObjectS142S0100000_2.l0).g = false;
    }

    public static final void onChanged$65(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String str = (String) obj;
        if (str != null) {
            C1393005Qn c1393005Qn = (C1393005Qn) aObjectS142S0100000_2.l0;
            EditText editText = c1393005Qn.c;
            Editable text = null;
            if (editText != null) {
                text = editText.getText();
            }
            if (!Intrinsics.areEqual(str, String.valueOf(text)) && !c1393005Qn.g) {
                C1393005Qn c1393005Qn2 = (C1393005Qn) aObjectS142S0100000_2.l0;
                EditText editText2 = c1393005Qn2.c;
                if (editText2 != null) {
                    editText2.setText(str);
                }
                EditText editText3 = c1393005Qn2.c;
                if (editText3 != null) {
                    editText3.setSelection(str.length());
                }
            }
        }
        ((C1393005Qn) aObjectS142S0100000_2.l0).g = false;
    }

    public static final void onChanged$67(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String str;
        Integer num = (Integer) obj;
        if (!Intrinsics.areEqual(((MomentPublishPermissionDialogV2) aObjectS142S0100000_2.l0).lastSelectedPermission, num)) {
            MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2 = (MomentPublishPermissionDialogV2) aObjectS142S0100000_2.l0;
            momentPublishPermissionDialogV2.lastSelectedPermission = num;
            int i = momentPublishPermissionDialogV2.initialPermission;
            if (num != null && num.intValue() == i) {
                str = "default";
            } else {
                str = "click";
            }
            MomentPublishPermissionDialogV2 momentPublishPermissionDialogV22 = (MomentPublishPermissionDialogV2) aObjectS142S0100000_2.l0;
            Intrinsics.checkNotNull(num);
            momentPublishPermissionDialogV22.handleSelection(num.intValue(), "click_confirm", str);
        }
    }

    public static final void onChanged$73(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) throws Throwable {
        if (((Boolean) obj).booleanValue()) {
            EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, true, null, false, 50));
            ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).finish();
        }
    }

    public static final void onChanged$74(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the hasChange Value is ");
        sb.append(obj);
        IMLog.i(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DmtTextView dmtTextView = ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).d;
            if (dmtTextView != null) {
                dmtTextView.setBackgroundResource(R.drawable.im_bg_urge_btn_publish);
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).d;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setBackgroundResource(R.drawable.im_bg_urge_btn_publish_alpha50);
    }

    public static final void onChanged$75(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).getClass();
        Object systemService = ((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((EditFastReplyDialogActivity) aObjectS142S0100000_2.l0).getWindow()).getWindowToken(), 0);
    }

    public static final void onChanged$81(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        FragmentActivity activity = ((F2fGroupEnterFragment) aObjectS142S0100000_2.l0).getActivity();
        if (activity != null) {
            C04ZP c04zp = (C04ZP) ViewModelProviders.of(activity).get(C04ZP.class);
            Intrinsics.checkNotNull(num);
            c04zp.a.setValue(Integer.valueOf(num.intValue()));
        }
    }

    public static final void onChanged$94(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f116f67).show();
        } else {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f116f65).show();
        }
    }

    public static final void onChanged$95(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f116f67).show();
        } else {
            DmtToast.makeNeutralToast((FragmentActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f116f65).show();
        }
    }

    public static final void onChanged$100(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        int size;
        Integer numValueOf;
        List<User> list;
        List list2 = (List) obj;
        ExcludeListFragment excludeListFragment = (ExcludeListFragment) aObjectS142S0100000_2.l0;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        Context context = excludeListFragment.getContext();
        if (context != null) {
            if (size == 0) {
                ((TextView) excludeListFragment._$_findCachedViewById(R.id.ccd)).setText(R.string.__res_0x7f11720f);
                return;
            }
            TextView textView = (TextView) excludeListFragment._$_findCachedViewById(R.id.ccd);
            Object[] objArr = new Object[1];
            C1403605Up c1403605Up = excludeListFragment.e;
            if (c1403605Up != null && (list = c1403605Up.a) != null) {
                numValueOf = Integer.valueOf(((ArrayList) list).size());
            } else {
                numValueOf = null;
            }
            objArr[0] = numValueOf;
            textView.setText(context.getString(R.string.__res_0x7f117210, objArr));
        }
    }

    public static final void onChanged$101(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (((ExcludeListFragment) aObjectS142S0100000_2.l0).uV().f3277m != null) {
            List<T> list = ((ExcludeListFragment) aObjectS142S0100000_2.l0).uV().f3277m;
            Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
            int i = 0;
            for (Object obj2 : list) {
                if ((obj2 instanceof C05M4) && ((C05M4) obj2).LIZIZ == 0) {
                    if (i != -1) {
                        ((ExcludeListFragment) aObjectS142S0100000_2.l0).uV().notifyItemChanged(i);
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    public static final void onChanged$105(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        if (!WatchLaterPageOptExperiment.LIZIZ) {
            if (bool.booleanValue()) {
                DuxCheckBox duxCheckBox = ((C1498605n3) aObjectS142S0100000_2.l0).k;
                if (duxCheckBox != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxCheckBox);
                }
                DuxTextView duxTextView = ((C1498605n3) aObjectS142S0100000_2.l0).l;
                if (duxTextView != null) {
                    duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 71, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return;
                }
                return;
            }
            DuxCheckBox duxCheckBox2 = ((C1498605n3) aObjectS142S0100000_2.l0).k;
            if (duxCheckBox2 != null) {
                ViewExtensionsKt.makeGone(duxCheckBox2);
            }
            DuxTextView duxTextView2 = ((C1498605n3) aObjectS142S0100000_2.l0).l;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 82, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public static final void onChanged$112(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            C782980Ugn c782980Ugn = (C782980Ugn) aObjectS142S0100000_2.l0;
            num.intValue();
            TextView textView = null;
            if (num.intValue() == 0) {
                TextView textView2 = c782980Ugn.LJIIJ;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectCountTv");
                } else {
                    textView = textView2;
                }
                textView.setVisibility(8);
                return;
            }
            TextView textView3 = c782980Ugn.LJIIJ;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectCountTv");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = c782980Ugn.LJIIJ;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectCountTv");
            } else {
                textView = textView4;
            }
            String string = c782980Ugn.LIZ.getContext().getString(R.string.__res_0x7f117a9e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{num}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    public static final void onChanged$20(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Unit unit;
        FrameLayout frameLayout;
        Boolean bool;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool2)) {
            C04QQ c04qq = (C04QQ) aObjectS142S0100000_2.l0;
            c04qq.getClass();
            try {
                C1620306Fy c1620306Fy = (C1620306Fy) ((LinkedHashMap) c04qq.LJII).get("ec_shop_live_bottom_guide");
                if (c1620306Fy != null && (frameLayout = c04qq.LJIIIIZZ) != null) {
                    DataCenter dataCenter = c04qq.LIZ;
                    if (dataCenter == null || (bool = (Boolean) dataCenter.get("data_is_portrait", (String) bool2)) == null || bool.booleanValue()) {
                        FrameLayout frameLayout2 = c04qq.LJIIIZ;
                        if (frameLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        }
                        FrameLayout frameLayout3 = c04qq.LJIIIIZZ;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(0);
                        }
                        WidgetManager widgetManager = c04qq.LIZJ;
                        if (widgetManager != null) {
                            widgetManager.load((ViewGroup) frameLayout, (Widget) c1620306Fy, false);
                        }
                        DataCenter dataCenter2 = c04qq.LIZ;
                        if (dataCenter2 != null) {
                            dataCenter2.observe("data_is_portrait", new AObjectS142S0100000_2(frameLayout, 18));
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.ext18", "lowid2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static final void onChanged$24(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer numValueOf;
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (((Number) pair.getSecond()).intValue() == 0 || ((Number) pair.getSecond()).intValue() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive IVSDynamicIconBehavior[");
                sb.append(((Number) pair.getFirst()).intValue());
                sb.append("] state change to ");
                sb.append(pair);
                ALogger.d("VS_TOOLBAR", StringBuilderCache.release(sb));
                NextLiveData<Integer> nextLiveData = ((ReplayABSToolBarPresenter) aObjectS142S0100000_2.l0).h;
                Integer value = nextLiveData.getValue();
                if (value != null) {
                    numValueOf = Integer.valueOf(value.intValue() - 1);
                } else {
                    numValueOf = null;
                }
                nextLiveData.setValue(numValueOf);
            }
        }
    }

    public static final void onChanged$39(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Object data;
        Bitmap bitmap;
        KVData kVData = (KVData) obj;
        ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rev_smoothEnterRoom receive show frame view mock ");
        if (kVData != null) {
            data = kVData.getData();
        } else {
            data = null;
        }
        sb.append(data);
        ALogger.d("RevFeedViewHandleWidget", StringBuilderCache.release(sb));
        if (kVData != null && (bitmap = (Bitmap) kVData.getData(null)) != null) {
            ImageView imageView = ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LIZJ;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LIZ("leave");
        }
    }

    public static final void onChanged$40(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        int iIntValue;
        Integer num = (Integer) ((KVData) obj).getData();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String feedViewName = null;
        if (C270180Abd.LIZ(iIntValue, 4)) {
            KeyEvent.Callback callback = ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LJ;
            if (callback instanceof C17M1) {
                C17M1 c17m1 = (C17M1) callback;
                if (c17m1 != null) {
                    feedViewName = c17m1.getFeedViewName();
                }
                if (!Intrinsics.areEqual(feedViewName, "RevPkFullFeedView")) {
                    ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LIZ("event");
                    return;
                }
                return;
            }
            return;
        }
        if (!C270180Abd.LIZ(iIntValue, 64)) {
            return;
        }
        KeyEvent.Callback callback2 = ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LJ;
        if (!(callback2 instanceof C17M1)) {
            return;
        }
        C17M1 c17m12 = (C17M1) callback2;
        if (c17m12 != null) {
            feedViewName = c17m12.getFeedViewName();
        }
        if (Intrinsics.areEqual(feedViewName, "RevMultiAnchorFeedView")) {
            return;
        }
        ((RevFeedViewHandleWidget) aObjectS142S0100000_2.l0).LIZ("event");
    }

    public static final void onChanged$45(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (1 <= iIntValue2 && iIntValue2 < iIntValue) {
                int width = ((C0B8J) aObjectS142S0100000_2.l0).e.getWidth();
                float f = width * (iIntValue2 / iIntValue);
                ViewGroup.LayoutParams layoutParams = ((C0B8J) aObjectS142S0100000_2.l0).e.getLayoutParams();
                C0B8J c0b8j = (C0B8J) aObjectS142S0100000_2.l0;
                layoutParams.width = width;
                layoutParams.height = (int) f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0b8j.e, layoutParams);
            }
        }
    }

    public static final void onChanged$48(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (1 <= iIntValue2 && iIntValue2 < iIntValue) {
                int width = ((C0B8F) aObjectS142S0100000_2.l0).g.getWidth();
                float f = width * (iIntValue2 / iIntValue);
                ViewGroup.LayoutParams layoutParams = ((C0B8F) aObjectS142S0100000_2.l0).g.getLayoutParams();
                C0B8F c0b8f = (C0B8F) aObjectS142S0100000_2.l0;
                layoutParams.width = width;
                layoutParams.height = (int) f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0b8f.g, layoutParams);
            }
        }
    }

    public static final void onChanged$53(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Intrinsics.checkNotNull((List) obj);
        if (!r6.isEmpty()) {
            ECTitleBar eCTitleBar = (ECTitleBar) ((LiveFlashMultiSelectDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.title_bar);
            if (eCTitleBar != null) {
                LiveFlashMultiSelectDialogFragment liveFlashMultiSelectDialogFragment = (LiveFlashMultiSelectDialogFragment) aObjectS142S0100000_2.l0;
                Context context = eCTitleBar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                eCTitleBar.setRightTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060ac2));
                eCTitleBar.setRightTextClickListener(new ACListenerS40S0100000_2(liveFlashMultiSelectDialogFragment, 812));
                return;
            }
            return;
        }
        ECTitleBar eCTitleBar2 = (ECTitleBar) ((LiveFlashMultiSelectDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.title_bar);
        if (eCTitleBar2 == null) {
            return;
        }
        Context context2 = eCTitleBar2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        eCTitleBar2.setRightTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f060ac3));
        eCTitleBar2.setRightTextClickListener(null);
    }

    public static final void onChanged$58(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool;
        SwitchResolutionResult switchResolutionResult = (SwitchResolutionResult) obj;
        DataCenter dataCenter = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("action_switch_live_resolution", (String) Boolean.FALSE)) != null && bool.booleanValue() && !switchResolutionResult.isSuccess()) {
            DataCenter dataCenter2 = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_switch_resolution_fail", 0);
            }
            DataCenter dataCenter3 = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).dataCenter;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("action_switch_live_resolution", Boolean.FALSE);
            }
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a4fb));
        }
    }

    public static final void onChanged$60(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        Object next;
        String str;
        if (obj != null) {
            StreamUrl streamUrl2 = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).d;
            String str2 = null;
            if (streamUrl2 != null && streamUrl2.isMultiPullDataValid() && (streamUrl = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).d) != null && (qualityList = streamUrl.getQualityList()) != null) {
                Iterator<T> it = qualityList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) next;
                        if (quality != null) {
                            str = quality.sdkKey;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(str, obj)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LiveCoreSDKData.Quality quality2 = (LiveCoreSDKData.Quality) next;
                if (quality2 != null) {
                    str2 = quality2.name;
                }
            }
            DataCenter dataCenter = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_video_resolution_degrade", str2);
            }
            DataCenter dataCenter2 = ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_switch_resolution_by_resolution", str2);
            }
            ((ResolutionServiceWidget) aObjectS142S0100000_2.l0).c = AudienceVideoResolutionManager.LJFF(str2);
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b300, str2));
        }
    }

    public static final void onChanged$61(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) throws Throwable {
        ECUrlModel eCUrlModel = (ECUrlModel) obj;
        if (eCUrlModel != null) {
            ViewGroup viewGroup = (ViewGroup) ((C342750DPa) aObjectS142S0100000_2.l0).getQuery().find(R.id.htu).view();
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(viewGroup.getContext());
            ECFrescoHelper.bindImage(simpleDraweeView, eCUrlModel);
            viewGroup.addView(simpleDraweeView, -1, -1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d34d1, viewGroup, false);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(60));
            layoutParams.gravity = 80;
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
    }

    public static final void onChanged$68(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Boolean bool = (Boolean) obj;
        C1384470m1S c1384470m1S = (C1384470m1S) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            DmtTextView dmtTextView = c1384470m1S.LIZIZ;
            if (dmtTextView != null) {
                C0YN2.LJIIJ(dmtTextView, 2, true, true, true, true);
                dmtTextView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060156));
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.ConstTextInverse));
                return;
            }
            return;
        }
        DmtTextView dmtTextView2 = c1384470m1S.LIZIZ;
        if (dmtTextView2 == null) {
            return;
        }
        C0YN2.LJIIJ(dmtTextView2, 2, true, true, true, true);
        dmtTextView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f0618a8));
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060098));
    }

    public static final void onChanged$78(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Long l = (Long) obj;
        ActionBarCountDownTextView actionBarCountDownTextView = (ActionBarCountDownTextView) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        actionBarCountDownTextView.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = 60;
        String str = String.format(actionBarCountDownTextView.a, Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(jLongValue) % j), Long.valueOf(timeUnit.toSeconds(jLongValue) % j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        actionBarCountDownTextView.setText(str);
    }

    public static final void onChanged$83(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Pair pair = (Pair) obj;
        if (((Number) pair.getFirst()).intValue() == 4) {
            C1745020vOz.LJII((SelfFansGroupActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f113e03, 0, 12);
            return;
        }
        if (((Number) pair.getFirst()).intValue() != -1 && ((SelfFansGroupActivity) aObjectS142S0100000_2.l0).getSupportFragmentManager().findFragmentByTag("SelfFansGroupListFragment") == null) {
            ((SelfFansGroupActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.uje).setVisibility(0);
            ((DmtStatusView) ((SelfFansGroupActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.uje)).showError();
            C1745020vOz.LJII((SelfFansGroupActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f115413, 0, 12);
        } else {
            ((SelfFansGroupActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.uje).setVisibility(8);
            ((DmtStatusView) ((SelfFansGroupActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.uje)).reset();
        }
    }

    public static final void onChanged$84(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        List value = (List) obj;
        if (value != null && (!value.isEmpty())) {
            C1836570xme c1836570xmeZ3 = ((OtherPublicGroupActivity) aObjectS142S0100000_2.l0).Z3();
            c1836570xmeZ3.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            int size = c1836570xmeZ3.mItems.size();
            c1836570xmeZ3.mItems.addAll(value);
            c1836570xmeZ3.notifyItemRangeChanged(size, value.size());
            return;
        }
        C1836570xme c1836570xmeZ32 = ((OtherPublicGroupActivity) aObjectS142S0100000_2.l0).Z3();
        Iterator it = c1836570xmeZ32.mItems.iterator();
        while (it.hasNext()) {
            OtherPublicGroup otherPublicGroup = (OtherPublicGroup) it.next();
            if (otherPublicGroup != null && otherPublicGroup.LJIJ() == 2) {
                it.remove();
            }
        }
        c1836570xmeZ32.setShowFooter(false);
        c1836570xmeZ32.notifyDataSetChanged();
    }

    public static final void onChanged$85(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        DuxVacantView duxVacantView = (DuxVacantView) ((OtherPublicGroupActivity) aObjectS142S0100000_2.l0).findViewById(R.id._01__res_0x7f0aafeb);
        if (((Boolean) obj).booleanValue()) {
            ((OtherPublicGroupActivity) aObjectS142S0100000_2.l0).Z3().clearData();
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
            duxVacantView.getStatusImageView().setImageResource(R.drawable.__res_0x7f082b57);
            duxVacantView.getStatusImageView().setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0602aa)));
            duxVacantView.getTitleView().setText(R.string.__res_0x7f114945);
            ViewExtensionsKt.makeGone(duxVacantView.getDescView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            Intrinsics.checkNotNull(duxVacantView);
            ViewExtensionsKt.LJIIIIZZ(duxVacantView);
            return;
        }
        Intrinsics.checkNotNull(duxVacantView);
        ViewExtensionsKt.makeGone(duxVacantView);
    }

    public static final void onChanged$88(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Long l = (Long) obj;
        LandscapeSplitMixTabPresenter landscapeSplitMixTabPresenter = (LandscapeSplitMixTabPresenter) aObjectS142S0100000_2.l0;
        Iterator it = ((ArrayList) landscapeSplitMixTabPresenter.e).iterator();
        while (it.hasNext()) {
            C1373905Je c1373905Je = (C1373905Je) it.next();
            long j = c1373905Je.LIZIZ;
            long j2 = c1373905Je.LIZJ;
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            if (j <= jLongValue && jLongValue < j2) {
                int i = c1373905Je.LIZ;
                C1373805Jd c1373805Jd = landscapeSplitMixTabPresenter.d;
                if (c1373805Jd != null) {
                    int i2 = c1373805Jd.c;
                    landscapeSplitMixTabPresenter.f.LJFF = i;
                    c1373805Jd.c = i;
                    c1373805Jd.notifyItemChanged(i2);
                    c1373805Jd.notifyItemChanged(i);
                    RecyclerView recyclerView = landscapeSplitMixTabPresenter.c;
                    if (recyclerView != null) {
                        recyclerView.smoothScrollToPosition(i);
                    }
                }
            }
        }
    }

    public static final void onChanged$93(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        PoiCommentCommitResponse poiCommentCommitResponse = (PoiCommentCommitResponse) obj;
        if (poiCommentCommitResponse == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((PoiCommentActivity) aObjectS142S0100000_2.l0, R.string.__res_0x7f11695b, 0));
            return;
        }
        Integer status_code = poiCommentCommitResponse.getStatus_code();
        if (status_code != null && status_code.intValue() == 0 && Intrinsics.areEqual(poiCommentCommitResponse.getHasRate(), Boolean.FALSE)) {
            DmtToast.makeNeutralToast(((PoiCommentActivity) aObjectS142S0100000_2.l0).getApplicationContext(), R.string.__res_0x7f116acc, 0).show();
            ((PoiCommentActivity) aObjectS142S0100000_2.l0).finish();
            return;
        }
        Integer status_code2 = poiCommentCommitResponse.getStatus_code();
        if (status_code2 != null && status_code2.intValue() == 0 && Intrinsics.areEqual(poiCommentCommitResponse.getHasRate(), Boolean.TRUE)) {
            ((PoiCommentActivity) aObjectS142S0100000_2.l0).X3();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((PoiCommentActivity) aObjectS142S0100000_2.l0, poiCommentCommitResponse.getStatus_msg(), 0));
        }
    }

    public static final void onChanged$96(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        AuditExtraInfoResponse auditExtraInfoResponse = (AuditExtraInfoResponse) obj;
        TextView textView = (TextView) ((EnterpriseSupplementaryFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id._19f_res_0x7f0ab752);
        if (textView != null) {
            String strLJJLIIIJLLLLLLLZ = auditExtraInfoResponse.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ == null) {
                strLJJLIIIJLLLLLLLZ = "";
            }
            Context contextRequireContext = ((EnterpriseSupplementaryFragment) aObjectS142S0100000_2.l0).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(C1022690cbw.LIZ(contextRequireContext, strLJJLIIIJLLLLLLLZ));
        }
        TextView textView2 = (TextView) ((EnterpriseSupplementaryFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id._19f_res_0x7f0ab752);
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static final void onChanged$97(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String strLJJLIIIJLLLLLLLZ = ((AuditExtraInfoResponse) obj).LJJLIIIJLLLLLLLZ();
        if (strLJJLIIIJLLLLLLLZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLJJLIIIJLLLLLLLZ, (CharSequence) "MAXLENGTH", false, 2, (Object) null)) {
            ((ProfileEditEnterpriseVerifyInfoActivity) aObjectS142S0100000_2.l0).getClass();
            strLJJLIIIJLLLLLLLZ = StringsKt__StringsJVMKt.replace$default(strLJJLIIIJLLLLLLLZ, "MAXLENGTH", String.valueOf(ProfileEditEnterpriseVerifyInfoActivity.Z3()), false, 4, (Object) null);
        }
        TextView textView = (TextView) ((ProfileEditEnterpriseVerifyInfoActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id._19i_res_0x7f0ab755);
        if (textView != null) {
            if (strLJJLIIIJLLLLLLLZ == null) {
                strLJJLIIIJLLLLLLLZ = "";
            }
            textView.setText(C1022690cbw.LIZ((ProfileEditEnterpriseVerifyInfoActivity) aObjectS142S0100000_2.l0, strLJJLIIIJLLLLLLLZ));
        }
        TextView textView2 = (TextView) ((ProfileEditEnterpriseVerifyInfoActivity) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id._19i_res_0x7f0ab755);
        if (textView2 != null) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static final void onChanged$25(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        DataCenter dataCenter;
        String str;
        LiveCoreSDKData.Quality next;
        String currentResolution;
        WeakReference<DataCenter> weakReference = AudienceVideoResolutionManager.LJIILLIIL;
        String str2 = null;
        if (weakReference != null) {
            dataCenter = weakReference.get();
        } else {
            dataCenter = null;
        }
        if (dataCenter != null) {
            if (((Boolean) aObjectS142S0100000_2.l0).booleanValue()) {
                str = "action_switch_live_resolution_flag";
            } else {
                str = "action_switch_live_resolution";
            }
            Boolean bool = (Boolean) dataCenter.get(str, (String) Boolean.FALSE);
            if (bool != null && bool.booleanValue()) {
                AudienceVideoResolutionManager.LIZ.getClass();
                ArrayList<LiveCoreSDKData.Quality> arrayList = AudienceVideoResolutionManager.LIZJ;
                if (arrayList != null) {
                    Iterator<LiveCoreSDKData.Quality> it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str3 = next.sdkKey;
                            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                            if (currentClient != null) {
                                currentResolution = currentClient.getCurrentResolution();
                            } else {
                                currentResolution = null;
                            }
                            if (TextUtils.equals(str3, currentResolution)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    LiveCoreSDKData.Quality quality = next;
                    if (quality != null) {
                        str2 = quality.name;
                    }
                }
                String strLJFF = AudienceVideoResolutionManager.LJFF(str2);
                if (!TextUtils.isEmpty(strLJFF)) {
                    AudienceVideoResolutionManager.LIZ.getClass();
                    AudienceVideoResolutionManager.LJIIIZ(strLJFF);
                }
            }
        }
        if (((Boolean) aObjectS142S0100000_2.l0).booleanValue() && dataCenter != null) {
            dataCenter.lambda$put$1("action_switch_live_resolution_flag", Boolean.FALSE);
        }
    }

    public static final void onChanged$34(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            LiveStartRoomOptUtils.traceTime("all widget loaded ");
            LiveStartRoomOptUtils.traceRemoveEnterRequestTime("all widget loaded without enter request ");
            Room room = ((LiveRoomMetrics) aObjectS142S0100000_2.l0).session.LJLLLLLL;
            C04WN value = C04WM.LIZ.getValue();
            if (value.LIZIZ()) {
                C04WQ.LIZ("live_desktop_business", "panel_desktop_item", "none_guide", "passAll", new AObjectS273S0000000_2(1));
            }
            if (C1141704Rw.LIZ.getValue().booleanValue()) {
                C04WQ.LIZ("ecom_desktop_icon", "ecom_live_room", "", LiveAudienceAvatarConfig.DEFAULT, new AObjectS273S0000000_2(0));
            }
            final boolean zLIZ = value.LIZ();
            if (C1141904Ry.LIZ.getValue().booleanValue() && room != null && room.getOwner() != null && room.getOwner().isFollowing()) {
                ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isFollowWidgetInstalledFromOtherApp(new Function1<Boolean, Unit>() { // from class: X.04WO
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        final boolean z = zLIZ;
                        if (!zBooleanValue) {
                            C04WQ.LIZ("live_follow_desktop", "follow_leave_living_room", "", LiveAudienceAvatarConfig.DEFAULT, new Function2<Boolean, String, Unit>() { // from class: X.04WP
                                @Override // kotlin.jvm.functions.Function2
                                public final Unit invoke(Boolean bool2, String str) {
                                    Boolean bool3 = bool2;
                                    C04WQ.LJFF = bool3.booleanValue();
                                    if (!bool3.booleanValue()) {
                                        C04WQ.LIZIZ(z);
                                        return null;
                                    }
                                    return null;
                                }
                            });
                            return null;
                        }
                        C04WQ.LIZIZ(z);
                        return null;
                    }
                });
            } else {
                C04WQ.LIZIZ(zLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$59(Y.AObjectS142S0100000_2 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS142S0100000_2.onChanged$59(Y.AObjectS142S0100000_2, java.lang.Object):void");
    }

    public static final void onChanged$79(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 3) {
                View inviteBtn = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
                if (inviteBtn != null) {
                    inviteBtn.setAlpha(0.5f);
                }
                View inviteBtn2 = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
                if (inviteBtn2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inviteBtn2, new ACListenerS40S0100000_2((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0, 2416));
                    return;
                }
                return;
            }
            if (num.intValue() == 2) {
                View inviteBtn3 = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
                if (inviteBtn3 != null) {
                    inviteBtn3.setAlpha(0.5f);
                }
                View inviteBtn4 = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
                if (inviteBtn4 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inviteBtn4, new ACListenerS40S0100000_2((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0, 2417));
                return;
            }
        }
        View inviteBtn5 = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
        if (inviteBtn5 != null) {
            inviteBtn5.setAlpha(1.0f);
        }
        View inviteBtn6 = ((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0).getInviteBtn();
        if (inviteBtn6 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(inviteBtn6, new ACListenerS40S0100000_2((RecommendGroupInviteCardCellUI) aObjectS142S0100000_2.l0, 2418));
    }

    public static final void onChanged$80(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 3) {
                View viewO4 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
                if (viewO4 != null) {
                    viewO4.setAlpha(0.5f);
                }
                View viewO42 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
                if (viewO42 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewO42, new ACListenerS40S0100000_2((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0, 2440));
                    return;
                }
                return;
            }
            if (num.intValue() == 2) {
                View viewO43 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
                if (viewO43 != null) {
                    viewO43.setAlpha(0.5f);
                }
                View viewO44 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
                if (viewO44 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewO44, new ACListenerS40S0100000_2((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0, 2441));
                return;
            }
        }
        View viewO45 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
        if (viewO45 != null) {
            viewO45.setAlpha(1.0f);
        }
        View viewO46 = ((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0).o4();
        if (viewO46 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewO46, new ACListenerS40S0100000_2((RecommendGroupInviteCardViewHolder) aObjectS142S0100000_2.l0, 2443));
    }

    public static final void onChanged$92(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        String poiId;
        PoiCommentCommitResponse poiCommentCommitResponse = (PoiCommentCommitResponse) obj;
        if (poiCommentCommitResponse == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).requireContext(), R.string.__res_0x7f11695b, 0));
            return;
        }
        Integer status_code = poiCommentCommitResponse.getStatus_code();
        Window window = null;
        String poiId2 = null;
        if (status_code != null && status_code.intValue() == 0 && Intrinsics.areEqual(poiCommentCommitResponse.getHasRate(), Boolean.FALSE)) {
            DmtToast.makeNeutralToast(((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).requireContext().getApplicationContext(), R.string.__res_0x7f116acd, 0).show();
            PoiCommentData poiCommentData = ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).mPoiCommentData;
            if (poiCommentData != null) {
                poiId2 = poiCommentData.getPoiId();
            }
            EventBusWrapper.post(new C1494905mS(poiId2));
            ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).dismiss();
            return;
        }
        Integer status_code2 = poiCommentCommitResponse.getStatus_code();
        if (status_code2 != null && status_code2.intValue() == 0 && Intrinsics.areEqual(poiCommentCommitResponse.getHasRate(), Boolean.TRUE)) {
            ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.rhb).setVisibility(0);
            PoiCommentData poiCommentData2 = ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).mPoiCommentData;
            if (poiCommentData2 != null) {
                poiId = poiCommentData2.getPoiId();
            } else {
                poiId = null;
            }
            EventBusWrapper.post(new C1494905mS(poiId));
            ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0)._$_findCachedViewById(R.id.container).setVisibility(8);
            KeyboardUtil keyboardUtil = KeyboardUtil.INSTANCE;
            Dialog dialog = ((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            }
            keyboardUtil.LIZIZ(window);
            return;
        }
        DmtToast.makeNeutralToast(((PoiCommentDialogFragment) aObjectS142S0100000_2.l0).requireContext(), poiCommentCommitResponse.getStatus_msg(), 0).show();
    }

    public static final void onChanged$98(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        AICreationMultiLoraChooseActivity aICreationMultiLoraChooseActivity = (AICreationMultiLoraChooseActivity) aObjectS142S0100000_2.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        View viewFindViewById = aICreationMultiLoraChooseActivity.findViewById(R.id.ew7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        StringBuilder sb = new StringBuilder();
        sb.append(aICreationMultiLoraChooseActivity.getString(R.string.__res_0x7f115e93));
        if (iIntValue > 0) {
            sb.append("(");
            sb.append(iIntValue);
            sb.append(")");
        }
        textView.setText(sb);
        View viewFindViewById2 = aICreationMultiLoraChooseActivity.findViewById(R.id.ev__res_0x7f0a23e8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        if (iIntValue > 0) {
            z = true;
        } else {
            z = false;
        }
        viewFindViewById2.setEnabled(z);
        if (iIntValue > 0) {
            viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061417)));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061419));
        } else {
            viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f061418)));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(aICreationMultiLoraChooseActivity.getResources(), R.color.__res_0x7f06141a));
        }
    }

    public static final void onChanged$99(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) {
        int size;
        C1412505Ya c1412505Ya = (C1412505Ya) aObjectS142S0100000_2.l0;
        C1412605Yb c1412605Yb = c1412505Ya.e;
        C430550Gni c430550Gni = null;
        if (c1412605Yb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityVM");
            c1412605Yb = null;
        }
        int i = c1412605Yb.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1412505Ya.b, R.id.d1c);
        C430550Gni c430550Gni2 = c1412505Ya.f;
        if (c430550Gni2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editStatusVM");
        } else {
            c430550Gni = c430550Gni2;
        }
        List list = (List) c430550Gni.b.getValue();
        if (list != null) {
            size = list.size();
        } else {
            size = 1;
        }
        float fLIZ = (((i - ((size + 1) * C04AB.LIZ(c1412505Ya.h2(), 72))) - C04AB.LIZ(c1412505Ya.h2(), 28)) - C04AB.LIZ(c1412505Ya.h2(), 32)) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("重置占位区，list高度=");
        sb.append(i);
        sb.append(", itemCount=");
        sb.append(size);
        sb.append(", footer高度=");
        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
        ALog.d("CoCreatorFooterViewHolder", StringBuilderCache.release(sb));
        if (fLIZ > 0.0f) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1412505Ya.b, R.id.d1d);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = (int) fLIZ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.requestLayout();
        }
    }

    public static final void onChanged$106(AObjectS142S0100000_2 aObjectS142S0100000_2, Object obj) throws Resources.NotFoundException {
        C1B9D c1b9d;
        Aweme aweme;
        int duration;
        long j;
        String strLIZ;
        String strLIZ2;
        String string;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Aweme> nextLiveData;
        Aweme value;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Pair<Aweme, Integer>> nextLiveData2;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Boolean> nextLiveData3;
        WatchLaterDataFlow watchLaterDataFlow;
        if (((Boolean) obj).booleanValue()) {
            C1498605n3 c1498605n3 = (C1498605n3) aObjectS142S0100000_2.l0;
            C2Model mCurrentData = c1498605n3.getMCurrentData();
            String aid = null;
            if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null) {
                AbsSeekBar absSeekBar = (AbsSeekBar) c1498605n3.getView(R.id.fc1);
                View view = c1498605n3.getView(R.id.fc__res_0x7f0a2733);
                TextView textView = (TextView) c1498605n3.getView(R.id._4hd_res_0x7f0ac5d4);
                Video video = aweme.getVideo();
                if (video != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                PlayProgressStruct playProgressStruct = aweme.playProgress;
                if (playProgressStruct != null) {
                    j = playProgressStruct.playProgress;
                } else {
                    j = 0;
                }
                int i = (int) j;
                if (absSeekBar != null) {
                    absSeekBar.setMax(duration);
                    absSeekBar.setProgress(i);
                    absSeekBar.setEnabled(false);
                }
                if (C565300LzZ.LIZ(aweme)) {
                    if (view != null && !ViewExtensionsKt.isVisibile(view)) {
                        C564870Lys c564870Lys = c1498605n3.i;
                        if (c564870Lys != null && (watchLaterDataFlow = c564870Lys.a) != null) {
                            watchLaterDataFlow.A++;
                        }
                        C1499105n8 c1499105n8 = c1498605n3.h;
                        if (c1499105n8 != null && (nextLiveData3 = c1499105n8.e) != null) {
                            nextLiveData3.setValue(Boolean.TRUE);
                        }
                    }
                    C1499105n8 c1499105n82 = c1498605n3.h;
                    if (c1499105n82 != null && (nextLiveData2 = c1499105n82.q) != null) {
                        nextLiveData2.setValue(new Pair<>(aweme, 0));
                    }
                    if (WatchLaterPageOptExperiment.LIZIZ) {
                        if (view != null) {
                            ViewExtensionsKt.makeGone(view);
                        }
                    } else if (view != null) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                    }
                } else if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                boolean z = WatchLaterPageOptExperiment.LIZIZ;
                if (z && Intrinsics.areEqual(c1498605n3.j, "watch_later_finished_list")) {
                    if (textView != null) {
                        ViewExtensionsKt.makeGone(textView);
                    }
                } else {
                    if (textView != null) {
                        ViewExtensionsKt.LJIIIIZZ(textView);
                    }
                    int iLJ = C568660MBx.LJ(i);
                    int iLJ2 = C568660MBx.LJ(duration);
                    if (aweme.isCopyRightLongVideo() && iLJ >= 3600) {
                        strLIZ = C568660MBx.LIZJ(iLJ);
                    } else {
                        strLIZ = C568660MBx.LIZ(iLJ);
                    }
                    if (aweme.isCopyRightLongVideo() && iLJ2 >= 3600) {
                        strLIZ2 = C568660MBx.LIZJ(iLJ2);
                    } else {
                        strLIZ2 = C568660MBx.LIZ(iLJ2);
                    }
                    if (z && !Intrinsics.areEqual(c1498605n3.j, "watch_later_play")) {
                        double d = (iLJ2 - iLJ) / 60.0d;
                        if (d < 1.0d) {
                            if (textView != null) {
                                textView.setText("剩余不足1分钟");
                            }
                        } else if (textView != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("剩余");
                            sb.append((int) Math.floor(d));
                            sb.append("分钟");
                            textView.setText(StringBuilderCache.release(sb));
                        }
                    } else if (textView != null) {
                        Resources resources = c1498605n3.itemView.getResources();
                        if (resources != null) {
                            string = resources.getString(R.string.__res_0x7f11b853, strLIZ, strLIZ2);
                        } else {
                            string = null;
                        }
                        textView.setText(string);
                    }
                }
                C564870Lys c564870Lys2 = c1498605n3.i;
                if (c564870Lys2 != null && (nextLiveData = c564870Lys2.e) != null && (value = nextLiveData.getValue()) != null) {
                    aid = value.getAid();
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    c1498605n3.itemView.setBackgroundResource(R.color.__res_0x7f060040);
                } else {
                    c1498605n3.itemView.setBackgroundColor(0);
                }
            }
        }
    }
}
