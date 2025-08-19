package Y;

import X.AbstractC390690FDk;
import X.C0FQE;
import X.C0FRJ;
import X.C0FSU;
import X.C0FT2;
import X.C0FXT;
import X.C0FXU;
import X.C0W0K;
import X.C0W0L;
import X.C0W15;
import X.C0XNL;
import X.C1353730lDs;
import X.C1363380lTR;
import X.C1373505Ja;
import X.C1500405nL;
import X.C1702100uHl;
import X.C1711890uXY;
import X.C1726060uuP;
import X.C1729600v07;
import X.C1745020vOz;
import X.C1748700vUv;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1865600yXT;
import X.C1866710yZG;
import X.C373360Edf;
import X.C390130FBg;
import X.C390150FBi;
import X.C390700FDl;
import X.C390720FDn;
import X.C390730FDo;
import X.C391320FFv;
import X.C394590FSk;
import X.C395770FWy;
import X.C395830FXe;
import X.C396270FYw;
import X.C396570Fa0;
import X.C397250Fb6;
import X.C398350Fcs;
import X.C398400Fcx;
import X.C398410Fcy;
import X.C561100Lsn;
import X.C561120Lsp;
import X.C574780MZl;
import X.InterfaceC1749770vWe;
import X.InterfaceC1847080y3b;
import X.InterfaceC375700EhR;
import X.InterfaceC390170FBk;
import X.InterfaceC390670FDi;
import X.InterfaceC559030LpS;
import X.InterfaceC830620WbR;
import X.InterfaceC847830X7q;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.DialogType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.TrialCourseServiceViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditTitlePresenter;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.DisturbStatus;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.extension.OfflineActiveDownloadDataExtension;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.extension.OfflineActiveDownloadUIExtension;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.NoticeXPopPanelPresenter;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.page.CommonSubscribeManageDetailActivity;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSwitchItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupAgreementUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsState;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import com.ss.android.ugc.aweme.im.group.api.exp.IMPrivateChatFromGroupMobOpt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAnnouncementFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.vh.AIMemberViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagCustomizedItemBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagUserInfoBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.GroupMemberCustomizedTagPickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.common.util.GroupDialogUtils;
import com.ss.android.ugc.aweme.im.internal.IGroupService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SpecificMsgListView;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.invite.MyFansGroupBriefView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.viewholder.GroupMemberSelectViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.group.GroupShareQrCodeParamsNew;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.mate.apply.MateApplyFragment;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS113S0101000_8;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public class ACListenerS21S0200000_8 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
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
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$0(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$1(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$1(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$10(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$10(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$11(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$11(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$12(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$12(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$13(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$13(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$14(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$14(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$15(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$15(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$16(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$16(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$17(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$17(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$18(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$18(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$19(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$19(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$2(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$2(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$20(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$20(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$21(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$21(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$22(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$22(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$23(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$23(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$24(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$24(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$25(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$25(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$26(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$26(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$27(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$27(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$28(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$28(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$29(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$29(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$3(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$3(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$30(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$30(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$31(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$31(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$32(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$32(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$33(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$33(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$34(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$34(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$35(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$35(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$36(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$36(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$37(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$37(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$38(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$38(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$39(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$39(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$4(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$4(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$40(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$40(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$41(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$41(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$42(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$42(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$43(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$43(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$5(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$5(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$6(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$6(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$7(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$7(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$8(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$8(aCListenerS21S0200000_8, view);
        }
    }

    public static final void onClick$9(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS21S0200000_8, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS21S0200000_8.class.getName());
            LIZ$9(aCListenerS21S0200000_8, view);
        }
    }

    public static void LIZ$1(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        ViewExtensionsKt.makeGone((DuxVacantView) aCListenerS21S0200000_8.l0);
        ((LessonListViewInitPresenter) aCListenerS21S0200000_8.l1).v0().bl1();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.pre68.lis.LessonListViewInitPresenter$configVacantView$1", "com_bytedance_ies_ugc_aweme_classroom_lesson_presenters_list_LessonListViewInitPresenter$configVacantView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        DisturbStatus disturbStatus;
        String simpleName;
        LiveData liveData = (LiveData) ((CommonSubscribeManageDetailActivity) aCListenerS21S0200000_8.l0).X3().l.getValue();
        if (((CommonSubscribeSwitchItemView) aCListenerS21S0200000_8.l1).D1()) {
            disturbStatus = DisturbStatus.UN_DISTURB;
        } else {
            disturbStatus = DisturbStatus.DISTURB;
        }
        liveData.setValue(disturbStatus);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageDetailActivity$initServiceAccountDisturbSwitchView$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageDetailActivity$initServiceAccountDisturbSwitchView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        SubscribeStatus subscribeStatus;
        String simpleName;
        LiveData liveData = (LiveData) ((CommonSubscribeManageDetailActivity) aCListenerS21S0200000_8.l0).X3().k.getValue();
        if (((CommonSubscribeSwitchItemView) aCListenerS21S0200000_8.l1).D1()) {
            subscribeStatus = SubscribeStatus.SUB;
        } else {
            subscribeStatus = SubscribeStatus.UN_SUB;
        }
        liveData.setValue(subscribeStatus);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.ui.pag.CommonSubscribeManageDetailActivity$initServiceAccountSubscribeSwitchView$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_ui_page_CommonSubscribeManageDetailActivity$initServiceAccountSubscribeSwitchView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        InterfaceC847830X7q data;
        EzListViewModel ezListViewModel = (EzListViewModel) ((NoteImageViewHolder) aCListenerS21S0200000_8.l0).e.getValue();
        if (ezListViewModel != null && (data = ezListViewModel.getData()) != null) {
            data.remove((NoteImageViewItem) aCListenerS21S0200000_8.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.note.NoteImageViewHolder$onBind$2", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_note_NoteImageViewHolder$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((GroupMemberTagUserInfoBlock) aCListenerS21S0200000_8.l0).LJIILLIIL().LJI("apply_auth", (TagItem) aCListenerS21S0200000_8.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.GroupMemberTagUserInfoBlock$updateMemberTag$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_GroupMemberTagUserInfoBlock$updateMemberTag$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        C1754270vdu.LIZLLL().LJIIJ((Context) aCListenerS21S0200000_8.l0, ((SpecificMsgListView) aCListenerS21S0200000_8.l1).b, "", 1, "search_page_button");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.SpecificMsgListView$1", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_SpecificMsgListView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String str;
        String simpleName;
        C0FRJ c0frj = (C0FRJ) aCListenerS21S0200000_8.l0;
        c0frj.getClass();
        MateListGuideVM mateListGuideVM = c0frj.LIZLLL;
        if (mateListGuideVM == null || (str = mateListGuideVM.e) == null) {
            str = "";
        }
        C398350Fcs.LIZIZ(str, "click");
        ((C0FRJ) aCListenerS21S0200000_8.l0).LIZIZ((MateListGuideVM) aCListenerS21S0200000_8.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateGuideLogic$bindVMBeforeShow$1", "com_ss_android_ugc_aweme_mate_common_guide_MateGuideLogic$bindVMBeforeShow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String str;
        String simpleName;
        C0FRJ c0frj = (C0FRJ) aCListenerS21S0200000_8.l0;
        c0frj.getClass();
        MateListGuideVM mateListGuideVM = c0frj.LIZLLL;
        if (mateListGuideVM == null || (str = mateListGuideVM.e) == null) {
            str = "";
        }
        C398350Fcs.LIZIZ(str, FreeSpaceBox.TYPE);
        ((C0FRJ) aCListenerS21S0200000_8.l0).LIZIZ((MateListGuideVM) aCListenerS21S0200000_8.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateGuideLogic$bindVMBeforeShow$2", "com_ss_android_ugc_aweme_mate_common_guide_MateGuideLogic$bindVMBeforeShow$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String str;
        C0FRJ c0frj = (C0FRJ) aCListenerS21S0200000_8.l0;
        c0frj.getClass();
        MateListGuideVM mateListGuideVM = c0frj.LIZLLL;
        if (mateListGuideVM == null || (str = mateListGuideVM.e) == null) {
            str = "";
        }
        C398350Fcs.LIZIZ(str, "add_friend");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1353730lDs.LIZ(context, ((MateListGuideVM) aCListenerS21S0200000_8.l1).e, "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS21S0200000_8.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.com.gu.MateGuideLogic$bindVMBeforeShow$3", "com_ss_android_ugc_aweme_mate_common_guide_MateGuideLogic$bindVMBeforeShow$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String uid;
        String jumpUrl;
        aCListenerS21S0200000_8.getClass();
        User userLIZIZ = C0FQE.LIZIZ();
        String simpleName = null;
        if (userLIZIZ != null && (uid = userLIZIZ.getUid()) != null && !C397250Fb6.LJ((Conversation) aCListenerS21S0200000_8.l0, uid) && (jumpUrl = ((GroupMemberLabelStruct) aCListenerS21S0200000_8.l1).getJumpUrl()) != null) {
            C1726060uuP.LIZIZ(jumpUrl, "ecom_subscribe_rule_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.man.GroupMemberTagHelper$bindEcomSubscribeTag$listener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_manager_GroupMemberTagHelper$bindEcomSubscribeTag$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJLI("chat", ((GroupAgreementUI) aCListenerS21S0200000_8.l0).sessionInfo.getConversationId(), "click");
            GroupDialogUtils groupDialogUtils = GroupDialogUtils.LIZ;
            Context context = ((View) aCListenerS21S0200000_8.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String conversationId = ((GroupAgreementUI) aCListenerS21S0200000_8.l0).sessionInfo.getConversationId();
            groupDialogUtils.getClass();
            GroupDialogUtils.LIZ(context, conversationId, "chat");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.compoent.GroupAgreementUI$onViewCreated$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_title_compoent_GroupAgreementUI$onViewCreated$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        Context context;
        aCListenerS21S0200000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
            DmtTextView dmtTextView = ((TagsCellUI) aCListenerS21S0200000_8.l0).mActiveInGroupTv;
            if (dmtTextView != null) {
                context = dmtTextView.getContext();
            } else {
                context = null;
            }
            interfaceC1749770vWeLJFF.LJIILJJIL(context, ((TagsState) aCListenerS21S0200000_8.l1).getCanClickActiveWithCid().getSecond(), "chat", ((TagsState) aCListenerS21S0200000_8.l1).getActiveStatusText());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.TagsCellUI$bindActiveStatus$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_basic_TagsCellUI$bindActiveStatus$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        String conversationId;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((SingleChatAlbumListBlock) aCListenerS21S0200000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Conversation conversation = (Conversation) aCListenerS21S0200000_8.l1;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            String string = ((SingleChatAlbumListBlock) aCListenerS21S0200000_8.l0).LJJI().getString(R.string.__res_0x7f113cda);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, conversationId, string, 2, "setting_page_cell");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.it.SingleChatAlbumListBlock$updateUI$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chatprofilepage_item_SingleChatAlbumListBlock$updateUI$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        aCListenerS21S0200000_8.getClass();
        C1865600yXT.LIZJ("private_page");
        Context contextLJJI = ((C0FSU) aCListenerS21S0200000_8.l0).LJJI();
        String simpleName = null;
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(12, null);
        builderLIZ.setEnterMethod("private_page");
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.I = true;
        enterRelationParams.F = "message";
        enterRelationParams.A = ((C0FSU) aCListenerS21S0200000_8.l0).f3733t;
        LinkedHashSet<IMContact> linkedHashSet = new LinkedHashSet<>();
        IMUser iMUser = (IMUser) aCListenerS21S0200000_8.l1;
        linkedHashSet.add(IMUser.Companion.fromUser(C0FQE.LIZIZ()));
        linkedHashSet.add(iMUser);
        EnterRelationParams enterRelationParams2 = builderLIZ.LIZ;
        enterRelationParams2.x = linkedHashSet;
        RelationSelectActivity.Z3(contextLJJI, enterRelationParams2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.it.SingleChatCreateGroupBlock$updateUI$1", "com_ss_android_ugc_aweme_im_business_chatprofilepage_item_SingleChatCreateGroupBlock$updateUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        String conversationId;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((SingleChatShareAwemeListBlock) aCListenerS21S0200000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Conversation conversation = (Conversation) aCListenerS21S0200000_8.l1;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            String string = ((SingleChatShareAwemeListBlock) aCListenerS21S0200000_8.l0).LJJI().getString(R.string.__res_0x7f113cdb);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, conversationId, string, 3, "setting_page_cell");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatprofilepage.it.SingleChatShareAwemeListBlock$updateUI$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chatprofilepage_item_SingleChatShareAwemeListBlock$updateUI$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (C1373505Ja.LIZIZ(view, 500L)) {
            IMLog.i("HasReadAdapter", "has read double click");
        } else {
            if (ImAbNewReportV3Experiment.LIZ()) {
                C1748700vUv.LIZ.LJII(((IMMember) aCListenerS21S0200000_8.l0).getUidS(), ((C396270FYw) aCListenerS21S0200000_8.l1).a, null, false, null, null, "chat");
            } else {
                String uidS = ((IMMember) aCListenerS21S0200000_8.l0).getUidS();
                String str = ((C396270FYw) aCListenerS21S0200000_8.l1).a;
                C1748700vUv.LIZ.LJII(uidS, str, null, false, null, null, C574780MZl.LIZ(C1854550yFe.LJJIJ(str)));
            }
            if (ImAbNewReportV2Experiment.LIZ()) {
                EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(((IMMember) aCListenerS21S0200000_8.l0).getUidS());
                String str2 = ((C396270FYw) aCListenerS21S0200000_8.l1).a;
                if (str2 == null) {
                    str2 = "";
                }
                enterPersonalDetailEvent.LJII(str2, "click_message_read_user_list_head");
                enterPersonalDetailEvent.LIZJ("fans_tag", C1854550yFe.LJJI((IMMember) aCListenerS21S0200000_8.l0));
                enterPersonalDetailEvent.report();
            } else {
                new C1854550yFe().LJIILIIL(((IMMember) aCListenerS21S0200000_8.l0).getUidS(), "chat_message_read", "click_head");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mlbbpage.HasReadUserItemViewHolder$bindCommon$clickListener$1", "com_ss_android_ugc_aweme_im_business_mlbbpage_HasReadUserItemViewHolder$bindCommon$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            InterfaceC390670FDi interfaceC390670FDiLIZIZ = ((C390730FDo) aCListenerS21S0200000_8.l0).a.LIZIZ.LIZIZ();
            if (interfaceC390670FDiLIZIZ != null) {
                IMContact iMContact = (IMContact) aCListenerS21S0200000_8.l1;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC390670FDiLIZIZ.LIZ(context, iMContact);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.contactpicker.ContactPickerViewHolder$bind$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerViewHolder$bind$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String uidS;
        AbstractC390690FDk abstractC390690FDk = ((C390730FDo) aCListenerS21S0200000_8.l0).a.LIZ;
        String simpleName = null;
        if (Intrinsics.areEqual(abstractC390690FDk, C390700FDl.LIZ)) {
            if (!C1373505Ja.LIZIZ(view, 1200)) {
                IMContact iMContact = (IMContact) aCListenerS21S0200000_8.l1;
                if (!(iMContact instanceof IMUser)) {
                    iMContact = null;
                }
                if (iMContact != null) {
                    uidS = iMContact.getUidS();
                } else {
                    uidS = null;
                }
                C1748700vUv.LIZ.LJII(uidS, null, null, false, null, null, "chat");
            }
        } else if (abstractC390690FDk instanceof C390720FDn) {
            InterfaceC375700EhR interfaceC375700EhRLIZJ = ((C390730FDo) aCListenerS21S0200000_8.l0).a.LIZIZ.LIZJ();
            if (interfaceC375700EhRLIZJ != null) {
                IMContact iMContact2 = (IMContact) aCListenerS21S0200000_8.l1;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC375700EhRLIZJ.LIZIZ(context, iMContact2);
            }
        } else {
            Intrinsics.areEqual(abstractC390690FDk, new AbstractC390690FDk() { // from class: X.0FDj
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.contactpicker.ContactPickerViewHolder$bind$2", "com_ss_android_ugc_aweme_im_contactpicker_ContactPickerViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        String conversationId;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((GroupChatAlbumListBlock) aCListenerS21S0200000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Conversation conversation = (Conversation) aCListenerS21S0200000_8.l1;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            String string = ((GroupChatAlbumListBlock) aCListenerS21S0200000_8.l0).LJJI().getString(R.string.__res_0x7f1140dd);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, conversationId, string, 2, "setting_page_cell");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupChatAlbumListBlock$bindItemView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupChatAlbumListBlock$bindItemView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        String conversationId;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IGroupService iGroupServiceLIZLLL = C1754270vdu.LIZLLL();
            Context context = ((GroupChatShareAwemeListBlock) aCListenerS21S0200000_8.l0).LJIILJJIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Conversation conversation = (Conversation) aCListenerS21S0200000_8.l1;
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            String string = ((GroupChatShareAwemeListBlock) aCListenerS21S0200000_8.l0).LJJI().getString(R.string.__res_0x7f1140df);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iGroupServiceLIZLLL.LJIIJ(context, conversationId, string, 3, "setting_page_cell");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.GroupChatShareAwemeListBlock$bindItemView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_item_GroupChatShareAwemeListBlock$bindItemView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws NumberFormatException {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1000L)) {
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LJIIJ((Conversation) aCListenerS21S0200000_8.l0)) {
                    Conversation conversation = (Conversation) aCListenerS21S0200000_8.l0;
                    Intrinsics.checkNotNull(conversation);
                    if (!conversation.isMember()) {
                        C1745020vOz.LJII(((GroupAnnouncementFragment) aCListenerS21S0200000_8.l1).getContext(), R.string.__res_0x7f11488a, 0, 12);
                    } else if (c1838840xqJ.LIZJ().LJII((Conversation) aCListenerS21S0200000_8.l0)) {
                        C1745020vOz.LJII(((GroupAnnouncementFragment) aCListenerS21S0200000_8.l1).getContext(), R.string.__res_0x7f1140b0, 0, 12);
                    } else {
                        Conversation conversation2 = (Conversation) aCListenerS21S0200000_8.l0;
                        Intrinsics.checkNotNull(conversation2);
                        if (conversation2.isDissolved()) {
                            C1745020vOz.LJII(((GroupAnnouncementFragment) aCListenerS21S0200000_8.l1).getContext(), R.string.__res_0x7f114133, 0, 12);
                        }
                    }
                } else {
                    ((GroupAnnouncementFragment) aCListenerS21S0200000_8.l1).EV(view.isSelected());
                }
                ((GroupAnnouncementFragment) aCListenerS21S0200000_8.l1).CV("livesdk_live_announce_card_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.GroupAnnouncementFragment$updateLiveAnnouncement$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_GroupAnnouncementFragment$updateLiveAnnouncement$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (((TagItem) aCListenerS21S0200000_8.l0) == null) {
                GroupMemberTagCustomizedItemBlock groupMemberTagCustomizedItemBlock = (GroupMemberTagCustomizedItemBlock) aCListenerS21S0200000_8.l1;
                groupMemberTagCustomizedItemBlock.getClass();
                GroupMemberCustomizedTagPickerLauncher groupMemberCustomizedTagPickerLauncher = new GroupMemberCustomizedTagPickerLauncher(groupMemberTagCustomizedItemBlock.f3733t, groupMemberTagCustomizedItemBlock.v);
                Context context = groupMemberTagCustomizedItemBlock.LJIILJJIL().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                groupMemberCustomizedTagPickerLauncher.LJIIIIZZ(context);
            } else if (!Intrinsics.areEqual(((GroupMemberTagCustomizedItemBlock) aCListenerS21S0200000_8.l1).LJIILLIIL().LJ("tag_choose"), ((TagItem) aCListenerS21S0200000_8.l0).getTagKey())) {
                ((GroupMemberTagCustomizedItemBlock) aCListenerS21S0200000_8.l1).LJIILLIIL().LJI("user_action_tag_choose", ((TagItem) aCListenerS21S0200000_8.l0).getTagKey());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.tagsetting.GroupMemberTagCustomizedItemBlock$updateView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_tagsetting_GroupMemberTagCustomizedItemBlock$updateView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        long uid;
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        String str = ((C395770FWy) aCListenerS21S0200000_8.l0).d;
        IMMember iMMember = (IMMember) aCListenerS21S0200000_8.l1;
        if (iMMember != null) {
            uid = iMMember.getUid();
        } else {
            uid = 0;
        }
        int value = GroupRole.ORDINARY.getValue();
        final C395770FWy c395770FWy = (C395770FWy) aCListenerS21S0200000_8.l0;
        C397250Fb6.LJFF(str, uid, value, new IRequestListener<Member>() { // from class: X.0Eud
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Member member) {
                c395770FWy.e.invoke();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C398470Fd4.LIZJ(c395770FWy.itemView.getContext(), iMError, true);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.ManagerMemberAdapter$ManagerMemberViewHolder$bind$2", "com_ss_android_ugc_aweme_im_sdk_detail_ManagerMemberAdapter$ManagerMemberViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        if (SmartRouter.canOpen(((ServiceEntrance) aCListenerS21S0200000_8.l0).getSchema())) {
            SmartRouter.buildRoute(((TrialCourseServiceViewHolder) aCListenerS21S0200000_8.l1).getContext(), ((ServiceEntrance) aCListenerS21S0200000_8.l0).getSchema()).open();
        }
        ((TrialCourseServiceViewHolder) aCListenerS21S0200000_8.l1).h2(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.out9.TrialCourseServiceViewHolder$onBind$1$1", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_outline_TrialCourseServiceViewHolder$onBind$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        aCListenerS21S0200000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            MyFansGroupBriefView myFansGroupBriefView = (MyFansGroupBriefView) aCListenerS21S0200000_8.l0;
            if (myFansGroupBriefView.b <= 0) {
                C1745020vOz.LJII((Context) aCListenerS21S0200000_8.l1, R.string.__res_0x7f113e2b, 0, 12);
            } else {
                String str = myFansGroupBriefView.d;
                if (str == null) {
                    str = "";
                }
                C1854550yFe.LJJZ("im_group_invite_click", "", "my_fans_group_page", "my_fans_group_page", str);
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(28, null);
                builderLIZ.LIZIZ(Integer.valueOf(((MyFansGroupBriefView) aCListenerS21S0200000_8.l0).b), "group_total_count");
                builderLIZ.LIZIZ(Integer.valueOf(((MyFansGroupBriefView) aCListenerS21S0200000_8.l0).c), "group_total_member_count");
                RelationSelectActivity.Z3((Context) aCListenerS21S0200000_8.l1, builderLIZ.LIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.inv.MyFansGroupBriefView$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_invite_MyFansGroupBriefView$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        aCListenerS21S0200000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            if (IMPrivateChatFromGroupMobOpt.LIZ()) {
                C1748700vUv.LIZ.LJII(((IMContact) aCListenerS21S0200000_8.l0).getUidS(), ((GroupMemberSelectViewHolder) aCListenerS21S0200000_8.l1).r.f10742t, ((IMContact) aCListenerS21S0200000_8.l0).getSecUid(), false, null, null, "chat_group_member");
            } else {
                C1748700vUv.LIZ.LIZIZ(null, ((IMContact) aCListenerS21S0200000_8.l0).getUidS(), ((IMContact) aCListenerS21S0200000_8.l0).getSecUid());
            }
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C561120Lsp.LIZ(interfaceC559030LpSLIZLLL, ((GroupMemberSelectViewHolder) aCListenerS21S0200000_8.l1).r.f10742t);
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("enter_from", "delete_group_member");
            c1849320y7D.LJJIFFI("enter_method", "click_head");
            C561100Lsn.LIZ(c1849320y7D, "enter_personal_detail");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.vie.GroupMemberSelectViewHolder$bind$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_group_viewholder_GroupMemberSelectViewHolder$bind$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        GroupShareQrCodeParamsNew groupShareQrCodeParamsNew = GroupShareQrCodeParamsNew.INSTANCE;
        ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aCListenerS21S0200000_8.l0;
        SharePackage sharePackage = (SharePackage) aCListenerS21S0200000_8.l1;
        groupShareQrCodeParamsNew.getClass();
        InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
        Activity context = shareQrcodeConfig.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Activity context2 = shareQrcodeConfig.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = shareQrcodeConfig.LJIILJJIL;
        Intrinsics.checkNotNull(str);
        interfaceC1749770vWeLJFF.LJIJJ((FragmentActivity) context, supportFragmentManager, str, new ALambdaS600S0200000_24(shareQrcodeConfig, sharePackage, 7));
        String str2 = C1848800y6N.LIZ;
        String str3 = ((ShareQrcodeConfig) aCListenerS21S0200000_8.l0).LJIILJJIL;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("enter_from", "qrcode_panel");
        C1866710yZG.LJFF("click_group_qrcode_validation_period_entrance", c1849320y7D.builder());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.gr.GroupShareQrCodeParamsNew$getShowView$4", "com_ss_android_ugc_aweme_im_share_group_GroupShareQrCodeParamsNew$getShowView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0200000_8.l0)) {
            RelationLog.i("Social_Friends_MateApplyFragment", "unreadTipsLayout close clicked");
            View view2 = ((MateApplyFragment) aCListenerS21S0200000_8.l1).h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            RelationLog.i("Social_Friends_MateApplyKeva", "updateTipsShowCount");
            int i = C391320FFv.LIZIZ().getInt("show_tips_count", 0) + 1;
            C391320FFv.LIZIZ().storeInt("show_tips_count", i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTipsShowCount, new count: ");
            sb.append(i);
            RelationLog.i("Social_Friends_MateApplyKeva", StringBuilderCache.release(sb));
            ((MateApplyFragment) aCListenerS21S0200000_8.l1).EV();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.app30.MateApplyFragment$initUnreadTipsLayout$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_mate_apply_MateApplyFragment$initUnreadTipsLayout$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View curItemView) {
        Dialog dialog;
        aCListenerS21S0200000_8.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS21S0200000_8.l0).setChecked(curItemView);
        if (curItemView.getId() == R.id.xxh) {
            C0W15 c0w15 = (C0W15) aCListenerS21S0200000_8.l1;
            c0w15.LIZIZ(0);
            c0w15.b.bl1(new ALambdaS113S0101000_8(0, c0w15, 5), false);
        } else if (curItemView.getId() == R.id.xxt) {
            C0W15 c0w152 = (C0W15) aCListenerS21S0200000_8.l1;
            c0w152.LIZIZ(1);
            c0w152.b.bl1(new ALambdaS113S0101000_8(1, c0w152, 5), true);
        }
        Object obj = (ISettingControlItemDialog) aCListenerS21S0200000_8.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS21S0200000_8.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyRecommendFamiliarToMeItemAction$setReduceRecommendItemData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyRecommendFamiliarToMeItemAction$setReduceRecommendItemData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        String simpleName;
        if (!C0FT2.LIZ((View) aCListenerS21S0200000_8.l0)) {
            ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).x0().ml1(DialogType.CLEAR_CONFIRM);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(QPresenterKt.getContext((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1));
            duxAlertDialogBuilder.title("确定要清空笔记吗？");
            duxAlertDialogBuilder.message("清空后将无法恢复");
            duxAlertDialogBuilder.horizontalButton();
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "我再想想", (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.positiveButton("确定", new ALambdaS945S0100000_8((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1, 14));
            duxAlertDialogBuilder.cancelable(true);
            duxAlertDialogBuilder.onDismiss(new ADListenerS700S0100000_8((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1, 0));
            duxAlertDialogBuilder.show();
            C398410Fcy.LIZ("clear", "click", ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).o0().Zk1());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditActionsPresenter$initComponent$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditActionsPresenter$initComponent$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View curItemView) {
        Dialog dialog;
        aCListenerS21S0200000_8.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        ((ISettingControlItemDialog) aCListenerS21S0200000_8.l0).setChecked(curItemView);
        if (curItemView.getId() == R.id.xxh) {
            C0W0L c0w0l = (C0W0L) aCListenerS21S0200000_8.l1;
            c0w0l.b.al1(0, "game_permission", new ALambdaS113S0101000_8(c0w0l, 0, 4));
        } else if (curItemView.getId() == R.id.xxo) {
            C0W0L c0w0l2 = (C0W0L) aCListenerS21S0200000_8.l1;
            c0w0l2.b.al1(1, "game_permission", new ALambdaS113S0101000_8(c0w0l2, 1, 4));
        } else if (curItemView.getId() == R.id.xxy) {
            C0W0L c0w0l3 = (C0W0L) aCListenerS21S0200000_8.l1;
            c0w0l3.b.al1(2, "game_permission", new ALambdaS113S0101000_8(c0w0l3, 2, 4));
        }
        Object obj = (ISettingControlItemDialog) aCListenerS21S0200000_8.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS21S0200000_8.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyGamePermissionItemAction$setGamePermissionData$listener$1", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyGamePermissionItemAction$setGamePermissionData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0200000_8.l0)) {
            View view2 = (View) aCListenerS21S0200000_8.l0;
            Message message = ((C1702100uHl) aCListenerS21S0200000_8.l1).LJFF;
            if (message != null) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view2.getContext(), R.string.__res_0x7f11b489);
                } else {
                    ImageView imageView = ((C1702100uHl) aCListenerS21S0200000_8.l1).LIZLLL;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("likeBtn");
                        imageView = null;
                    }
                    if (imageView.isSelected()) {
                        C1729600v07.LJJJJLI(message, "0");
                        ((C1702100uHl) aCListenerS21S0200000_8.l1).LIZ("cancel_good");
                    } else {
                        C1729600v07.LJJJJLI(message, ProfileManager.VERSION);
                        ((C1702100uHl) aCListenerS21S0200000_8.l1).LIZ("good");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.msglikepanel.AiMsgLikePanel$ensureView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_msglikepanel_AiMsgLikePanel$ensureView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0200000_8.l0)) {
            View view2 = (View) aCListenerS21S0200000_8.l0;
            Message message = ((C1702100uHl) aCListenerS21S0200000_8.l1).LJFF;
            if (message != null) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DuxToast.showText(view2.getContext(), R.string.__res_0x7f11b489);
                } else {
                    ImageView imageView = ((C1702100uHl) aCListenerS21S0200000_8.l1).LJ;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dislikeBtn");
                        imageView = null;
                    }
                    if (imageView.isSelected()) {
                        C1729600v07.LJJJJLI(message, "0");
                        ((C1702100uHl) aCListenerS21S0200000_8.l1).LIZ("cancel_bad");
                    } else {
                        C1729600v07.LJJJJLI(message, "2");
                        ((C1702100uHl) aCListenerS21S0200000_8.l1).LIZ("bad");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.msglikepanel.AiMsgLikePanel$ensureView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_msglikepanel_AiMsgLikePanel$ensureView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        String simpleName;
        if (!C0FT2.LIZIZ((View) aCListenerS21S0200000_8.l0, 500L)) {
            ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).w0().il1();
            ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).x0().il1(new ALambdaS904S0100000_20((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1, 77));
            C398410Fcy.LIZ("tag", "click", ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).o0().Zk1());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditActionsPresenter$initComponent$$inlined$setNoDoubleClickListener$1", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditActionsPresenter$initComponent$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws JSONException {
        String simpleName;
        if (!C0FT2.LIZIZ((View) aCListenerS21S0200000_8.l0, 500L)) {
            ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).w0().gl1();
            C398410Fcy.LIZ("screenshot", "click", ((NoteEditActionsPresenter) aCListenerS21S0200000_8.l1).o0().Zk1());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditActionsPresenter$initComponent$$inlined$setNoDoubleClickListener$2", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditActionsPresenter$initComponent$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        if (!C0FT2.LIZ((View) aCListenerS21S0200000_8.l0)) {
            if (((NoteEditTitlePresenter) aCListenerS21S0200000_8.l1).x0().hl1().isKeyBoardOpen()) {
                C398400Fcx.LIZ(((NoteEditTitlePresenter) aCListenerS21S0200000_8.l1).getView());
                ((NoteEditTitlePresenter) aCListenerS21S0200000_8.l1).x0().ll1(false);
            } else if (!((NoteEditTitlePresenter) aCListenerS21S0200000_8.l1).x0().hl1().isSuccessCommit()) {
                ((NoteEditTitlePresenter) aCListenerS21S0200000_8.l1).y0();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.note.NoteEditTitlePresenter$initComponent$$inlined$setDebounceClickListener$1", "com_bytedance_ies_ugc_aweme_classroom_note_NoteEditTitlePresenter$initComponent$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        aCListenerS21S0200000_8.getClass();
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(view)) {
            DetailFeedParam detailFeedParam = new DetailFeedParam();
            detailFeedParam.setAid(((Aweme) aCListenerS21S0200000_8.l1).getAid());
            detailFeedParam.setPreviousPage("offline_active_download");
            detailFeedParam.setEventType("offline_mode");
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
            ((C1500405nL) aCListenerS21S0200000_8.l0).getClass();
            DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
            detailFeedRouterBuildRoute.dataExtension(OfflineActiveDownloadDataExtension.class, listLJIIZILJ);
            detailFeedRouterBuildRoute.uiExtension(OfflineActiveDownloadUIExtension.class);
            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
            detailFeedRouterBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.ada.DownloadedAdapter$NormalVideoItemViewHolder$bind$2", "com_ss_android_ugc_aweme_feed_cache_offlinemode_download_center_adapter_DownloadedAdapter$NormalVideoItemViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS21S0200000_8.l0)) {
            View view2 = (View) aCListenerS21S0200000_8.l0;
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title("弹幕调试数据");
            duxAlertDialogBuilder.message(((InterfaceC830620WbR) aCListenerS21S0200000_8.l1).getDebugInfo());
            duxAlertDialogBuilder.positiveButton("复制", new ALambdaS588S0200000_12(view2, (InterfaceC830620WbR) aCListenerS21S0200000_8.l1, 6));
            duxAlertDialogBuilder.negativeButton("har调试", new ALambdaS963S0100000_26(view2, 10));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuActionBubble$initDebugAction$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_danmaku_ui_DanmakuActionBubble$initDebugAction$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, com.bytedance.dux.toast.PopupToast] */
    public static void LIZ$10(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        List<SubscribeChannel> channelList;
        SubscribeChannel subscribeChannel;
        List<Subcategory> subcategoryList;
        final NoticeXPopPanelPresenter noticeXPopPanelPresenter = (NoticeXPopPanelPresenter) aCListenerS21S0200000_8.l0;
        Subcategory subcategory2 = (Subcategory) aCListenerS21S0200000_8.l1;
        SubscribePop subscribePop = noticeXPopPanelPresenter.LIZIZ.LIZ;
        String simpleName = null;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            ArrayList arrayList = new ArrayList();
            ServiceAccount serviceAccount2 = noticeXPopPanelPresenter.LIZIZ.LIZIZ;
            if (serviceAccount2 != null && (subcategoryList = serviceAccount2.getSubcategoryList()) != null) {
                subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) subcategoryList);
            } else {
                subcategory = null;
            }
            List<SubscribeChannel> channelList2 = subcategory2.getChannelList();
            if (channelList2 != null) {
                int i = 0;
                for (Object obj : channelList2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SubscribeChannel subscribeChannel2 = (SubscribeChannel) obj;
                    if (subcategory == null || (channelList = subcategory.getChannelList()) == null || (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.getOrNull(channelList, i)) == null || subscribeChannel2.getSubStatus() != subscribeChannel.getSubStatus()) {
                        arrayList.add(new C390150FBi(subcategory2.getId(), subcategory2.getName(), subscribeChannel2.getId(), subscribeChannel2.getSubStatus()));
                    }
                    i = i2;
                }
            }
            if (arrayList.isEmpty()) {
                noticeXPopPanelPresenter.LIZLLL(null);
            } else {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = DuxToastV2.LJ(DuxToastV2.INSTANCE, noticeXPopPanelPresenter.LIZ.LIZ(), null, true, true, null, 50);
                CommonSubscribePanelTask commonSubscribePanelTask = noticeXPopPanelPresenter.LIZIZ.LIZJ;
                if (commonSubscribePanelTask != null) {
                    commonSubscribePanelTask.LJ(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 159));
                }
                final C390130FBg c390130FBg = new C390130FBg(null, null, serviceAccount.getId(), arrayList, 6);
                CommonSubscribeApi.LJ(c390130FBg, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FUI
                    @Override // X.InterfaceC390170FBk
                    public final void onFailure(Throwable th) {
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        noticeXPopPanelPresenter.LIZJ();
                    }

                    @Override // X.InterfaceC390170FBk
                    public final void onSuccess(BaseResponse baseResponse) {
                        BaseResponse baseResponse2 = baseResponse;
                        IDuxToastOperation iDuxToastOperation = objectRef.element;
                        if (iDuxToastOperation != null) {
                            iDuxToastOperation.dismiss();
                        }
                        objectRef.element = null;
                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                            noticeXPopPanelPresenter.LIZLLL(c390130FBg);
                        } else {
                            noticeXPopPanelPresenter.LIZJ();
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.pre.im.NoticeXPopPanelPresenter$initPrimaryBtn$1$1", "com_ss_android_ugc_aweme_homepage_commonsubscribe_presenter_impl_NoticeXPopPanelPresenter$initPrimaryBtn$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        EnterAiDoubleListPageParams enterAiDoubleListPageParams;
        String conversationId;
        String str;
        String str2;
        String str3;
        HashMap<String, String> ext;
        HashMap<String, String> ext2;
        String str4;
        HashMap<String, String> ext3;
        String str5;
        HashMap<String, String> ext4;
        HashMap<String, String> ext5;
        String str6;
        HashMap<String, String> ext6;
        HashMap<String, String> ext7;
        HashMap<String, String> ext8;
        HashMap<String, String> ext9;
        HashMap<String, String> ext10;
        String str7;
        HashMap<String, String> ext11;
        HashMap<String, String> ext12;
        HashMap<String, String> ext13;
        HashMap<String, String> ext14;
        EnterAiDoubleListPageParams enterAiDoubleListPageParams2;
        aCListenerS21S0200000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            final AIMemberViewHolder aIMemberViewHolder = (AIMemberViewHolder) aCListenerS21S0200000_8.l0;
            AIDoubleShowModel aIDoubleShowModel = (AIDoubleShowModel) aCListenerS21S0200000_8.l1;
            C394590FSk c394590FSk = aIMemberViewHolder.g;
            if (c394590FSk != null) {
                enterAiDoubleListPageParams = c394590FSk.LIZIZ;
            } else {
                enterAiDoubleListPageParams = null;
            }
            String str8 = "";
            if (c394590FSk == null || (enterAiDoubleListPageParams2 = c394590FSk.LIZIZ) == null || (conversationId = enterAiDoubleListPageParams2.getConversationId()) == null) {
                conversationId = "";
            }
            ActionType actionType = ActionType.MANAGE;
            Integer numValueOf = Integer.valueOf(aIMemberViewHolder.getAdapterPosition());
            C0FXU c0fxu = new C0FXU() { // from class: X.0FXI
                @Override // X.C0FXU
                public final void LIZ(AIDoubleShowModel aiUser) {
                    Intrinsics.checkNotNullParameter(aiUser, "aiUser");
                    DuxToast.showText(aIMemberViewHolder.itemView.getContext(), CommonExtKt.LJIIJJI(R.string.__res_0x7f114086));
                }
            };
            HashMap map = new HashMap();
            if (enterAiDoubleListPageParams == null || (ext14 = enterAiDoubleListPageParams.getExt()) == null || (str = ext14.get("enter_from")) == null) {
                str = "";
            }
            map.put("enter_from", str);
            if (enterAiDoubleListPageParams == null || (ext13 = enterAiDoubleListPageParams.getExt()) == null || (str2 = ext13.get("enter_method")) == null) {
                str2 = "";
            }
            map.put("enter_method", str2);
            if (enterAiDoubleListPageParams == null || (ext12 = enterAiDoubleListPageParams.getExt()) == null || (str3 = ext12.get("source")) == null) {
                str3 = "";
            }
            map.put("source", str3);
            if (enterAiDoubleListPageParams != null && (ext10 = enterAiDoubleListPageParams.getExt()) != null && ext10.get(MiPushMessage.KEY_CONTENT) != null) {
                if (enterAiDoubleListPageParams == null || (ext11 = enterAiDoubleListPageParams.getExt()) == null || (str7 = ext11.get(MiPushMessage.KEY_CONTENT)) == null) {
                    str7 = "";
                }
                map.put(MiPushMessage.KEY_CONTENT, str7);
            }
            if (enterAiDoubleListPageParams != null && (ext9 = enterAiDoubleListPageParams.getExt()) != null && ext9.get("should_mob") != null) {
                map.put("should_mob", "should_mob");
            }
            if (enterAiDoubleListPageParams != null && (ext8 = enterAiDoubleListPageParams.getExt()) != null && ext8.get("should_dismiss") != null) {
                map.put("should_dismiss", "should_dismiss");
            }
            if (enterAiDoubleListPageParams != null && (ext7 = enterAiDoubleListPageParams.getExt()) != null && ext7.get("is_from_recommend_dialog") != null) {
                map.put("is_from_recommend_dialog", "is_from_recommend_dialog");
            }
            if (enterAiDoubleListPageParams != null && (ext5 = enterAiDoubleListPageParams.getExt()) != null && ext5.get("task_id") != null) {
                if (enterAiDoubleListPageParams == null || (ext6 = enterAiDoubleListPageParams.getExt()) == null || (str6 = ext6.get("task_id")) == null) {
                    str6 = "";
                }
                map.put("task_id", str6);
            }
            if (enterAiDoubleListPageParams != null && (ext3 = enterAiDoubleListPageParams.getExt()) != null && ext3.get("task_group") != null) {
                if (enterAiDoubleListPageParams == null || (ext4 = enterAiDoubleListPageParams.getExt()) == null || (str5 = ext4.get("task_group")) == null) {
                    str5 = "";
                }
                map.put("task_group", str5);
            }
            if (enterAiDoubleListPageParams != null && (ext = enterAiDoubleListPageParams.getExt()) != null && ext.get("task_token") != null) {
                if (enterAiDoubleListPageParams != null && (ext2 = enterAiDoubleListPageParams.getExt()) != null && (str4 = ext2.get("task_token")) != null) {
                    str8 = str4;
                }
                map.put("task_token", str8);
            }
            AIDoubleManageUtils.LJI(aIMemberViewHolder.itemView.getContext(), new C0FXT(aIDoubleShowModel, conversationId, actionType, numValueOf, c0fxu, map));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.ass1.vh.AIMemberViewHolder$bindClickListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_assistant_vh_AIMemberViewHolder$bindClickListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String uidS;
        String conversationId;
        String uidS2;
        String uidS3;
        String conversationId2;
        String uidS4;
        String conversationId3;
        aCListenerS21S0200000_8.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((Function0) aCListenerS21S0200000_8.l0).invoke();
            if (ImAbNewReportV3Experiment.LIZ()) {
                IMMember iMMember = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember != null) {
                    uidS4 = iMMember.getUidS();
                } else {
                    uidS4 = null;
                }
                IMMember iMMember2 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember2 != null) {
                    conversationId3 = iMMember2.getConversationId();
                } else {
                    conversationId3 = null;
                }
                C1748700vUv.LIZ.LJII(uidS4, conversationId3, null, false, null, null, "chat_setting");
            } else {
                IMMember iMMember3 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember3 != null) {
                    uidS = iMMember3.getUidS();
                } else {
                    uidS = null;
                }
                IMMember iMMember4 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember4 != null) {
                    conversationId = iMMember4.getConversationId();
                } else {
                    conversationId = null;
                }
                C1748700vUv.LIZ.LJII(uidS, conversationId, null, false, null, null, "chat_detail");
            }
            String str = "";
            if (ImAbNewReportV2Experiment.LIZ()) {
                IMMember iMMember5 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember5 == null || (uidS3 = iMMember5.getUidS()) == null) {
                    uidS3 = "";
                }
                EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(uidS3);
                IMMember iMMember6 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember6 != null && (conversationId2 = iMMember6.getConversationId()) != null) {
                    str = conversationId2;
                }
                C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(str);
                c1711890uXYLJFF.LIZLLL = false;
                enterPersonalDetailEvent.LIZIZ = "chat_setting";
                enterPersonalDetailEvent.LJ(c1711890uXYLJFF);
                enterPersonalDetailEvent.LIZJ = "click_member_cell_head";
                enterPersonalDetailEvent.LIZJ("fans_tag", C1854550yFe.LJJI(((C395830FXe) aCListenerS21S0200000_8.l1).a));
                enterPersonalDetailEvent.report();
            } else {
                C1854550yFe c1854550yFe = new C1854550yFe();
                IMMember iMMember7 = ((C395830FXe) aCListenerS21S0200000_8.l1).a;
                if (iMMember7 != null && (uidS2 = iMMember7.getUidS()) != null) {
                    str = uidS2;
                }
                c1854550yFe.LJIILJJIL(str, "chat_setting", "click_contact_head", C1854550yFe.LJJI(((C395830FXe) aCListenerS21S0200000_8.l1).a));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.lis.GroupMemberHorizontalListViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_list_GroupMemberHorizontalListViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) throws Throwable {
        Object parent;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        aCListenerS21S0200000_8.getClass();
        Context context = ((View) aCListenerS21S0200000_8.l0).getContext();
        String simpleName = null;
        if (context != null) {
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.__res_0x7f1208a2);
            int screenHeight = (UIUtils.getScreenHeight(((View) aCListenerS21S0200000_8.l0).getContext()) * 3) / 4;
            GroupCreateBottomSheetFragment groupCreateBottomSheetFragment = (GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((View) aCListenerS21S0200000_8.l0).getContext());
            View view3 = ((GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1).getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d183c, (ViewGroup) view3, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            final GroupCreateBottomSheetFragment groupCreateBottomSheetFragment2 = (GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.container);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = screenHeight;
            }
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpe);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            C396570Fa0 c396570Fa0 = groupCreateBottomSheetFragment2.h;
            FragmentActivity activity = groupCreateBottomSheetFragment2.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            int i = groupCreateBottomSheetFragment2.p;
            EnterRelationParams enterRelationParams = groupCreateBottomSheetFragment2.k;
            c396570Fa0.getClass();
            BaseSelectListAdapter<IMContact> baseSelectListAdapterLIZ = C396570Fa0.LIZ(activity, groupCreateBottomSheetFragment2, i, enterRelationParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(recyclerView, R.id.qpe);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(groupCreateBottomSheetFragment2.getContext()), R.layout.__res_0x7f0d1905, recyclerView2, false);
            final SearchHeadListView searchHeadListView = (SearchHeadListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.w98);
            groupCreateBottomSheetFragment2.x = searchHeadListView;
            if (searchHeadListView != null) {
                searchHeadListView.setListViewModel(groupCreateBottomSheetFragment2.UV());
                final Context context2 = searchHeadListView.getContext();
                recyclerView2.addOnScrollListener(new C1363380lTR(context2) { // from class: X.0Fcg
                    @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView3, int i2) {
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        super.onScrollStateChanged(recyclerView3, i2);
                        searchHeadListView.LIZJ();
                    }
                });
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
            groupCreateBottomSheetFragment2.jW((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "access$createCreateGroupHeaderView(...)");
            baseSelectListAdapterLIZ.LLLLZLLIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            groupCreateBottomSheetFragment2.E = baseSelectListAdapterLIZ;
            recyclerView.setAdapter(baseSelectListAdapterLIZ);
            BaseSelectListAdapter<IMContact> baseSelectListAdapter = groupCreateBottomSheetFragment2.E;
            if (baseSelectListAdapter != null) {
                baseSelectListAdapter.LLLLZLL(groupCreateBottomSheetFragment2.UV().g.getValue());
            }
            BaseSelectListAdapter<IMContact> baseSelectListAdapter2 = groupCreateBottomSheetFragment2.E;
            if (baseSelectListAdapter2 != null) {
                baseSelectListAdapter2.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Fbb
                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onChanged() {
                        final EditText editText;
                        super.onChanged();
                        SearchHeadListView searchHeadListView2 = groupCreateBottomSheetFragment2.x;
                        if (searchHeadListView2 != null && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchHeadListView2, R.id.w8m)) != null) {
                            final boolean zIsFocused = editText.isFocused();
                            SearchHeadListView searchHeadListView3 = groupCreateBottomSheetFragment2.x;
                            if (searchHeadListView3 != null) {
                                TimonTransmit.android_view_View_postDelayed(searchHeadListView3, new Runnable() { // from class: X.0Fbc
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (zIsFocused) {
                                            editText.requestFocus();
                                        }
                                    }
                                }, 100L);
                            }
                        }
                    }
                });
            }
            ((ImTextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.title_bar)).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0Fba
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    bottomSheetDialog.dismiss();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fef), new ACListenerS40S0100000_2(groupCreateBottomSheetFragment2, 2781));
            groupCreateBottomSheetFragment2.kW((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.fef));
            groupCreateBottomSheetFragment.v = viewGroup;
            ViewGroup viewGroup2 = ((GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1).v;
            Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type android.view.View");
            bottomSheetDialog.setContentView(viewGroup2);
            ViewGroup viewGroup3 = ((GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1).v;
            if (viewGroup3 != null) {
                parent = viewGroup3.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            BottomSheetBehavior.from(view2).setPeekHeight(screenHeight);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog, new ADListenerS700S0100000_8((GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1, 5));
            ((GroupCreateBottomSheetFragment) aCListenerS21S0200000_8.l1).D = true;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_method", "list");
            C1866710yZG.LJFF("create_group_cell_click", c1849320y7D.builder());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.GroupCreateBottomSheetFragment$createHeaderView$1$4", "com_ss_android_ugc_aweme_im_sdk_group_GroupCreateBottomSheetFragment$createHeaderView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$33(Y.ACListenerS21S0200000_8 r8, final android.view.View r9) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS21S0200000_8.LIZ$33(Y.ACListenerS21S0200000_8, android.view.View):void");
    }

    public static void LIZ$41(ACListenerS21S0200000_8 aCListenerS21S0200000_8, View view) {
        String simpleName;
        Object next;
        Object next2;
        Dialog dialog;
        ISettingControlItemDialog iSettingControlItemDialog = (ISettingControlItemDialog) aCListenerS21S0200000_8.l0;
        Intrinsics.checkNotNull(view);
        iSettingControlItemDialog.setChecked(view);
        ((C0W0K) aCListenerS21S0200000_8.l1).d.getClass();
        List listLIZIZ = MateAddPermissionSettingManager.LIZIZ();
        C0W0K c0w0k = (C0W0K) aCListenerS21S0200000_8.l1;
        Iterator it = ((ArrayList) listLIZIZ).iterator();
        while (true) {
            simpleName = null;
            if (it.hasNext()) {
                next = it.next();
                int i = ((C373360Edf) next).LIZ;
                c0w0k.d.getClass();
                if (i == ((Number) MateAddPermissionSettingManager.LIZJ().getValue()).intValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C373360Edf c373360Edf = (C373360Edf) next;
        ((C0W0K) aCListenerS21S0200000_8.l1).d.getClass();
        Iterator it2 = ((ArrayList) MateAddPermissionSettingManager.LIZIZ()).iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((C373360Edf) next2).LIZLLL == view.getId()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C373360Edf c373360Edf2 = (C373360Edf) next2;
        C0W0K c0w0k2 = (C0W0K) aCListenerS21S0200000_8.l1;
        c0w0k2.getClass();
        if (c373360Edf == null) {
            if (c373360Edf2 != null) {
                MateAddPermissionSettingManager mateAddPermissionSettingManager = ((C0W0K) aCListenerS21S0200000_8.l1).d;
                int i2 = c373360Edf2.LIZ;
                mateAddPermissionSettingManager.getClass();
                MateAddPermissionSettingManager.LIZ(i2, true);
            }
        } else if (c373360Edf2 != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c0w0k2.b.d);
            eventMapBuilderNewBuilder.appendParam("previous_page", c0w0k2.b.e);
            eventMapBuilderNewBuilder.appendParam("from_status", c373360Edf.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("to_status", c373360Edf2.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_adding_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction", "com.ss.android.ugc.aweme.setting.ui.action.MateAddPermissionItemAction", "mobFriendAddingSetting", "(Lcom/ss/android/ugc/aweme/setting/privacy/mateaddpermission/MateAddPermissionItem;Lcom/ss/android/ugc/aweme/setting/privacy/mateaddpermission/MateAddPermissionItem;)V", "0");
            MateAddPermissionSettingManager mateAddPermissionSettingManager2 = ((C0W0K) aCListenerS21S0200000_8.l1).d;
            int i22 = c373360Edf2.LIZ;
            mateAddPermissionSettingManager2.getClass();
            MateAddPermissionSettingManager.LIZ(i22, true);
        }
        Object obj = (ISettingControlItemDialog) aCListenerS21S0200000_8.l0;
        if ((obj instanceof Dialog) && (dialog = (Dialog) obj) != null) {
            dialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS21S0200000_8.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.MateAddPermissionItemAction$showDialog$itemViewClickListener$1", "com_ss_android_ugc_aweme_setting_ui_action_MateAddPermissionItemAction$showDialog$itemViewClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS21S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
