package Y;

import X.AbstractC19412610qP;
import X.AbstractC194967119m;
import X.AnonymousClass0958;
import X.AnonymousClass1156;
import X.AnonymousClass1164;
import X.C0XNL;
import X.C0XZM;
import X.C10GD;
import X.C10GE;
import X.C10GF;
import X.C10H8;
import X.C10HT;
import X.C10JR;
import X.C10KT;
import X.C10LS;
import X.C10UV;
import X.C10W6;
import X.C10Z3;
import X.C10ZJ;
import X.C10ZT;
import X.C10ZV;
import X.C1328330kYu;
import X.C1352590lC2;
import X.C15LY;
import X.C16YH;
import X.C1865600yXT;
import X.C1866710yZG;
import X.C192374107t;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19258310Fu;
import X.C19264810Ih;
import X.C19273010Ll;
import X.C19273510Lq;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C19308210Yz;
import X.C19308510Zc;
import X.C19308810Zf;
import X.C19310810Zz;
import X.C19317810b7;
import X.C19344310fO;
import X.C19348710g6;
import X.C19377810kn;
import X.C19405810pJ;
import X.C19453610x1;
import X.C19460210y5;
import X.C19460310y6;
import X.C19460910yC;
import X.C19461010yD;
import X.C19464110yi;
import X.C19512111Fk;
import X.C20701015sj;
import X.C2199171AvQ;
import X.C2329561G0p;
import X.C439301ga;
import X.C928750aAQ;
import X.InterfaceC1256904pA;
import X.InterfaceC1863300yTl;
import X.InterfaceC19299710Vs;
import X.InterfaceC19460610y9;
import X.InterfaceC2270331Dmu;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.feed.card.presenter.VideoBigCardInteractivePresenter;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningMidVideoCardHolder;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder;
import com.bytedance.ies.ugc.aweme.learning.utils.PageJumper;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.apibean.DiversionSongInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.profile.IMusicProfileExportService;
import com.ss.android.ugc.aweme.dsp.profile.MusicProfileExportService;
import com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.recommenduser.single.SingleRecUserPagerView;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RemoveScene;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.following.experiment.FollowingLiveDrawExperiment;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter;
import com.ss.android.ugc.aweme.following.ui.moreOptionV2.MoreOptionDialogV2;
import com.ss.android.ugc.aweme.friends.recommendlist.viewholder.RawSearchUserListItemViewHolder;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.location.permission.guide.FloatGuideInSettingActivity;
import com.ss.android.ugc.aweme.location.permission.guide.GuideAnimUtil;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.GameInfo;
import com.ss.android.ugc.aweme.mix.MixReviewFailDialog;
import com.ss.android.ugc.aweme.mix.experiment.CompilationCreationTipExperiment;
import com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManagerV2;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEventV2;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesServiceV3;
import com.ss.android.ugc.aweme.profile.panda.utils.CollectBubblePosition;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MixTipManger;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectMergeGuideFragment;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.model.BlackListPresenter;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class ACListenerS75S0100000_38 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$36(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        C10ZV.LJJIIZI((C10ZV) aCListenerS75S0100000_38.l0, view);
    }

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
        }
    }

    public static final void onClick$11(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C10HT) aCListenerS75S0100000_38.l0).tryRefreshList();
    }

    public static final void onClick$12(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C10HT) aCListenerS75S0100000_38.l0).tryRefreshList();
    }

    public static final void onClick$16(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C19405810pJ) aCListenerS75S0100000_38.l0).m2();
    }

    public static final void onClick$30(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((ProfileCoverPreviewActivity) aCListenerS75S0100000_38.l0).onViewClicked(view);
    }

    public static final void onClick$32(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((ProfileCoverPreviewActivity) aCListenerS75S0100000_38.l0).onBackPressed();
    }

    public static final void onClick$33(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C10ZV) aCListenerS75S0100000_38.l0).LJIIJJI(view);
    }

    public static final void onClick$34(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C10ZV) aCListenerS75S0100000_38.l0).LJJJJLL(view);
    }

    public static final void onClick$35(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C10ZV) aCListenerS75S0100000_38.l0).LJJIJIIJIL(view);
    }

    public ACListenerS75S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$4(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C19317810b7) aCListenerS75S0100000_38.l0).j2("click_head");
    }

    public static final void onClick$5(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C19317810b7) aCListenerS75S0100000_38.l0).j2("click_name");
    }

    public static final void onClick$6(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ((C19317810b7) aCListenerS75S0100000_38.l0).j2("click_card");
    }

    public static final void onClick$0(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$0(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$1(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$1(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$10(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$7(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$13(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$8(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$14(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$9(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$15(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$10(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$17(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$11(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$18(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$12(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$19(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$13(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$2(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$2(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$20(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$14(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$21(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$15(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$22(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$16(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$24(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$17(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$25(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$18(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$26(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$19(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$27(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$20(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$28(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$21(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$29(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        EnterpriseTransformLayout enterpriseTransformLayout = (EnterpriseTransformLayout) aCListenerS75S0100000_38.l0;
        ViewGroup viewGroup = enterpriseTransformLayout.f11890m;
        if (viewGroup != null && viewGroup.getChildCount() > 0) {
            enterpriseTransformLayout.f11890m.setVisibility(0);
        }
        enterpriseTransformLayout.n.setVisibility(8);
    }

    public static final void onClick$3(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$3(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$39(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        BlackListActivity blackListActivity = (BlackListActivity) aCListenerS75S0100000_38.l0;
        blackListActivity.b.showLoading();
        BlackListPresenter blackListPresenter = blackListActivity.h;
        if (blackListPresenter != null) {
            blackListPresenter.sendRequest(1);
        }
    }

    public static final void onClick$40(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$22(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$7(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$4(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$8(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$5(aCListenerS75S0100000_38, view);
        }
    }

    public static final void onClick$9(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS75S0100000_38, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS75S0100000_38.class.getName());
            LIZ$6(aCListenerS75S0100000_38, view);
        }
    }

    public static void LIZ$1(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        aCListenerS75S0100000_38.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C19258310Fu c19258310Fu = new C19258310Fu(LearningScene.ID.LEARNING);
            c19258310Fu.LJFF = "big_card";
            LearningScene learningSceneLIZ = c19258310Fu.LIZ();
            LearningMidVideoCardHolder learningMidVideoCardHolder = (LearningMidVideoCardHolder) aCListenerS75S0100000_38.l0;
            PageJumper.LIZ(learningMidVideoCardHolder.b, learningSceneLIZ, learningMidVideoCardHolder.c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.LearningMidVideoCardHolder$bindEnterProfile$jumper$1", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_LearningMidVideoCardHolder$bindEnterProfile$jumper$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        aCListenerS75S0100000_38.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            LearningScene learningSceneLIZ = new C19258310Fu(LearningScene.ID.LEARNING).LIZ();
            LearningBaseNormalCardHolder learningBaseNormalCardHolder = (LearningBaseNormalCardHolder) aCListenerS75S0100000_38.l0;
            PageJumper.LIZ(learningBaseNormalCardHolder.b, learningSceneLIZ, learningBaseNormalCardHolder.c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.vie.ba.LearningBaseNormalCardHolder$setActionListeners$jumper$1", "com_bytedance_ies_ugc_aweme_learning_feed_card_viewholder_base_LearningBaseNormalCardHolder$setActionListeners$jumper$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName = null;
        ((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0).getCallback().invoke((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0, 0, null);
        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseFavoritesFolderDialog$configBottomSheetBehavior$1$1", "com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog$configBottomSheetBehavior$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName = null;
        ((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0).getCallback().invoke((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0, 1, null);
        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_new_folder");
        C10H8.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseFavoritesFolderDialog$onCreate$7", "com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog$onCreate$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName = null;
        ((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0).getCallback().invoke((ChooseFavoritesFolderDialog) aCListenerS75S0100000_38.l0, 0, null);
        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseFavoritesFolderDialog$onCreate$9", "com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialog$onCreate$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2 = (ChooseFavoritesFolderDialogV2) aCListenerS75S0100000_38.l0;
        String simpleName = null;
        chooseFavoritesFolderDialogV2.callback.invoke(chooseFavoritesFolderDialogV2, 0, null);
        C10H8.LJI(null, null, C19252910Ds.LIZ().LJIJI, "click_blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ChooseFavoritesFolderDialogV2$configBottomSheetBehavior$1$1", "com_ss_android_ugc_aweme_favorites_folder_ui_ChooseFavoritesFolderDialogV2$configBottomSheetBehavior$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$31(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aCListenerS75S0100000_38.l0;
        headerDetailActivity.getClass();
        User curUser = AccountProxyService.userService().getCurUser();
        String strLJFF = C10W6.LJFF(curUser);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(headerDetailActivity, "aweme://qrcodev2");
        C20701015sj c20701015sj = new C20701015sj();
        c20701015sj.LIZIZ(C10W6.LJII(curUser), "personal_homepage");
        c20701015sj.LIZ(strLJFF, C10W6.LJI(curUser), C192374107t.LIZJ(curUser));
        smartRouteBuildRoute.withParam("extra_params", c20701015sj.LIZ);
        smartRouteBuildRoute.withParam("extra_show_new_style", true);
        smartRouteBuildRoute.open();
    }

    public static final void onClick$37(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        boolean z;
        C10ZV c10zv = (C10ZV) aCListenerS75S0100000_38.l0;
        c10zv.getClass();
        if (System.currentTimeMillis() - c10zv.v1 >= 500 && !c10zv.M && c10zv.C != null) {
            c10zv.v1 = System.currentTimeMillis();
            if (c10zv.K == 2) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            if (z2) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("spread_follow_card", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "onProfileBtnClick", "(Landroid/view/View;)V", "0");
            } else {
                String str = C10ZT.LIZ;
                C10ZT.LJI(c10zv.C);
            }
            c10zv.LJJIJLIJ(4, c10zv.C, z2);
            if (c10zv.c.LIZ()) {
                int i = C10ZJ.LIZ;
                if (i == 1) {
                    C10ZJ.LIZIZ = false;
                    return;
                }
                if (i == -1 && !z2) {
                    C10ZJ.LIZ = 0;
                }
                if (C10ZJ.LIZ != 0 || !z2) {
                    return;
                }
                C10ZJ.LIZ = 1;
                C10ZJ.LIZIZ = false;
            }
        }
    }

    public static void LIZ$0(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        aCListenerS75S0100000_38.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            PageJumper.LIZ(((VideoBigCardInteractivePresenter) aCListenerS75S0100000_38.l0).getQContext().context(), new C19258310Fu(LearningScene.ID.LEARNING).LIZ(), ((VideoBigCardInteractivePresenter) aCListenerS75S0100000_38.l0).getAweme());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.car.pre.VideoBigCardInteractivePresenter$bindEnterProfile$jumper$1", "com_bytedance_ies_ugc_aweme_learning_feed_card_presenter_VideoBigCardInteractivePresenter$bindEnterProfile$jumper$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        FollowerSearchAdapter.ViewHolder viewHolder = (FollowerSearchAdapter.ViewHolder) aCListenerS75S0100000_38.l0;
        InterfaceC19299710Vs interfaceC19299710Vs = (InterfaceC19299710Vs) viewHolder.q.C.getValue();
        User user = viewHolder.n;
        if (user != null) {
            Keva keva = C1352590lC2.LIZ;
            String strLIZ = C1352590lC2.LIZ(user.getUid());
            if (strLIZ != null) {
                user.userNotShow = C1352590lC2.LIZ.getInt(strLIZ, 0);
            }
            interfaceC19299710Vs.setUser(user);
        }
        interfaceC19299710Vs.setEnterMethod("click_fans_search_more");
        ImageView imageView = viewHolder.i;
        if (imageView != null) {
            new MoreOptionDialogV2().tryShow(viewHolder.q.x, imageView);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.ada.FollowerSearchAdapter$ViewHolder$updateMoreButton$1$1", "com_ss_android_ugc_aweme_following_ui_adapter_FollowerSearchAdapter$ViewHolder$updateMoreButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        String str;
        ((FloatGuideInSettingActivity) aCListenerS75S0100000_38.l0).finish();
        FloatGuideInSettingActivity floatGuideInSettingActivity = (FloatGuideInSettingActivity) aCListenerS75S0100000_38.l0;
        String str2 = floatGuideInSettingActivity.a;
        if (str2 != null) {
            if (GuideAnimUtil.AnimType.SERVICE == floatGuideInSettingActivity.b) {
                str = "location_inapp_serve_sys_guidance_click";
            } else {
                str = "location_inapp_permission_sys_guidance_click";
            }
            C15LY.LIZIZ(str, str2, new ALambdaS89S1000000_38("close", 8));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.gu.FloatGuideInSettingActivity$initListeners$1", "com_ss_android_ugc_aweme_location_permission_guide_FloatGuideInSettingActivity$initListeners$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$21(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        final PandaCardEntriesServiceV3 pandaCardEntriesServiceV3;
        final IProfileCardEntryView iProfileCardEntryViewLJJZZIII;
        long j;
        int iAbs;
        C10UV c10uv;
        ((CollectMergeGuideFragment) aCListenerS75S0100000_38.l0).IV();
        CollectMergeGuideFragment collectMergeGuideFragment = (CollectMergeGuideFragment) aCListenerS75S0100000_38.l0;
        collectMergeGuideFragment.getClass();
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(collectMergeGuideFragment);
        String simpleName = null;
        if (c19290810ShLIZIZ != null && (pandaCardEntriesServiceV3 = (PandaCardEntriesServiceV3) c19290810ShLIZIZ.LIZIZ(PandaCardEntriesServiceV3.class)) != null && (iProfileCardEntryViewLJJZZIII = pandaCardEntriesServiceV3.LJJZZIII()) != 0 && (iProfileCardEntryViewLJJZZIII instanceof AbstractC19412610qP)) {
            Rect rect = new Rect();
            ((View) iProfileCardEntryViewLJJZZIII).getGlobalVisibleRect(rect);
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int i = rect.bottom;
            if (i < iRoundToInt) {
                if (i > 0) {
                    iAbs = iRoundToInt - Math.abs(i);
                } else {
                    iAbs = iRoundToInt + Math.abs(i);
                }
                ProfileTabManager profileTabManagerLJIILJJIL = pandaCardEntriesServiceV3.LJJIZ().LJIILJJIL();
                if (profileTabManagerLJIILJJIL != null && (c10uv = profileTabManagerLJIILJJIL.LJIIL) != null) {
                    c10uv.smoothScrollBy(0, -iAbs);
                }
                j = 200;
            } else {
                j = 0;
            }
            View view2 = pandaCardEntriesServiceV3.e;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.10PO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ProfileCardEntryServiceManger.CardType cardType;
                        PandaCardEntriesServiceV3 pandaCardEntriesServiceV32 = pandaCardEntriesServiceV3;
                        pandaCardEntriesServiceV32.getClass();
                        ProfileCardEntryServiceManger.CardType cardType2 = ProfileCardEntryServiceManger.CardType.COLLECT;
                        int type = cardType2.getType();
                        CardEntryManagerV2 cardEntryManagerV2 = pandaCardEntriesServiceV32.j;
                        if (cardEntryManagerV2 != null && cardEntryManagerV2.LJ(type) != null) {
                            cardType = cardType2;
                        } else {
                            cardType = ProfileCardEntryServiceManger.CardType.MORE_CARD_ENTRY;
                        }
                        if (cardType == cardType2) {
                            C10PI c10pi = C10PI.LIZ;
                            IProfileCardEntryView iProfileCardEntryView = iProfileCardEntryViewLJJZZIII;
                            CollectBubblePosition collectBubblePosition = CollectBubblePosition.PROFILE_COLLECT;
                            c10pi.getClass();
                            C10PI.LIZLLL(iProfileCardEntryView, collectBubblePosition);
                            return;
                        }
                        C10PI c10pi2 = C10PI.LIZ;
                        IProfileCardEntryView iProfileCardEntryView2 = iProfileCardEntryViewLJJZZIII;
                        CollectBubblePosition collectBubblePosition2 = CollectBubblePosition.PROFILE_MORE;
                        c10pi2.getClass();
                        C10PI.LIZLLL(iProfileCardEntryView2, collectBubblePosition2);
                    }
                }, j);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ui.CollectMergeGuideFragment$onViewCreated$guideView$1", "com_ss_android_ugc_aweme_profile_tab_ui_CollectMergeGuideFragment$onViewCreated$guideView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        if (((AnchorPublishStruct) aCListenerS75S0100000_38.l0).getType() == AnchorBusinessType.GAME.getTYPE()) {
            GameInfo gameInfo = (GameInfo) GsonUtil.fromJson(((AnchorPublishStruct) aCListenerS75S0100000_38.l0).LIZLLL(), GameInfo.class);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("params_for_special", "game_platform");
            eventMapBuilderNewBuilder.appendParam("target_app_id", "2210");
            eventMapBuilderNewBuilder.appendParam("game_name", ((AnchorPublishStruct) aCListenerS75S0100000_38.l0).getTitle());
            eventMapBuilderNewBuilder.appendParam("game_id", gameInfo.getId());
            eventMapBuilderNewBuilder.appendParam("position", "auto_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gc_label_game_add", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder", "com.ss.android.ugc.aweme.commercialize.anchor.adapter.SimpleAnchorViewHolder$bind$1", "com_ss_android_ugc_aweme_commercialize_anchor_adapter_SimpleAnchorViewHolder$bind$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        int type = ((AnchorPublishStruct) aCListenerS75S0100000_38.l0).getType();
        String strLIZLLL = ((AnchorPublishStruct) aCListenerS75S0100000_38.l0).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strDecode = URLDecoder.decode(strLIZLLL);
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", type, strDecode, ((AnchorPublishStruct) aCListenerS75S0100000_38.l0).getTitle(), "", 2, "", null, null)));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.ada.SimpleAnchorViewHolder$bind$1", "com_ss_android_ugc_aweme_commercialize_anchor_adapter_SimpleAnchorViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        FavoritesListSubFragment favoritesListSubFragment = (FavoritesListSubFragment) aCListenerS75S0100000_38.l0;
        favoritesListSubFragment.getClass();
        C10GE c10ge = C19253310Dw.LIZ;
        C10GE c10geLIZ = C10GF.LIZ();
        c10geLIZ.LIZIZ = "favorite_page";
        c10geLIZ.LIZJ = "favorite_page";
        c10geLIZ.LJIILIIL = true;
        c10geLIZ.LIZ(CollectionsKt__CollectionsKt.emptyList());
        C10GD c10gd = C10GD.LJFF;
        FavoritesExternalKt.LIZ(c10gd, new ALambdaS563S0200000_38(favoritesListSubFragment, c10geLIZ, 21), new ALambdaS843S0100000_12(favoritesListSubFragment, 88), null, null);
        Intrinsics.checkNotNullParameter(c10gd, "<set-?>");
        c10geLIZ.LIZ = c10gd;
        C19253310Dw.LIZ = c10geLIZ;
        c10geLIZ.LIZ.LJ();
        C10H8.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.FavoritesListSubFragment$initClickListener$1", "com_ss_android_ugc_aweme_favorites_ui_FavoritesListSubFragment$initClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        User userLIZIZ;
        C439301ga value = ((SingleRecUserPagerView) aCListenerS75S0100000_38.l0).getSingleViewModel().c.getValue();
        if (value != null && (userLIZIZ = value.LIZIZ()) != null) {
            SingleRecUserPagerView singleRecUserPagerView = (SingleRecUserPagerView) aCListenerS75S0100000_38.l0;
            String str = singleRecUserPagerView.f10074m;
            int i = singleRecUserPagerView.n;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
            eventMapBuilderNewBuilder.appendParam("previous_page", "");
            eventMapBuilderNewBuilder.appendParam("rec_uid", userLIZIZ.getUid());
            eventMapBuilderNewBuilder.appendParam("impr_order", i);
            eventMapBuilderNewBuilder.appendParam("req_id", userLIZIZ.getRequestId());
            eventMapBuilderNewBuilder.appendParam("rec_reason", str);
            eventMapBuilderNewBuilder.appendParam("rec_user_fans_num", String.valueOf(userLIZIZ.getFollowerCount()));
            eventMapBuilderNewBuilder.appendParam("module_name", "single_image");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_user_next", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "mobCardNext", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;I)V", "0");
        }
        ((SingleRecUserPagerView) aCListenerS75S0100000_38.l0).LJIIIIZZ(RemoveScene.SWAP_TO_NEXT);
        ((SingleRecUserPagerView) aCListenerS75S0100000_38.l0).getSingleViewModel().getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec18.sin.SingleRecUserPagerView$initCardsView$3", "com_ss_android_ugc_aweme_feed_recommenduser_single_SingleRecUserPagerView$initCardsView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$23(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String str;
        String uid;
        FansShakeStateManager fansShakeStateManager = ((FansShakeView) aCListenerS75S0100000_38.l0).k;
        fansShakeStateManager.getClass();
        if (C1328330kYu.LIZIZ.LJ()) {
            DmtToast.makeNegativeToast(fansShakeStateManager.LJI, "用户未登录").show();
            return;
        }
        AbstractC194967119m abstractC194967119m = fansShakeStateManager.LJIIIZ;
        if (abstractC194967119m == null) {
            return;
        }
        abstractC194967119m.LIZ();
        String curUserId = AccountProxyService.userService().getCurUserId();
        boolean zEquals = TextUtils.equals(curUserId, fansShakeStateManager.LJII.getUid());
        if (ProfileUrgeLiveExperiment.LIZ() && zEquals) {
            fansShakeStateManager.LIZJ(Boolean.TRUE, "update_urge_click");
            return;
        }
        ProfileMobEventV2.Name name = ProfileMobEventV2.Name.update_urge_click;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (TextUtils.equals(curUserId, fansShakeStateManager.LJII.getUid())) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("author_id", fansShakeStateManager.LJII.getUid());
        eventMapBuilderNewBuilder.appendParam("button_status", fansShakeStateManager.LIZ());
        eventMapBuilderNewBuilder.appendParam("is_self", zEquals ? 1 : 0);
        Object objValueOf = "";
        if (zEquals) {
            uid = "";
        } else {
            uid = fansShakeStateManager.LJII.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (!zEquals) {
            objValueOf = Integer.valueOf(fansShakeStateManager.LJII.getFollowStatus());
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
        ProfileMobEventV2.LIZJ(name, eventMapBuilderNewBuilder.builder(), fansShakeStateManager.LJFF.LIZIZ(), fansShakeStateManager.LJ);
    }

    public static void LIZ$10(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        Long l;
        C19273510Lq c19273510Lq;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l2;
        C10KT c10kt = ((C19264810Ih) aCListenerS75S0100000_38.l0).d;
        String simpleName = null;
        if (c10kt != null) {
            C10LS c10ls = new C10LS();
            C19264810Ih c19264810Ih = (C19264810Ih) aCListenerS75S0100000_38.l0;
            c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
            AwemeListPanelParams awemeListPanelParams = c19264810Ih.c;
            if (awemeListPanelParams != null) {
                l2 = awemeListPanelParams.LIZJ;
            } else {
                l2 = null;
            }
            c10ls.LJIIJJI = l2;
            c10kt.LIZIZ(c10ls);
        }
        InterfaceC1256904pA interfaceC1256904pA = ((C19264810Ih) aCListenerS75S0100000_38.l0).e;
        if (interfaceC1256904pA != null) {
            interfaceC1256904pA.onClickClose();
        }
        AwemeListPanelParams awemeListPanelParams2 = ((C19264810Ih) aCListenerS75S0100000_38.l0).c;
        if (awemeListPanelParams2 != null) {
            l = awemeListPanelParams2.LIZJ;
        } else {
            l = null;
        }
        String strValueOf = String.valueOf(l);
        AwemeListPanelParams awemeListPanelParams3 = ((C19264810Ih) aCListenerS75S0100000_38.l0).c;
        if (awemeListPanelParams3 != null) {
            c19273510Lq = awemeListPanelParams3.LJ;
        } else {
            c19273510Lq = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("room_id", strValueOf);
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str);
        if (c19273510Lq != null) {
            str2 = c19273510Lq.LJFF;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str2);
        if (c19273510Lq != null) {
            str3 = c19273510Lq.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(str3));
        if (c19273510Lq != null) {
            str4 = c19273510Lq.LIZJ;
        } else {
            str4 = null;
        }
        if (Intrinsics.areEqual(C19273010Ll.LIZIZ(str4), "guest")) {
            if (c19273510Lq != null) {
                str5 = c19273510Lq.LJI;
            } else {
                str5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str5);
            if (c19273510Lq != null) {
                str6 = c19273510Lq.LJII;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str6);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_oneself_recommend_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobClickShareFeedRecommend", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feedliveshare/api/model/FlsReportParam;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.fra.FlsAwemeListRecommendFragment$init$2", "com_ss_android_ugc_aweme_feedliveshare_screen_fragment_FlsAwemeListRecommendFragment$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        final User user;
        Map<String, String> map;
        String str;
        String str2;
        Long lValueOf;
        Pair<Boolean, String> pair;
        C19460910yC c19460910yCLIZ;
        User user2;
        final List<Long> listInvoke;
        String str3;
        String str4;
        Object obj;
        LogPbBean logPbBean;
        String str5;
        Map<String, ? extends Object> map2;
        C19464110yi c19464110yi;
        Function0<? extends List<Long>> function0;
        final AvatarCellBlock avatarCellBlock = (AvatarCellBlock) aCListenerS75S0100000_38.l0;
        T t2 = avatarCellBlock.LJII;
        String simpleName = null;
        if (t2 != 0 && (user = t2.LIZ) != null) {
            if (avatarCellBlock.LJIIJ(user)) {
                if (FollowingLiveDrawExperiment.LIZIZ && (c19464110yi = (C19464110yi) avatarCellBlock.LIZIZ) != null && (function0 = c19464110yi.LJ) != null) {
                    listInvoke = function0.invoke();
                } else {
                    listInvoke = null;
                }
                final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                InterfaceC19460610y9 interfaceC19460610y9 = avatarCellBlock.LIZJ;
                if (interfaceC19460610y9 != null) {
                    interfaceC19460610y9.LIZ();
                }
                if (iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
                    avatarCellBlock.LJII(user, listInvoke);
                } else {
                    final LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user);
                    C19460210y5 c19460210y5 = avatarCellBlock.LJFF;
                    if (c19460210y5 != null) {
                        str3 = c19460210y5.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    liveLogParamLJI.LIZ = str3;
                    if (c19460210y5 != null) {
                        str4 = c19460210y5.LIZ;
                    } else {
                        str4 = null;
                    }
                    liveLogParamLJI.LIZIZ = str4;
                    if (!JxLiteLiveExp.LIZ() && !LivePluginInstallOpt.LIZ()) {
                        iLiveOuterServiceLLLLLLIL.LLIILZL();
                        C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.10yf
                            @Override // X.InterfaceC2270331Dmu
                            public final void onSuccess() {
                                avatarCellBlock.LJII(user, listInvoke);
                            }

                            @Override // X.InterfaceC2270331Dmu
                            public final void onFail(int i) {
                                liveLogParamLJI.LIZ(Integer.valueOf(i), "error_code");
                                iLiveOuterServiceLLLLLLIL.LLIIIJ();
                                C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamLJI);
                            }
                        }, null);
                    } else {
                        T t3 = avatarCellBlock.LJII;
                        if (t3 != 0 && (map2 = t3.LIZJ) != null) {
                            obj = map2.get("logPb");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof LogPbBean) {
                            logPbBean = (LogPbBean) obj;
                        } else {
                            logPbBean = null;
                        }
                        Context context = avatarCellBlock.LIZ.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C19460210y5 c19460210y52 = avatarCellBlock.LJFF;
                        if (c19460210y52 != null) {
                            str5 = c19460210y52.LIZ;
                        } else {
                            str5 = null;
                        }
                        C928750aAQ.LJI(context, user, logPbBean, str5, listInvoke);
                    }
                }
            } else {
                C19464110yi c19464110yi2 = (C19464110yi) avatarCellBlock.LIZIZ;
                if (c19464110yi2 != null) {
                    map = c19464110yi2.LIZLLL;
                } else {
                    map = null;
                }
                avatarCellBlock.LJIIIIZZ(user, "click_head", map);
            }
            C19460210y5 c19460210y53 = avatarCellBlock.LJFF;
            if (c19460210y53 != null) {
                str = c19460210y53.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "following")) {
                T t4 = avatarCellBlock.LJII;
                if (t4 != 0) {
                    Map<Integer, String> map3 = C19460310y6.LIZ;
                    User user3 = t4.LIZ;
                    C19460210y5 c19460210y54 = avatarCellBlock.LJFF;
                    if (c19460210y54 != null) {
                        str2 = c19460210y54.LIZ;
                    } else {
                        str2 = null;
                    }
                    Integer numValueOf = Integer.valueOf(t4.LIZIZ + 1);
                    T t5 = avatarCellBlock.LJII;
                    if (t5 != 0 && (user2 = t5.LIZ) != null && avatarCellBlock.LJIIJ(user2)) {
                        lValueOf = Long.valueOf(user2.roomId);
                    } else {
                        lValueOf = null;
                    }
                    C19461010yD c19461010yD = avatarCellBlock.LJ;
                    if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
                        pair = c19460910yCLIZ.LJ;
                    } else {
                        pair = null;
                    }
                    C19460310y6.LJIJ(user3, str2, numValueOf, lValueOf, "avatar", pair);
                }
                Map<Integer, String> map4 = C19460310y6.LIZ;
                C19460310y6.LJJI("click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.AvatarCellBlock$1$1", "com_ss_android_ugc_aweme_following_refactor_blocks_AvatarCellBlock$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) throws JSONException {
        User user;
        Boolean boolValueOf;
        String string;
        String str;
        Context context;
        boolean zIsRedPhoneNumber;
        RawSearchUserListItemViewHolder rawSearchUserListItemViewHolder = (RawSearchUserListItemViewHolder) aCListenerS75S0100000_38.l0;
        SearchUser searchUser = rawSearchUserListItemViewHolder.k;
        String simpleName = null;
        if (searchUser != null && (user = searchUser.getUser()) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Boolean bool = Boolean.TRUE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c0388.d5006", bool);
            btmItemBuilder.withView(rawSearchUserListItemViewHolder.itemView);
            btmSDK.createBtmId(btmItemBuilder.build());
            if (user.isLive()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", rawSearchUserListItemViewHolder.h2().f);
                jSONObject.put("search_result_id", user.getUid());
                Bundle bundle = new Bundle();
                bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C19453610x1 c19453610x1 = C19453610x1.LIZIZ;
                Context context2 = rawSearchUserListItemViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                c19453610x1.watchFromSearch(context2, user, rawSearchUserListItemViewHolder.h2().Zk1().LIZJ, bundle);
            } else {
                if (AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberEnable()) {
                    SearchUser searchUser2 = rawSearchUserListItemViewHolder.k;
                    if (searchUser2 != null) {
                        zIsRedPhoneNumber = searchUser2.isRedPhoneNumber();
                    } else {
                        zIsRedPhoneNumber = false;
                    }
                    boolValueOf = Boolean.valueOf(zIsRedPhoneNumber);
                } else {
                    boolValueOf = null;
                }
                if (!Intrinsics.areEqual(boolValueOf, bool)) {
                    string = "";
                } else {
                    TextView textView = rawSearchUserListItemViewHolder.f;
                    if (textView != null && (context = textView.getContext()) != null) {
                        string = context.getString(R.string.__res_0x7f1133e0);
                    } else {
                        string = null;
                    }
                }
                C19453610x1 c19453610x12 = C19453610x1.LIZIZ;
                int adapterPosition = rawSearchUserListItemViewHolder.getAdapterPosition();
                String str2 = rawSearchUserListItemViewHolder.h2().Zk1().LIZ;
                String requestId = user.getRequestId();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                String mKeyword = rawSearchUserListItemViewHolder.h2().Zk1().LIZ;
                Intrinsics.checkNotNullParameter(mKeyword, "mKeyword");
                if (TextUtils.isEmpty(mKeyword)) {
                    str = "click_search_recommend";
                } else {
                    str = "click_search_result";
                }
                c19453610x12.sendEnterPersonalDetailForAddFriend(adapterPosition, str2, 0, requestId, uid, str, rawSearchUserListItemViewHolder.h2().f, boolValueOf);
                Context context3 = rawSearchUserListItemViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                c19453610x12.launchProfileActivity(context3, user, "search_result", "", "main_head", 2, boolValueOf, string);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.recommendlist.vie.RawSearchUserListItemViewHolder$initListener$1", "com_ss_android_ugc_aweme_friends_recommendlist_viewholder_RawSearchUserListItemViewHolder$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        String strLIZ6;
        String strLIZ7;
        aCListenerS75S0100000_38.getClass();
        String simpleName = null;
        if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
            String strLIZJ = C10Z3.LIZ().LIZJ();
            if (strLIZJ != null && strLIZJ.length() > 0 && (strLIZ3 = AnonymousClass0958.LIZ(strLIZJ, "mix_id", ((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getMixId())) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "user_id", ((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getUid())) != null && (strLIZ5 = AnonymousClass0958.LIZ(strLIZ4, "mix_creation_enable", String.valueOf(CompilationCreationTipExperiment.LIZ().LIZ()))) != null && (strLIZ6 = AnonymousClass0958.LIZ(strLIZ5, "hybrid_sdk_version", "bullet")) != null && (strLIZ7 = AnonymousClass0958.LIZ(strLIZ6, "block_back_press", ProfileManager.VERSION)) != null) {
                SmartRouter.buildRoute(((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getContext(), strLIZ7).open();
            }
        } else {
            String strLIZIZ = C10Z3.LIZ().LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLIZIZ, "mix_id", ((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getMixId())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "user_id", ((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getUid())) != null) {
                SmartRouter.buildRoute(((MixReviewFailDialog) aCListenerS75S0100000_38.l0).getContext(), strLIZ2).open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ8 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ8);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.MixReviewFailDialog$onCreate$2", "com_ss_android_ugc_aweme_mix_MixReviewFailDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        Context activity;
        Fragment fragment;
        String str;
        C10JR c10jr = (C10JR) aCListenerS75S0100000_38.l0;
        Object outerLifecycleOwner = c10jr.LIZ.getOuterLifecycleOwner();
        String simpleName = null;
        if (!(outerLifecycleOwner instanceof Activity) || (activity = (Context) outerLifecycleOwner) == null) {
            LifecycleOwner outerLifecycleOwner2 = c10jr.LIZ.getOuterLifecycleOwner();
            if ((outerLifecycleOwner2 instanceof Fragment) && (fragment = (Fragment) outerLifecycleOwner2) != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
        }
        if (activity != null) {
            Uri.Builder builderBuildUpon = Uri.parse(C19512111Fk.LIZIZ.getPcGuideSchema()).buildUpon();
            if (IPadUIService.LIZ.getInstance().LJIILJJIL()) {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "center");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height", "560");
                if (UIUtils.getScreenWidth(activity) >= 960) {
                    str = "500";
                } else {
                    str = "420";
                }
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "width", str);
            } else {
                Intrinsics.checkNotNull(builderBuildUpon);
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "gravity", "bottom");
                HunterUtilsKt.addQueryParameter(builderBuildUpon, "height_percent", "65");
            }
            HunterUtilsKt.addQueryParameter(builderBuildUpon, Scene.SCENE_SERVICE, "post");
            SmartRouter.buildRoute(activity, builderBuildUpon.build().toString()).open();
        }
        ((C10JR) aCListenerS75S0100000_38.l0).getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "post");
        eventMapBuilderNewBuilder.appendParam("enter_method", "permission_setting");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("manage_on_pc_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.permissionpanel.module.FooterModule", "com.ss.android.ugc.aweme.privacy.permissionpanel.module.FooterModule", "mobGuideClick", "()V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.permissionpanel.mod.FooterModule$onViewCreated$1", "com_ss_android_ugc_aweme_privacy_permissionpanel_module_FooterModule$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS75S0100000_38 r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS75S0100000_38.LIZ$17(Y.ACListenerS75S0100000_38, android.view.View):void");
    }

    public static void LIZ$20(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        int i;
        String strLIZLLL;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        String strLIZ6;
        String strLIZ7;
        aCListenerS75S0100000_38.getClass();
        try {
            if (C19308210Yz.LIZ(CompilationCreationTipExperiment.LIZ())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vmy);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                        Keva kevaLIZ = MixTipManger.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("manage_mix_tip_click_frequency_of");
                        String strLIZIZ = MixTipManger.LIZIZ();
                        String str = "";
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        sb.append(strLIZIZ);
                        int i2 = kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
                        Keva kevaLIZ2 = MixTipManger.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("manage_mix_tip_click_frequency_of");
                        String strLIZIZ2 = MixTipManger.LIZIZ();
                        if (strLIZIZ2 == null) {
                            strLIZIZ2 = "";
                        }
                        sb2.append(strLIZIZ2);
                        kevaLIZ2.storeInt(StringBuilderCache.release(sb2), i2 + 1);
                        Keva kevaLIZ3 = MixTipManger.LIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("manage_mix_tip_show_frequency_of");
                        String strLIZIZ3 = MixTipManger.LIZIZ();
                        if (strLIZIZ3 != null) {
                            str = strLIZIZ3;
                        }
                        sb3.append(str);
                        kevaLIZ3.storeInt(StringBuilderCache.release(sb3), 0);
                        i = 1;
                    } else {
                        i = 0;
                    }
                    MixTipManger.LIZIZ = false;
                }
                String simpleName = null;
                if (!NoDoubleClickUtils.isDoubleClick(view) && (strLIZLLL = C10Z3.LIZ().LIZLLL()) != null && strLIZLLL.length() > 0 && (strLIZ = AnonymousClass0958.LIZ(strLIZLLL, "user_id", AccountProxyService.userService().getCurUser().getUid())) != null && (strLIZ2 = AnonymousClass0958.LIZ(strLIZ, "enter_method", "click_manage")) != null && (strLIZ3 = AnonymousClass0958.LIZ(strLIZ2, "enter_from", "compilation_manage_page")) != null && (strLIZ4 = AnonymousClass0958.LIZ(strLIZ3, "is_recommend_compilation_show", String.valueOf(i))) != null && (strLIZ5 = AnonymousClass0958.LIZ(strLIZ4, "mix_creation_enable", String.valueOf(CompilationCreationTipExperiment.LIZ().LIZ()))) != null && (strLIZ6 = AnonymousClass0958.LIZ(strLIZ5, "hybrid_sdk_version", "bullet")) != null && (strLIZ7 = AnonymousClass0958.LIZ(strLIZ6, "block_back_press", ProfileManager.VERSION)) != null) {
                    SmartRouter.buildRoute(((ViewGroup) aCListenerS75S0100000_38.l0).getContext(), strLIZ7).open();
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ8 = v2.LIZ();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(System.currentTimeMillis());
                    sb4.append(",2,");
                    sb4.append(aCListenerS75S0100000_38.toString());
                    sb4.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb4.append(simpleName);
                    sb4.append(',');
                    sb4.append(strLIZ8);
                    C0XNL.LIZJ.LIZ(sb4.toString());
                    return;
                }
                return;
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vl7);
            if (imageView != null) {
                imageView.setVisibility(8);
                MixTipManger.LIZIZ = false;
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ada.mixlist.MediaMixManageViewHolder$1$1", "com_ss_android_ugc_aweme_profile_tab_adapter_mixlist_MediaMixManageViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        i = 0;
        String simpleName2 = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SmartRouter.buildRoute(((ViewGroup) aCListenerS75S0100000_38.l0).getContext(), strLIZ7).open();
        }
    }

    public static void LIZ$3(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        String simpleName;
        aCListenerS75S0100000_38.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            FamiliarFeedMateListProvider familiarFeedMateListProvider = ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).i;
            FamiliarFeedMateListProvider familiarFeedMateListProvider2 = FamiliarFeedMateListProvider.LIZ;
            int i = 0;
            if (!familiarFeedMateListProvider.LJFF(false)) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context context = ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).a;
                DuxToastV2.makeShowSystemToast$default(duxToastV2, context, context.getString(R.string.__res_0x7f1175a3), null, null, 0, false, null, false, 252, null);
            } else {
                ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).d.startLoading();
                MateMultiUserPagerView mateMultiUserPagerView = (MateMultiUserPagerView) aCListenerS75S0100000_38.l0;
                List<? extends User> listLJ = mateMultiUserPagerView.i.LJ(mateMultiUserPagerView.getItemCount());
                ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).LJI(listLJ);
                C19344310fO c19344310fO = ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).p;
                c19344310fO.getClass();
                ArrayList arrayList = (ArrayList) listLJ;
                if (arrayList.isEmpty()) {
                    EventBusWrapper.post(new C19377810kn(1, "", AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1175a3), c19344310fO.y.LJIIIIZZ, c19344310fO.z));
                } else {
                    List<T> list = c19344310fO.mItems;
                    if (list != 0) {
                        int size = list.size();
                        list.clear();
                        c19344310fO.notifyItemRangeRemoved(0, size);
                        list.addAll(listLJ);
                        c19344310fO.notifyItemRangeInserted(0, arrayList.size());
                    }
                }
                ((MateMultiUserPagerView) aCListenerS75S0100000_38.l0).d.endLoading();
                MateMultiUserPagerView mateMultiUserPagerView2 = (MateMultiUserPagerView) aCListenerS75S0100000_38.l0;
                DuxButton duxButton = mateMultiUserPagerView2.d;
                if (duxButton != null) {
                    if (!mateMultiUserPagerView2.i.LJFF(false)) {
                        i = 4;
                    }
                    duxButton.setVisibility(i);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS75S0100000_38.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.mul22.MateMultiUserPagerView$initView$3", "com_ss_android_ugc_aweme_bigcard_mate_multiuser_MateMultiUserPagerView$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$38(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) {
        int count;
        String artistIntro;
        List<DiversionSongInfo> songs;
        String guideContent;
        String str;
        String str2;
        Aweme aweme;
        IMusicProfileExportService iMusicProfileExportServiceLIZIZ;
        String str3;
        String str4;
        C10ZV c10zv = (C10ZV) aCListenerS75S0100000_38.l0;
        User user = c10zv.C;
        if (user != null && user.getOriginalMusician() != null && c10zv.C.getOriginalMusician().getLunaDiversion() != null && !TextUtils.isEmpty(c10zv.C.getOriginalMusician().getLunaDiversion().getArtistId()) && c10zv.LJIILIIL() != null) {
            LunaDiversionBtnStruct lunaDiversionBtnStruct = c10zv.C.getOriginalMusician().getLunaDiversion().getLunaDiversionBtnMap().get("luna_digital_album_sell");
            if (lunaDiversionBtnStruct != null) {
                String btnSchema = lunaDiversionBtnStruct.getBtnSchema();
                if (!TextUtils.isEmpty(btnSchema)) {
                    SmartRouter.buildRoute(c10zv.LJIILIIL(), btnSchema).open();
                    MusicProfileServiceImpl.LJI().LJFF(c10zv.LJIILL(c10zv.C.getOriginalMusician().getLunaDiversion().getArtistId(), lunaDiversionBtnStruct.getBtnKey()));
                    return;
                }
            }
            String artistId = c10zv.C.getOriginalMusician().getLunaDiversion().getArtistId();
            String nickname = c10zv.C.getNickname();
            DiversionMusicianDetailResponse diversionMusicianDetailResponse = c10zv.Z;
            Aweme aweme2 = null;
            if (diversionMusicianDetailResponse != null) {
                if (!TextUtils.isEmpty(diversionMusicianDetailResponse.getArtistName())) {
                    nickname = c10zv.Z.getArtistName();
                }
                artistIntro = c10zv.Z.getArtistIntro();
                count = c10zv.Z.getCount();
                songs = c10zv.Z.getSongs();
                guideContent = c10zv.Z.getGuideContent();
            } else {
                count = 0;
                artistIntro = null;
                songs = null;
                guideContent = null;
            }
            UrlModel urlModel = c10zv.C.avatar300x300;
            if (urlModel != null && urlModel.getUrlList() != null && !c10zv.C.avatar300x300.getUrlList().isEmpty()) {
                str = c10zv.C.avatar300x300.getUrlList().get(0);
            } else {
                str = null;
            }
            C19348710g6 c19348710g6 = c10zv.D;
            if (c19348710g6 != null) {
                aweme = c19348710g6.LIZIZ;
                str2 = c19348710g6.LJFF;
            } else {
                str2 = null;
                aweme = null;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicProfileExportService.class, false);
            if (serviceFromMap != null) {
                iMusicProfileExportServiceLIZIZ = (IMusicProfileExportService) serviceFromMap;
            } else {
                iMusicProfileExportServiceLIZIZ = MusicProfileExportService.LIZIZ();
            }
            iMusicProfileExportServiceLIZIZ.LIZ(c10zv.LJIILIIL(), C2199171AvQ.LIZ(GuideUseLunaScene.PROFILE_BUTTON_GUIDE_DIALOG), C2199171AvQ.LIZ(GuideUseLunaScene.PROFILE_BUTTON_GUIDE_DIALOG_TOAST), artistId, str, nickname, artistIntro, Integer.valueOf(count), songs, guideContent, str2, aweme, c10zv.C, new View.OnClickListener() { // from class: X.10Zq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i = C10ZV.x1;
                }
            }, new View.OnClickListener() { // from class: X.10Zq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i = C10ZV.x1;
                }
            });
            MusicProfileServiceImpl.LJI().LIZLLL(c10zv.C.getUid(), c10zv.Z);
            C19348710g6 c19348710g62 = c10zv.D;
            if (c19348710g62 != null) {
                str3 = c19348710g62.LJFF;
                str4 = c19348710g62.LJIL;
                aweme2 = c19348710g62.LIZIZ;
            } else {
                str3 = "";
                str4 = "";
            }
            MusicProfileServiceImpl.LJI().LIZ(str3, str4, c10zv.C, aweme2);
            AnonymousClass1156.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
    public static void LIZ$18(ACListenerS75S0100000_38 aCListenerS75S0100000_38, View view) throws JSONException {
        String simpleName;
        String imPigeonSchema;
        Aweme aweme;
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        String str4;
        List<Long> roleIds;
        String imPigeonUserType;
        User user;
        User user2;
        String logExtra;
        Long creativeId;
        String logExtra2;
        Long creativeId2;
        String str5;
        String uid;
        String imPigeonSchema2;
        User user3;
        User user4;
        C0XZM c0xzm = (C0XZM) aCListenerS75S0100000_38.l0;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (c0xzm.c != null) {
                C19348710g6 c19348710g6LJIIJJI = c0xzm.LJIIJJI();
                if (c19348710g6LJIIJJI != null && (user4 = c19348710g6LJIIJJI.LJJLL) != null) {
                    imPigeonSchema = user4.getImPigeonSchema();
                } else {
                    imPigeonSchema = null;
                }
                if (StringExtKt.isNotNullOrEmpty(imPigeonSchema)) {
                    if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                        FragmentActivity fragmentActivityLIZJ = c0xzm.LIZJ();
                        C19348710g6 c19348710g6LJIIJJI2 = c0xzm.LJIIJJI();
                        if (c19348710g6LJIIJJI2 != null && (user3 = c19348710g6LJIIJJI2.LJJLL) != null) {
                            imPigeonSchema2 = user3.getImPigeonSchema();
                        } else {
                            imPigeonSchema2 = null;
                        }
                        SmartRouter.buildRoute(fragmentActivityLIZJ, imPigeonSchema2).open();
                    }
                } else {
                    IIMService iIMService = IMProxy.get();
                    if (IMProxy.get().canIm() && iIMService != null) {
                        C19348710g6 c19348710g6LJIIJJI3 = c0xzm.LJIIJJI();
                        if (c19348710g6LJIIJJI3 != null) {
                            aweme = c19348710g6LJIIJJI3.LIZIZ;
                        } else {
                            aweme = null;
                        }
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
                        if (ImAbNewReportV3Experiment.LIZ()) {
                            iIMService.getXPlanService().LIZ(c0xzm.LIZJ(), IMProxy.get().getContactService().convert(c0xzm.c), 2, C19310810Zz.LIZ(new C19308510Zc(c0xzm.LJI().LJIILIIL(), c0xzm.LJIIJJI(), c0xzm.c, c0xzm.LJI().LJIIJJI(), null, "top_bar_follow_button")));
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                C19348710g6 c19348710g6LJIIJJI4 = c0xzm.LJIIJJI();
                                if (c19348710g6LJIIJJI4 != null) {
                                    str5 = c19348710g6LJIIJJI4.LJI;
                                } else {
                                    str5 = null;
                                }
                                jSONObject.put("second_previous_page", str5);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.tit.mol.mol2", "applyEnterChat", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            if (aweme != null && aweme.isAd()) {
                                JsonObject jsonObject = new JsonObject();
                                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ != null) {
                                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                                } else {
                                    logExtra = null;
                                }
                                jsonObject.addProperty("log_extra", logExtra);
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ2 != null) {
                                    creativeId = awemeRawAdLIZIZ2.getCreativeId();
                                } else {
                                    creativeId = null;
                                }
                                jsonObject.addProperty("creative_id", String.valueOf(creativeId));
                                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ3 != null) {
                                    logExtra2 = awemeRawAdLIZIZ3.getLogExtra();
                                } else {
                                    logExtra2 = null;
                                }
                                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ4 != null) {
                                    creativeId2 = awemeRawAdLIZIZ4.getCreativeId();
                                } else {
                                    creativeId2 = null;
                                }
                                iIMService.getXPlanService().LJI(2, c0xzm.LIZJ(), new IMAdLog(logExtra2, String.valueOf(creativeId2)), null, IMProxy.get().getContactService().convert(c0xzm.c), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            } else {
                                iIMService.getXPlanService().LJI(2, c0xzm.LIZJ(), null, null, IMProxy.get().getContactService().convert(c0xzm.c), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                C19348710g6 c19348710g6LJIIJJI5 = c0xzm.LJIIJJI();
                                if (c19348710g6LJIIJJI5 != null && (user2 = c19348710g6LJIIJJI5.LJJLL) != null) {
                                    roleIds = user2.getRoleIds();
                                } else {
                                    roleIds = null;
                                }
                                jSONObject2.put("to_role_ids", roleIds);
                                C19348710g6 c19348710g6LJIIJJI6 = c0xzm.LJIIJJI();
                                if (c19348710g6LJIIJJI6 != null && (user = c19348710g6LJIIJJI6.LJJLL) != null) {
                                    imPigeonUserType = user.getImPigeonUserType();
                                } else {
                                    imPigeonUserType = null;
                                }
                                jSONObject2.put("to_user_type", imPigeonUserType);
                                C19308810Zf.LIZ(jSONObject2, c0xzm.LJI().LJIILIIL(), c0xzm.LJIIJJI());
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.tit.mol.mol2", "applyEnterChat", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                            C19348710g6 c19348710g6LJIIJJI7 = c0xzm.LJIIJJI();
                            if (c19348710g6LJIIJJI7 != null) {
                                str = c19348710g6LJIIJJI7.LJJIIZI;
                            } else {
                                str = null;
                            }
                            StringBuilder sb = new StringBuilder();
                            C19348710g6 c19348710g6LJIIJJI8 = c0xzm.LJIIJJI();
                            if (c19348710g6LJIIJJI8 != null) {
                                numValueOf = Integer.valueOf(c19348710g6LJIIJJI8.LJJIIJ);
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append("");
                            String string = sb.toString();
                            C19348710g6 c19348710g6LJIIJJI9 = c0xzm.LJIIJJI();
                            if (c19348710g6LJIIJJI9 != null) {
                                str2 = c19348710g6LJIIJJI9.LIZJ;
                            } else {
                                str2 = null;
                            }
                            C19348710g6 c19348710g6LJIIJJI10 = c0xzm.LJIIJJI();
                            if (c19348710g6LJIIJJI10 != null) {
                                str3 = c19348710g6LJIIJJI10.LJFF;
                            } else {
                                str3 = null;
                            }
                            C19348710g6 c19348710g6LJIIJJI11 = c0xzm.LJIIJJI();
                            if (c19348710g6LJIIJJI11 != null) {
                                str4 = c19348710g6LJIIJJI11.LJIIIIZZ;
                            } else {
                                str4 = null;
                            }
                            JSONObject jSONObjectLJIIJJI = c0xzm.LJI().LJIIJJI();
                            User user5 = c0xzm.c;
                            mobService.getClass();
                            C1865600yXT.LIZ(str, string, str2, str3, str4, "top_bar_follow_button", "", jSONObjectLJIIJJI, null, user5, "others_homepage", jSONObject2);
                        }
                        InterfaceC1863300yTl mobService2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                        User user6 = c0xzm.c;
                        if (user6 != null) {
                            uid = user6.getUid();
                        } else {
                            uid = null;
                        }
                        mobService2.getClass();
                        C1866710yZG.onEvent("chat", "others_homepage", uid, 0L);
                        if (aweme != null && aweme.isAd()) {
                            FeedRawAdLogServiceImpl.LJLLI().LJLJLLL(c0xzm.LIZJ(), aweme);
                        }
                    }
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS75S0100000_38.toString());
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
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.pan.tit.mol.MoleFollowChat$changeWhenFollowedOrDoubleFollow$1", "com_ss_android_ugc_aweme_profile_panda_titlebar_moles_MoleFollowChat$changeWhenFollowedOrDoubleFollow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$19(Y.ACListenerS75S0100000_38 r24, android.view.View r25) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS75S0100000_38.LIZ$19(Y.ACListenerS75S0100000_38, android.view.View):void");
    }
}
