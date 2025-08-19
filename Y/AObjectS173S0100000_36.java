package Y;

import X.AbstractC1826380xWD;
import X.AbstractC1826390xWE;
import X.AbstractC1844090xym;
import X.AbstractC1859050yMu;
import X.C0FEA;
import X.C0FQE;
import X.C0MA5;
import X.C0MA6;
import X.C0MAB;
import X.C0RW5;
import X.C0RW6;
import X.C0XNL;
import X.C1034450cuu;
import X.C1050920dLT;
import X.C1082360eAB;
import X.C1359460lN7;
import X.C1435805cv;
import X.C1437005d7;
import X.C1476405jT;
import X.C1671020tTd;
import X.C1740710vI2;
import X.C1754680veZ;
import X.C1813750xBq;
import X.C1821490xOK;
import X.C1822560xQ3;
import X.C1823570xRg;
import X.C1825180xUH;
import X.C1825230xUM;
import X.C1825330xUW;
import X.C1825490xUm;
import X.C1825580xUv;
import X.C1826890xX2;
import X.C1833660xhx;
import X.C1835630xl8;
import X.C1836570xme;
import X.C1838840xqJ;
import X.C1843150xxG;
import X.C1843210xxM;
import X.C1846430y2Y;
import X.C1848800y6N;
import X.C1849300y7B;
import X.C1851260yAL;
import X.C1851950yBS;
import X.C1853300yDd;
import X.C1854450yFU;
import X.C1854490yFY;
import X.C1858110yLO;
import X.C1858790yMU;
import X.C1859030yMs;
import X.C1861570yQy;
import X.C1861600yR1;
import X.C1866710yZG;
import X.C1AV3;
import X.C2314321Fbf;
import X.C398470Fd4;
import X.C568800MCl;
import X.C693630R2o;
import X.C702950Rb0;
import X.C703340Rbd;
import X.InterfaceC1070230dqc;
import X.InterfaceC1811970x8y;
import X.InterfaceC1812000x91;
import X.InterfaceC1823580xRh;
import X.InterfaceC1824560xTH;
import X.InterfaceC1835920xlb;
import X.InterfaceC1843430xxi;
import X.InterfaceC1852030yBa;
import X.InterfaceC21119517e2;
import X.InterfaceC781030Ude;
import X.RunnableC1825760xVD;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.fusion.FeatureFunctionMask;
import com.bytedance.android.xr.fusion.view.ChatBottomBtnPanel;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.redpacket.adpter.BaseAdapter;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.im.abtest.IMSkyActiveNotInstantFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.fragment.IMConsultListFragment;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupUpgradeFragment2;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.FilteredChatListComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.SessionManagerTagSelectComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.SessionsManageComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.dbmigrate.DBMigrateLoadUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.school.ChooseSchoolStatusUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.loadingstatus.LoadingStatusUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.ChatPermissionGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoshanNoticePushBannerUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.EnableImGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupImageUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.session.SessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.view.SearchShareHeadView;
import com.ss.android.ugc.aweme.im.sdk.share.landscapepanel.SideSlipDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareSendEmojiPanel;
import com.ss.android.ugc.aweme.im.sdk.systemshare.SystemSearchShareFragment;
import com.ss.android.ugc.aweme.im.search.SpecificMsgView;
import com.ss.android.ugc.aweme.im.search.ui.JumpToIntegratedSearchVH;
import com.ss.android.ugc.aweme.im.search.ui.sub.ImSubSearchActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.abtest.IMSharePostscriptPanelOptExp;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponent;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptComponentV2;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel;
import com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanelV2;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.topwindow.view.BaseTopWindow;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderLogic;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.search.SearchGenericEffectFragment;
import com.ss.android.ugc.aweme.sticker.generic.search.view.SearchGenericEffectViewContainer;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.page.fragment.GenericEffectCategoryFragment;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerFragment;
import com.ss.android.ugc.aweme.tools.live.panel.LiveFavoriteFragment;
import com.ss.android.ugc.aweme.tools.live.sticker.model.LiveFavoriteCategoryEffectModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerScope;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class AObjectS173S0100000_36 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$125(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((Function1) aObjectS173S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ void onChanged$15(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((Function1) aObjectS173S0100000_36.l0).invoke(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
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
            case 119:
                onChanged$119(this, obj);
                break;
            case 120:
                onChanged$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                onChanged$121(this, obj);
                break;
            case 122:
                onChanged$122(this, obj);
                break;
            case 123:
                onChanged$123(this, obj);
                break;
            case 124:
                onChanged$124(this, obj);
                break;
            case 125:
                onChanged$125(this, obj);
                break;
            case 126:
                onChanged$126(this, obj);
                break;
        }
    }

    public static final void onChanged$14(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((FollowTopBarLogic) aObjectS173S0100000_36.l0).changeToIncentiveUI();
    }

    public static final void onChanged$78(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SearchGenericEffectFragment) aObjectS173S0100000_36.l0).u = true;
    }

    public AObjectS173S0100000_36(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void onChanged$103(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        SearchPropMobEvent searchPropMobEvent = (SearchPropMobEvent) obj;
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        Intrinsics.checkNotNull(searchPropMobEvent);
        abstractSearchViewContainer.LJIJJ(searchPropMobEvent);
    }

    public static final void onChanged$114(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState != null) {
            ((LiveFavoriteFragment) aObjectS173S0100000_36.l0).uV().setState(commonUiState);
        }
    }

    public static final void onChanged$121(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        C1825180xUH c1825180xUH = (C1825180xUH) aObjectS173S0100000_36.l0;
        Intrinsics.checkNotNull(bool);
        c1825180xUH.A = bool.booleanValue();
    }

    public static final void onChanged$122(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1859030yMs c1859030yMs = (C1859030yMs) aObjectS173S0100000_36.l0;
        c1859030yMs.C2();
        c1859030yMs.t2();
        c1859030yMs.I2();
    }

    public static final void onChanged$124(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1859030yMs c1859030yMs = (C1859030yMs) aObjectS173S0100000_36.l0;
        if (obj == null) {
            c1859030yMs.getClass();
        } else {
            c1859030yMs.t2();
        }
    }

    public static final void onChanged$126(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<? extends GenericEffectCategoryModel> list = (List) obj;
        if (list != null) {
            ((AbstractC1826390xWE) aObjectS173S0100000_36.l0).LIZ(list);
        }
    }

    public static final void onChanged$16(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ChannelResult.m3534isSuccessimpl(C1833660xhx.LIZ((ProducerScope) aObjectS173S0100000_36.l0, obj).LIZ);
    }

    public static final void onChanged$17(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SingleUserInfoServiceLogic) aObjectS173S0100000_36.l0).LJIJI((IMUser) obj);
    }

    public static final void onChanged$44(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        SessionListLogic.refreshColorRing$default((SessionListLogic) aObjectS173S0100000_36.l0, false, 1, null);
    }

    public static final void onChanged$55(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            C1854450yFU c1854450yFU = (C1854450yFU) aObjectS173S0100000_36.l0;
            num.intValue();
            c1854450yFU.LJ();
        }
    }

    public static final void onChanged$62(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SearchShareFragment) aObjectS173S0100000_36.l0).onMemberSearched((List) obj);
    }

    public static final void onChanged$63(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SideSlipDialogFragment) aObjectS173S0100000_36.l0).onMemberLoaded((List) obj);
    }

    public static final void onChanged$64(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SideSlipDialogFragment) aObjectS173S0100000_36.l0).onMemberSelected((List) obj);
    }

    public static final void onChanged$66(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((SystemSearchShareFragment) aObjectS173S0100000_36.l0).getMAdapter().notifyDataSetChanged();
    }

    public static final void onChanged$77(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((TopOnlineFolderLogic) aObjectS173S0100000_36.l0).reRefresh("activeStatusUpdate", null);
    }

    public static final void onChanged$93(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<? extends Effect> list = (List) obj;
        if (list != null) {
            StickerCategoryFragment stickerCategoryFragment = (StickerCategoryFragment) aObjectS173S0100000_36.l0;
            stickerCategoryFragment.JV(list);
            stickerCategoryFragment.FV(3);
        }
    }

    public AObjectS173S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        ((Observer) aObjectS173S0100000_36.l0).onChanged(new C1851260yAL(c1050920dLT.LIZ, c1050920dLT.LIZIZ, c1050920dLT.LIZJ, c1050920dLT.LIZLLL));
    }

    public static final void onChanged$105(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        SearchStickerFragment searchStickerFragment = (SearchStickerFragment) aObjectS173S0100000_36.l0;
        searchStickerFragment.u = true;
        searchStickerFragment.getStickerDataManager().LJJJJI(((SearchStickerFragment) aObjectS173S0100000_36.l0).getPosition());
    }

    public static final void onChanged$109(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C702950Rb0 c702950Rb0 = (C702950Rb0) obj;
        int iLLLLJI = ((SearchStickerAdapter) aObjectS173S0100000_36.l0).LLLLJI(c702950Rb0.LIZ);
        if (iLLLLJI >= 0) {
            ((SearchStickerAdapter) aObjectS173S0100000_36.l0).notifyItemChanged(iLLLLJI + 1, c702950Rb0.LIZ);
        }
    }

    public static final void onChanged$11(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        VibratorAdComponent vibratorAdComponent = (VibratorAdComponent) aObjectS173S0100000_36.l0;
        vibratorAdComponent.B = 3;
        vibratorAdComponent.LJJLIIIJL().LIZ();
        vibratorAdComponent.LJJLIIIJLJLI(vibratorAdComponent.C, true);
    }

    public static final void onChanged$110(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter = ((C1825490xUm) aObjectS173S0100000_36.l0).f;
        if (adapter != 0) {
            int size = adapter.d.size();
            adapter.d.clear();
            adapter.notifyItemRangeRemoved(0, size);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$112(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter;
        if (obj != 0 && (adapter = ((C1825490xUm) aObjectS173S0100000_36.l0).f) != 0) {
            adapter.f = obj;
            adapter.notifyItemChanged(adapter.getItemCount() - 1);
        }
    }

    public static final void onChanged$115(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        LiveFavoriteCategoryEffectModel liveFavoriteCategoryEffectModel = (LiveFavoriteCategoryEffectModel) obj;
        C1825230xUM c1825230xUM = (C1825230xUM) ((LiveFavoriteFragment) aObjectS173S0100000_36.l0).f;
        if (c1825230xUM != null && liveFavoriteCategoryEffectModel != null) {
            c1825230xUM.j = liveFavoriteCategoryEffectModel;
        }
    }

    public static final void onChanged$116(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Collection arrayList = (List) obj;
        ADAPTER adapter = ((LiveFavoriteFragment) aObjectS173S0100000_36.l0).f;
        if (adapter != 0) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            adapter.setData(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$117(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int iLLLLJI;
        C702950Rb0 c702950Rb0 = (C702950Rb0) obj;
        ADAPTER adapter = ((LiveFavoriteFragment) aObjectS173S0100000_36.l0).f;
        if (adapter != 0 && (iLLLLJI = adapter.LLLLJI(c702950Rb0.LIZ)) >= 0) {
            adapter.notifyItemChanged(iLLLLJI, c702950Rb0.LIZ);
        }
    }

    public static final void onChanged$119(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter = ((C1825180xUH) aObjectS173S0100000_36.l0).f;
        if (adapter != 0) {
            int size = adapter.d.size();
            adapter.d.clear();
            adapter.notifyItemRangeRemoved(0, size);
        }
    }

    public static final void onChanged$12(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        VibratorAdComponent vibratorAdComponent;
        int i;
        if (Intrinsics.areEqual(obj, Boolean.FALSE) && (i = (vibratorAdComponent = (VibratorAdComponent) aObjectS173S0100000_36.l0).B) > 0 && i != 2) {
            vibratorAdComponent.LJJLIIJ(VibratorAdComponent.LJJLIIIJJIZ(), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$120(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter;
        if (obj != 0 && (adapter = ((C1825180xUH) aObjectS173S0100000_36.l0).f) != 0) {
            adapter.f = obj;
            adapter.notifyItemChanged(adapter.getItemCount() - 1);
        }
    }

    public static final void onChanged$26(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((GroupUpgradeFragment2) aObjectS173S0100000_36.l0).getStatusView().showLoading();
        } else {
            ((GroupUpgradeFragment2) aObjectS173S0100000_36.l0).getStatusView().reset();
        }
    }

    public static final void onChanged$33(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1437005d7 c1437005d7 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
            if (c1437005d7 != null) {
                c1437005d7.showLoadMoreLoading();
                return;
            }
            return;
        }
        C1437005d7 c1437005d72 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
        if (c1437005d72 == null) {
            return;
        }
        c1437005d72.LLLLL();
    }

    public static final void onChanged$34(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        ProgressBar progressBarC4 = ((OtherPublicGroupActivity) aObjectS173S0100000_36.l0).c4();
        Intrinsics.checkNotNull(bool);
        ViewExtensionsKt.LJIIJJI(progressBarC4, bool.booleanValue());
    }

    public static final void onChanged$36(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DuxToast.showToast((OtherPublicGroupActivity) aObjectS173S0100000_36.l0, R.string.__res_0x7f114529, (Drawable) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$43(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((DBMigrateLoadUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((DBMigrateLoadUI) aObjectS173S0100000_36.l0).getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$45(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((ChooseSchoolStatusUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((ChooseSchoolStatusUI) aObjectS173S0100000_36.l0).getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$46(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((LoadingStatusUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((LoadingStatusUI) aObjectS173S0100000_36.l0).getClass());
    }

    public static final void onChanged$47(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ChatPermissionGuideLogic) aObjectS173S0100000_36.l0).startExposureCount();
        } else {
            ((ChatPermissionGuideLogic) aObjectS173S0100000_36.l0).cancelExposureCount();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$48(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((ChatPermissionGuideUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((ChatPermissionGuideUI) aObjectS173S0100000_36.l0).getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$49(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((DuoshanNoticePushBannerUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((DuoshanNoticePushBannerUI) aObjectS173S0100000_36.l0).getClass());
        DefaultIMOpenPushService.LJIILIIL().LJ("ds_tab_banner");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$50(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ((EnableImGuideUI) aObjectS173S0100000_36.l0).getRipsContext().LIZLLL(((EnableImGuideUI) aObjectS173S0100000_36.l0).getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$51(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((CreateGroupLogic) ((CreateGroupImageUI) aObjectS173S0100000_36.l0).getLogic()).hidePopupWindow();
        }
    }

    public static final void onChanged$54(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        RelationSelectShareDelegate relationSelectShareDelegate = ((RelationMemberSelectFragment) aObjectS173S0100000_36.l0).C;
        if (relationSelectShareDelegate != null) {
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            ShareSendEmojiPanel shareSendEmojiPanel = relationSelectShareDelegate.n;
            if (shareSendEmojiPanel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareSendEmojiPanel");
                shareSendEmojiPanel = null;
            }
            shareSendEmojiPanel.hideKeyboard(zBooleanValue);
        }
    }

    public static final void onChanged$57(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        NoticeSessionUtilsKt.LIZJ("FamiliarUserActiveRefreshTask_observer", new ALambdaS867S0100000_36((C1853300yDd) aObjectS173S0100000_36.l0, 722), true);
    }

    public static final void onChanged$7(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        InterfaceC1824560xTH interfaceC1824560xTH = ((XrtcHostInquireServiceImpl) aObjectS173S0100000_36.l0).LIZLLL;
        if (interfaceC1824560xTH != null) {
            interfaceC1824560xTH.LIZ(c1671020tTd.LIZJ, c1671020tTd.LIZIZ, c1671020tTd.LIZ);
        }
    }

    public static final void onChanged$72(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((List) ((Pair) obj).getSecond()).size() == 0) {
            ((InterfaceC1070230dqc) aObjectS173S0100000_36.l0).setCheckedStatus(false);
        }
    }

    public static final void onChanged$73(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((List) ((Pair) obj).getSecond()).size() == 0) {
            ((InterfaceC1070230dqc) aObjectS173S0100000_36.l0).setCheckedStatus(false);
        }
    }

    public static final void onChanged$75(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        NoticeSessionUtilsKt.LIZJ("GlobalPlaneReadStateRefreshTask_observer", new ALambdaS867S0100000_36((C1861600yR1) aObjectS173S0100000_36.l0, 822), true);
    }

    public static final void onChanged$76(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        NoticeSessionUtilsKt.LIZJ("GlobalPlaneUserActiveRefreshTask_observer", new ALambdaS867S0100000_36((C1861570yQy) aObjectS173S0100000_36.l0, 823), true);
    }

    public static final void onChanged$81(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1825580xUv c1825580xUv;
        Object first;
        int iLLLLJI;
        Triple triple = (Triple) obj;
        if (triple != null && (iLLLLJI = (c1825580xUv = (C1825580xUv) aObjectS173S0100000_36.l0).LLLLJI((first = triple.getFirst()))) >= 0) {
            c1825580xUv.notifyItemChanged(iLLLLJI + 1, first);
        }
    }

    public static final void onChanged$82(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C693630R2o c693630R2o = (C693630R2o) obj;
        if (c693630R2o != null) {
            c693630R2o.checkHandled(new ALambdaS920S0100000_36((C1825580xUv) aObjectS173S0100000_36.l0, 478));
        }
    }

    public static final void onChanged$85(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        StickerViewState stickerViewState = (StickerViewState) obj;
        if (stickerViewState != null && stickerViewState.ordinal() == StickerViewState.SHOWN.ordinal()) {
            ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).IV();
        }
    }

    public static final void onChanged$87(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C693630R2o c693630R2o = (C693630R2o) obj;
        if (c693630R2o != null) {
            c693630R2o.checkHandled(new ALambdaS920S0100000_36((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0, 485));
        }
    }

    public static final void onChanged$9(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            VibratorAdComponent vibratorAdComponent = (VibratorAdComponent) aObjectS173S0100000_36.l0;
            vibratorAdComponent.getClass();
            VibratorAdComponent.LJJLIIIJLLLLLLLZ(vibratorAdComponent);
        }
    }

    public static final void onChanged$91(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        RecyclerView.Adapter adapter = ((C1826890xX2) aObjectS173S0100000_36.l0).LJI.getAdapter();
        Intrinsics.checkNotNull(adapter);
        adapter.notifyDataSetChanged();
    }

    public static final void onChanged$92(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<? extends EffectCategoryModel> list = (List) obj;
        if (list != null) {
            AbstractC1826380xWD abstractC1826380xWD = (AbstractC1826380xWD) aObjectS173S0100000_36.l0;
            C2314321Fbf.LIZIZ.LJ().LIZ();
            abstractC1826380xWD.LIZ(list);
        }
    }

    public static final void onChanged$94(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        StickerViewState stickerViewState = (StickerViewState) obj;
        if (stickerViewState != null && stickerViewState.ordinal() == StickerViewState.SHOWN.ordinal()) {
            ((StickerCategoryFragment) aObjectS173S0100000_36.l0).GV();
        }
    }

    public static final void onChanged$1(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1823570xRg c1823570xRg = (C1823570xRg) obj;
        if (c1823570xRg != null) {
            for (InterfaceC1823580xRh interfaceC1823580xRh : ((XrCollectDeviceManager) aObjectS173S0100000_36.l0).LJII) {
                boolean z = c1823570xRg.LIZ;
                interfaceC1823580xRh.LJIIZILJ(c1823570xRg.LIZJ, c1823570xRg.LIZIZ, c1823570xRg.LIZLLL, z);
            }
        }
    }

    public static final void onChanged$10(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        final VibratorAdComponent vibratorAdComponent = (VibratorAdComponent) aObjectS173S0100000_36.l0;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            if (vibratorAdComponent.B != 2) {
                vibratorAdComponent.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.0xa0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1828710xZy c1828710xZyLJJLIIIJL = vibratorAdComponent.LJJLIIIJL();
                        vibratorAdComponent.getClass();
                        c1828710xZyLJJLIIIJL.LIZJ(VibratorAdComponent.LJJLIIIJJIZ());
                        if (vibratorAdComponent.LJJLIIIJL().LJII) {
                            vibratorAdComponent.LJJLIIIJL().getClass();
                            vibratorAdComponent.LJJLIIIJL().LIZLLL();
                        }
                    }
                }, 100L);
                return;
            }
            return;
        }
        vibratorAdComponent.getClass();
    }

    public static final void onChanged$102(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String str = (String) obj;
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        abstractSearchViewContainer.M = true;
        abstractSearchViewContainer.LJ().setText(str);
        ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).LJ().setSelection(str.length());
        if (((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).LJJII()) {
            AbstractSearchViewContainer.LJJI((AbstractSearchViewContainer) aObjectS173S0100000_36.l0, false, true, false, false, 28);
        }
    }

    public static final void onChanged$108(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C0RW5 c0rw5 = (C0RW5) obj;
        if (c0rw5 != null) {
            SearchStickerAdapter searchStickerAdapter = (SearchStickerAdapter) aObjectS173S0100000_36.l0;
            Effect effect = c0rw5.LIZ;
            Effect effect2 = c0rw5.LIZIZ;
            int iLLLLJI = searchStickerAdapter.LLLLJI(effect);
            int iLLLLJI2 = searchStickerAdapter.LLLLJI(effect2);
            int i = iLLLLJI + 1;
            Effect item = searchStickerAdapter.getItem(i);
            int i2 = iLLLLJI2 + 1;
            Effect item2 = searchStickerAdapter.getItem(i2);
            if (iLLLLJI >= 0 && item != null) {
                searchStickerAdapter.notifyItemChanged(i, item);
            }
            if (iLLLLJI2 >= 0 && item2 != null) {
                searchStickerAdapter.notifyItemChanged(i2, item2);
            }
        }
    }

    public static final void onChanged$113(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C0RW5 c0rw5 = (C0RW5) obj;
        if (c0rw5 != null) {
            LiveFavoriteFragment liveFavoriteFragment = (LiveFavoriteFragment) aObjectS173S0100000_36.l0;
            Effect effect = c0rw5.LIZ;
            Effect effect2 = c0rw5.LIZIZ;
            ADAPTER adapter = liveFavoriteFragment.f;
            if (adapter != 0) {
                int iLLLLJI = adapter.LLLLJI(effect);
                int iLLLLJI2 = adapter.LLLLJI(effect2);
                if (iLLLLJI >= 0) {
                    adapter.notifyItemChanged(iLLLLJI, effect);
                }
                if (iLLLLJI2 >= 0) {
                    adapter.notifyItemChanged(iLLLLJI2, effect2);
                }
            }
        }
    }

    public static final void onChanged$13(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = ((RedPacketDetailPanel) aObjectS173S0100000_36.l0).LJIJJLI();
        Intrinsics.checkNotNull(bool);
        baseAdapterLJIJJLI.h = bool.booleanValue();
        baseAdapterLJIJJLI.notifyDataSetChanged();
        RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aObjectS173S0100000_36.l0;
        TimonTransmit.android_view_View_postDelayed(redPacketDetailPanel.b, new C1AV3(redPacketDetailPanel, bool.booleanValue()), 500L);
    }

    public static final void onChanged$18(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1851260yAL c1851260yAL = (C1851260yAL) obj;
        IMUser fromUser = ((SingleUserInfoServiceLogic) aObjectS173S0100000_36.l0).d.getFromUser();
        if (fromUser != null) {
            boolean z = false;
            if (Intrinsics.areEqual(c1851260yAL.LIZIZ, fromUser.getSecUid()) || Intrinsics.areEqual(c1851260yAL.LIZ, fromUser.getUid())) {
                if (c1851260yAL.LIZJ == 1) {
                    z = true;
                }
                fromUser.setBlock(z);
            }
        }
    }

    public static final void onChanged$19(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        User user = (User) obj;
        IMUser fromUser = ((SingleUserInfoServiceLogic) aObjectS173S0100000_36.l0).d.getFromUser();
        if (fromUser != null) {
            if (Intrinsics.areEqual(user.getSecUid(), fromUser.getSecUid()) || Intrinsics.areEqual(user.getUid(), fromUser.getUid())) {
                fromUser.setUserNotSee(user.userNotSee);
            }
        }
    }

    public static final void onChanged$2(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1823570xRg c1823570xRg = (C1823570xRg) obj;
        if (c1823570xRg != null) {
            for (InterfaceC1823580xRh interfaceC1823580xRh : ((XrCollectDeviceManager) aObjectS173S0100000_36.l0).LJII) {
                boolean z = c1823570xRg.LIZ;
                interfaceC1823580xRh.LJIL(c1823570xRg.LIZJ, c1823570xRg.LIZIZ, c1823570xRg.LIZLLL, z);
            }
        }
    }

    public static final void onChanged$20(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        IMConsultSession deleteSession = (IMConsultSession) obj;
        C1754680veZ c1754680veZ = ((IMConsultListFragment) aObjectS173S0100000_36.l0).r;
        if (c1754680veZ != null) {
            Intrinsics.checkNotNull(deleteSession);
            Intrinsics.checkNotNullParameter(deleteSession, "deleteSession");
            int iLLLLZIL = c1754680veZ.LLLLZIL(deleteSession);
            if (iLLLLZIL >= 0) {
                c1754680veZ.mItems.remove(iLLLLZIL);
                c1754680veZ.notifyItemRemoved(iLLLLZIL);
                c1754680veZ.notifyItemRangeChanged(iLLLLZIL, c1754680veZ.getBasicItemCount() - iLLLLZIL);
            }
        }
        ((IMConsultListFragment) aObjectS173S0100000_36.l0).uV();
    }

    public static final void onChanged$24(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1851260yAL c1851260yAL = (C1851260yAL) obj;
        IMUser fromUser = ((FormatUserInfoServiceLogic) aObjectS173S0100000_36.l0).d.getFromUser();
        if (fromUser != null) {
            boolean z = false;
            if (Intrinsics.areEqual(c1851260yAL.LIZIZ, fromUser.getSecUid()) || Intrinsics.areEqual(c1851260yAL.LIZ, fromUser.getUid())) {
                if (c1851260yAL.LIZJ == 1) {
                    z = true;
                }
                fromUser.setBlock(z);
            }
        }
    }

    public static final void onChanged$25(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        User user = (User) obj;
        IMUser fromUser = ((FormatUserInfoServiceLogic) aObjectS173S0100000_36.l0).d.getFromUser();
        if (fromUser != null) {
            if (Intrinsics.areEqual(user.getSecUid(), fromUser.getSecUid()) || Intrinsics.areEqual(user.getUid(), fromUser.getUid())) {
                fromUser.setUserNotSee(user.userNotSee);
            }
        }
    }

    public static final void onChanged$3(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1823570xRg c1823570xRg = (C1823570xRg) obj;
        if (c1823570xRg != null) {
            Iterator<InterfaceC1823580xRh> it = ((XrCollectDeviceManager) aObjectS173S0100000_36.l0).LJII.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ(c1823570xRg.LIZLLL);
            }
        }
    }

    public static final void onChanged$32(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            if (bool.booleanValue()) {
                C1437005d7 c1437005d7 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
                if (c1437005d7 != null) {
                    c1437005d7.setShowFooter(true);
                }
                C1437005d7 c1437005d72 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
                if (c1437005d72 != null) {
                    c1437005d72.LLLLL();
                    return;
                }
                return;
            }
            C1437005d7 c1437005d73 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
            if (c1437005d73 == null) {
                return;
            }
            c1437005d73.setShowFooter(false);
        }
    }

    public static final void onChanged$4(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Long l = (Long) obj;
        if (l != null && (FeatureFunctionMask.HIDE.getValue() & l.longValue()) != 0) {
            ChatBottomBtnPanel.LJ((ChatBottomBtnPanel) aObjectS173S0100000_36.l0, false, true, "MAKE_UP", 1);
        }
    }

    public static final void onChanged$40(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String strLIZJ;
        Map map = (Map) obj;
        InterfaceC1835920xlb value = ((FilteredChatListComponent) aObjectS173S0100000_36.l0).i.LIZ().getValue();
        if (value == null || (strLIZJ = value.LIZJ()) == null) {
            strLIZJ = "key_important";
        }
        List<? extends Object> list = (List) map.get(strLIZJ);
        if (list != null) {
            ((FilteredChatListComponent) aObjectS173S0100000_36.l0).LJIJJLI(list);
        }
    }

    public static final void onChanged$5(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Long l = (Long) obj;
        if (l != null && (FeatureFunctionMask.HIDE.getValue() & l.longValue()) != 0) {
            ChatBottomBtnPanel.LJ((ChatBottomBtnPanel) aObjectS173S0100000_36.l0, false, true, "CAMERA_OFF", 1);
        }
    }

    public static final void onChanged$52(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean zCanShow = ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).canShow();
        if (!((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).incentiveChangeEventHasMobed && zCanShow) {
            ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).mobShow();
            ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).incentiveChangeEventHasMobed = true;
        }
        IncentiveMessageTabTopLogic incentiveMessageTabTopLogic = (IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0;
        incentiveMessageTabTopLogic.postState(new ALambdaS104S0110000_36(zCanShow, incentiveMessageTabTopLogic, 7));
    }

    public static final void onChanged$53(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean zCanShow = ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).canShow();
        if (!((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).incentiveChangeEventHasMobed && zCanShow) {
            ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).mobShow();
            ((IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0).incentiveChangeEventHasMobed = true;
        }
        IncentiveMessageTabTopLogic incentiveMessageTabTopLogic = (IncentiveMessageTabTopLogic) aObjectS173S0100000_36.l0;
        incentiveMessageTabTopLogic.postState(new ALambdaS104S0110000_36(zCanShow, incentiveMessageTabTopLogic, 8));
    }

    public static final void onChanged$56(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        IUserActiveViewModel iUserActiveViewModel;
        Pair<Boolean, String> pairSE;
        InterfaceC781030Ude interfaceC781030Ude;
        Integer num = (Integer) obj;
        if (num != null) {
            C1854490yFY c1854490yFY = (C1854490yFY) aObjectS173S0100000_36.l0;
            num.intValue();
            String str = c1854490yFY.LIZIZ;
            if (str != null && (iUserActiveViewModel = c1854490yFY.LIZ) != null && (pairSE = iUserActiveViewModel.SE(str, c1854490yFY.LIZJ, c1854490yFY.LIZLLL)) != null && (interfaceC781030Ude = c1854490yFY.LJ) != null) {
                interfaceC781030Ude.LIZ(pairSE);
            }
        }
    }

    public static final void onChanged$6(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        IAvCallViewController$AvCallPreviewStyle iAvCallViewController$AvCallPreviewStyle = (IAvCallViewController$AvCallPreviewStyle) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xr/switch, startAutoSwitch, ");
        sb.append(iAvCallViewController$AvCallPreviewStyle);
        sb.append(", this = ");
        sb.append(aObjectS173S0100000_36);
        IMLog.i(StringBuilderCache.release(sb));
        C1821490xOK c1821490xOK = (C1821490xOK) aObjectS173S0100000_36.l0;
        c1821490xOK.LJ = iAvCallViewController$AvCallPreviewStyle;
        c1821490xOK.LIZJ();
    }

    public static final void onChanged$61(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<? extends IMContact> list = (List) obj;
        ContactSelectPanelMonitor.LIZIZ(null, null);
        C1843150xxG c1843150xxG = C1843210xxM.LIZIZ;
        if (c1843150xxG.LJ == -1) {
            c1843150xxG.LJ = System.currentTimeMillis();
        }
        if (!((SearchShareFragment) aObjectS173S0100000_36.l0).getMMemberListViewModel().ml1()) {
            ((SearchShareFragment) aObjectS173S0100000_36.l0).onMemberLoaded(list);
        }
    }

    public static final void onChanged$67(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<? extends IMContact> list = (List) obj;
        SystemSearchShareFragment systemSearchShareFragment = (SystemSearchShareFragment) aObjectS173S0100000_36.l0;
        systemSearchShareFragment.getClass();
        if (list != null && !list.isEmpty()) {
            DmtStatusView dmtStatusView = systemSearchShareFragment.f;
            RecyclerView recyclerView = null;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView = null;
            }
            dmtStatusView.setVisibility(8);
            RecyclerView recyclerView2 = systemSearchShareFragment.e;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvSystemShareRelation");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.smoothScrollToPosition(0);
        } else {
            systemSearchShareFragment.showEmptyView();
        }
        systemSearchShareFragment.getMAdapter().LLLLZLL(list);
    }

    public static final void onChanged$80(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C0RW6 c0rw6 = (C0RW6) obj;
        if (c0rw6 != null) {
            C1825580xUv c1825580xUv = (C1825580xUv) aObjectS173S0100000_36.l0;
            GenericEffectPanelModel genericEffectPanelModel = c0rw6.LIZ;
            GenericEffectPanelModel genericEffectPanelModel2 = c0rw6.LIZIZ;
            int iLLLLJI = c1825580xUv.LLLLJI(genericEffectPanelModel);
            int iLLLLJI2 = c1825580xUv.LLLLJI(genericEffectPanelModel2);
            int i = iLLLLJI + 1;
            GenericEffectPanelModel item = c1825580xUv.getItem(i);
            int i2 = iLLLLJI2 + 1;
            GenericEffectPanelModel item2 = c1825580xUv.getItem(i2);
            if (iLLLLJI >= 0 && item != null) {
                c1825580xUv.notifyItemChanged(i, item);
            }
            if (iLLLLJI2 >= 0 && item2 != null) {
                c1825580xUv.notifyItemChanged(i2, item2);
            }
        }
    }

    public static final void onChanged$83(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        GenericEffectPanelModel genericEffectPanelModel = ((C0RW6) obj).LIZIZ;
        if (genericEffectPanelModel != null) {
            SearchGenericEffectViewContainer searchGenericEffectViewContainer = (SearchGenericEffectViewContainer) aObjectS173S0100000_36.l0;
            if (searchGenericEffectViewContainer.LJJIJ(genericEffectPanelModel)) {
                if (searchGenericEffectViewContainer.g.LJIILLIIL) {
                    searchGenericEffectViewContainer.LJIIL(false, true);
                } else {
                    if (!searchGenericEffectViewContainer.LJIJI()) {
                        return;
                    }
                    searchGenericEffectViewContainer.hideKeyboard();
                }
            }
        }
    }

    public static final void onChanged$86(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        GenericEffectCategoryFragment genericEffectCategoryFragment;
        ADAPTER adapter;
        Collection collection;
        StickerViewState stickerViewState = (StickerViewState) obj;
        if (stickerViewState != null && stickerViewState.ordinal() == StickerViewState.SHOWN.ordinal() && (adapter = (genericEffectCategoryFragment = (GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).f) != 0 && (collection = adapter.d) != null && (!collection.isEmpty())) {
            genericEffectCategoryFragment.HV(3);
        }
    }

    public static final void onChanged$90(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int iLLLLJI;
        Triple triple = (Triple) obj;
        if (triple != null) {
            GenericEffectCategoryFragment genericEffectCategoryFragment = (GenericEffectCategoryFragment) aObjectS173S0100000_36.l0;
            Object first = triple.getFirst();
            triple.getSecond();
            triple.getThird();
            ADAPTER adapter = genericEffectCategoryFragment.f;
            if (adapter != 0 && (iLLLLJI = adapter.LLLLJI(first)) >= -1) {
                adapter.notifyItemChanged(iLLLLJI + 1, first);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$98(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int iLLLLJI;
        C702950Rb0 c702950Rb0 = (C702950Rb0) obj;
        ADAPTER adapter = ((StickerCategoryFragment) aObjectS173S0100000_36.l0).f;
        if (adapter != 0 && (iLLLLJI = adapter.LLLLJI(c702950Rb0.LIZ)) >= 0) {
            StickerCategoryFragment stickerCategoryFragment = (StickerCategoryFragment) aObjectS173S0100000_36.l0;
            Object obj2 = c702950Rb0.LIZ;
            stickerCategoryFragment.getClass();
            adapter.notifyItemChanged(iLLLLJI + 1, obj2);
        }
    }

    public static final void onChanged$104(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        if (abstractSearchViewContainer.f == 2) {
            C1825330xUW<DATA> c1825330xUW = abstractSearchViewContainer.I;
            int i2 = 0;
            if (c1825330xUW != 0 && c1825330xUW.LIZ) {
                RecyclerView recyclerViewLJII = abstractSearchViewContainer.LJII();
                if (bool.booleanValue()) {
                    i = 8;
                } else {
                    i = 0;
                }
                recyclerViewLJII.setVisibility(i);
                TextView textView = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).f12864t;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                    textView = null;
                }
                if (bool.booleanValue()) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                if (!bool.booleanValue()) {
                    ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).LJIIIZ().setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$111(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List list = (List) obj;
        if (list != null) {
            C1825490xUm c1825490xUm = (C1825490xUm) aObjectS173S0100000_36.l0;
            ADAPTER adapter = c1825490xUm.f;
            if (adapter != 0 && c1825490xUm.getActivity() != null && !list.isEmpty()) {
                if (!c1825490xUm.z) {
                    adapter.e = c1825490xUm.g;
                }
                adapter.d.addAll(list);
                adapter.notifyDataSetChanged();
                if (!c1825490xUm.NV().cl1()) {
                    StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((GenericEffectPanelModel) it.next()).LIZ);
                    }
                    stickerIconLoadListener.setEffectIconLoadCount(arrayList, c1825490xUm.wV());
                }
            }
            if (!c1825490xUm.z) {
                c1825490xUm.HV(3);
                c1825490xUm.z = true;
            }
        }
    }

    public static final void onChanged$118(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List list = (List) obj;
        if (list != null) {
            C1825180xUH c1825180xUH = (C1825180xUH) aObjectS173S0100000_36.l0;
            ADAPTER adapter = c1825180xUH.f;
            if (adapter != 0 && c1825180xUH.getActivity() != null && !list.isEmpty()) {
                if (!c1825180xUH.z) {
                    adapter.e = c1825180xUH.getPosition();
                }
                adapter.d.addAll(list);
                adapter.notifyDataSetChanged();
                if (!c1825180xUH.A) {
                    StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Effect) it.next()).getId());
                    }
                    stickerIconLoadListener.setEffectIconLoadCount(arrayList, c1825180xUH.getStickerDataManager());
                }
            }
            if (!c1825180xUH.z) {
                c1825180xUH.FV(3);
                c1825180xUH.z = true;
            }
        }
    }

    public static final void onChanged$123(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1859030yMs c1859030yMs = (C1859030yMs) aObjectS173S0100000_36.l0;
        Map map = (Map) obj;
        String strLJIIZILJ = c1859030yMs.y.LJIIZILJ();
        if (!TextUtils.isEmpty(strLJIIZILJ) && map.containsKey(strLJIIZILJ)) {
            MessageReadStatusModel messageReadStatusModel = (MessageReadStatusModel) map.get(strLJIIZILJ);
            SessionListMsgReadStateViewModel sessionListMsgReadStateViewModel = c1859030yMs.R;
            AbstractC1859050yMu abstractC1859050yMu = c1859030yMs.y;
            sessionListMsgReadStateViewModel.getClass();
            if (abstractC1859050yMu instanceof IMBaseSession) {
                IMBaseSession iMBaseSession = (IMBaseSession) abstractC1859050yMu;
                IMBaseSession.Status statusLJJLIIIJ = iMBaseSession.LJJLIIIJ();
                int iLJJLI = iMBaseSession.LJJLI();
                int iLJJJLZIJ = iMBaseSession.LJJJLZIJ();
                iMBaseSession.LJJLIIIJLLLLLLLZ(IMBaseSession.LJJJJZI(iMBaseSession, iMBaseSession.LJJLIIIIJ(), messageReadStatusModel));
                if (iMBaseSession.LJJLIIIJ() != statusLJJLIIIJ || iMBaseSession.LJJLI() != iLJJLI || iLJJJLZIJ != iMBaseSession.LJJJLZIJ()) {
                    sessionListMsgReadStateViewModel.a.put(abstractC1859050yMu.LJIIZILJ(), iMBaseSession);
                    c1859030yMs.t2();
                    c1859030yMs.I2();
                }
            }
        }
    }

    public static final void onChanged$22(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1858110yLO c1858110yLO = (C1858110yLO) obj;
        IMConsultListFragment iMConsultListFragment = (IMConsultListFragment) aObjectS173S0100000_36.l0;
        if (c1858110yLO != null) {
            iMConsultListFragment.getClass();
            List<IMConsultSession> list = c1858110yLO.LIZ;
            if (list != null && !list.isEmpty()) {
                RecyclerView recyclerView = iMConsultListFragment.k;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvSessionList");
                    recyclerView = null;
                }
                recyclerView.setVisibility(0);
                List<IMConsultSession> list2 = c1858110yLO.LIZ;
                if (list2 != null) {
                    C1754680veZ c1754680veZ = iMConsultListFragment.r;
                    if (c1754680veZ != null) {
                        c1754680veZ.mItems.addAll(list2);
                        List<T> list3 = c1754680veZ.mItems;
                        Intrinsics.checkNotNullExpressionValue(list3, "getData(...)");
                        Collections.sort(list3, C1858790yMU.a);
                        c1754680veZ.notifyDataSetChanged();
                    }
                    if (c1858110yLO.LIZIZ) {
                        C1754680veZ c1754680veZ2 = iMConsultListFragment.r;
                        if (c1754680veZ2 != null) {
                            c1754680veZ2.resetLoadMoreState();
                        }
                        if (list2.size() < 12) {
                            iMConsultListFragment.loadMore();
                            return;
                        }
                        return;
                    }
                    C1754680veZ c1754680veZ3 = iMConsultListFragment.r;
                    if (c1754680veZ3 == null) {
                        return;
                    }
                    c1754680veZ3.LLLLJI();
                    return;
                }
                iMConsultListFragment.showEmptyView();
                return;
            }
        }
        iMConsultListFragment.showEmptyView();
    }

    public static final void onChanged$27(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ViewGroup rightView;
        SelfFansGroupViewModel selfFansGroupViewModel = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).f;
        SelfFansGroupViewModel selfFansGroupViewModel2 = null;
        if (selfFansGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            selfFansGroupViewModel = null;
        }
        SelfFansGroupResponse selfFansGroupResponse = selfFansGroupViewModel.b;
        if ((selfFansGroupResponse != null && selfFansGroupResponse.LJJLIIJ()) || C0FQE.LIZIZ().getOnlyCreateServiceGroup() || C0FQE.LIZIZ().getCanCreatePublicGroup()) {
            return;
        }
        SelfFansGroupViewModel selfFansGroupViewModel3 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).f;
        if (selfFansGroupViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            selfFansGroupViewModel2 = selfFansGroupViewModel3;
        }
        if (Intrinsics.areEqual(selfFansGroupViewModel2.F, "live_room") || (rightView = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView()) == null) {
            return;
        }
        rightView.setVisibility(8);
    }

    public static final void onChanged$28(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String strLJJLIIIJLLLLLLLZ = ((GroupSettingsMenuResponse) obj).LJJLIIIJLLLLLLLZ((AddCreatorFansGroupActivity) aObjectS173S0100000_36.l0);
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        if (strLJJLIIIJLLLLLLLZ.length() > 0) {
            ((TextView) ((AddCreatorFansGroupActivity) aObjectS173S0100000_36.l0).l.getValue()).setText(strLJJLIIIJLLLLLLLZ);
        } else {
            IMLog.i("AddCreatorFansGroup", "GroupSettingsMenuResponse hint is null");
        }
        View view = (View) ((AddCreatorFansGroupActivity) aObjectS173S0100000_36.l0).k.getValue();
        final AddCreatorFansGroupActivity addCreatorFansGroupActivity = (AddCreatorFansGroupActivity) aObjectS173S0100000_36.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity$initEntryLimit$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AddCreatorFansGroupActivity$initEntryLimit$1$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AddCreatorFansGroupActivity$initEntryLimit$1$1 addCreatorFansGroupActivity$initEntryLimit$1$1, View view2) {
                String simpleName;
                AddCreatorFansGroupActivity addCreatorFansGroupActivity2 = addCreatorFansGroupActivity;
                GroupEnterLimitFragment groupEnterLimitFragmentLJIIZILJ = C1838840xqJ.LIZIZ.LJFF().LJIIZILJ(new ALambdaS920S0100000_36(addCreatorFansGroupActivity, 244), addCreatorFansGroupActivity.c4().b.getValue(), addCreatorFansGroupActivity);
                Bundle bundle = new Bundle();
                bundle.putBoolean("live_half_screen", false);
                groupEnterLimitFragmentLJIIZILJ.setArguments(bundle);
                addCreatorFansGroupActivity2.B = groupEnterLimitFragmentLJIIZILJ;
                FragmentTransaction fragmentTransactionBeginTransaction = addCreatorFansGroupActivity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8, R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
                Fragment fragment = addCreatorFansGroupActivity.B;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.add(R.id.zco, fragment, "creator_fans_group_enter_limit");
                fragmentTransactionBeginTransaction.addToBackStack("creator_fans_group_enter_limit");
                fragmentTransactionBeginTransaction.commit();
                addCreatorFansGroupActivity.Z3().clearFocus();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(addCreatorFansGroupActivity$initEntryLimit$1$1.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.AddCreatorFansGroupActivity$initEntryLimit$1$1", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_AddCreatorFansGroupActivity$initEntryLimit$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static final void onChanged$29(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 6) {
                        if (iIntValue != 10001) {
                            return;
                        }
                    } else {
                        IMLog.i("SelfFansGroupActivity", "handle show fail: not allowed");
                        DuxToast.showToast(((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).getContext(), R.string.__res_0x7f113def, (Drawable) null);
                        return;
                    }
                } else {
                    IMLog.i("SelfFansGroupActivity", "load more fans group fail");
                    C1437005d7 c1437005d7 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
                    if (c1437005d7 == null) {
                        return;
                    }
                    c1437005d7.setShowFooter(false);
                    return;
                }
            }
            IMLog.i("SelfFansGroupActivity", "save change fail do Reset");
            ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).IV().ql1();
            C398470Fd4.LIZ(C1740710vI2.LIZJ(), (String) pair.getSecond());
            return;
        }
        IMLog.i("SelfFansGroupActivity", "init self fans group fail");
        DuxToast.showToast(((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).getContext(), R.string.__res_0x7f113dfb, (Drawable) null);
    }

    public static final void onChanged$31(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).getContext();
            if (context == null) {
                context = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, CommonExtKt.LJIIL(R.string.__res_0x7f114947, Integer.valueOf(((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).IV().y)), null, null, 0, false, null, false, 252, null);
        }
    }

    public static final void onChanged$35(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean zBooleanValue;
        OtherPublicGroupActivity otherPublicGroupActivity = (OtherPublicGroupActivity) aObjectS173S0100000_36.l0;
        Boolean bool = (Boolean) ((LiveData) otherPublicGroupActivity.a4().F.getValue()).getValue();
        boolean zBooleanValue2 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean value = ((OtherPublicGroupActivity) aObjectS173S0100000_36.l0).a4().cl1().getValue();
        if (value != null) {
            zBooleanValue2 = value.booleanValue();
        }
        otherPublicGroupActivity.l4(zBooleanValue, zBooleanValue2);
        C1836570xme c1836570xmeZ3 = ((OtherPublicGroupActivity) aObjectS173S0100000_36.l0).Z3();
        OtherPublicGroupActivity otherPublicGroupActivity2 = (OtherPublicGroupActivity) aObjectS173S0100000_36.l0;
        c1836570xmeZ3.A = otherPublicGroupActivity2;
        C1836570xme value2 = otherPublicGroupActivity2.Z3();
        OtherPublicGroupViewModel otherPublicGroupViewModelA4 = ((OtherPublicGroupActivity) aObjectS173S0100000_36.l0).a4();
        otherPublicGroupViewModelA4.getClass();
        Intrinsics.checkNotNullParameter(value2, "value");
        otherPublicGroupViewModelA4.a = value2;
    }

    public static final void onChanged$37(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        InterfaceC1835920xlb interfaceC1835920xlb;
        String strLIZJ;
        InterfaceC1835920xlb interfaceC1835920xlb2 = (InterfaceC1835920xlb) obj;
        Iterator it = ((ArrayList) ((SessionManagerTagSelectComponent) aObjectS173S0100000_36.l0).o.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            boolean z = true;
            if (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                TextView textView = (TextView) next;
                Object tag = textView.getTag();
                if (!(tag instanceof InterfaceC1835920xlb) || (interfaceC1835920xlb = (InterfaceC1835920xlb) tag) == null || (strLIZJ = interfaceC1835920xlb.LIZJ()) == null || !strLIZJ.equals(interfaceC1835920xlb2.LIZJ())) {
                    z = false;
                }
                textView.setSelected(z);
                ViewExtensionFunctionsKt.setBold(textView, textView.isSelected(), false);
            } else {
                SessionManagerTagSelectComponent sessionManagerTagSelectComponent = (SessionManagerTagSelectComponent) aObjectS173S0100000_36.l0;
                sessionManagerTagSelectComponent.setVisibility(8, true);
                sessionManagerTagSelectComponent.LJIJJLI(false);
                return;
            }
        }
    }

    public static final void onChanged$38(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        InterfaceC1835920xlb interfaceC1835920xlb = (InterfaceC1835920xlb) obj;
        TextView textView = (TextView) ((SessionsManageComponent) aObjectS173S0100000_36.l0).p.getValue();
        if (textView != null) {
            String string = ((SessionsManageComponent) aObjectS173S0100000_36.l0).getActivity().getString(R.string.__res_0x7f114685);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{interfaceC1835920xlb.LIZIZ()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        View view = (View) ((SessionsManageComponent) aObjectS173S0100000_36.l0).p.getValue();
        String string2 = ((SessionsManageComponent) aObjectS173S0100000_36.l0).getActivity().getString(R.string.__res_0x7f114685);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{interfaceC1835920xlb.LIZIZ()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        C1435805cv.LIZIZ(view, str2);
    }

    public static final void onChanged$41(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ViewGroup rightView = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
            if (rightView != null) {
                rightView.setAlpha(0.5f);
            }
            ViewGroup rightView2 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
            if (rightView2 != null) {
                rightView2.setEnabled(false);
                return;
            }
            return;
        }
        ViewGroup rightView3 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
        if (rightView3 != null) {
            rightView3.setAlpha(1.0f);
        }
        ViewGroup rightView4 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
        if (rightView4 == null) {
            return;
        }
        rightView4.setEnabled(true);
    }

    public static final void onChanged$74(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Pair pair = (Pair) obj;
        IMLog.LIZIZ("ImPlane", "dataInitObserver Observer");
        if (Intrinsics.areEqual(((BaseTopWindow) aObjectS173S0100000_36.l0).getEnterFrom(), pair.getFirst())) {
            ((BaseTopWindow) aObjectS173S0100000_36.l0).LJIILJJIL(System.currentTimeMillis(), (String) pair.getSecond(), ((BaseTopWindow) aObjectS173S0100000_36.l0).getFromTabId());
            return;
        }
        ((BaseTopWindow) aObjectS173S0100000_36.l0).LJIIJ("switch_tab", "");
    }

    public static final void onChanged$8(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        Long l = (Long) obj;
        List<InterfaceC1812000x91> listInvoke = ((C1813750xBq) aObjectS173S0100000_36.l0).LIZ.invoke();
        C1813750xBq c1813750xBq = (C1813750xBq) aObjectS173S0100000_36.l0;
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJIILLIIL;
            if (interfaceC1811970x8y != null) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeEffectGameFeature..data=");
                sb.append(l);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "ComponentFeatureHelper", StringBuilderCache.release(sb), 1);
                View view = interfaceC1811970x8y.getView();
                c1813750xBq.getClass();
                C1813750xBq.LIZ(view, l);
            }
        }
    }

    public static final void onChanged$89(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter;
        C0RW6 c0rw6 = (C0RW6) obj;
        if (c0rw6 != null && (adapter = ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).f) != 0) {
            int iLLLLJI = adapter.LLLLJI(c0rw6.LIZ);
            int iLLLLJI2 = adapter.LLLLJI(c0rw6.LIZIZ);
            int i = iLLLLJI + 1;
            Object item = adapter.getItem(i);
            int i2 = iLLLLJI2 + 1;
            Object item2 = adapter.getItem(i2);
            if (iLLLLJI >= 0 && item != null) {
                ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).getClass();
                adapter.notifyItemChanged(i, item);
            }
            if (iLLLLJI2 >= 0 && item2 != null) {
                ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).getClass();
                adapter.notifyItemChanged(i2, item2);
            }
        }
    }

    public static final void onChanged$97(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        ADAPTER adapter;
        C0RW5 c0rw5 = (C0RW5) obj;
        if (c0rw5 != null && (adapter = ((StickerCategoryFragment) aObjectS173S0100000_36.l0).f) != 0) {
            int iLLLLJI = adapter.LLLLJI(c0rw5.LIZ);
            int iLLLLJI2 = adapter.LLLLJI(c0rw5.LIZIZ);
            int i = iLLLLJI + 1;
            Object item = adapter.getItem(i);
            int i2 = iLLLLJI2 + 1;
            Object item2 = adapter.getItem(i2);
            if (iLLLLJI >= 0 && item != null) {
                ((StickerCategoryFragment) aObjectS173S0100000_36.l0).getClass();
                adapter.notifyItemChanged(i, item);
            }
            if (iLLLLJI2 >= 0 && item2 != null) {
                ((StickerCategoryFragment) aObjectS173S0100000_36.l0).getClass();
                adapter.notifyItemChanged(i2, item2);
            }
        }
    }

    public static final void onChanged$99(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean z;
        Triple triple = (Triple) obj;
        ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).LJ().setHint((CharSequence) triple.getFirst());
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        if (abstractSearchViewContainer.g.LJIILLIIL) {
            if (((List) triple.getThird()).size() > 6) {
                z = true;
            } else {
                z = false;
            }
            abstractSearchViewContainer.LJJIIZ(z);
        }
        ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).LJIIJ().LLLLJI((String) triple.getSecond(), (List) triple.getThird());
    }

    public static final void onChanged$101(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int i;
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState == null) {
            i = -1;
        } else {
            i = C0MAB.LIZ[commonUiState.ordinal()];
        }
        LinearLayout linearLayout = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C703340Rbd c703340Rbd = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).z;
                    if (c703340Rbd == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        c703340Rbd = null;
                    }
                    c703340Rbd.setState((Enum) CommonUiState.ERROR);
                    LinearLayout linearLayout2 = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).w;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llStickerContainer");
                    } else {
                        linearLayout = linearLayout2;
                    }
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            C703340Rbd c703340Rbd2 = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).z;
            if (c703340Rbd2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                c703340Rbd2 = null;
            }
            c703340Rbd2.setState((Enum) CommonUiState.NONE);
            LinearLayout linearLayout3 = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).w;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llStickerContainer");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(0);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        if (jCurrentTimeMillis - abstractSearchViewContainer.H <= 500) {
            return;
        }
        C703340Rbd c703340Rbd3 = abstractSearchViewContainer.z;
        if (c703340Rbd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            c703340Rbd3 = null;
        }
        c703340Rbd3.setState((Enum) CommonUiState.LOADING);
        LinearLayout linearLayout4 = ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).w;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStickerContainer");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setVisibility(8);
        ((AbstractSearchViewContainer) aObjectS173S0100000_36.l0).H = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$106(Y.AObjectS173S0100000_36 r17, java.lang.Object r18) {
        /*
            r5 = r18
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r5 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r5
            r0 = r17
            java.lang.Object r4 = r0.l0
            com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel r4 = (com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel) r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r4.getClass()
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = r5.LIZIZ
            if (r0 != 0) goto Lb8
            r0 = -1
        L15:
            r7 = 3
            r6 = 1
            r3 = 2
            if (r0 == r3) goto Lb5
            if (r0 != r7) goto L97
            r12 = 0
        L1d:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent> r2 = r4.f12867t
            X.0xXX r11 = new X.0xXX
            M r0 = r5.LIZ
            com.ss.android.ugc.effectmanager.common.model.BaseNetResponse r0 = (com.ss.android.ugc.effectmanager.common.model.BaseNetResponse) r0
            if (r0 == 0) goto Lb2
            int r0 = r0.getStatus_code()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2f:
            java.lang.String r14 = java.lang.String.valueOf(r0)
            M r0 = r5.LIZ
            com.ss.android.ugc.effectmanager.common.model.BaseNetResponse r0 = (com.ss.android.ugc.effectmanager.common.model.BaseNetResponse) r0
            java.lang.String r10 = ""
            if (r0 == 0) goto L41
            java.lang.String r15 = r0.getMessage()
            if (r15 != 0) goto L42
        L41:
            r15 = r10
        L42:
            long r8 = java.lang.System.currentTimeMillis()
            long r0 = r4.x
            long r8 = r8 - r0
            java.lang.String r16 = java.lang.String.valueOf(r8)
            M r0 = r5.LIZ
            com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2 r0 = (com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2) r0
            if (r0 == 0) goto L5f
            com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel r0 = r0.getData()
            if (r0 == 0) goto L5f
            java.lang.String r17 = r0.getSearch_id()
            if (r17 != 0) goto L61
        L5f:
            r17 = r10
        L61:
            M r0 = r5.LIZ
            com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2 r0 = (com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2) r0
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel r0 = r0.getData()
            if (r0 == 0) goto Lb0
            java.util.List r0 = r0.getEffectList()
            if (r0 == 0) goto Lb0
            int r13 = r0.size()
        L77:
            M r0 = r5.LIZ
            com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2 r0 = (com.ss.android.ugc.effectmanager.effect.model.net.SearchEffectResponseV2) r0
            if (r0 == 0) goto Lad
            com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel r0 = r0.getData()
            if (r0 == 0) goto Lad
            java.lang.Boolean r1 = r0.getUse_hot()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lad
            java.lang.String r18 = "recommend"
        L91:
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r2.setValue(r11)
        L97:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = r5.LIZIZ
            if (r0 == 0) goto Lac
            int[] r1 = X.C0G6T.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r6) goto Lca
            if (r0 == r3) goto Lc2
            if (r0 != r7) goto Lac
            r4.dl1(r5)
        Lac:
            return
        Lad:
            java.lang.String r18 = "search"
            goto L91
        Lb0:
            r13 = 0
            goto L77
        Lb2:
            r0 = 0
            goto L2f
        Lb5:
            r12 = 1
            goto L1d
        Lb8:
            int[] r1 = X.C0G6T.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            goto L15
        Lc2:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r4.i
            com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.ERROR
            r1.setValue(r0)
            return
        Lca:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r4.i
            com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.LOADING
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS173S0100000_36.onChanged$106(Y.AObjectS173S0100000_36, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$107(Y.AObjectS173S0100000_36 r10, java.lang.Object r11) {
        /*
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r11 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r11
            java.lang.Object r2 = r10.l0
            com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel r2 = (com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerViewModel) r2
            r2.getClass()
            if (r11 == 0) goto L8a
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = r11.LIZIZ
            if (r0 != 0) goto L8d
            r0 = -1
        L10:
            r7 = 3
            r6 = 1
            r5 = 2
            if (r0 == r5) goto L8b
            if (r0 != r7) goto L61
            r0 = 0
        L18:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent> r10 = r2.f12867t
            com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent$PropSearchSugSuccess r9 = new com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent$PropSearchSugSuccess
            java.lang.String r8 = java.lang.String.valueOf(r0)
            long r3 = java.lang.System.currentTimeMillis()
            r0 = 0
            long r3 = r3 - r0
            java.lang.String r4 = java.lang.String.valueOf(r3)
            M r0 = r11.LIZ
            com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse r0 = (com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse) r0
            java.lang.String r3 = ""
            if (r0 == 0) goto L47
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L47
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L48
        L47:
            r1 = r3
        L48:
            M r0 = r11.LIZ
            com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse r0 = (com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse) r0
            if (r0 == 0) goto L5b
            X.086O r0 = r0.LIZIZ()
            if (r0 == 0) goto L5b
            java.lang.String r0 = r0.LIZ()
            if (r0 == 0) goto L5b
            r3 = r0
        L5b:
            r9.<init>(r8, r4, r1, r3)
            r10.setValue(r9)
        L61:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = r11.LIZIZ
            if (r0 == 0) goto L8a
            int[] r1 = X.C0G6T.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r6) goto L9f
            if (r0 == r5) goto L97
            if (r0 != r7) goto L8a
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r2.i
            com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.NONE
            r1.setValue(r0)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.sticker.repository.api.StickerSugResponse> r1 = r2.s
            M r0 = r11.LIZ
            r1.setValue(r0)
            X.0xUa r1 = X.C1825370xUa.LIZ
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.A = r1
        L8a:
            return
        L8b:
            r0 = 1
            goto L18
        L8d:
            int[] r1 = X.C0G6T.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            goto L10
        L97:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r2.i
            com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.ERROR
            r1.setValue(r0)
            return
        L9f:
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.tools.view.widget.state.CommonUiState> r1 = r2.i
            com.ss.android.ugc.tools.view.widget.state.CommonUiState r0 = com.ss.android.ugc.tools.view.widget.state.CommonUiState.LOADING
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS173S0100000_36.onChanged$107(Y.AObjectS173S0100000_36, java.lang.Object):void");
    }

    public static final void onChanged$21(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        IMConsultSession newSession = (IMConsultSession) obj;
        C1754680veZ c1754680veZ = ((IMConsultListFragment) aObjectS173S0100000_36.l0).r;
        if (c1754680veZ != null) {
            Intrinsics.checkNotNull(newSession);
            Intrinsics.checkNotNullParameter(newSession, "newSession");
            Collection<AbstractC1859050yMu> collection = c1754680veZ.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            for (AbstractC1859050yMu abstractC1859050yMu : collection) {
                Intrinsics.checkNotNull(abstractC1859050yMu, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.session.IMConsultSession");
                arrayList.add(abstractC1859050yMu);
            }
            List<IMConsultSession> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            List<IMConsultSession> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
            int iLLLLZIL = c1754680veZ.LLLLZIL(newSession);
            if (iLLLLZIL >= 0 && iLLLLZIL < mutableList2.size()) {
                if (newSession.LIZJ() == null && mutableList2.get(iLLLLZIL).LIZJ() != null) {
                    newSession.LJJIL(mutableList2.get(iLLLLZIL).LIZJ());
                }
                mutableList2.set(iLLLLZIL, newSession);
            } else {
                mutableList2.add(newSession);
            }
            Collections.sort(mutableList2, C1858790yMU.a);
            c1754680veZ.LLLLZLL(mutableList, mutableList2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSessionDiff end: ");
            sb.append(c1754680veZ.mItems.size());
            sb.append(", ");
            sb.append(newSession.v);
            IMLog.i(StringBuilderCache.release(sb));
        }
        ((IMConsultListFragment) aObjectS173S0100000_36.l0).uV();
    }

    public static final void onChanged$23(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<IMConsultSession> list;
        C1858110yLO c1858110yLO = (C1858110yLO) obj;
        if (c1858110yLO != null) {
            IMConsultListFragment iMConsultListFragment = (IMConsultListFragment) aObjectS173S0100000_36.l0;
            C1754680veZ c1754680veZ = iMConsultListFragment.r;
            if (c1754680veZ != null && (list = c1858110yLO.LIZ) != null) {
                C568800MCl.LIZ();
                Collection collection = c1754680veZ.mItems;
                Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC1859050yMu) it.next()).LJIIZILJ());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadMore: ");
                sb.append(c1754680veZ.mItems.size());
                sb.append(", ");
                sb.append(Integer.valueOf(list.size()));
                IMLog.i(StringBuilderCache.release(sb));
                ImTask.callInBackground("IMConsultListAdapter_invoke", new ACallableS65S0300000_36(list, c1754680veZ, arrayList, 6)).continueWith(new AContinuationS681S0100000_36(new AObjectS326S0100000_36(c1754680veZ, 4), 31), Task.UI_THREAD_EXECUTOR);
            }
            if (c1858110yLO.LIZIZ) {
                C1754680veZ c1754680veZ2 = iMConsultListFragment.r;
                if (c1754680veZ2 != null) {
                    c1754680veZ2.resetLoadMoreState();
                }
                List<IMConsultSession> list2 = c1858110yLO.LIZ;
                if (list2 == null || list2.size() < 12) {
                    iMConsultListFragment.loadMore();
                    return;
                }
                return;
            }
            C1754680veZ c1754680veZ3 = iMConsultListFragment.r;
            if (c1754680veZ3 == null) {
                return;
            }
            c1754680veZ3.LLLLJI();
        }
    }

    public static final void onChanged$30(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        List<SelfFansGroup> list = (List) obj;
        if (list.isEmpty()) {
            DmtStatusView dmtStatusView = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).f;
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
            }
            C1437005d7 c1437005d7 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
            if (c1437005d7 != null) {
                c1437005d7.y = new ArrayList();
                c1437005d7.notifyDataSetChanged();
            }
            if (((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).IV().C) {
                PlatformAbility.LIZIZ.getProfile().LJIILJJIL();
            }
            MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_self_fans_group_activity");
            if (monitorDataLIZ != null) {
                MonitorData.end$default(monitorDataLIZ, null, 1, null);
            }
        } else {
            DmtStatusView dmtStatusView2 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).f;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
            }
            C1437005d7 c1437005d72 = ((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).h;
            if (c1437005d72 != null) {
                Intrinsics.checkNotNull(list);
                c1437005d72.y = list;
                c1437005d72.notifyDataSetChanged();
            }
        }
        SelfFansGroupListFragment selfFansGroupListFragment = (SelfFansGroupListFragment) aObjectS173S0100000_36.l0;
        if (selfFansGroupListFragment.j) {
            selfFansGroupListFragment.j = false;
            C1848800y6N.LJLLLL(((SelfFansGroupListFragment) aObjectS173S0100000_36.l0).IV().gl1().size(), selfFansGroupListFragment.IV().F);
        }
    }

    public static final void onChanged$39(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String strLIZ;
        Map<String, List<Object>> value;
        List<? extends Object> list;
        InterfaceC1835920xlb interfaceC1835920xlb = (InterfaceC1835920xlb) obj;
        if (Intrinsics.areEqual(interfaceC1835920xlb.LIZJ(), "key_important") && !((FilteredChatListComponent) aObjectS173S0100000_36.l0).p) {
            return;
        }
        FilteredChatListComponent filteredChatListComponent = (FilteredChatListComponent) aObjectS173S0100000_36.l0;
        if (filteredChatListComponent.o == null) {
            MutableLiveData<Map<String, List<Object>>> mutableLiveDataEl1 = ((FilteredSessionDataModel) filteredChatListComponent.k.getValue()).el1();
            filteredChatListComponent.o = mutableLiveDataEl1;
            if (mutableLiveDataEl1 != null) {
                mutableLiveDataEl1.observe(filteredChatListComponent, new AObjectS173S0100000_36(filteredChatListComponent, 40));
            }
        }
        MutableLiveData<Map<String, List<Object>>> mutableLiveData = ((FilteredChatListComponent) aObjectS173S0100000_36.l0).o;
        if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null && (list = value.get(interfaceC1835920xlb.LIZJ())) != null) {
            ((FilteredChatListComponent) aObjectS173S0100000_36.l0).LJIJJLI(list);
        }
        FilteredChatListComponent filteredChatListComponent2 = (FilteredChatListComponent) aObjectS173S0100000_36.l0;
        int size = 0;
        if (filteredChatListComponent2.r) {
            filteredChatListComponent2.r = false;
            return;
        }
        List<T> list2 = filteredChatListComponent2.LJIJJ().mItems;
        if (list2 != 0) {
            size = list2.size();
        }
        String str = C1848800y6N.LIZ;
        InterfaceC1835920xlb value2 = filteredChatListComponent2.i.LIZ().getValue();
        if (value2 == null || (strLIZ = value2.LIZ()) == null) {
            strLIZ = "";
        }
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(size);
        map.put("cell_cnt", StringBuilderCache.release(sb));
        map.put("filter", strLIZ);
        C1866710yZG.LJFF("click_chat_manage_tab", map);
    }

    public static final void onChanged$58(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        RecommendFriendsInfo recommendFriendsInfo;
        InterfaceC1852030yBa interfaceC1852030yBa;
        SkylightUserActiveComponent skylightUserActiveComponent = (SkylightUserActiveComponent) aObjectS173S0100000_36.l0;
        C1851950yBS c1851950yBS = (C1851950yBS) skylightUserActiveComponent.LIZJ;
        if (c1851950yBS != null && (recommendFriendsInfo = c1851950yBS.LIZ) != null && (interfaceC1852030yBa = (InterfaceC1852030yBa) skylightUserActiveComponent.LJJJZ(InterfaceC1852030yBa.class)) != null && interfaceC1852030yBa.LJJJJLL(recommendFriendsInfo)) {
            if (recommendFriendsInfo.LJIJJLI()) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_HEARTBEAT, recommendFriendsInfo.LJII());
                if (groupActiveInfoLJIIIZ != null) {
                    GroupActiveInfo groupActiveInfoLJIIIZ2 = recommendFriendsInfo.LJIIIZ();
                    if (groupActiveInfoLJIIIZ2 != null && groupActiveInfoLJIIIZ.getOnline() == groupActiveInfoLJIIIZ2.getOnline()) {
                        return;
                    }
                    recommendFriendsInfo.LJJIIJZLJL(groupActiveInfoLJIIIZ);
                    ((SkylightUserActiveComponent) aObjectS173S0100000_36.l0).LJLIIL(recommendFriendsInfo, 1);
                    return;
                }
                return;
            }
            UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
            String strLJIIL = recommendFriendsInfo.LJIIL();
            if (strLJIIL == null) {
                strLJIIL = "";
            }
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
            long jLongValue = 0;
            if (((Boolean) IMSkyActiveNotInstantFix.LIZ.getValue()).booleanValue()) {
                if (lLJIIJ != null) {
                    jLongValue = lLJIIJ.longValue();
                }
                recommendFriendsInfo.LJJII(jLongValue);
                ((SkylightUserActiveComponent) aObjectS173S0100000_36.l0).LJLIIL(recommendFriendsInfo, 1);
                return;
            }
            if (lLJIIJ == null) {
                return;
            }
            if (lLJIIJ.longValue() == 0 && Intrinsics.areEqual(lLJIIJ, Long.valueOf(recommendFriendsInfo.LJ()))) {
                return;
            }
            recommendFriendsInfo.LJJII(lLJIIJ.longValue());
            ((SkylightUserActiveComponent) aObjectS173S0100000_36.l0).LJLIIL(recommendFriendsInfo, 1);
        }
    }

    public static final void onChanged$59(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String strLJIIL;
        Long lValueOf;
        GroupActiveInfo groupActiveInfoLJIIIZ;
        TopListActiveStatusViewHolder topListActiveStatusViewHolder = (TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0;
        if (topListActiveStatusViewHolder.l2(topListActiveStatusViewHolder.f10837t)) {
            RecommendFriendsInfo recommendFriendsInfo = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
            Intrinsics.checkNotNull(recommendFriendsInfo);
            if (recommendFriendsInfo.LJIJJLI()) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SESSION_HEARTBEAT;
                RecommendFriendsInfo recommendFriendsInfo2 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
                Intrinsics.checkNotNull(recommendFriendsInfo2);
                GroupActiveInfo groupActiveInfoLJIIIZ2 = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, recommendFriendsInfo2.LJII());
                if (groupActiveInfoLJIIIZ2 != null) {
                    RecommendFriendsInfo recommendFriendsInfo3 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
                    if (recommendFriendsInfo3 != null && (groupActiveInfoLJIIIZ = recommendFriendsInfo3.LJIIIZ()) != null && groupActiveInfoLJIIIZ2.getOnline() == groupActiveInfoLJIIIZ.getOnline()) {
                        return;
                    }
                    RecommendFriendsInfo recommendFriendsInfo4 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
                    if (recommendFriendsInfo4 != null) {
                        recommendFriendsInfo4.LJJIIJZLJL(groupActiveInfoLJIIIZ2);
                    }
                    ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).F2(1);
                    return;
                }
                return;
            }
            UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
            RecommendFriendsInfo recommendFriendsInfo5 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
            if (recommendFriendsInfo5 == null || (strLJIIL = recommendFriendsInfo5.LJIIL()) == null) {
                strLJIIL = "";
            }
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
            if (lLJIIJ == null) {
                return;
            }
            if (lLJIIJ.longValue() == 0) {
                RecommendFriendsInfo recommendFriendsInfo6 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
                if (recommendFriendsInfo6 != null) {
                    lValueOf = Long.valueOf(recommendFriendsInfo6.LJ());
                } else {
                    lValueOf = null;
                }
                if (Intrinsics.areEqual(lLJIIJ, lValueOf)) {
                    return;
                }
            }
            RecommendFriendsInfo recommendFriendsInfo7 = ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).f10837t;
            if (recommendFriendsInfo7 != null) {
                recommendFriendsInfo7.LJJII(lLJIIJ.longValue());
            }
            ((TopListActiveStatusViewHolder) aObjectS173S0100000_36.l0).F2(1);
        }
    }

    public static final void onChanged$60(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean z;
        String strLJII;
        String strLJIIL;
        Long lValueOf;
        RecommendFriendsInfo recommendFriendsInfo;
        GroupActiveInfo groupActiveInfoLJIIIZ;
        RecommendFriendsInfo recommendFriendsInfo2 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
        if (recommendFriendsInfo2 != null && !recommendFriendsInfo2.f10812t) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIL2 = null;
        if (z) {
            Intrinsics.checkNotNull(recommendFriendsInfo2);
            if (recommendFriendsInfo2.LJIJJLI()) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SESSION_HEARTBEAT;
                RecommendFriendsInfo recommendFriendsInfo3 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
                Intrinsics.checkNotNull(recommendFriendsInfo3);
                GroupActiveInfo groupActiveInfoLJIIIZ2 = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, recommendFriendsInfo3.LJII());
                if (groupActiveInfoLJIIIZ2 != null && ((recommendFriendsInfo = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l) == null || (groupActiveInfoLJIIIZ = recommendFriendsInfo.LJIIIZ()) == null || groupActiveInfoLJIIIZ2.getOnline() != groupActiveInfoLJIIIZ.getOnline())) {
                    RecommendFriendsInfo recommendFriendsInfo4 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
                    if (recommendFriendsInfo4 != null) {
                        recommendFriendsInfo4.LJJIIJZLJL(groupActiveInfoLJIIIZ2);
                    }
                    ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).j2();
                }
            } else {
                UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
                RecommendFriendsInfo recommendFriendsInfo5 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
                if (recommendFriendsInfo5 == null || (strLJIIL = recommendFriendsInfo5.LJIIL()) == null) {
                    strLJIIL = "";
                }
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
                if (lLJIIJ != null) {
                    RecommendFriendsInfo recommendFriendsInfo6 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
                    if (recommendFriendsInfo6 != null) {
                        lValueOf = Long.valueOf(recommendFriendsInfo6.LJ());
                    } else {
                        lValueOf = null;
                    }
                    if (!Intrinsics.areEqual(lLJIIJ, lValueOf)) {
                        RecommendFriendsInfo recommendFriendsInfo7 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
                        if (recommendFriendsInfo7 != null) {
                            recommendFriendsInfo7.LJJII(lLJIIJ.longValue());
                        }
                        ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).j2();
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update: ");
        RecommendFriendsInfo recommendFriendsInfo8 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
        if (recommendFriendsInfo8 != null) {
            strLJII = recommendFriendsInfo8.LJII();
        } else {
            strLJII = null;
        }
        sb.append(strLJII);
        sb.append(", ");
        RecommendFriendsInfo recommendFriendsInfo9 = ((TopRecommendOnlineUserListViewHolder) aObjectS173S0100000_36.l0).l;
        if (recommendFriendsInfo9 != null) {
            strLJIIL2 = recommendFriendsInfo9.LJIIL();
        }
        sb.append(strLJIIL2);
        IMLog.i("TopRecommendOnlineUserListViewHolder", StringBuilderCache.release(sb));
    }

    public static final void onChanged$65(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean z;
        List<? extends IMContact> list = (List) obj;
        C1843150xxG c1843150xxG = C1843210xxM.LIZIZ;
        if (c1843150xxG.LJ == -1) {
            c1843150xxG.LJ = System.currentTimeMillis();
        }
        if (!((SystemSearchShareFragment) aObjectS173S0100000_36.l0).getMMemberListViewModel().ml1()) {
            SystemSearchShareFragment systemSearchShareFragment = (SystemSearchShareFragment) aObjectS173S0100000_36.l0;
            systemSearchShareFragment.getClass();
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            View view = null;
            if (z) {
                systemSearchShareFragment.showEmptyView();
                SearchShareHeadView searchShareHeadView = systemSearchShareFragment.d;
                if (searchShareHeadView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
                } else {
                    view = searchShareHeadView;
                }
                view.setVisibility(8);
            } else {
                SearchShareHeadView searchShareHeadView2 = systemSearchShareFragment.d;
                if (searchShareHeadView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchHeadListView");
                    searchShareHeadView2 = null;
                }
                searchShareHeadView2.setVisibility(0);
                DmtStatusView dmtStatusView = systemSearchShareFragment.f;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    view = dmtStatusView;
                }
                view.setVisibility(8);
                systemSearchShareFragment.getMAdapter().LLLLZLL(list);
                IUserActiveViewModel iUserActiveViewModel = systemSearchShareFragment.g;
                if (iUserActiveViewModel != null) {
                    iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.SHARE_PULL, 0);
                }
            }
        }
        InterfaceC1843430xxi interfaceC1843430xxi = ((SystemSearchShareFragment) aObjectS173S0100000_36.l0).k;
        if (interfaceC1843430xxi != null) {
            interfaceC1843430xxi.U0();
        }
    }

    public static final void onChanged$68(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            String strLIZ = C0FEA.LIZ(R.string.__res_0x7f11490b);
            Object value = ((JumpToIntegratedSearchVH) aObjectS173S0100000_36.l0).a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            TextView textView = (TextView) value;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(' ');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            int length = strLIZ.length() + 1;
            DefaultFlavorService.LIZIZ().LJIIJ();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
            int i = -1;
            int i2 = -1;
            int length2 = -1;
            for (String str2 : new String[]{str}) {
                int length3 = length;
                while (true) {
                    int iLIZIZ = C1849300y7B.LIZIZ(strRelease, str2, length3, z);
                    if (iLIZIZ > i) {
                        if (i2 < 0) {
                            i2 = iLIZIZ;
                        }
                        if (str2.length() + iLIZIZ > length2) {
                            length2 = str2.length() + iLIZIZ;
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.__res_0x7f060180)), iLIZIZ, str2.length() + iLIZIZ, 17);
                        length3 = iLIZIZ + str2.length();
                        z = false;
                        i = -1;
                    }
                }
            }
            textView.setText(spannableStringBuilder);
            Object value2 = ((JumpToIntegratedSearchVH) aObjectS173S0100000_36.l0).c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(z ? 1 : 0);
            ((JumpToIntegratedSearchVH) aObjectS173S0100000_36.l0).e = true;
            return;
        }
        Object value3 = ((JumpToIntegratedSearchVH) aObjectS173S0100000_36.l0).c.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(8);
        ((JumpToIntegratedSearchVH) aObjectS173S0100000_36.l0).e = false;
    }

    public static final void onChanged$69(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        if (((ImSubSearchActivity) aObjectS173S0100000_36.l0).c4().getItemCount() == 0 && !TextUtils.isEmpty(((ImSubSearchActivity) aObjectS173S0100000_36.l0).c4().e)) {
            ((View) ((ImSubSearchActivity) aObjectS173S0100000_36.l0).o.getValue()).setVisibility(0);
            ((TextView) ((ImSubSearchActivity) aObjectS173S0100000_36.l0).o.getValue()).setText(((ImSubSearchActivity) aObjectS173S0100000_36.l0).getString(R.string.__res_0x7f114902));
        } else {
            ((View) ((ImSubSearchActivity) aObjectS173S0100000_36.l0).o.getValue()).setVisibility(8);
        }
        if (TextUtils.isEmpty(((ImSubSearchActivity) aObjectS173S0100000_36.l0).c4().e)) {
            SpecificMsgView specificMsgView = (SpecificMsgView) ((ImSubSearchActivity) aObjectS173S0100000_36.l0).v.getValue();
            if (specificMsgView.c) {
                specificMsgView.setVisibility(0);
                return;
            }
            return;
        }
        SpecificMsgView specificMsgView2 = (SpecificMsgView) ((ImSubSearchActivity) aObjectS173S0100000_36.l0).v.getValue();
        if (!specificMsgView2.c) {
            return;
        }
        specificMsgView2.setVisibility(8);
    }

    public static final void onChanged$70(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean z;
        IMSharePostscriptPanel iMSharePostscriptPanel;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        String str;
        if (((List) ((Pair) obj).getSecond()).size() > 0) {
            z = true;
            ((IMSharePostscriptComponent) aObjectS173S0100000_36.l0).LJ();
        } else {
            z = false;
            if (((Boolean) IMSharePostscriptPanelOptExp.LIZ.getValue()).booleanValue() && (iMSharePostscriptPanel = ((IMSharePostscriptComponent) aObjectS173S0100000_36.l0).LIZJ) != null) {
                IMSharePostscriptPanel.E1(iMSharePostscriptPanel);
            }
        }
        IMSharePostscriptComponent iMSharePostscriptComponent = (IMSharePostscriptComponent) aObjectS173S0100000_36.l0;
        AbstractC1844090xym abstractC1844090xym = iMSharePostscriptComponent.LIZ.LJIIIZ;
        if (abstractC1844090xym != null) {
            if (((Boolean) iMSharePostscriptComponent.LJFF.getValue()).booleanValue()) {
                if (!Intrinsics.areEqual(iMSharePostscriptComponent.LJ, Boolean.valueOf(z))) {
                    abstractC1844090xym.LJ(z);
                }
                iMSharePostscriptComponent.LJ = Boolean.valueOf(z);
            } else {
                abstractC1844090xym.LJ(z);
            }
        }
        IMSharePostscriptComponent iMSharePostscriptComponent2 = (IMSharePostscriptComponent) aObjectS173S0100000_36.l0;
        if (iMSharePostscriptComponent2.LIZLLL != z) {
            iMSharePostscriptComponent2.LIZLLL = z;
            if (z && (sharePackage = (c1846430y2Y = iMSharePostscriptComponent2.LIZ).LIZJ) != null) {
                String str2 = c1846430y2Y.LJIJJ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                C1034450cuu c1034450cuu = iMSharePostscriptComponent2.LIZIZ;
                if (c1034450cuu != null && (str = c1034450cuu.h) != null) {
                    str3 = str;
                }
                C1082360eAB.LIZJ(str2, sharePackage, str3, "input_box", 0, "", false, null);
            }
        }
    }

    public static final void onChanged$71(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        boolean z;
        IMSharePostscriptPanelV2 iMSharePostscriptPanelV2;
        C1846430y2Y c1846430y2Y;
        SharePackage sharePackage;
        String str;
        if (((List) ((Pair) obj).getSecond()).size() > 0) {
            z = true;
            ((IMSharePostscriptComponentV2) aObjectS173S0100000_36.l0).LJ();
        } else {
            z = false;
            if (((Boolean) IMSharePostscriptPanelOptExp.LIZ.getValue()).booleanValue() && (iMSharePostscriptPanelV2 = ((IMSharePostscriptComponentV2) aObjectS173S0100000_36.l0).LIZJ) != null) {
                IMSharePostscriptPanelV2.D1(iMSharePostscriptPanelV2);
            }
        }
        IMSharePostscriptComponentV2 iMSharePostscriptComponentV2 = (IMSharePostscriptComponentV2) aObjectS173S0100000_36.l0;
        AbstractC1844090xym abstractC1844090xym = iMSharePostscriptComponentV2.LIZ.LJIIIZ;
        if (abstractC1844090xym != null) {
            if (((Boolean) iMSharePostscriptComponentV2.LJFF.getValue()).booleanValue()) {
                if (!Intrinsics.areEqual(iMSharePostscriptComponentV2.LJ, Boolean.valueOf(z))) {
                    abstractC1844090xym.LJ(z);
                }
                iMSharePostscriptComponentV2.LJ = Boolean.valueOf(z);
            } else {
                abstractC1844090xym.LJ(z);
            }
        }
        IMSharePostscriptComponentV2 iMSharePostscriptComponentV22 = (IMSharePostscriptComponentV2) aObjectS173S0100000_36.l0;
        if (iMSharePostscriptComponentV22.LIZLLL != z) {
            iMSharePostscriptComponentV22.LIZLLL = z;
            if (z && (sharePackage = (c1846430y2Y = iMSharePostscriptComponentV22.LIZ).LIZJ) != null) {
                String str2 = c1846430y2Y.LJIJJ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                C1034450cuu c1034450cuu = iMSharePostscriptComponentV22.LIZIZ;
                if (c1034450cuu != null && (str = c1034450cuu.h) != null) {
                    str3 = str;
                }
                C1082360eAB.LIZJ(str2, sharePackage, str3, "input_box", 0, "", false, null);
            }
        }
    }

    public static final void onChanged$84(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        String str;
        Boolean bool;
        List list = (List) obj;
        if (list != null) {
            GenericEffectCategoryFragment genericEffectCategoryFragment = (GenericEffectCategoryFragment) aObjectS173S0100000_36.l0;
            genericEffectCategoryFragment.getClass();
            ADAPTER adapter = genericEffectCategoryFragment.f;
            if (adapter != 0 && genericEffectCategoryFragment.getActivity() != null && (!list.isEmpty() || ((str = genericEffectCategoryFragment.r) != null && (bool = genericEffectCategoryFragment.wV().getNeedUpdatePanelList().get(str)) != null && bool.booleanValue()))) {
                adapter.e = genericEffectCategoryFragment.g;
                adapter.setData(list);
                StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GenericEffectPanelModel) it.next()).getEffectId());
                }
                stickerIconLoadListener.setEffectIconLoadCount(arrayList, genericEffectCategoryFragment.wV());
            }
            if (!list.isEmpty()) {
                GenericEffectPanelActions genericEffectPanelActions = genericEffectCategoryFragment.vV().LIZIZ;
                Function4<Boolean, String, Boolean, String, Unit> function4 = genericEffectPanelActions.LJIILJJIL;
                Boolean bool2 = Boolean.TRUE;
                function4.invoke(bool2, String.valueOf(genericEffectCategoryFragment.r), Boolean.FALSE, null);
                genericEffectPanelActions.LJIILL.invoke(String.valueOf(genericEffectCategoryFragment.r), bool2);
            }
            genericEffectCategoryFragment.HV(3);
        }
    }

    public static final void onChanged$88(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        int i;
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState == null) {
            i = -1;
        } else {
            i = C0MA5.LIZ[commonUiState.ordinal()];
        }
        if (i != 1) {
            InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = null;
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        InterfaceC21119517e2<CommonUiState> interfaceC21119517e22 = ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).e;
                        if (interfaceC21119517e22 != null) {
                            interfaceC21119517e2 = interfaceC21119517e22;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        }
                        interfaceC21119517e2.setState(CommonUiState.NONE);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    InterfaceC21119517e2<CommonUiState> interfaceC21119517e23 = ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).e;
                    if (interfaceC21119517e23 != null) {
                        interfaceC21119517e2 = interfaceC21119517e23;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    }
                    interfaceC21119517e2.setState(CommonUiState.EMPTY);
                    ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).HV(0);
                }
            } else {
                if (((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).x) {
                    C1476405jT.LIZ.LIZ();
                }
                GenericEffectCategoryFragment genericEffectCategoryFragment = (GenericEffectCategoryFragment) aObjectS173S0100000_36.l0;
                genericEffectCategoryFragment.x = true;
                InterfaceC21119517e2<CommonUiState> interfaceC21119517e24 = genericEffectCategoryFragment.e;
                if (interfaceC21119517e24 != null) {
                    interfaceC21119517e2 = interfaceC21119517e24;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                }
                interfaceC21119517e2.setState(CommonUiState.ERROR);
                ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).HV(1);
            }
        } else {
            ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).showLoading();
        }
        String str = "";
        if (commonUiState != CommonUiState.EMPTY && commonUiState != CommonUiState.ERROR) {
            if (commonUiState == CommonUiState.NONE) {
                String str2 = ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).q;
                if (str2 != null) {
                    str = str2;
                }
                C1359460lN7.LIZ.LIZ("prop", str, "");
                return;
            }
            return;
        }
        String str3 = ((GenericEffectCategoryFragment) aObjectS173S0100000_36.l0).q;
        if (str3 != null) {
            str = str3;
        }
        C1359460lN7.LIZ.LIZ("prop", str, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$95(Y.AObjectS173S0100000_36 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.sticker.view.api.StickerViewState r8 = (com.ss.android.ugc.aweme.sticker.view.api.StickerViewState) r8
            com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener r2 = com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener.LIZ
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment r0 = (com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment) r0
            androidx.recyclerview.widget.RecyclerView r6 = r0.getRecyclerView()
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment r0 = (com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment) r0
            X.0RSW r0 = r0.getRequiredDependency()
            X.0xUS r0 = r0.LJFF
            int r1 = r0.LIZ
            r2.getClass()
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r6.getLayoutManager()
            r2 = 0
            if (r3 == 0) goto Lab
            r0 = 2
            android.view.View r5 = r3.getChildAt(r0)
            if (r5 == 0) goto L36
            int r0 = r5.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L36:
            r4 = 1
            if (r2 == 0) goto L78
            int r3 = r5.getHeight()
            if (r3 != 0) goto L4f
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r6.getLayoutManager()
            if (r0 == 0) goto L78
            android.view.View r5 = r0.getChildAt(r4)
            if (r5 == 0) goto L78
            int r3 = r5.getHeight()
        L4f:
            int r2 = r6.getHeight()
            int r2 = r2 % r3
            int r0 = r3 / 2
            if (r2 < r0) goto La5
            int r0 = r6.getHeight()
            int r0 = r0 / r3
            int r0 = r0 + 1
        L5f:
            if (r1 != 0) goto L75
            int r3 = r5.getWidth()
            int r2 = r6.getWidth()
            int r2 = r2 % r3
            int r1 = r3 / 2
            if (r2 < r1) goto L9f
            int r1 = r6.getWidth()
            int r1 = r1 / r3
            int r1 = r1 + 1
        L75:
            int r1 = r1 * r0
            com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener.LIZJ = r1
        L78:
            if (r8 == 0) goto L9e
            int r1 = r8.ordinal()
            com.ss.android.ugc.aweme.sticker.view.api.StickerViewState r0 = com.ss.android.ugc.aweme.sticker.view.api.StickerViewState.SHOWN
            int r0 = r0.ordinal()
            if (r1 != r0) goto L9e
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment r1 = (com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment) r1
            ADAPTER extends com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = r1.f
            if (r0 == 0) goto L9e
            java.util.List<T> r0 = r0.d
            if (r0 == 0) goto L9e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L9e
            r0 = 3
            r1.FV(r0)
        L9e:
            return
        L9f:
            int r1 = r6.getWidth()
            int r1 = r1 / r3
            goto L75
        La5:
            int r0 = r6.getHeight()
            int r0 = r0 / r3
            goto L5f
        Lab:
            r5 = r2
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS173S0100000_36.onChanged$95(Y.AObjectS173S0100000_36, java.lang.Object):void");
    }

    public static final void onChanged$96(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        CommonUiState commonUiState = (CommonUiState) obj;
        if (commonUiState != null) {
            int i = C0MA6.LIZ[commonUiState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ((StickerCategoryFragment) aObjectS173S0100000_36.l0).uV().setState(CommonUiState.NONE);
                        }
                    } else {
                        ((StickerCategoryFragment) aObjectS173S0100000_36.l0).uV().setState(CommonUiState.EMPTY);
                        ((StickerCategoryFragment) aObjectS173S0100000_36.l0).FV(0);
                    }
                } else {
                    if (((StickerCategoryFragment) aObjectS173S0100000_36.l0).x) {
                        C1476405jT.LIZ.LIZ();
                    }
                    StickerCategoryFragment stickerCategoryFragment = (StickerCategoryFragment) aObjectS173S0100000_36.l0;
                    stickerCategoryFragment.x = true;
                    stickerCategoryFragment.uV().setState(CommonUiState.ERROR);
                    ((StickerCategoryFragment) aObjectS173S0100000_36.l0).FV(1);
                }
            } else {
                ((StickerCategoryFragment) aObjectS173S0100000_36.l0).showLoading();
            }
            String str = "";
            if (commonUiState != CommonUiState.EMPTY && commonUiState != CommonUiState.ERROR) {
                if (commonUiState == CommonUiState.NONE) {
                    String mCategoryName = ((StickerCategoryFragment) aObjectS173S0100000_36.l0).getMCategoryName();
                    if (mCategoryName != null) {
                        str = mCategoryName;
                    }
                    C1359460lN7.LIZ.LIZ("prop", str, "");
                    return;
                }
                return;
            }
            String mCategoryName2 = ((StickerCategoryFragment) aObjectS173S0100000_36.l0).getMCategoryName();
            if (mCategoryName2 != null) {
                str = mCategoryName2;
            }
            C1359460lN7.LIZ.LIZ("prop", str, "");
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void onChanged$100(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) {
        C1825330xUW<DATA> c1825330xUW = (C1825330xUW) obj;
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        abstractSearchViewContainer.I = c1825330xUW;
        Intrinsics.checkNotNull(c1825330xUW);
        if (TextUtils.isEmpty(abstractSearchViewContainer.LJ().getText())) {
            abstractSearchViewContainer.LJJIII(true);
        } else {
            if (abstractSearchViewContainer.LJJII() && !abstractSearchViewContainer.LJJIIJ() && c1825330xUW.LIZ) {
                abstractSearchViewContainer.LJIIL(false, false);
            }
            abstractSearchViewContainer.LJJ();
            TextView textView = null;
            if (abstractSearchViewContainer.f == 1) {
                abstractSearchViewContainer.LJIIIZ().setVisibility(8);
                abstractSearchViewContainer.D.setValue(new Pair<>(Boolean.valueOf(c1825330xUW.LIZ), Integer.valueOf(abstractSearchViewContainer.e)));
                if (abstractSearchViewContainer.LJJIIJ()) {
                    abstractSearchViewContainer.LJII().setVisibility(0);
                    if (c1825330xUW.LIZ) {
                        TextView textView2 = abstractSearchViewContainer.f12864t;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                        } else {
                            textView = textView2;
                        }
                        textView.setVisibility(0);
                    } else {
                        TextView textView3 = abstractSearchViewContainer.f12864t;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                        } else {
                            textView = textView3;
                        }
                        textView.setVisibility(8);
                    }
                    abstractSearchViewContainer.LJJIFFI(c1825330xUW);
                } else if (c1825330xUW.LIZ) {
                    abstractSearchViewContainer.LJII().setVisibility(8);
                    TextView textView4 = abstractSearchViewContainer.f12864t;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                    } else {
                        textView = textView4;
                    }
                    textView.setVisibility(8);
                } else {
                    abstractSearchViewContainer.LJII().setVisibility(0);
                    TextView textView5 = abstractSearchViewContainer.f12864t;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                    } else {
                        textView = textView5;
                    }
                    textView.setVisibility(8);
                    abstractSearchViewContainer.LJJIFFI(c1825330xUW);
                }
            } else {
                abstractSearchViewContainer.LJII().setVisibility(0);
                abstractSearchViewContainer.LJJIFFI(c1825330xUW);
                if (c1825330xUW.LIZ) {
                    TextView textView6 = abstractSearchViewContainer.f12864t;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                        textView6 = null;
                    }
                    textView6.setVisibility(0);
                } else {
                    TextView textView7 = abstractSearchViewContainer.f12864t;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                        textView7 = null;
                    }
                    textView7.setVisibility(8);
                }
                abstractSearchViewContainer.LJIIIZ().setVisibility(8);
                if (c1825330xUW.LIZ && abstractSearchViewContainer.LJIJI()) {
                    abstractSearchViewContainer.LJII().setVisibility(8);
                    TextView textView8 = abstractSearchViewContainer.f12864t;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvSearchNullResult");
                    } else {
                        textView = textView8;
                    }
                    textView.setVisibility(8);
                }
            }
        }
        AbstractSearchViewContainer abstractSearchViewContainer2 = (AbstractSearchViewContainer) aObjectS173S0100000_36.l0;
        TimonTransmit.android_view_View_postDelayed(abstractSearchViewContainer2.LJ(), new RunnableC1825760xVD(abstractSearchViewContainer2, false), 100L);
    }

    public static final void onChanged$42(AObjectS173S0100000_36 aObjectS173S0100000_36, Object obj) throws Resources.NotFoundException {
        ViewGroup rightView;
        Integer num = (Integer) obj;
        SelfFansGroupViewModel selfFansGroupViewModel = null;
        if (num != null && num.intValue() == 2) {
            ViewGroup rightView2 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
            if (rightView2 != null) {
                rightView2.setVisibility(8);
            }
            SelfFansGroupActivity selfFansGroupActivity = (SelfFansGroupActivity) aObjectS173S0100000_36.l0;
            Fragment fragmentFindFragmentByTag = selfFansGroupActivity.getSupportFragmentManager().findFragmentByTag("SelfFansGroupEmptyFragment");
            if (!(fragmentFindFragmentByTag instanceof C1835630xl8) || fragmentFindFragmentByTag == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = selfFansGroupActivity.getSupportFragmentManager().beginTransaction();
                C1835630xl8 c1835630xl8 = new C1835630xl8();
                Bundle bundle = new Bundle();
                bundle.putBoolean("needButton", true);
                bundle.putBoolean("need_title_bar", true);
                c1835630xl8.setArguments(bundle);
                fragmentTransactionBeginTransaction.replace(R.id.jis, c1835630xl8, "SelfFansGroupEmptyFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else {
            ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().setTitle(R.string.__res_0x7f114693);
            ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().setBackground(((SelfFansGroupActivity) aObjectS173S0100000_36.l0).getResources().getDrawable(R.drawable.im_bg_bottom_line));
            ViewGroup rightView3 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
            if (rightView3 != null) {
                rightView3.setVisibility(0);
            }
            String strC4 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).c4();
            if (strC4.length() > 0) {
                ViewGroup rightView4 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
                if (rightView4 != null) {
                    rightView4.setVisibility(0);
                }
                ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().setRightText(strC4);
            } else {
                ViewGroup rightView5 = ((SelfFansGroupActivity) aObjectS173S0100000_36.l0).a4().getRightView();
                if (rightView5 != null) {
                    rightView5.setVisibility(8);
                }
            }
            SelfFansGroupActivity selfFansGroupActivity2 = (SelfFansGroupActivity) aObjectS173S0100000_36.l0;
            selfFansGroupActivity2.getClass();
            IMLog.i("SelfFansGroupEducationFragment", "showSelfFansGroupListFragment");
            if (selfFansGroupActivity2.getSupportFragmentManager().findFragmentByTag("SelfFansGroupListFragment") != null) {
                SelfFansGroupViewModel selfFansGroupViewModel2 = selfFansGroupActivity2.f;
                if (selfFansGroupViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    selfFansGroupViewModel2 = null;
                }
                selfFansGroupViewModel2.tl1();
            } else {
                FragmentTransaction fragmentTransactionBeginTransaction2 = selfFansGroupActivity2.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.replace(R.id.jis, new SelfFansGroupListFragment(), "SelfFansGroupListFragment");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
        }
        SelfFansGroupActivity selfFansGroupActivity3 = (SelfFansGroupActivity) aObjectS173S0100000_36.l0;
        if (!selfFansGroupActivity3.k && (rightView = selfFansGroupActivity3.a4().getRightView()) != null && rightView.getVisibility() == 0) {
            selfFansGroupActivity3.k = true;
            SelfFansGroupViewModel selfFansGroupViewModel3 = selfFansGroupActivity3.f;
            if (selfFansGroupViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                selfFansGroupViewModel = selfFansGroupViewModel3;
            }
            selfFansGroupViewModel.getClass();
            String str = C1848800y6N.LIZ;
            C1848800y6N.LJJIL(selfFansGroupViewModel.F, selfFansGroupViewModel.hl1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018f A[PHI: r9
      0x018f: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String) binds: [B:98:0x0171, B:100:0x0175] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[PHI: r1
      0x004a: PHI (r1v17 java.lang.String) = (r1v14 java.lang.String), (r1v18 java.lang.String) binds: [B:19:0x0048, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5 A[PHI: r1
      0x00c5: PHI (r1v15 java.lang.String) = (r1v14 java.lang.String), (r1v17 java.lang.String) binds: [B:19:0x0048, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173 A[PHI: r9
      0x0173: PHI (r9v6 java.lang.String) = (r9v3 java.lang.String), (r9v7 java.lang.String) binds: [B:98:0x0171, B:96:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$79(Y.AObjectS173S0100000_36 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS173S0100000_36.onChanged$79(Y.AObjectS173S0100000_36, java.lang.Object):void");
    }
}
