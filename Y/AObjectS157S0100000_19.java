package Y;

import X.C08S2;
import X.C0SU7;
import X.C0UI7;
import X.C0W19;
import X.C0W1H;
import X.C0W1N;
import X.C0W3O;
import X.C0W3P;
import X.C1014110cO6;
import X.C1075890dzk;
import X.C1163220gGb;
import X.C1573230qvu;
import X.C1671020tTd;
import X.C1672530tW4;
import X.C1734760v8R;
import X.C1E3I;
import X.C2081007yn;
import X.C2146908Mm;
import X.C2247201Cqh;
import X.C2247211Cqi;
import X.C2287341EYf;
import X.C676670QZi;
import X.C774300UIv;
import X.C774310UIw;
import X.C775120ULz;
import X.C775990UPi;
import X.C777570UVk;
import X.C779060UaT;
import X.C779070UaU;
import X.C779080UaV;
import X.C779110UaY;
import X.C779140Uab;
import X.C779190Uag;
import X.C779200Uah;
import X.C779210Uai;
import X.C782050UfI;
import X.C782360Ufn;
import X.C782980Ugn;
import X.C787530Uo8;
import X.C787710UoQ;
import X.C787810Uoa;
import X.C807780Vfh;
import X.C807860Vfp;
import X.C811730Vm4;
import X.C818410Vwq;
import X.C853040XRr;
import X.C853050XRs;
import X.C861330Xjs;
import X.C931750aFG;
import X.C997340bx3;
import X.InterfaceC781990UfC;
import X.InterfaceC782000UfD;
import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.openplatform.impl.minigameanchor.panel.MiniGameFeaturePanelDialog;
import com.bytedance.android.live.revlink.impl.pk.scopeservice.PkLynxInfoImpl;
import com.bytedance.android.livesdk.wgamex.gameinvite.AudienceInviteDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.shopping.base.data.LoadingStatus;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.CommonPhotosInitPresenter;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedFastSpeedState;
import com.bytedance.ies.ugc.aweme.photos.feed.playcontrol.states.FeedPhotosPlayControlState;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.BaseOneKeyDialog;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvDialog;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment;
import com.ss.android.ugc.aweme.account.business.trusted.dialog.TrustedEnvLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumProgressBarPresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonKeva;
import com.ss.android.ugc.aweme.bizlogic.login.feedbutton.LoginGuideButtonPresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LivePreviewPresenter;
import com.ss.android.ugc.aweme.browserecord.BrowseRecordView;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui.AbstractDualCameraProxy;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.CommentVideoAbstractSectionViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.feed.image.button.PhotoProductButtonPresenter;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.AdCNYPendantMigratorController;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreatePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModePresenter;
import com.ss.android.ugc.aweme.feed.plato.common.pure_card.PureCardControllerComponent;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEnterpriseRecommendOncePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechAbstractTextViewHolder;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechFullTextViewHolder;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.InputPanelUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUI2;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelGridFilterPageFragment;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;
import com.ss.android.ugc.aweme.search.videoabstract.SearchVideoAbstractSectionViewHolder;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.sidebar.component.otherbusiness.msg.NoticeEntranceComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.story.fusion.quick.StoryMomentTagPresenter;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.vcd.migration.MigrationFlowActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AObjectS157S0100000_19 implements Observer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void onChanged$65(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((Function1) aObjectS157S0100000_19.l0).invoke(obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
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

    public static final void onChanged$36(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((BrowseRecordView) aObjectS157S0100000_19.l0).LJJJJL();
    }

    public static final void onChanged$38(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((ChallengeLivePreviewManager) aObjectS157S0100000_19.l0).LJIIIZ();
    }

    public AObjectS157S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$105(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((MigrationFlowActivity) aObjectS157S0100000_19.l0).a4((Bundle) obj);
    }

    public static final void onChanged$118(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((C1014110cO6) aObjectS157S0100000_19.l0).B = ((Integer) obj).intValue() + 1;
    }

    public static final void onChanged$37(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ChallengeLivePreviewManager) aObjectS157S0100000_19.l0).LJIIIZ();
        }
    }

    public static final void onChanged$40(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((CommentVideoAbstractSectionViewHolder) aObjectS157S0100000_19.l0).h2((Integer) obj);
    }

    public static final void onChanged$41(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C818410Vwq) aObjectS157S0100000_19.l0).V();
        }
    }

    public static final void onChanged$46(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        C782360Ufn c782360Ufn = ((C2287341EYf) aObjectS157S0100000_19.l0).LJIIIIZZ;
        if (c782360Ufn != null) {
            c782360Ufn.a = c782360Ufn.b;
            c782360Ufn.b = false;
        }
    }

    public static final void onChanged$48(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchLiveCore) aObjectS157S0100000_19.l0).LJFF();
        }
    }

    public static final void onChanged$49(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchLiveCore) aObjectS157S0100000_19.l0).LJII();
        }
    }

    public static final void onChanged$50(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchLiveCore) aObjectS157S0100000_19.l0).LJIIJJI();
        }
    }

    public static final void onChanged$51(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchLiveCore) aObjectS157S0100000_19.l0).LJIIL();
        }
    }

    public static final void onChanged$52(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((SearchLiveCore) aObjectS157S0100000_19.l0).LJIILL();
        }
    }

    public static final void onChanged$58(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((C787710UoQ) aObjectS157S0100000_19.l0).h2((Integer) obj);
    }

    public static final void onChanged$59(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((VisualSpeechAbstractTextViewHolder) aObjectS157S0100000_19.l0).h2((Integer) obj);
    }

    public static final void onChanged$6(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((BaseAccountFlowActivity) aObjectS157S0100000_19.l0).j4((Bundle) obj);
    }

    public static final void onChanged$60(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((VisualSpeechFullTextViewHolder) aObjectS157S0100000_19.l0).h2((Integer) obj);
    }

    public static final void onChanged$7(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((BaseAccountFlowActivity) aObjectS157S0100000_19.l0).k4((Bundle) obj);
    }

    public static final void onChanged$73(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C2247201Cqh c2247201Cqh = (C2247201Cqh) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        num.intValue();
        c2247201Cqh.getClass();
    }

    public static final void onChanged$74(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C2247211Cqi c2247211Cqi = (C2247211Cqi) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        num.intValue();
        c2247211Cqi.getClass();
    }

    public static final void onChanged$75(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((LivePlayHelper) aObjectS157S0100000_19.l0).getClass();
        }
    }

    public static final void onChanged$76(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str = (String) obj;
        InteractFeedViewManager interactFeedViewManager = ((BaseStaggeredGridTimelineViewHolder) aObjectS157S0100000_19.l0).w;
        Intrinsics.checkNotNull(str);
        interactFeedViewManager.parseSeiData(str);
    }

    public static final void onChanged$8(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((BaseAccountFlowActivity) aObjectS157S0100000_19.l0).l4(((Number) obj).intValue());
    }

    public static final void onChanged$82(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ((SearchVideoAbstractSectionViewHolder) aObjectS157S0100000_19.l0).h2((Integer) obj);
    }

    public static final void onChanged$86(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((AnchorPublishExtension) aObjectS157S0100000_19.l0).LJJIL(bool.booleanValue());
        }
    }

    public static final void onChanged$87(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C853040XRr c853040XRr = (C853040XRr) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        c853040XRr.h = num.intValue();
    }

    public static final void onChanged$88(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C853040XRr c853040XRr = (C853040XRr) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        c853040XRr.f = num.intValue();
    }

    public static final void onChanged$89(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C853050XRs c853050XRs = (C853050XRs) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        c853050XRs.i = num.intValue();
    }

    public static final void onChanged$90(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Integer num = (Integer) obj;
        C853050XRs c853050XRs = (C853050XRs) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(num);
        c853050XRs.g = num.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS157S0100000_19(Function1 function, Function1<? super Boolean, Unit> function1) {
        this.$t = function1;
        if (5 - function1 != 0) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.l0 = function;
        } else {
            this.l0 = function;
        }
    }

    public static final void onChanged$100(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        C08S2 c08s2 = (C08S2) obj;
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("tap", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("area", c08s2.LIZ)));
        }
    }

    public static final void onChanged$101(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("recallvideo", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$102(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_failed_msg", obj)));
        }
    }

    public static final void onChanged$103(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("previewend", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$104(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((C931750aFG) aObjectS157S0100000_19.l0).getClass();
        } else {
            if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
                return;
            }
            ((C931750aFG) aObjectS157S0100000_19.l0).getClass();
        }
    }

    public static final void onChanged$112(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((C807780Vfh) aObjectS157S0100000_19.l0).i.pause();
        }
    }

    public static final void onChanged$115(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str = (String) obj;
        Query queryFind = ((C1E3I) aObjectS157S0100000_19.l0).getQuery().find(R.id.kkt);
        if (str == null) {
            str = "";
        }
        queryFind.text(str);
    }

    public static final void onChanged$14(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AccountActionState accountActionState = (AccountActionState) obj;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((TrustedEnvLoginPadDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
        Intrinsics.checkNotNull(accountActionState);
        duxAccountActionButton.setState(accountActionState);
    }

    public static final void onChanged$16(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AccountActionState accountActionState = (AccountActionState) obj;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseTrustedEnvLogicFragment) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id._08b_res_0x7f0ab0df);
        if (duxAccountActionButton != null) {
            Intrinsics.checkNotNull(accountActionState);
            duxAccountActionButton.setState(accountActionState);
        }
    }

    public static final void onChanged$17(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (obj == AccountActionState.LOADING) {
            ((AccountPrivacyView) aObjectS157S0100000_19.l0).setClickStatus(false);
        } else {
            ((AccountPrivacyView) aObjectS157S0100000_19.l0).setClickStatus(true);
        }
    }

    public static final void onChanged$2(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int iIntValue;
        Integer num = (Integer) obj;
        AudienceInviteDialogFragment audienceInviteDialogFragment = (AudienceInviteDialogFragment) aObjectS157S0100000_19.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        audienceInviteDialogFragment.updateState(iIntValue);
    }

    public static final void onChanged$20(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0W3P) aObjectS157S0100000_19.l0).W();
        } else {
            ((C0W3P) aObjectS157S0100000_19.l0).o.clear();
        }
    }

    public static final void onChanged$21(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0W3P) aObjectS157S0100000_19.l0).W();
        } else {
            ((C0W3P) aObjectS157S0100000_19.l0).o.clear();
        }
    }

    public static final void onChanged$22(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str;
        C1075890dzk c1075890dzk = (C1075890dzk) obj;
        if (c1075890dzk != null) {
            str = c1075890dzk.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "on_page_selected")) {
            ((C0W3P) aObjectS157S0100000_19.l0).W();
        }
    }

    public static final void onChanged$25(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0W3O) aObjectS157S0100000_19.l0).W();
        } else {
            ((C0W3O) aObjectS157S0100000_19.l0).o.clear();
        }
    }

    public static final void onChanged$26(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C0W3O) aObjectS157S0100000_19.l0).W();
        } else {
            ((C0W3O) aObjectS157S0100000_19.l0).o.clear();
        }
    }

    public static final void onChanged$27(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str;
        C1075890dzk c1075890dzk = (C1075890dzk) obj;
        if (c1075890dzk != null) {
            str = c1075890dzk.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "on_page_selected")) {
            ((C0W3O) aObjectS157S0100000_19.l0).W();
        }
    }

    public static final void onChanged$28(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        C775990UPi c775990UPi = (C775990UPi) obj;
        int i = c775990UPi.LIZ;
        float f = c775990UPi.LIZIZ;
        int i2 = c775990UPi.LIZJ;
        C861330Xjs c861330Xjs = ((SearchPhotoAlbumProgressBarPresenter) aObjectS157S0100000_19.l0).j;
        if (c861330Xjs != null) {
            c861330Xjs.LIZIZ(i, f, i2);
        }
    }

    public static final void onChanged$47(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Pair pair = (Pair) obj;
        ((SearchLiveCore) aObjectS157S0100000_19.l0).LJIILJJIL(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
    }

    public static final void onChanged$5(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean boolValueOf;
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        Function1 function1 = (Function1) aObjectS157S0100000_19.l0;
        if (c1671020tTd != null) {
            boolValueOf = Boolean.valueOf(c1671020tTd.LIZIZ);
        } else {
            boolValueOf = null;
        }
        function1.invoke(boolValueOf);
    }

    public static final void onChanged$54(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        CleanModePresenter cleanModePresenter = (CleanModePresenter) aObjectS157S0100000_19.l0;
        Intrinsics.checkNotNull(bool);
        cleanModePresenter.Z("feed_scroll_widget", bool.booleanValue(), true, CollectionsKt__CollectionsKt.emptyList());
    }

    public static final void onChanged$57(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AsyncQuery query;
        if (!((Boolean) obj).booleanValue() && (query = ((FeedBottomEnterpriseRecommendOncePresenter) aObjectS157S0100000_19.l0).getQuery()) != null) {
            query.LJJIJLIJ(8);
        }
    }

    public static final void onChanged$62(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int i;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C779190Uag.LIZ[chatRoomState.ordinal()] == 1) {
            i = 0;
        } else {
            i = 8;
        }
        ((View) aObjectS157S0100000_19.l0).setVisibility(i);
    }

    public static final void onChanged$77(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            ((BaseStaggeredGridTimelineViewHolder) aObjectS157S0100000_19.l0).w.LJIJJ(System.currentTimeMillis());
        }
    }

    public static final void onChanged$85(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        final Integer num = (Integer) obj;
        final C0W1H c0w1h = (C0W1H) aObjectS157S0100000_19.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0W2R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                boolean z;
                Bundle bundle;
                C0W1H c0w1h2 = c0w1h;
                Integer num2 = num;
                if (num2 != null && num2.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                CommonItemView commonItemView = c0w1h2.c;
                if (commonItemView != null && commonItemView.getVisibility() == 8) {
                    return;
                }
                CommonItemView commonItemView2 = c0w1h2.c;
                if (commonItemView2 != null) {
                    commonItemView2.setRightText(C820240Vzn.LIZJ(c0w1h2.a, z));
                }
                if (z || (bundle = c0w1h2.b.b) == null || !bundle.getBoolean("key_show_nearby_dispatch_bubble", false)) {
                    return;
                }
                TextView tvwRight = null;
                View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c0w1h2.a), R.layout.__res_0x7f0d3335, null, false);
                if (c0w1h2.d == null) {
                    C1668590tPi c1668590tPi = new C1668590tPi(c0w1h2.a);
                    c1668590tPi.LJIIIIZZ = false;
                    Intrinsics.checkNotNull(view);
                    Intrinsics.checkNotNullParameter(view, "view");
                    c1668590tPi.LJIIIZ = view;
                    c1668590tPi.LJ = false;
                    c1668590tPi.LJIIZILJ = true;
                    c0w1h2.d = new C10XR(c1668590tPi);
                }
                int i = -UnitUtils.dp2px(216.0d);
                int iDp2px = UnitUtils.dp2px(3.0d);
                int iDp2px2 = UnitUtils.dp2px(202.0d);
                C10XR c10xr = c0w1h2.d;
                if (c10xr == null) {
                    return;
                }
                CommonItemView commonItemView3 = c0w1h2.c;
                if (commonItemView3 != null) {
                    tvwRight = commonItemView3.getTvwRight();
                }
                c10xr.LJIIIIZZ = i;
                c10xr.LJIIIZ = iDp2px;
                c10xr.LIZIZ = iDp2px2;
                c10xr.LJIILIIL(tvwRight, 48, false);
            }
        });
        C0W1N c0w1n = C0W1N.LIZIZ;
        Intrinsics.checkNotNull(num);
        c0w1n.LIZ.storeInt("enable_nearby_visible", num.intValue());
    }

    public static final void onChanged$9(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AccountActionState accountActionState = (AccountActionState) obj;
        DuxAccountActionButton duxAccountActionButton = ((IntegratedLoginFragmentDelegate) aObjectS157S0100000_19.l0).i;
        if (duxAccountActionButton != null) {
            Intrinsics.checkNotNull(accountActionState);
            duxAccountActionButton.setState(accountActionState);
        }
    }

    public static final void onChanged$94(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).X();
        } else {
            ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).n.clear();
        }
    }

    public static final void onChanged$95(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).X();
        } else {
            ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).n.clear();
        }
    }

    public static final void onChanged$96(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str;
        C1075890dzk c1075890dzk = (C1075890dzk) obj;
        if (c1075890dzk != null) {
            str = c1075890dzk.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "on_page_selected")) {
            ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).X();
        }
    }

    public static final void onChanged$97(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("previewendIaa", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$98(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("paid", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$99(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObjectS157S0100000_19.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("paidIaa", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$0(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            View view_$_findCachedViewById = ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
                return;
            }
            return;
        }
        View view_$_findCachedViewById2 = ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        view_$_findCachedViewById2.setVisibility(8);
    }

    public static final void onChanged$10(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        boolean z;
        AccountActionState accountActionState = (AccountActionState) obj;
        View view = ((BaseOneKeyDialog) aObjectS157S0100000_19.l0).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si_);
        Intrinsics.checkNotNull(accountActionState);
        duxAccountActionButton.setState(accountActionState);
        BaseOneKeyDialog baseOneKeyDialog = (BaseOneKeyDialog) aObjectS157S0100000_19.l0;
        if (accountActionState != AccountActionState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        Dialog dialog = baseOneKeyDialog.f;
        if (dialog != null) {
            dialog.setCancelable(z);
            dialog.setCanceledOnTouchOutside(z);
        }
    }

    public static final void onChanged$108(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        String str = (String) obj;
        VideoItemParams videoItemParams = ((C807780Vfh) aObjectS157S0100000_19.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && (feedItemFragmentVM = ((C807780Vfh) aObjectS157S0100000_19.l0).a) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((C807780Vfh) aObjectS157S0100000_19.l0).i.start();
        }
    }

    public static final void onChanged$109(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        String str = (String) obj;
        VideoItemParams videoItemParams = ((C807780Vfh) aObjectS157S0100000_19.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && (feedItemFragmentVM = ((C807780Vfh) aObjectS157S0100000_19.l0).a) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((C807780Vfh) aObjectS157S0100000_19.l0).i.start();
        }
    }

    public static final void onChanged$11(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str = (String) obj;
        View view = ((BaseOneKeyDialog) aObjectS157S0100000_19.l0).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si_);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJ(str, "", null);
        }
    }

    public static final void onChanged$110(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        String str = (String) obj;
        VideoItemParams videoItemParams = ((C807780Vfh) aObjectS157S0100000_19.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && (feedItemFragmentVM = ((C807780Vfh) aObjectS157S0100000_19.l0).a) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((C807780Vfh) aObjectS157S0100000_19.l0).i.pause();
        }
    }

    public static final void onChanged$111(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        String str = (String) obj;
        VideoItemParams videoItemParams = ((C807780Vfh) aObjectS157S0100000_19.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid) && (feedItemFragmentVM = ((C807780Vfh) aObjectS157S0100000_19.l0).a) != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            ((C807780Vfh) aObjectS157S0100000_19.l0).i.pause();
        }
    }

    public static final void onChanged$113(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) throws JSONException {
        PkLynxInfoImpl pkLynxInfoImpl = (PkLynxInfoImpl) aObjectS157S0100000_19.l0;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "instant_kill");
            jSONObject.put("data", zBooleanValue);
            pkLynxInfoImpl.LJFF(jSONObject);
        }
    }

    public static final void onChanged$13(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String str = (String) obj;
        View view = ((BaseTrustedEnvDialog) aObjectS157S0100000_19.l0).c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0__res_0x7f0a6a57);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJ(str, "", null);
        }
    }

    public static final void onChanged$18(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C1672530tW4 c1672530tW4 = (C1672530tW4) obj;
        if (c1672530tW4 != null) {
            Aweme aweme = c1672530tW4.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((C0W3P) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                C0W3P c0w3p = (C0W3P) aObjectS157S0100000_19.l0;
                c0w3p.V(c0w3p.j);
            }
        }
    }

    public static final void onChanged$19(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C2081007yn c2081007yn = (C2081007yn) obj;
        if (c2081007yn != null) {
            Aweme aweme = c2081007yn.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((C0W3P) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                C0W3P c0w3p = (C0W3P) aObjectS157S0100000_19.l0;
                c0w3p.V(c0w3p.j);
            }
        }
    }

    public static final void onChanged$24(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C2081007yn c2081007yn = (C2081007yn) obj;
        if (c2081007yn != null) {
            Aweme aweme = c2081007yn.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((C0W3O) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                C0W3O c0w3o = (C0W3O) aObjectS157S0100000_19.l0;
                c0w3o.V(c0w3o.j);
            }
        }
    }

    public static final void onChanged$3(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedFastSpeedState.Type type;
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        Aweme aweme = ((CommonPhotosInitPresenter) aObjectS157S0100000_19.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            if (zBooleanValue) {
                type = FeedFastSpeedState.Type.EnterFastSpeed;
            } else {
                type = FeedFastSpeedState.Type.QuitFastSpeed;
            }
            ((CommonPhotosInitPresenter) aObjectS157S0100000_19.l0).o.LIZ(new FeedFastSpeedState(type));
        }
    }

    public static final void onChanged$31(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter;
        C787530Uo8 c787530Uo8;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue() && (c787530Uo8 = (nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).u) != null && (mutableLiveData = c787530Uo8.b) != null) {
            Room roomLJJII = nearbyC2LivePreviewPresenter.LJJII();
            if (roomLJJII != null) {
                string = Long.valueOf(roomLJJII.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
    }

    public static final void onChanged$32(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0;
            C787530Uo8 c787530Uo8 = nearbyC2LivePreviewPresenter.u;
            if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.c) != null) {
                Room roomLJJII = nearbyC2LivePreviewPresenter.LJJII();
                if (roomLJJII != null) {
                    string = Long.valueOf(roomLJJII.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
            ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIZI();
        }
    }

    public static final void onChanged$4(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        FeedPhotosPlayControlState.Type type;
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        Aweme aweme = ((CommonPhotosInitPresenter) aObjectS157S0100000_19.l0).j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(first, aid)) {
            if (((Boolean) pair.getSecond()).booleanValue()) {
                type = FeedPhotosPlayControlState.Type.Pause;
            } else {
                type = FeedPhotosPlayControlState.Type.Play;
            }
            ((CommonPhotosInitPresenter) aObjectS157S0100000_19.l0).o.LIZ(new FeedPhotosPlayControlState(type));
        }
    }

    public static final void onChanged$42(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = ((C818410Vwq) aObjectS157S0100000_19.l0).e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE)) {
            return;
        }
        ((C818410Vwq) aObjectS157S0100000_19.l0).V();
    }

    public static final void onChanged$43(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AdCNYPendantMigratorController adCNYPendantMigratorController = (AdCNYPendantMigratorController) aObjectS157S0100000_19.l0;
        adCNYPendantMigratorController.getClass();
        adCNYPendantMigratorController.LJLJJI("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
    }

    public static final void onChanged$44(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        C1573230qvu c1573230qvu = (C1573230qvu) aObjectS157S0100000_19.l0;
        c1573230qvu.getClass();
        c1573230qvu.LJJLIIIJLLLLLLLZ("show_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
    }

    public static final void onChanged$55(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        PureCardControllerComponent pureCardControllerComponent = (PureCardControllerComponent) aObjectS157S0100000_19.l0;
        if (pureCardControllerComponent.k && pureCardControllerComponent.LJLJL()) {
            if (Intrinsics.areEqual(obj, "HOME")) {
                ((PureCardControllerComponent) aObjectS157S0100000_19.l0).LJLLI(false);
            } else {
                ((PureCardControllerComponent) aObjectS157S0100000_19.l0).LJLLI(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static final void onChanged$56(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        PureCardControllerComponent pureCardControllerComponent = (PureCardControllerComponent) aObjectS157S0100000_19.l0;
        if (pureCardControllerComponent.k) {
            boolean zLJLJL = pureCardControllerComponent.LJLJL();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            ((PureCardControllerComponent) aObjectS157S0100000_19.l0).LJLLI(!zLJLJL);
        }
    }

    public static final void onChanged$61(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        AbsFragment absFragment;
        if (((Boolean) obj).booleanValue()) {
            Fragment fragment = ((MPFBottomTabComponent) aObjectS157S0100000_19.l0).getFragment();
            if ((fragment instanceof AbsFragment) && (absFragment = (AbsFragment) fragment) != null && absFragment.isViewValid()) {
                ((MPFBottomTabComponent) aObjectS157S0100000_19.l0).lm("HOME", true);
            }
        }
    }

    public static final void onChanged$63(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        ((ChatListLogic) aObjectS157S0100000_19.l0).getDelegate().h = chatRoomState;
        if (chatRoomState != null && C779200Uah.LIZ[chatRoomState.ordinal()] == 1) {
            ((ChatListLogic) aObjectS157S0100000_19.l0).getDelegate().LIZ();
        }
    }

    public static final void onChanged$64(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        ((ChatListLogic) aObjectS157S0100000_19.l0).getDelegate().h = chatRoomState;
        if (chatRoomState != null && C779210Uai.LIZ[chatRoomState.ordinal()] == 1) {
            ((ChatListLogic) aObjectS157S0100000_19.l0).getDelegate().LIZ();
        }
    }

    public static final void onChanged$66(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Pair pair = (Pair) obj;
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        ((InputPanelUI) aObjectS157S0100000_19.l0).sendSearchGif((C1734760v8R) pair.getFirst(), ((Boolean) pair.getSecond()).booleanValue(), "search", map);
    }

    public static final void onChanged$67(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null) {
            int i = C779070UaU.LIZ[chatRoomState.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            InputPanelUI inputPanelUI = (InputPanelUI) aObjectS157S0100000_19.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chatRoomStateServiceLogic ");
            sb.append(chatRoomState);
            inputPanelUI.switchPanel(-1, StringBuilderCache.release(sb), false);
        }
    }

    public static final void onChanged$68(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int i;
        int i2;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null || ((i2 = C779080UaV.LIZ[chatRoomState.ordinal()]) != 1 && i2 != 2)) {
            i = 0;
        } else {
            i = 8;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ChatRoomRootUI2) aObjectS157S0100000_19.l0).getMyView(), R.id.z_u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ChatRoomRootUI2) aObjectS157S0100000_19.l0).getMyView(), R.id._0v__res_0x7f0aaef7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
        }
    }

    public static final void onChanged$69(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int i;
        int i2;
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState == null || ((i2 = C779060UaT.LIZ[chatRoomState.ordinal()]) != 1 && i2 != 2)) {
            i = 0;
        } else {
            i = 8;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS157S0100000_19.l0, R.id.z_u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aObjectS157S0100000_19.l0, R.id._0v__res_0x7f0aaef7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
        }
    }

    public static final void onChanged$70(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C779110UaY.LIZ[chatRoomState.ordinal()] == 1) {
            ((View) aObjectS157S0100000_19.l0).setVisibility(0);
        } else {
            ((View) aObjectS157S0100000_19.l0).setVisibility(8);
        }
    }

    public static final void onChanged$71(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        ChatRoomState chatRoomState = (ChatRoomState) obj;
        if (chatRoomState != null && C779140Uab.LIZ[chatRoomState.ordinal()] == 1) {
            ((View) aObjectS157S0100000_19.l0).setVisibility(8);
        } else {
            ((View) aObjectS157S0100000_19.l0).setVisibility(0);
        }
    }

    public static final void onChanged$72(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            View view = (View) ((GroupEnterLimitFragment) aObjectS157S0100000_19.l0).k.getValue();
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = (View) ((GroupEnterLimitFragment) aObjectS157S0100000_19.l0).k.getValue();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    public static final void onChanged$78(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        PadChannelGridFilterPageFragment padChannelGridFilterPageFragment = (PadChannelGridFilterPageFragment) aObjectS157S0100000_19.l0;
        if (bool != null) {
            bool.booleanValue();
        }
        padChannelGridFilterPageFragment.getClass();
        ConstraintLayout constraintLayout = ((PadChannelGridFilterPageFragment) aObjectS157S0100000_19.l0).H;
        if (constraintLayout != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                i = 0;
            } else {
                i = 8;
            }
            constraintLayout.setVisibility(i);
        }
    }

    public static final void onChanged$79(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && bool.booleanValue()) {
            SimpleDraweeView simpleDraweeView = ((LivePlatformPlayer) aObjectS157S0100000_19.l0).LJIIIIZZ;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
            InteractFeedViewManager interactFeedViewManager = ((LivePlatformPlayer) aObjectS157S0100000_19.l0).LJIILL;
            if (interactFeedViewManager != null) {
                interactFeedViewManager.LJIJJ(System.currentTimeMillis());
            }
        }
    }

    public static final void onChanged$80(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        KeyboardState keyboardState = (KeyboardState) obj;
        if (keyboardState != null) {
            int i = C774310UIw.LIZ[keyboardState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((C1163220gGb) aObjectS157S0100000_19.l0).LIZIZ();
                    return;
                }
                return;
            }
            ((C1163220gGb) aObjectS157S0100000_19.l0).LIZJ();
        }
    }

    public static final void onChanged$81(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int i = C0UI7.LIZ[((C777570UVk) obj).LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((C1163220gGb) aObjectS157S0100000_19.l0).LIZIZ();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ((C1163220gGb) aObjectS157S0100000_19.l0).LIZJ();
    }

    public static final void onChanged$83(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        KeyboardState keyboardState = (KeyboardState) obj;
        if (keyboardState != null) {
            int i = C774300UIv.LIZ[keyboardState.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((AbsVosComponent) aObjectS157S0100000_19.l0).LJIILIIL();
                    return;
                }
                return;
            }
            ((AbsVosComponent) aObjectS157S0100000_19.l0).LJIILJJIL();
        }
    }

    public static final void onChanged$84(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        boolean z;
        CommonItemView commonItemView;
        String string;
        Integer num = (Integer) obj;
        C0W19 c0w19 = (C0W19) aObjectS157S0100000_19.l0;
        if (num != null && num.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        CommonItemView commonItemView2 = c0w19.c;
        if ((commonItemView2 != null && commonItemView2.getVisibility() == 8) || (commonItemView = c0w19.c) == null) {
            return;
        }
        if (!z) {
            string = ResUtilKt.getString(R.string.__res_0x7f117e45);
        } else {
            string = ResUtilKt.getString(R.string.__res_0x7f117e3f);
        }
        commonItemView.setRightText(string);
    }

    public static final void onChanged$92(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C1672530tW4 c1672530tW4 = (C1672530tW4) obj;
        if (c1672530tW4 != null) {
            Aweme aweme = c1672530tW4.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                StoryMomentTagPresenter storyMomentTagPresenter = (StoryMomentTagPresenter) aObjectS157S0100000_19.l0;
                storyMomentTagPresenter.V(storyMomentTagPresenter.j);
            }
        }
    }

    public static final void onChanged$93(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C2081007yn c2081007yn = (C2081007yn) obj;
        if (c2081007yn != null) {
            Aweme aweme = c2081007yn.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((StoryMomentTagPresenter) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                StoryMomentTagPresenter storyMomentTagPresenter = (StoryMomentTagPresenter) aObjectS157S0100000_19.l0;
                storyMomentTagPresenter.V(storyMomentTagPresenter.j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$106(Y.AObjectS157S0100000_19 r5, java.lang.Object r6) {
        /*
            android.os.BaseBundle r6 = (android.os.BaseBundle) r6
            java.lang.Object r5 = r5.l0
            com.ss.android.ugc.vcd.migration.MigrationFlowActivity r5 = (com.ss.android.ugc.vcd.migration.MigrationFlowActivity) r5
            r5.getClass()
            kotlin.Lazy r0 = r5.g
            java.lang.Object r0 = r0.getValue()
            android.app.Dialog r0 = (android.app.Dialog) r0
            X.C0X1W.LIZJ(r0)
            if (r6 == 0) goto L7e
            java.lang.String r0 = "stop_v1"
            boolean r4 = r6.getBoolean(r0)
        L1c:
            java.util.List<java.lang.String> r0 = r5.k
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<java.lang.String> r2 = r5.k
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.lang.String r0 = "account"
            r2.add(r0)
            r1 = 1
            if (r6 == 0) goto L4b
            java.lang.String r0 = "import_followers"
            boolean r0 = r6.getBoolean(r0)
            if (r0 != r1) goto L3e
            java.lang.String r0 = "fans"
            r2.add(r0)
            if (r6 == 0) goto L4b
        L3e:
            java.lang.String r0 = "auth_relation"
            boolean r0 = r6.getBoolean(r0)
            if (r0 != r1) goto L4b
            java.lang.String r0 = "relation"
            r2.add(r0)
        L4b:
            X.0Vgg r0 = X.C808280VgV.LIZ()
            if (r0 == 0) goto L5d
            X.0VgU r0 = r0.LJII()
            if (r0 == 0) goto L5d
            java.lang.String r3 = r0.LJ()
            if (r3 != 0) goto L6b
        L5d:
            X.0Vgh r0 = X.C0L3F.LIZ
            if (r0 == 0) goto L7c
            X.0VgU r0 = r0.LJII()
            if (r0 == 0) goto L7c
            java.lang.String r3 = r0.LJ()
        L6b:
            X.0Vgl r2 = new X.0Vgl
            java.util.List<java.lang.String> r1 = r5.k
            X.0Vgi r0 = r5.l
            r2.<init>(r0, r3, r1, r4)
            com.ss.android.ugc.vcd.IVcdApi r0 = com.ss.android.ugc.vcd.Vcd.LIZ()
            r0.LIZJ(r2)
            return
        L7c:
            r3 = 0
            goto L6b
        L7e:
            r4 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS157S0100000_19.onChanged$106(Y.AObjectS157S0100000_19, java.lang.Object):void");
    }

    public static final void onChanged$107(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        TextView textView = null;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            TextView textView2 = ((C782980Ugn) aObjectS157S0100000_19.l0).LJIIIIZZ;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
                textView2 = null;
            }
            textView2.setEnabled(false);
            TextView textView3 = ((C782980Ugn) aObjectS157S0100000_19.l0).LJIIIIZZ;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
            } else {
                textView = textView3;
            }
            textView.setBackground(ContextCompat.getDrawable(C0SU7.LIZ(), R.drawable.__res_0x7f081bb4));
            return;
        }
        TextView textView4 = ((C782980Ugn) aObjectS157S0100000_19.l0).LJIIIIZZ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
            textView4 = null;
        }
        textView4.setEnabled(true);
        TextView textView5 = ((C782980Ugn) aObjectS157S0100000_19.l0).LJIIIIZZ;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmTV");
        } else {
            textView = textView5;
        }
        textView.setBackground(ContextCompat.getDrawable(C0SU7.LIZ(), R.drawable.__res_0x7f081bb5));
    }

    public static final void onChanged$12(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        boolean z;
        AccountActionState accountActionState = (AccountActionState) obj;
        View view = ((BaseTrustedEnvDialog) aObjectS157S0100000_19.l0).c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0__res_0x7f0a6a57);
        Intrinsics.checkNotNull(accountActionState);
        duxAccountActionButton.setState(accountActionState);
        BaseTrustedEnvDialog baseTrustedEnvDialog = (BaseTrustedEnvDialog) aObjectS157S0100000_19.l0;
        if (accountActionState != AccountActionState.LOADING) {
            z = true;
        } else {
            z = false;
        }
        baseTrustedEnvDialog.getClass();
        View view2 = baseTrustedEnvDialog.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        C676670QZi.LIZIZ(view2, null, z);
        Dialog dialog = baseTrustedEnvDialog.g;
        if (dialog != null) {
            dialog.setCancelable(z);
            dialog.setCanceledOnTouchOutside(z);
        }
    }

    public static final void onChanged$15(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        int iIntValue = ((Number) ((Pair) obj).getFirst()).intValue();
        View view = null;
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                View view2 = ((BaseTrustedEnvDialog) aObjectS157S0100000_19.l0).c;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    view = view2;
                }
                ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rp)).pauseAnimation();
                return;
            }
            return;
        }
        View view3 = ((BaseTrustedEnvDialog) aObjectS157S0100000_19.l0).c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view3;
        }
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rp)).playAnimation();
    }

    public static final void onChanged$23(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        C1672530tW4 c1672530tW4 = (C1672530tW4) obj;
        if (c1672530tW4 != null) {
            Aweme aweme = c1672530tW4.LIZIZ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = ((C0W3O) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2) && !PhotosService.LIZIZ.LJIIL(((C0W3O) aObjectS157S0100000_19.l0).j)) {
                C0W3O c0w3o = (C0W3O) aObjectS157S0100000_19.l0;
                Aweme aweme3 = c0w3o.j;
                if (aweme3 != null && aweme3.isOriginText) {
                    return;
                }
                c0w3o.V(aweme3);
            }
        }
    }

    public static final void onChanged$30(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        if (((Boolean) obj).booleanValue()) {
            Set<String> set = C807860Vfp.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("滑动视频");
            Aweme aweme = ((LoginGuideButtonPresenter) aObjectS157S0100000_19.l0).j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C807860Vfp.LIZ(StringBuilderCache.release(sb));
            LoginGuideButtonPresenter loginGuideButtonPresenter = (LoginGuideButtonPresenter) aObjectS157S0100000_19.l0;
            if (C807860Vfp.LIZJ(loginGuideButtonPresenter.j, loginGuideButtonPresenter.h, false, false)) {
                LoginGuideButtonPresenter loginGuideButtonPresenter2 = (LoginGuideButtonPresenter) aObjectS157S0100000_19.l0;
                loginGuideButtonPresenter2.n.showBtn(new ALambdaS903S0100000_19(loginGuideButtonPresenter2, 406));
                return;
            }
            return;
        }
        ((LoginGuideButtonPresenter) aObjectS157S0100000_19.l0).n.LIZIZ();
    }

    public static final void onChanged$33(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIJ("onLiveEnd");
            NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0;
            C787530Uo8 c787530Uo8 = nearbyC2LivePreviewPresenter.u;
            if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.d) != null) {
                Room roomLJJII = nearbyC2LivePreviewPresenter.LJJII();
                if (roomLJJII != null) {
                    string = Long.valueOf(roomLJJII.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
            ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIJZLJL();
        }
    }

    public static final void onChanged$34(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        if (((Boolean) obj).booleanValue()) {
            ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIJ("playComplete");
            ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIJZLJL();
            NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0;
            C787530Uo8 c787530Uo8 = nearbyC2LivePreviewPresenter.u;
            if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.e) != null) {
                Room roomLJJII = nearbyC2LivePreviewPresenter.LJJII();
                if (roomLJJII != null) {
                    string = Long.valueOf(roomLJJII.getRoomId()).toString();
                } else {
                    string = null;
                }
                mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
            }
        }
    }

    public static final void onChanged$35(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        String string;
        String str = (String) obj;
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerMediaError:");
        sb.append(str);
        nearbyC2LivePreviewPresenter.LJJIIJ(StringBuilderCache.release(sb));
        ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIIJZLJL();
        NearbyC2LivePreviewPresenter nearbyC2LivePreviewPresenter2 = (NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0;
        C787530Uo8 c787530Uo8 = nearbyC2LivePreviewPresenter2.u;
        if (c787530Uo8 != null && (mutableLiveData = c787530Uo8.f) != null) {
            Room roomLJJII = nearbyC2LivePreviewPresenter2.LJJII();
            if (roomLJJII != null) {
                string = Long.valueOf(roomLJJII.getRoomId()).toString();
            } else {
                string = null;
            }
            mutableLiveData.setValue(new Pair<>(string, Boolean.TRUE));
        }
        C997340bx3.LIZ(((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJI(), ((NearbyC2LivePreviewPresenter) aObjectS157S0100000_19.l0).LJJIFFI(), str, 4);
    }

    public static final void onChanged$39(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        InterfaceC782000UfD interfaceC782000UfD;
        String strLIZIZ;
        if (obj instanceof C782050UfI) {
            AbstractDualCameraProxy abstractDualCameraProxy = (AbstractDualCameraProxy) aObjectS157S0100000_19.l0;
            InterfaceC782000UfD interfaceC782000UfD2 = (InterfaceC782000UfD) abstractDualCameraProxy.LJ.getValue();
            InterfaceC781990UfC interfaceC781990UfCLIZ = null;
            if ((interfaceC782000UfD2 == null || (strLIZIZ = interfaceC782000UfD2.LIZIZ(null, true)) == null) && ((interfaceC782000UfD = (InterfaceC782000UfD) abstractDualCameraProxy.LJ.getValue()) == null || (strLIZIZ = interfaceC782000UfD.LIZIZ(null, false)) == null)) {
                strLIZIZ = "";
            }
            Uri.parse(strLIZIZ);
            InterfaceC782000UfD interfaceC782000UfD3 = (InterfaceC782000UfD) abstractDualCameraProxy.LJ.getValue();
            if (interfaceC782000UfD3 != null && (interfaceC781990UfCLIZ = interfaceC782000UfD3.LIZ(null)) != null) {
                interfaceC781990UfCLIZ.LIZIZ();
            }
            if (interfaceC781990UfCLIZ != null) {
                interfaceC781990UfCLIZ.LIZ();
            }
        }
    }

    public static final void onChanged$45(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId2;
        Aweme aweme = (Aweme) aObjectS157S0100000_19.l0;
        long jLongValue2 = 0;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId2.longValue();
        } else {
            jLongValue = 0;
        }
        C787810Uoa.LIZ((int) (jLongValue ^ (jLongValue >>> 32)));
        Aweme aweme2 = (Aweme) aObjectS157S0100000_19.l0;
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue2 = creativeId.longValue();
        }
        C787810Uoa.LJ((int) (jLongValue2 ^ (jLongValue2 >>> 32)), ConvertPageType.OTHER_APP_PAGE);
    }

    public static final void onChanged$91(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (Intrinsics.areEqual(obj, (Object) 1)) {
            IMLog.i("Home-SideBar-NoticeEntrance receive update dot event");
            ((NoticeEntranceComponent) aObjectS157S0100000_19.l0).LJIJJLI();
            return;
        }
        if (Intrinsics.areEqual(obj, (Object) 2)) {
            ((NoticeEntranceComponent) aObjectS157S0100000_19.l0).f = true;
        }
        if (Intrinsics.areEqual(obj, (Object) 3)) {
            NoticeEntranceComponent noticeEntranceComponent = (NoticeEntranceComponent) aObjectS157S0100000_19.l0;
            noticeEntranceComponent.f = false;
            noticeEntranceComponent.LJIJJLI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Home-SideBar-NoticeEntrance need hide dot ");
        sb.append(((NoticeEntranceComponent) aObjectS157S0100000_19.l0).f);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static final void onChanged$1(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            TextView textView = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
            if (textView != null) {
                textView.setSelected(true);
            }
            TextView textView2 = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
            if (textView2 != null) {
                textView2.setText(((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0).getResources().getString(R.string.__res_0x7f11a8bc));
            }
            TextView textView3 = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0).getResources(), R.color.__res_0x7f0620e5));
            }
            View view_$_findCachedViewById = ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yrf);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView4 = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
        if (textView4 != null) {
            textView4.setSelected(false);
        }
        TextView textView5 = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
        if (textView5 != null) {
            textView5.setText(((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0).getResources().getString(R.string.__res_0x7f11a8bd));
        }
        TextView textView6 = (TextView) ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yq__res_0x7f0aa184);
        if (textView6 != null) {
            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0).getResources(), R.color.white));
        }
        View view_$_findCachedViewById2 = ((MiniGameFeaturePanelDialog) aObjectS157S0100000_19.l0)._$_findCachedViewById(R.id.yrf);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        view_$_findCachedViewById2.setVisibility(8);
    }

    public static final void onChanged$114(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid = null;
        if (((Boolean) obj).booleanValue()) {
            C811730Vm4 c811730Vm4 = ((PhotoProductButtonPresenter) aObjectS157S0100000_19.l0).o;
            if (c811730Vm4 != null) {
                int iLIZJ = c811730Vm4.LIZJ();
                PhotoProductButtonPresenter photoProductButtonPresenter = (PhotoProductButtonPresenter) aObjectS157S0100000_19.l0;
                ((Handler) photoProductButtonPresenter.r.getValue()).postDelayed(photoProductButtonPresenter.f9062t, iLIZJ * 1000);
            }
            PhotoProductButtonPresenter photoProductButtonPresenter2 = (PhotoProductButtonPresenter) aObjectS157S0100000_19.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slidesPhotoVM.observePageSelected, selected： ");
            Aweme aweme = ((PhotoProductButtonPresenter) aObjectS157S0100000_19.l0).j;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            String info = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(photoProductButtonPresenter2, "<this>");
            Intrinsics.checkNotNullParameter(info, "info");
            return;
        }
        QmiHandler.removeCallbacks2((Handler) ((PhotoProductButtonPresenter) aObjectS157S0100000_19.l0).r.getValue(), ((PhotoProductButtonPresenter) aObjectS157S0100000_19.l0).f9062t);
        PhotoProductButtonPresenter photoProductButtonPresenter3 = (PhotoProductButtonPresenter) aObjectS157S0100000_19.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("slidesPhotoVM.observePageSelected, unSelected:  ");
        Aweme aweme2 = ((PhotoProductButtonPresenter) aObjectS157S0100000_19.l0).j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb2.append(aid);
        String info2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(photoProductButtonPresenter3, "<this>");
        Intrinsics.checkNotNullParameter(info2, "info");
    }

    public static final void onChanged$116(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        LoadingStatus loadingStatus = (LoadingStatus) obj;
        C1E3I c1e3i = (C1E3I) aObjectS157S0100000_19.l0;
        c1e3i.getClass();
        if (loadingStatus != null) {
            int i = C775120ULz.LIZ[loadingStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Query queryFind = c1e3i.getQuery().find(R.id.qmu);
                        queryFind.visibility(8);
                        ViewCompat.setNestedScrollingEnabled(queryFind.view(), false);
                        c1e3i.getQuery().find(R.id.j7__res_0x7f0a4531).visibility(8);
                        c1e3i.getQuery().find(R.id.b4s).visibility(8);
                        c1e3i.LLJJL(8);
                        c1e3i.getQuery().find(R.id.kj2).visibility(8);
                        c1e3i.getQuery().find(R.id.kkt).visibility(8);
                        c1e3i.LLJL(0);
                        c1e3i.getQuery().find(R.id.wr4).visibility(8);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                c1e3i.LLJL(8);
                return;
            }
            Query queryFind2 = c1e3i.getQuery().find(R.id.qmu);
            queryFind2.visibility(0);
            ViewCompat.setNestedScrollingEnabled(queryFind2.view(), true);
            c1e3i.getQuery().find(R.id.j7__res_0x7f0a4531).visibility(0);
            c1e3i.getQuery().find(R.id.b4s).visibility(0);
            c1e3i.LLJL(8);
            c1e3i.getQuery().find(R.id.kj2).visibility(0);
            c1e3i.getQuery().find(R.id.kkt).visibility(0);
            c1e3i.LLJJL(8);
            c1e3i.getQuery().find(R.id.wr4).visibility(0);
        }
    }

    public static final void onChanged$117(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            C1E3I c1e3i = (C1E3I) aObjectS157S0100000_19.l0;
            if (bool.booleanValue()) {
                Query queryFind = c1e3i.getQuery().find(R.id.qmu);
                queryFind.visibility(8);
                ViewCompat.setNestedScrollingEnabled(queryFind.view(), false);
                c1e3i.getQuery().find(R.id.j7__res_0x7f0a4531).visibility(8);
                c1e3i.getQuery().find(R.id.b4s).visibility(8);
                c1e3i.getQuery().find(R.id.kj2).visibility(8);
                c1e3i.getQuery().find(R.id.kkt).visibility(8);
                c1e3i.getQuery().find(R.id.wr4).visibility(8);
                c1e3i.LLJJL(0);
                return;
            }
            Query queryFind2 = c1e3i.getQuery().find(R.id.qmu);
            queryFind2.visibility(0);
            ViewCompat.setNestedScrollingEnabled(queryFind2.view(), true);
            c1e3i.getQuery().find(R.id.kj2).visibility(0);
            c1e3i.getQuery().find(R.id.kkt).visibility(0);
            c1e3i.LLJJL(8);
            c1e3i.getQuery().find(R.id.wr4).visibility(0);
            c1e3i.getQuery().find(R.id.j7__res_0x7f0a4531).visibility(0);
            c1e3i.getQuery().find(R.id.b4s).visibility(0);
        }
    }

    public static final void onChanged$29(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        String aid;
        String aid2;
        if (((Boolean) obj).booleanValue()) {
            Set<String> set = C807860Vfp.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mustBind-selected:");
            Aweme aweme = ((LoginGuideButtonPresenter) aObjectS157S0100000_19.l0).j;
            String aid3 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            C807860Vfp.LIZ(StringBuilderCache.release(sb));
            Aweme aweme2 = ((LoginGuideButtonPresenter) aObjectS157S0100000_19.l0).j;
            if (aweme2 != null && (aid2 = aweme2.getAid()) != null) {
                LoginGuideButtonPresenter loginGuideButtonPresenter = (LoginGuideButtonPresenter) aObjectS157S0100000_19.l0;
                if (aid2.length() > 0) {
                    Set<String> set2 = C807860Vfp.LIZ;
                    if (!set2.contains(aid2)) {
                        Keva kevaLIZ = LoginGuideButtonKeva.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LoginGuideButtonKeva.LIZIZ());
                        sb2.append("_vv");
                        if (kevaLIZ.getInt(StringBuilderCache.release(sb2), 0) < 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("mustBind-recordVV:");
                            Aweme aweme3 = loginGuideButtonPresenter.j;
                            if (aweme3 != null) {
                                aid3 = aweme3.getAid();
                            }
                            sb3.append(aid3);
                            C807860Vfp.LIZ(StringBuilderCache.release(sb3));
                            set2.add(aid2);
                            Keva kevaLIZ2 = LoginGuideButtonKeva.LIZ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(LoginGuideButtonKeva.LIZIZ());
                            sb4.append("_vv");
                            String strRelease = StringBuilderCache.release(sb4);
                            Keva kevaLIZ3 = LoginGuideButtonKeva.LIZ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(LoginGuideButtonKeva.LIZIZ());
                            sb5.append("_vv");
                            kevaLIZ2.storeInt(strRelease, kevaLIZ3.getInt(StringBuilderCache.release(sb5), 0) + 1);
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$53(AObjectS157S0100000_19 aObjectS157S0100000_19, Object obj) {
        boolean zIsShowing;
        ViewGroup viewGroupLIZ;
        String str;
        Boolean bool = (Boolean) obj;
        if (((FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0).videoItemParams != null && bool != null && bool.booleanValue()) {
            FeedAcceptCocreatePresenter feedAcceptCocreatePresenter = (FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0;
            Aweme aweme = feedAcceptCocreatePresenter.videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            VideoItemParams videoItemParams = ((FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0).videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-2047619238(...)");
            if (feedAcceptCocreatePresenter.U(aweme, videoItemParams)) {
                FeedAcceptCocreatePresenter feedAcceptCocreatePresenter2 = (FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0;
                if (feedAcceptCocreatePresenter2.a == null && !feedAcceptCocreatePresenter2.isViewInitialized()) {
                    return;
                }
                FeedAcceptCocreatePresenter feedAcceptCocreatePresenter3 = (FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0;
                IFeedBottomBtnAbility iFeedBottomBtnAbility = feedAcceptCocreatePresenter3.a;
                if (iFeedBottomBtnAbility != null) {
                    zIsShowing = iFeedBottomBtnAbility.isShowing();
                } else if (feedAcceptCocreatePresenter3.getView().getVisibility() == 0 && (viewGroupLIZ = C2146908Mm.LIZ(((FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0).getView())) != null && viewGroupLIZ.getVisibility() == 0) {
                    zIsShowing = true;
                } else {
                    zIsShowing = false;
                }
                Aweme aweme2 = ((FeedAcceptCocreatePresenter) aObjectS157S0100000_19.l0).videoItemParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (zIsShowing) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_success", str);
                String aid = aweme2.getAid();
                if (aid == null) {
                    aid = "";
                }
                linkedHashMap.put("group_id", aid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("co_creator_accept_show_result", linkedHashMap, "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorHelper", "mobShowAcceptCoCreatorEvent", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
            }
        }
    }
}
