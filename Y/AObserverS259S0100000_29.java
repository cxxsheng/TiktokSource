package Y;

import X.AbstractC1394380mHR;
import X.C09BC;
import X.C0RKJ;
import X.C0SY5;
import X.C0SYB;
import X.C0YC6;
import X.C1020003s3;
import X.C1044620dBJ;
import X.C1075890dzk;
import X.C1076240e0J;
import X.C1214150hak;
import X.C1276160jCl;
import X.C1348180l4v;
import X.C1348190l4w;
import X.C1348690l5k;
import X.C1351240l9r;
import X.C1353540lDZ;
import X.C1354840lFf;
import X.C1361130lPo;
import X.C1361140lPp;
import X.C1363740lU1;
import X.C1363830lUA;
import X.C1365560lWx;
import X.C1366810lYy;
import X.C1366840lZ1;
import X.C1366880lZ5;
import X.C1366950lZC;
import X.C1367150lZW;
import X.C1369710lde;
import X.C1374810lls;
import X.C1374850llw;
import X.C1375450lmu;
import X.C1377120lpb;
import X.C1377180lph;
import X.C1383950m0c;
import X.C1384110m0s;
import X.C1384180m0z;
import X.C1386960m5T;
import X.C1387960m75;
import X.C1393390mFq;
import X.C1396810mLM;
import X.C1396840mLP;
import X.C1396850mLQ;
import X.C1396870mLS;
import X.C1396880mLT;
import X.C1396890mLU;
import X.C1396910mLW;
import X.C1396930mLY;
import X.C1399090mP2;
import X.C1399250mPI;
import X.C1401650mTA;
import X.C1402130mTw;
import X.C1402540mUb;
import X.C1655810t56;
import X.C1667170tNQ;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1690670tzK;
import X.C1690690tzM;
import X.C1822560xQ3;
import X.C1853500yDx;
import X.C1913680zn1;
import X.C19452010wl;
import X.C1DRD;
import X.C20613015eX;
import X.C21401218iN;
import X.C21629519e6;
import X.C2235331CUe;
import X.C424940Gef;
import X.C427720Gj9;
import X.C567970M9g;
import X.C739500Ssr;
import X.C816770VuC;
import X.C8244033v;
import X.InterfaceC1361680lQh;
import X.InterfaceC1366860lZ3;
import X.InterfaceC1367340lZp;
import X.InterfaceC1400690mRc;
import X.InterfaceC1658360t9D;
import X.RunnableC1357010lJA;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedLruCache;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.performance.AbsComponentLifecyclePlugin;
import com.bytedance.locallife.dito.plugin.DitoComponentStaticsPlugin;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.presenter.widget.AggregatedSlidePresenter;
import com.ss.android.ugc.aweme.aggregation.story.presenter.LightningBottomRecordGuideActionPresenter;
import com.ss.android.ugc.aweme.aggregation.viewholder.extend.AggregatedListHolderExtend;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardView;
import com.ss.android.ugc.aweme.bigcard.pagerview.RecommendUserLargeCardView;
import com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter;
import com.ss.android.ugc.aweme.closefriends.feed.ui.FeedCloseFriendsMomentTagPresenter;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedConstraintLayout;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.livephoto.StoryMomentLivePhotoPinchPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceInviteDialogFragment;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedComponentSizeReportPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.homepage.bubble.BubbleTabStatusManager;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFScrollGestureMobComponent;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interaction.barrage.BarrageListView;
import com.ss.android.ugc.aweme.interaction.barrage.BaseBarrageItemView;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarrageViewHolderExtend;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightNameSwitcher;
import com.ss.android.ugc.aweme.memories.component.bottom.MemoriesBottomUIComponent;
import com.ss.android.ugc.aweme.memories.component.data.MemoriesDataComponent;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailComponent;
import com.ss.android.ugc.aweme.memories.component.top.MemoriesTopUIComponent;
import com.ss.android.ugc.aweme.memories.player.BaseMemoriesPlayerView;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesAdapter;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoBelowBarPresenter;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import com.ss.android.ugc.aweme.poi.nearby.card.PoiDetailCardVideoModulePresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.videocover.presenter.SelfVideoCoverPreviewPresenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentPreviewConfigBottomPanel;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.BottomBtnPresenter;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.incentive_social.goldlike.viewmodel.GoldLikePresenter;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import my.maya.sdk.xrtc.business.effect.XRBeautyPanel;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class AObserverS259S0100000_29 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$72(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Face2FaceInviteDialogFragment) aObserverS259S0100000_29.l0).lambda$onClick$2((LiveDataWrapper) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
            case NitaOptAB.OPEN_ALL /* 127 */:
                onChanged$127(this, obj);
                break;
            case 128:
                onChanged$128(this, obj);
                break;
            case 129:
                onChanged$129(this, obj);
                break;
            case 130:
                onChanged$130(this, obj);
                break;
            case 131:
                onChanged$131(this, obj);
                break;
            case 132:
                onChanged$132(this, obj);
                break;
        }
    }

    public static final void onChanged$18(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((GoodsDetailDialogFragment) aObserverS259S0100000_29.l0).xV();
    }

    public static final void onChanged$75(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Face2FaceAddFriendActivity) aObserverS259S0100000_29.l0).Y3();
    }

    public AObserverS259S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String it = (String) obj;
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS259S0100000_29.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.LJIIIZ(it);
    }

    public static final void onChanged$10(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).LJIIIZ();
    }

    public static final void onChanged$11(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).LJIIIZ();
    }

    public static final void onChanged$113(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1386960m5T) aObserverS259S0100000_29.l0).LIZJ(1);
    }

    public static final void onChanged$119(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).f11577t = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$122(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).longValue();
        ((PaymentPreviewConfigBottomPanel) aObserverS259S0100000_29.l0).closeAnimThenDismiss();
    }

    public static final void onChanged$127(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        C1396890mLU c1396890mLU = (C1396890mLU) aObserverS259S0100000_29.l0;
        c1396890mLU.Z(c1396890mLU.d);
    }

    public static final void onChanged$15(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObserverS259S0100000_29.l0;
        goodsDetailBizContainerFragment.kX(goodsDetailBizContainerFragment.x2);
    }

    public static final void onChanged$2(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String it = (String) obj;
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS259S0100000_29.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.LJIIJJI(it);
    }

    public static final void onChanged$23(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((C1387960m75) aObserverS259S0100000_29.l0).LIZ.handlePause(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$25(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Boolean) obj).booleanValue();
        ((AggregatedSlidePresenter) aObserverS259S0100000_29.l0).getClass();
    }

    public static final void onChanged$3(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String it = (String) obj;
        DefaultPlayController defaultPlayController = (DefaultPlayController) aObserverS259S0100000_29.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        defaultPlayController.LJIIL(it);
    }

    public static final void onChanged$30(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1075890dzk event = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJIFFI(event);
    }

    public static final void onChanged$35(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        ((MateSingleUserCardView) aObserverS259S0100000_29.l0).getClass();
    }

    public static final void onChanged$36(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((RecommendUserLargeCardView) aObserverS259S0100000_29.l0).y = ((Number) obj).intValue();
    }

    public static final void onChanged$40(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FeedCloseFriendsMomentTagPresenter) aObserverS259S0100000_29.l0).V();
        }
    }

    public static final void onChanged$50(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        PlayerEvent it = (PlayerEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1396930mLY) aObserverS259S0100000_29.l0).o = it.LIZ;
    }

    public static final void onChanged$55(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        ((MomentPageTopLayoutPresenter) aObserverS259S0100000_29.l0).a0();
    }

    public static final void onChanged$58(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        ((C1396870mLS) aObserverS259S0100000_29.l0).c0();
    }

    public static final void onChanged$6(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((AbsComponentLifecyclePlugin) aObserverS259S0100000_29.l0).getClass();
    }

    public static final void onChanged$67(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).W();
        }
    }

    public static final void onChanged$68(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).W();
        }
    }

    public static final void onChanged$74(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Face2FaceAddFriendActivity face2FaceAddFriendActivity = (Face2FaceAddFriendActivity) aObserverS259S0100000_29.l0;
        face2FaceAddFriendActivity.getClass();
        C427720Gj9.LIZ(face2FaceAddFriendActivity, (LiveDataWrapper) obj);
    }

    public static final void onChanged$78(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1361140lPp c1361140lPp = (C1361140lPp) aObserverS259S0100000_29.l0;
        if (c1361140lPp.c) {
            c1361140lPp.a.setValue(Unit.INSTANCE);
        }
    }

    public static final void onChanged$79(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((VideoViewHolder) aObserverS259S0100000_29.l0).S.handlePause(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$81(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((FeedComponentSizeReportPresenter) aObserverS259S0100000_29.l0).b = false;
    }

    public static final void onChanged$82(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((FeedComponentSizeReportPresenter) aObserverS259S0100000_29.l0).c = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$88(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((C1366950lZC) aObserverS259S0100000_29.l0).g.setText((String) obj);
    }

    public static final void onChanged$9(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).LJIIIZ();
    }

    public static final void onChanged$90(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
        barragePresenter.e0(barragePresenter.q);
    }

    public static final void onChanged$91(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
        barragePresenter.e0(barragePresenter.q);
    }

    public static final void onChanged$95(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((BarragePresenter) aObserverS259S0100000_29.l0).d0(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$96(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((BarragePresenter) aObserverS259S0100000_29.l0).d0(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$104(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesBottomUIComponent) aObserverS259S0100000_29.l0).setState(new ALambdaS913S0100000_29(it, (Pair<Integer, String>) 398));
    }

    public static final void onChanged$105(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesDataComponent) aObserverS259S0100000_29.l0).A0();
        ((MemoriesDataComponent) aObserverS259S0100000_29.l0).B0();
    }

    public static final void onChanged$106(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesThumbnailComponent) aObserverS259S0100000_29.l0).setState(new ALambdaS913S0100000_29(it, (Pair<Integer, String>) 425));
    }

    public static final void onChanged$107(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesThumbnailComponent) aObserverS259S0100000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(124));
    }

    public static final void onChanged$108(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((MemoriesThumbnailComponent) aObserverS259S0100000_29.l0).setState(new ALambdaS43S0001000_29(((Number) obj).intValue(), 12));
    }

    public static final void onChanged$109(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MemoriesTopUIComponent) aObserverS259S0100000_29.l0).setState(new ALambdaS913S0100000_29(it, (Pair<Integer, String>) 441));
    }

    public static final void onChanged$110(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((BaseMemoriesPlayerView) aObserverS259S0100000_29.l0).LJJIIZI();
        ((BaseMemoriesPlayerView) aObserverS259S0100000_29.l0).LJJIJ();
    }

    public static final void onChanged$111(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder iFeedViewHolderLIZJ = ((MemoriesPlayerView) aObserverS259S0100000_29.l0).LIZJ();
        if (iFeedViewHolderLIZJ != null) {
            iFeedViewHolderLIZJ.handlePageResume();
        }
    }

    public static final void onChanged$115(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        View view = ((PinchVideoBelowBarPresenter) aObserverS259S0100000_29.l0).f11566m;
        if (view != null) {
            if (zBooleanValue) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$118(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Number) obj).intValue() == 2) {
            ((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).s = true;
        }
    }

    public static final void onChanged$12(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int i;
        Boolean isShowErrorView = (Boolean) obj;
        LinearLayout linearLayout = ((GoodsShelvesContentFragment) aObserverS259S0100000_29.l0).n;
        if (linearLayout != null) {
            Intrinsics.checkNotNullExpressionValue(isShowErrorView, "isShowErrorView");
            if (isShowErrorView.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    public static final void onChanged$120(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        LinearLayout linearLayout = ((PoiDetailCardVideoModulePresenter) aObserverS259S0100000_29.l0).v;
        if (linearLayout != null) {
            if (zBooleanValue) {
                i = 4;
            } else {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
    }

    public static final void onChanged$121(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        TextView textView = ((SelfVideoCoverPreviewPresenter) aObserverS259S0100000_29.l0).a;
        if (textView != null) {
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    public static final void onChanged$13(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int iOptInt = ((JSONObject) obj).optInt("state");
        ((GoodsDetailBizContainerFragment) aObserverS259S0100000_29.l0).x2 = Integer.valueOf(iOptInt);
        ((GoodsDetailBizContainerFragment) aObserverS259S0100000_29.l0).kX(Integer.valueOf(iOptInt));
    }

    public static final void onChanged$131(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Number) obj).intValue() == 2) {
            ((C1363830lUA) aObserverS259S0100000_29.l0).getClass();
        }
    }

    public static final void onChanged$16(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getFirst()).intValue() == 1) {
            GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = (GoodsDetailBizContainerFragment) aObserverS259S0100000_29.l0;
            goodsDetailBizContainerFragment.kX(goodsDetailBizContainerFragment.x2);
        }
    }

    public static final void onChanged$17(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Boolean) obj).booleanValue();
        CustomBottomBehavior<View> customBottomBehavior = ((GoodsDetailDialogFragment) aObserverS259S0100000_29.l0).F;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    public static final void onChanged$20(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        QLiveData<ICommonHorizonView> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        C1655810t56 c1655810t56 = ((C1387960m75) aObserverS259S0100000_29.l0).LIZJ;
        if (c1655810t56 != null && (qLiveData = c1655810t56.K) != null) {
            qLiveData.setValue(it);
        }
    }

    public static final void onChanged$21(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        QLiveData<Object> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        C1655810t56 c1655810t56 = ((C1387960m75) aObserverS259S0100000_29.l0).LIZJ;
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3554J) != null) {
            qLiveData.setValue(it);
        }
    }

    public static final void onChanged$24(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        QLiveData<Integer> qLiveData;
        int iIntValue = ((Number) obj).intValue();
        FeedItemFragmentVM feedItemFragmentVM = ((C1387960m75) aObserverS259S0100000_29.l0).LIZIZ;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H3) != null) {
            qLiveData.setValue(Integer.valueOf(iIntValue));
        }
    }

    public static final void onChanged$27(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<Boolean, Integer>> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.Q4) != null) {
            qLiveData.setValue(it);
        }
    }

    public static final void onChanged$38(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CloseFriendsMomentPhotosPresenter) aObserverS259S0100000_29.l0).Y("", false);
        }
    }

    public static final void onChanged$41(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        ((C1396910mLW) aObserverS259S0100000_29.l0).Z();
        float fLJ = MomentUtilsInnerKt.LJ();
        MomentRoundedConstraintLayout momentRoundedConstraintLayout = ((C1396910mLW) aObserverS259S0100000_29.l0).n;
        if (momentRoundedConstraintLayout != null) {
            momentRoundedConstraintLayout.setRadius((int) fLJ);
        }
    }

    public static final void onChanged$46(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        ((CloseFriendsBasePhotoPresenter) aObserverS259S0100000_29.l0).f0();
        float fZ = ((CloseFriendsBasePhotoPresenter) aObserverS259S0100000_29.l0).Z();
        MomentRoundedImageView momentRoundedImageView = ((CloseFriendsBasePhotoPresenter) aObserverS259S0100000_29.l0).n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setRadius(fZ);
        }
    }

    public static final void onChanged$49(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MomentRoundedImageView momentRoundedImageView = ((C1396850mLQ) aObserverS259S0100000_29.l0).n;
        if (momentRoundedImageView != null) {
            momentRoundedImageView.setVisibility(8);
        }
    }

    public static final void onChanged$5(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        DitoCubeListenerPlugin listener = (DitoCubeListenerPlugin) aObserverS259S0100000_29.l0;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Cube.LIZ.remove(listener);
    }

    public static final void onChanged$56(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1658360t9D interfaceC1658360t9D = ((StoryMomentLivePhotoPinchPresenter) aObserverS259S0100000_29.l0).q;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.Uj0("CoverShow");
        }
    }

    public static final void onChanged$57(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1658360t9D interfaceC1658360t9D = ((StoryMomentLivePhotoPinchPresenter) aObserverS259S0100000_29.l0).q;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.Uj0("CoverHide");
        }
    }

    public static final void onChanged$62(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1673830tYA<Boolean> c1673830tYA;
        ((Boolean) obj).booleanValue();
        C1673740tY1 c1673740tY1 = ((C21401218iN) aObserverS259S0100000_29.l0).LJFF;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.w) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
    }

    public static final void onChanged$65(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Number) obj).intValue() == 2) {
            ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).F = true;
        }
    }

    public static final void onChanged$69(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObserverS259S0100000_29.l0;
        int i = C1351240l9r.S;
        c1351240l9r.getClass();
        if (((Integer) obj).intValue() == 0) {
            c1351240l9r.x = false;
        }
    }

    public static final void onChanged$73(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Face2FaceAddFriendActivity face2FaceAddFriendActivity = (Face2FaceAddFriendActivity) aObserverS259S0100000_29.l0;
        Boolean bool = (Boolean) obj;
        face2FaceAddFriendActivity.getClass();
        if (bool != null && bool.booleanValue()) {
            face2FaceAddFriendActivity.finish();
        }
    }

    public static final void onChanged$77(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Face2FaceAddFriendActivity face2FaceAddFriendActivity = (Face2FaceAddFriendActivity) aObserverS259S0100000_29.l0;
        face2FaceAddFriendActivity.getClass();
        C1361130lPo.LIZ(face2FaceAddFriendActivity).d.setValue(Integer.valueOf(((Integer) obj).intValue()));
    }

    public static final void onChanged$84(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Number) obj).intValue() == 0) {
            ((BubbleTabStatusManager) aObserverS259S0100000_29.l0).LIZ("onMainPageChange");
        }
    }

    public static final void onChanged$97(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        BarrageListView barrageListView = ((BarragePresenter) aObserverS259S0100000_29.l0).f10928m;
        if (barrageListView != null) {
            barrageListView.LJII();
        }
    }

    public static final void onChanged$0(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Triple triple = (Triple) obj;
        ((DefaultPlayController) aObserverS259S0100000_29.l0).LJIILL(((Number) triple.getFirst()).longValue(), ((Boolean) triple.getSecond()).booleanValue(), ((Boolean) triple.getThird()).booleanValue(), false);
    }

    public static final void onChanged$103(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        final int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            ((HighlightNameSwitcher) aObserverS259S0100000_29.l0).LIZ.setAlpha(0.0f);
            return;
        }
        ((HighlightNameSwitcher) aObserverS259S0100000_29.l0).LIZ.setAlpha(1.0f);
        final HighlightNameSwitcher highlightNameSwitcher = (HighlightNameSwitcher) aObserverS259S0100000_29.l0;
        List<EpisodeHighlight> list = highlightNameSwitcher.LJ;
        if (list == null || iIntValue > list.size()) {
            return;
        }
        TimonTransmit.android_view_View_post(highlightNameSwitcher.LIZ, new Runnable() { // from class: X.0lPW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                highlightNameSwitcher.LIZ.smoothScrollToPosition(iIntValue + 1);
            }
        });
    }

    public static final void onChanged$112(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                ((MemoriesPlayerView) aObserverS259S0100000_29.l0).h.LIZLLL.feedPlayerContext().LJ().hidePlayIcon();
                return;
            }
            return;
        }
        ((MemoriesPlayerView) aObserverS259S0100000_29.l0).h.LIZLLL.feedPlayerContext().LJ().showPlayIcon();
    }

    public static final void onChanged$114(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Number) obj).intValue() == 0) {
            MemoriesAdapter memoriesAdapter = ((C1386960m5T) aObserverS259S0100000_29.l0).g;
            if (memoriesAdapter != null) {
                memoriesAdapter.LLLLLLZ();
            }
            MemoriesPlayerView memoriesPlayerView = ((C1386960m5T) aObserverS259S0100000_29.l0).f3300t;
            if (memoriesPlayerView != null) {
                memoriesPlayerView.LJJJ(PlaceholderAweme.StatusType.REQUEST_PERMISSION);
            }
        }
    }

    public static final void onChanged$116(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        if (!C21629519e6.LJJIFFI(((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).j)) {
            final FeedPinchPresenterV2 feedPinchPresenterV2 = (FeedPinchPresenterV2) aObserverS259S0100000_29.l0;
            feedPinchPresenterV2.A = false;
            View view = feedPinchPresenterV2.f11576m;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0lCw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        feedPinchPresenterV2.A = true;
                    }
                }, 400L);
            }
            IPinchViewModel iPinchViewModel = ((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).o;
            if (iPinchViewModel != null) {
                iPinchViewModel.VJ(false);
            }
        }
    }

    public static final void onChanged$124(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C20613015eX c20613015eX = (C20613015eX) aObserverS259S0100000_29.l0;
        c20613015eX.r = zBooleanValue;
        c20613015eX.tryMobFeedButtonShow(true);
        if (zBooleanValue) {
            C20613015eX c20613015eX2 = (C20613015eX) aObserverS259S0100000_29.l0;
            VideoItemParams videoItemParams = c20613015eX2.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-720724515(...)");
            C816770VuC.LIZLLL(c20613015eX2, videoItemParams);
            return;
        }
        View view = ((C20613015eX) aObserverS259S0100000_29.l0).o;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final void onChanged$125(AObserverS259S0100000_29 aObserverS259S0100000_29, Object awemeId) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        VideoItemParams videoItemParams = ((GoldLikePresenter) aObserverS259S0100000_29.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(awemeId, aid)) {
            ((GoldLikePresenter) aObserverS259S0100000_29.l0).T();
        }
    }

    public static final void onChanged$126(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).intValue();
        C1396880mLT c1396880mLT = (C1396880mLT) aObserverS259S0100000_29.l0;
        MomentResizeUtil.LJFF(c1396880mLT.n, c1396880mLT.d.mFeedContext.feedViewPagerContext().LJFF(), c1396880mLT.a.LJI);
        MomentRoundedConstraintLayout momentRoundedConstraintLayout = ((C1396880mLT) aObserverS259S0100000_29.l0).n;
        if (momentRoundedConstraintLayout != null) {
            momentRoundedConstraintLayout.setRadius((int) MomentUtilsInnerKt.LJII());
        }
    }

    public static final void onChanged$128(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1367150lZW c1367150lZW = (C1367150lZW) aObserverS259S0100000_29.l0;
        Pair pair = (Pair) obj;
        c1367150lZW.getClass();
        if (pair.getFirst() != null) {
            c1367150lZW.LIZ(false);
            if (!c1367150lZW.g.LLLLLJLJLL((FilterBean) pair.getFirst())) {
                c1367150lZW.k = (FilterBean) pair.getFirst();
            } else {
                c1367150lZW.LIZIZ((FilterBean) pair.getFirst());
            }
        }
    }

    public static final void onChanged$130(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        View videoView;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C1363830lUA) aObserverS259S0100000_29.l0).videoItemParams.forwardOriginAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(it, aid) && ((C1363830lUA) aObserverS259S0100000_29.l0).hasBind() && (videoView = ((C1363830lUA) aObserverS259S0100000_29.l0).getVideoView()) != null) {
            final C1363830lUA c1363830lUA = (C1363830lUA) aObserverS259S0100000_29.l0;
            TimonTransmit.android_view_View_postDelayed(videoView, new Runnable() { // from class: X.0lCf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1363830lUA.getClass();
                }
            }, 500L);
        }
    }

    public static final void onChanged$132(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1363830lUA c1363830lUA;
        Float f;
        if (!((Boolean) obj).booleanValue() && (f = (c1363830lUA = (C1363830lUA) aObserverS259S0100000_29.l0).r) != null) {
            float fFloatValue = f.floatValue();
            View videoView = c1363830lUA.getVideoView();
            if (videoView != null) {
                videoView.setTranslationY(fFloatValue);
            }
            ((C1363830lUA) aObserverS259S0100000_29.l0).r = null;
        }
    }

    public static final void onChanged$14(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        InterfaceC1361680lQh<View> interfaceC1361680lQh;
        CustomBottomBehavior customBottomBehaviorS0;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iIntValue = ((Number) it.getFirst()).intValue();
        if ((iIntValue != 1 && iIntValue != 2 && iIntValue != 3) || (interfaceC1361680lQh = ((GoodsDetailBizContainerFragment) aObserverS259S0100000_29.l0).H2) == null || (customBottomBehaviorS0 = interfaceC1361680lQh.S0()) == null) {
            return;
        }
        customBottomBehaviorS0.d = 1;
    }

    public static final void onChanged$19(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        int iIntValue = ((Number) obj).intValue();
        FeedItemFragmentVM feedItemFragmentVM = ((C1387960m75) aObserverS259S0100000_29.l0).LIZIZ;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.H3) != null) {
            qLiveData2.postValue(Integer.valueOf(iIntValue));
        }
        C1655810t56 c1655810t56 = ((C1387960m75) aObserverS259S0100000_29.l0).LIZJ;
        if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
            qLiveData.postValue(Integer.valueOf(iIntValue));
        }
    }

    public static final void onChanged$28(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedVM2;
        QLiveData<Boolean> qLiveData2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM2 = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData2 = feedVM2.R4) != null) {
            qLiveData2.setValue(Boolean.valueOf(zBooleanValue));
        }
        IFeedViewHolder iFeedViewHolderLJJ2 = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ2 != null && (feedVM = iFeedViewHolderLJJ2.getFeedVM()) != null && (qLiveData = feedVM.i5) != null) {
            qLiveData.postValue(Boolean.valueOf(!zBooleanValue));
        }
    }

    public static final void onChanged$29(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        IFeedViewHolder iFeedViewHolderLJJ;
        FeedItemFragmentVM feedVM;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it, "onTopPageChanged") && (iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ()) != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.s5) != null) {
            qLiveData.setValue("onTopPageChanged");
        }
    }

    public static final void onChanged$31(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        ((Number) obj).intValue();
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.A5) != null) {
            qLiveData.postValue(1);
        }
    }

    public static final void onChanged$32(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        ((Number) obj).intValue();
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.z5) != null) {
            qLiveData.postValue(1);
        }
    }

    public static final void onChanged$33(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        ((Number) obj).intValue();
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.B5) != null) {
            qLiveData.postValue(1);
        }
    }

    public static final void onChanged$34(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IFeedViewHolder iFeedViewHolderLJJ = ((AggregatedListHolderExtend) aObserverS259S0100000_29.l0).LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.v6) != null) {
            qLiveData.setValue(Boolean.valueOf(zBooleanValue));
        }
    }

    public static final void onChanged$37(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((CloseFriendsMomentPhotosPresenter) aObserverS259S0100000_29.l0).n = System.nanoTime();
            CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter = (CloseFriendsMomentPhotosPresenter) aObserverS259S0100000_29.l0;
            closeFriendsMomentPhotosPresenter.getClass();
            closeFriendsMomentPhotosPresenter.s = false;
            closeFriendsMomentPhotosPresenter.Y("feed_slide", true);
            return;
        }
        CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter2 = (CloseFriendsMomentPhotosPresenter) aObserverS259S0100000_29.l0;
        closeFriendsMomentPhotosPresenter2.r = false;
        closeFriendsMomentPhotosPresenter2.s = true;
        closeFriendsMomentPhotosPresenter2.n = 0L;
    }

    public static final void onChanged$39(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((CloseFriendsMomentPhotosPresenter) aObserverS259S0100000_29.l0).j;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            c1853500yDx.LJIIIZ(authorUid, aid);
        }
    }

    public static final void onChanged$42(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        ((Number) obj).intValue();
        C1399090mP2 c1399090mP2 = (C1399090mP2) aObserverS259S0100000_29.l0;
        if (c1399090mP2.r && (c1401650mTA = c1399090mP2.a.LIZIZ) != null && (qArchLiveData = c1401650mTA.a) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            ((C1399090mP2) aObserverS259S0100000_29.l0).c0();
            C1399090mP2 c1399090mP22 = (C1399090mP2) aObserverS259S0100000_29.l0;
            c1399090mP22.s = true;
            c1399090mP22.a0("continue");
        }
    }

    public static final void onChanged$45(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((CloseFriendsBasePhotoPresenter) aObserverS259S0100000_29.l0).l;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            c1853500yDx.LJIIIZ(authorUid, aid);
        }
    }

    public static final void onChanged$51(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        Intrinsics.checkNotNullParameter(it, "it");
        final MomentRoundedImageView momentRoundedImageView = ((C1396840mLP) aObserverS259S0100000_29.l0).n;
        if (momentRoundedImageView != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = momentRoundedImageView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = momentRoundedImageView.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                final Function0 function0 = null;
                duration.setListener(new AnimatorListenerAdapter() { // from class: X.0mLN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        momentRoundedImageView.setVisibility(8);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        }
    }

    public static final void onChanged$53(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        IPinchViewModel iPinchViewModel;
        Intrinsics.checkNotNullParameter(it, "it");
        ISimPlayer iSimPlayerLLIIJLIL = ((C1399250mPI) aObserverS259S0100000_29.l0).d.mFeedContext.feedPlayerContext().LJIIJ().LLIIJLIL();
        C1399250mPI c1399250mPI = (C1399250mPI) aObserverS259S0100000_29.l0;
        boolean z = true;
        if (!c1399250mPI.u && ((iPinchViewModel = c1399250mPI.C) == null || !iPinchViewModel.XA0())) {
            z = false;
        }
        iSimPlayerLLIIJLIL.setLoop(z);
        MomentUtilsInnerKt.LJIILIIL();
    }

    public static final void onChanged$54(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        C1399250mPI c1399250mPI = (C1399250mPI) aObserverS259S0100000_29.l0;
        if (!c1399250mPI.u) {
            IPinchViewModel iPinchViewModel = c1399250mPI.C;
            if ((iPinchViewModel != null && iPinchViewModel.XA0()) || (feedItemFragmentVM = ((C1399250mPI) aObserverS259S0100000_29.l0).i) == null || (qLiveData = feedItemFragmentVM.s5) == null) {
                return;
            }
            qLiveData.setValue("auto_play_completed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$59(Y.AObserverS259S0100000_29 r1, java.lang.Object r2) {
        /*
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.Object r0 = r1.l0
            X.0mLM r0 = (X.C1396810mLM) r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.d
            X.0tB6 r0 = r0.mFeedContext
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = r0.LJIIJ()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r2 = r0.LLIIJLIL()
            java.lang.Object r0 = r1.l0
            X.0mLM r0 = (X.C1396810mLM) r0
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r0.n
            if (r0 == 0) goto L2c
            boolean r1 = r0.XA0()
            r0 = 1
            if (r1 != r0) goto L2c
        L28:
            r2.setLoop(r0)
            return
        L2c:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS259S0100000_29.onChanged$59(Y.AObserverS259S0100000_29, java.lang.Object):void");
    }

    public static final void onChanged$60(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(it, "it");
        IPinchViewModel iPinchViewModel = ((C1396810mLM) aObserverS259S0100000_29.l0).n;
        if ((iPinchViewModel != null && iPinchViewModel.XA0()) || (feedItemFragmentVM = ((C1396810mLM) aObserverS259S0100000_29.l0).i) == null || (qLiveData = feedItemFragmentVM.s5) == null) {
            return;
        }
        qLiveData.setValue("auto_play_completed");
    }

    public static final void onChanged$61(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getSecond()).intValue() == 0 && (c1673740tY1 = ((C21401218iN) aObserverS259S0100000_29.l0).LJFF) != null && (c1673830tYA = c1673740tY1.u) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$63(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        Aweme aweme;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.forwardOriginAweme) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(it, aid) && ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).hasBind()) {
            ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).F = true;
        }
    }

    public static final void onChanged$64(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ISimPlayer.IPlayState playState;
        if (!((Boolean) obj).booleanValue()) {
            VideoItemParams videoItemParams = ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).videoItemParams;
            if (videoItemParams != null && videoItemParams.LJI() == 2) {
                C1690690tzM.LIZJ().getClass();
                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                if (iSimPlayerLJI == null || (playState = iSimPlayerLJI.getPlayState()) == null || playState.getState() != 3) {
                    return;
                }
            } else {
                return;
            }
        }
        ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).F = true;
    }

    public static final void onChanged$66(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        Aweme aweme;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoItemParams videoItemParams = ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.forwardOriginAweme) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C1020003s3.LIZ(it, aid) && ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).hasBind()) {
            ((FeedLongPressFastSpeedPresenter) aObserverS259S0100000_29.l0).F = true;
        }
    }

    public static final void onChanged$8(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator<C1913680zn1> it2 = ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).f.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ = Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    public static final void onChanged$80(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((QuestionPresenter) aObserverS259S0100000_29.l0).U(true);
            String aid = ((QuestionPresenter) aObserverS259S0100000_29.l0).videoItemParams.getAweme().getAid();
            if (aid != null) {
                C1667170tNQ.LIZJ.add(aid);
            }
        }
    }

    public static final void onChanged$83(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedLittleBellPresenter) aObserverS259S0100000_29.l0).hasBind()) {
            ((ValueAnimator) ((FeedLittleBellPresenter) aObserverS259S0100000_29.l0).g.getValue()).cancel();
            ((FeedLittleBellPresenter) aObserverS259S0100000_29.l0).getView().setAlpha(1.0f);
        }
    }

    public static final void onChanged$85(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        boolean z;
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MFScrollGestureMobComponent mFScrollGestureMobComponent = (MFScrollGestureMobComponent) aObserverS259S0100000_29.l0;
        Integer num = mFScrollGestureMobComponent.d;
        if (mFScrollGestureMobComponent.c && num != null) {
            if (((Number) it.getFirst()).intValue() >= num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            mFScrollGestureMobComponent.i = z;
        }
    }

    public static final void onChanged$93(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        QLiveData<C1353540lDZ> qLiveData;
        C1353540lDZ value;
        C1348180l4v barrageVisibleLiveData = (C1348180l4v) obj;
        Intrinsics.checkNotNullParameter(barrageVisibleLiveData, "barrageVisibleLiveData");
        C1348190l4w c1348190l4w = ((BarragePresenter) aObserverS259S0100000_29.l0).o;
        if (c1348190l4w != null && (qLiveData = c1348190l4w.a) != null && (value = qLiveData.getValue()) != null && !value.LIZ) {
            return;
        }
        VideoItemParams videoItemParams = ((BarragePresenter) aObserverS259S0100000_29.l0).q;
        if (videoItemParams != null) {
            videoItemParams.LJJLIIIJLJLI(barrageVisibleLiveData.LIZ);
        }
        BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
        barragePresenter.e0(barragePresenter.q);
    }

    public static final void onChanged$94(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        Aweme aweme;
        C09BC c09bc = (C09BC) obj;
        Object obj2 = c09bc.LIZIZ;
        String aid2 = null;
        if (obj2 == null) {
            obj2 = null;
        }
        C1354840lFf c1354840lFf = (C1354840lFf) obj2;
        if (c1354840lFf != null && (aweme = c1354840lFf.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(c09bc.LIZ, "update_feeds_anchor")) {
            Aweme aweme2 = ((BarragePresenter) aObserverS259S0100000_29.l0).j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (TextUtils.equals(aid2, aid)) {
                BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
                barragePresenter.e0(barragePresenter.q);
            }
        }
    }

    public static final void onChanged$99(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        BarragePresenter barragePresenter;
        C1384180m0z c1384180m0z;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BarragePresenter barragePresenter2 = (BarragePresenter) aObserverS259S0100000_29.l0;
        barragePresenter2.f10929t = zBooleanValue;
        if (!TextUtils.isEmpty(barragePresenter2.h) && (c1384180m0z = (barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0).n) != null && (str = barragePresenter.h) != null) {
            c1384180m0z.e.remove(str);
        }
        BarragePresenter barragePresenter3 = (BarragePresenter) aObserverS259S0100000_29.l0;
        if (barragePresenter3.f10929t) {
            barragePresenter3.s = true;
            barragePresenter3.f10929t = false;
            BarragePresenter barragePresenter4 = (BarragePresenter) aObserverS259S0100000_29.l0;
            barragePresenter4.e0(barragePresenter4.q);
        }
    }

    public static final void onChanged$101(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String str;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            str = c09bc.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "key_last_read_view_dismiss")) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = (PenetrateTouchRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((BarragePresenter) aObserverS259S0100000_29.l0).getQContext().getUiManager().rootView(), R.id.jm);
            if (penetrateTouchRelativeLayout != null) {
                final BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
                penetrateTouchRelativeLayout.LJIILIIL(0, "dismissFamiliarLastRead");
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(penetrateTouchRelativeLayout, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lIz
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        IFeedViewHolder currentViewHolderP;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        VideoItemParams videoItemParams = barragePresenter.d;
                        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                            currentViewHolderP.openCleanMode(false);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        IFeedViewHolder currentViewHolderP;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        VideoItemParams videoItemParams = barragePresenter.d;
                        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                            currentViewHolderP.openCleanMode(false);
                        }
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((BarragePresenter) aObserverS259S0100000_29.l0).getQContext().getUiManager().rootView(), R.id.ik5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
    }

    public static final void onChanged$102(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        Aweme aweme;
        C1353540lDZ bullet = (C1353540lDZ) obj;
        Intrinsics.checkNotNullParameter(bullet, "bullet");
        VideoItemParams videoItemParams = ((BarrageViewHolderExtend) aObserverS259S0100000_29.l0).b;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (C1020003s3.LIZIZ(bullet.LIZIZ) || Objects.equals(bullet.LIZIZ, aid)) {
            BarrageViewHolderExtend barrageViewHolderExtend = (BarrageViewHolderExtend) aObserverS259S0100000_29.l0;
            boolean z = bullet.LIZ;
            barrageViewHolderExtend.getClass();
            if (C19452010wl.LIZIZ.LIZLLL().LJ()) {
                barrageViewHolderExtend.a.LJIIJJI.LIZ = z;
                VideoItemParams videoItemParams2 = barrageViewHolderExtend.b;
                if (videoItemParams2 != null) {
                    videoItemParams2.LJJLIIIJLJLI(z);
                }
            }
            ((BarrageViewHolderExtend) aObserverS259S0100000_29.l0).LJJ(bullet.LIZ);
        }
    }

    public static final void onChanged$117(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            if (((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).videoItemParams.LJI() == 2) {
                C1690690tzM.LIZJ().getClass();
                if (DPlayerFeedUtilsKt.LJI().getPlayState().getState() != 3) {
                    return;
                }
            } else {
                return;
            }
        }
        View videoView = ((FeedPinchPresenterV2) aObserverS259S0100000_29.l0).getVideoView();
        if (videoView != null) {
            final FeedPinchPresenterV2 feedPinchPresenterV2 = (FeedPinchPresenterV2) aObserverS259S0100000_29.l0;
            TimonTransmit.android_view_View_postDelayed(videoView, new Runnable() { // from class: X.0lCg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedPinchPresenterV2.s = true;
                }
            }, 500L);
        }
    }

    public static final void onChanged$22(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int iVq;
        C1348690l5k it = (C1348690l5k) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1387960m75 c1387960m75 = (C1387960m75) aObserverS259S0100000_29.l0;
        if (c1387960m75.LJIIJ && C21629519e6.LJJJIL(c1387960m75.LJIIIZ)) {
            StoryFeedViewModel storyFeedViewModel = ((C1387960m75) aObserverS259S0100000_29.l0).LJFF;
            if (storyFeedViewModel != null) {
                storyFeedViewModel.Xp(it.LIZIZ, it.LIZ);
            }
            C1387960m75 c1387960m752 = (C1387960m75) aObserverS259S0100000_29.l0;
            StoryFeedViewModel storyFeedViewModel2 = c1387960m752.LJFF;
            if (storyFeedViewModel2 != null) {
                iVq = storyFeedViewModel2.Vq(c1387960m752.LJIIIIZZ);
            } else {
                iVq = 0;
            }
            String str = it.LIZLLL;
            ((C1387960m75) aObserverS259S0100000_29.l0).LIZIZ(new C1075890dzk("on_progress_update", new C1076240e0J(iVq, it.LIZ, it.LIZIZ, str)));
        }
    }

    public static final void onChanged$44(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Object obj2 = ((C09BC) obj).LIZIZ;
        String aid = null;
        if (obj2 == null) {
            obj2 = null;
        }
        Boolean bool = (Boolean) obj2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid: ");
        Aweme aweme = ((C1402130mTw) aObserverS259S0100000_29.l0).l;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(", digg: ");
        sb.append(bool);
        sb.append(" Bottom Digg Presenter by data center");
        StringBuilderCache.release(sb);
        View view = ((C1402130mTw) aObserverS259S0100000_29.l0).n;
        if (view != null) {
            Intrinsics.checkNotNull(bool);
            view.setSelected(bool.booleanValue());
        }
    }

    public static final void onChanged$48(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        long jCurrentTimeMillis;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Aweme aweme = ((C1365560lWx) aObserverS259S0100000_29.l0).l;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pageSelectedLiveData: ");
            sb.append(zBooleanValue);
            sb.append(", aid: ");
            sb.append(aid);
            ALog.d("MomentMobPageShowPresenter", StringBuilderCache.release(sb));
            Map<String, Long> map = ((C1365560lWx) aObserverS259S0100000_29.l0).n;
            if (zBooleanValue) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = -1;
            }
            map.put(aid, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static final void onChanged$52(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        final MomentRoundedImageView momentRoundedImageView;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((Intrinsics.areEqual(it, "auto_play_completed") || Intrinsics.areEqual(it, "long_press_end")) && (momentRoundedImageView = ((C1396840mLP) aObserverS259S0100000_29.l0).n) != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = momentRoundedImageView.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            momentRoundedImageView.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = momentRoundedImageView.animate();
            if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                final Function0 function0 = null;
                duration.setListener(new AnimatorListenerAdapter() { // from class: X.0mLO
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        momentRoundedImageView.setVisibility(0);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        }
    }

    public static final void onChanged$7(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).f.clear();
        Collection<C1913680zn1> collectionValues = ((DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0).d.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "allComponentStats.values");
        DitoComponentStaticsPlugin ditoComponentStaticsPlugin = (DitoComponentStaticsPlugin) aObserverS259S0100000_29.l0;
        for (C1913680zn1 c1913680zn1 : collectionValues) {
            Long l = c1913680zn1.LIZ;
            if (l != null && l.longValue() > 0) {
                ditoComponentStaticsPlugin.f.add(c1913680zn1);
            }
            c1913680zn1.LIZIZ();
        }
    }

    public static final void onChanged$70(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        DetailFragment detailFragment = (DetailFragment) aObserverS259S0100000_29.l0;
        detailFragment.getClass();
        if ("on_ear_phone_unplug".equals(obj)) {
            Aweme aweme = detailFragment.n;
            if (aweme != null && aweme.isMeteor()) {
                return;
            }
            if (C1690670tzK.LJII().isPlaying()) {
                C1690670tzK.LJII().LJIIIZ();
                C0YC6.LIZIZ(detailFragment.n, "play", detailFragment.getFrom());
            } else {
                C0YC6.LIZIZ(detailFragment.n, "pause", detailFragment.getFrom());
            }
        }
    }

    public static final void onChanged$76(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Face2FaceAddFriendActivity face2FaceAddFriendActivity = (Face2FaceAddFriendActivity) aObserverS259S0100000_29.l0;
        face2FaceAddFriendActivity.getClass();
        if (((Boolean) obj).booleanValue()) {
            C1361130lPo.LIZ(face2FaceAddFriendActivity).a.setValue(Unit.INSTANCE);
            return;
        }
        if (face2FaceAddFriendActivity.isFinishing()) {
            return;
        }
        Intent intent = new Intent(face2FaceAddFriendActivity, (Class<?>) Face2FaceAddFriendActivity.class);
        intent.putExtra("restart_for_permission", true);
        Bundle extras = face2FaceAddFriendActivity.getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(face2FaceAddFriendActivity, intent);
        face2FaceAddFriendActivity.finish();
    }

    public static final void onChanged$86(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String strCurrentShowTab;
        boolean z;
        Triple it = (Triple) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((MFScrollGestureMobComponent) aObserverS259S0100000_29.l0).getClass();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            MFScrollGestureMobComponent mFScrollGestureMobComponent = (MFScrollGestureMobComponent) aObserverS259S0100000_29.l0;
            Integer num = mFScrollGestureMobComponent.e;
            if (mFScrollGestureMobComponent.c && num != null) {
                if (((Number) it.getFirst()).intValue() >= num.intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                mFScrollGestureMobComponent.i = z;
            }
        }
    }

    public static final void onChanged$98(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
        C1044620dBJ.LJJJLL(barragePresenter.f10928m, ((int) UIUtils.dip2Px(barragePresenter.a, 240.0f)) - iIntValue);
        BarrageListView barrageListView = ((BarragePresenter) aObserverS259S0100000_29.l0).f10928m;
        if (barrageListView != null) {
            float f = iIntValue;
            Iterator it = ((ArrayList) barrageListView.g).iterator();
            while (it.hasNext()) {
                BaseBarrageItemView baseBarrageItemView = (BaseBarrageItemView) it.next();
                if (C1214150hak.LIZ(baseBarrageItemView) == 0) {
                    baseBarrageItemView.i = (baseBarrageItemView.getMeasureHeight() - UIUtils.dip2Px(barrageListView.getContext(), 28.0f)) + f;
                } else {
                    baseBarrageItemView.i = f;
                }
            }
            barrageListView.n = f;
        }
    }

    public static final void onChanged$123(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ((Number) obj).longValue();
        if (!((BottomBtnPresenter) aObserverS259S0100000_29.l0).LLJJL().l) {
            if (((BottomBtnPresenter) aObserverS259S0100000_29.l0).LLJLIL()) {
                BottomBtnPresenter bottomBtnPresenter = (BottomBtnPresenter) aObserverS259S0100000_29.l0;
                FragmentActivity fragmentActivityActivity = bottomBtnPresenter.getQContext().activity();
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = bottomBtnPresenter.getQContext().appContext().getString(R.string.__res_0x7f116656);
                c1drd.LIZIZ(bottomBtnPresenter.getQContext().appContext().getString(R.string.__res_0x7f11666b), new ACListenerS553S0100000_29(bottomBtnPresenter, 5));
                c1drd.LIZ(bottomBtnPresenter.getQContext().appContext().getString(R.string.__res_0x7f11666a), new ACListenerS553S0100000_29(bottomBtnPresenter, 6));
                CreativeStyleDialogFactory.LIZ(fragmentActivityActivity, 1817, c1drd).show();
                return;
            }
            ((BottomBtnPresenter) aObserverS259S0100000_29.l0).LLJJL().f3312m.postValue(0L);
        }
    }

    public static final void onChanged$26(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        Integer numValueOf;
        Video video;
        if (((Boolean) obj).booleanValue()) {
            LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter = (LightningBottomRecordGuideActionPresenter) aObserverS259S0100000_29.l0;
            VideoItemParams videoItemParams = lightningBottomRecordGuideActionPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-1798485572(...)");
            if (lightningBottomRecordGuideActionPresenter.shouldShow(videoItemParams)) {
                DmtTextView dmtTextViewV = ((LightningBottomRecordGuideActionPresenter) aObserverS259S0100000_29.l0).V();
                if (dmtTextViewV != null) {
                    LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter2 = (LightningBottomRecordGuideActionPresenter) aObserverS259S0100000_29.l0;
                    RunnableC1357010lJA runnableC1357010lJA = lightningBottomRecordGuideActionPresenter2.q;
                    Aweme aweme = lightningBottomRecordGuideActionPresenter2.j;
                    if (aweme != null) {
                        numValueOf = Integer.valueOf(aweme.getGuideBtnType());
                    } else {
                        numValueOf = null;
                    }
                    long jMin = 0;
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 1) {
                            if (((C1374810lls) lightningBottomRecordGuideActionPresenter2.n.getValue()) != null) {
                                jMin = r0.LIZIZ() * 1000;
                            }
                        } else if (numValueOf.intValue() == 2) {
                            Aweme aweme2 = lightningBottomRecordGuideActionPresenter2.j;
                            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                                jMin = video.getDuration();
                            }
                            jMin = Math.min(PageSessionHandleDelay.DEFAULT, jMin / 2);
                        }
                    }
                    TimonTransmit.android_view_View_postDelayed(dmtTextViewV, runnableC1357010lJA, jMin);
                    return;
                }
                return;
            }
        }
        LightningBottomRecordGuideActionPresenter lightningBottomRecordGuideActionPresenter3 = (LightningBottomRecordGuideActionPresenter) aObserverS259S0100000_29.l0;
        DmtTextView dmtTextViewV2 = lightningBottomRecordGuideActionPresenter3.V();
        if (dmtTextViewV2 != null) {
            dmtTextViewV2.setVisibility(8);
        }
        DmtTextView dmtTextViewV3 = lightningBottomRecordGuideActionPresenter3.V();
        if (dmtTextViewV3 == null) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(dmtTextViewV3, lightningBottomRecordGuideActionPresenter3.q);
    }

    public static final void onChanged$4(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        BeautyCategoryGender beautyCategoryGender;
        int iIntValue = ((Number) obj).intValue();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detect gender changed, new gender = ");
        sb.append(iIntValue);
        sb.append("!!");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallViewDelegate", StringBuilderCache.release(sb), 1);
        XRBeautyPanel xRBeautyPanel = ((AvCallViewDelegate) aObserverS259S0100000_29.l0).G;
        if (xRBeautyPanel != null) {
            xRBeautyPanel.LJFF().getClass();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    beautyCategoryGender = BeautyCategoryGender.ALL;
                } else {
                    beautyCategoryGender = BeautyCategoryGender.FEMALE;
                }
            } else {
                beautyCategoryGender = BeautyCategoryGender.MALE;
            }
            boolean z = false;
            if (xRBeautyPanel.LJFF().LJ != iIntValue) {
                xRBeautyPanel.LIZ();
                AbstractC1394380mHR abstractC1394380mHRLJFF = xRBeautyPanel.LJFF();
                abstractC1394380mHRLJFF.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("XQBaseBeautyResController # handleDetectGenderChange, old gender=");
                sb2.append(abstractC1394380mHRLJFF.LJ);
                sb2.append(", new gender=");
                sb2.append(iIntValue);
                sb2.append(", changed=");
                if (abstractC1394380mHRLJFF.LJ != iIntValue) {
                    z = true;
                }
                sb2.append(z);
                StringBuilderCache.release(sb2);
                if (iIntValue != abstractC1394380mHRLJFF.LJ) {
                    abstractC1394380mHRLJFF.LJ = iIntValue;
                }
                xRBeautyPanel.LJFF().LJII();
                C1393390mFq c1393390mFq = (C1393390mFq) xRBeautyPanel.LJIIIZ.getValue();
                if (c1393390mFq != null) {
                    c1393390mFq.LJFF(true, beautyCategoryGender);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$43(Y.AObserverS259S0100000_29 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS259S0100000_29.onChanged$43(Y.AObserverS259S0100000_29, java.lang.Object):void");
    }

    public static final void onChanged$47(AObserverS259S0100000_29 aObserverS259S0100000_29, Object it) {
        String aid;
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((C1365560lWx) aObserverS259S0100000_29.l0).l;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C1365560lWx c1365560lWx = (C1365560lWx) aObserverS259S0100000_29.l0;
            Long l = (Long) ((LinkedHashMap) c1365560lWx.n).get(aid);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("renderFirstFrame: aid: ");
                    sb.append(aid);
                    sb.append(", duration: ");
                    sb.append(jCurrentTimeMillis);
                    ALog.d("MomentMobPageShowPresenter", StringBuilderCache.release(sb));
                    InterfaceC1400690mRc interfaceC1400690mRc = c1365560lWx.a.LJI;
                    String strLIZ = null;
                    if (interfaceC1400690mRc != null) {
                        strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    InterfaceC1400690mRc interfaceC1400690mRc2 = c1365560lWx.a.LJI;
                    if (interfaceC1400690mRc2 != null) {
                        strLIZ = C1402540mUb.LIZ(interfaceC1400690mRc2);
                    }
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("item_id", strLJIIJJI);
                    eventMapBuilderNewBuilder.appendParam("content_type", strLIZ);
                    eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_page_image_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "mobCloseFriendsPageImageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
                    c1365560lWx.n.put(aid, -1L);
                }
            }
        }
    }

    public static final void onChanged$71(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        ArrayList arrayList;
        Face2FaceResponse face2FaceResponse = (Face2FaceResponse) obj;
        C1377180lph c1377180lph = ((C1377120lpb) aObserverS259S0100000_29.l0).d;
        if (c1377180lph != null && face2FaceResponse != null) {
            List<Face2FaceNotice> list = face2FaceResponse.d;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Face2FaceNotice face2FaceNotice = (Face2FaceNotice) obj2;
                    Intrinsics.checkNotNullParameter(face2FaceNotice, "<this>");
                    if (face2FaceNotice.couponStatus != 0) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            if (!CollectionUtils.isEmpty(arrayList)) {
                Collection collectionSubList = arrayList;
                if (face2FaceResponse.j) {
                    collectionSubList = arrayList.subList(0, 1);
                }
                c1377180lph.c.addAll(collectionSubList);
                Face2FaceNotice face2FaceNotice2 = c1377180lph.b;
                if (face2FaceNotice2 != null && face2FaceNotice2.subType == 14) {
                    Iterator<Face2FaceNotice> it = c1377180lph.c.iterator();
                    while (it.hasNext()) {
                        Face2FaceNotice next = it.next();
                        if (next.subType == 14 && TextUtils.equals(next.getFroInviteUser().uId, c1377180lph.b.getFroInviteUser().uId)) {
                            it.remove();
                        }
                    }
                }
            }
            c1377180lph.LIZ();
        }
    }

    public static final void onChanged$87(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1366810lYy c1366810lYy = (C1366810lYy) aObserverS259S0100000_29.l0;
        List<EffectCategoryResponse> list = (List) obj;
        c1366810lYy.LJIIJ = list;
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                C1374850llw c1374850llwNewTab = c1366810lYy.LIZIZ.newTab();
                C424940Gef c424940Gef = new C424940Gef(c1366810lYy.LIZ);
                EffectCategoryResponse effectCategoryResponse = list.get(i);
                c1366810lYy.LJIILJJIL.LJ(c424940Gef, c1366810lYy.LIZ, effectCategoryResponse);
                c424940Gef.setImageUrl(effectCategoryResponse.getIcon_selected_url());
                c424940Gef.setParentBackground(null);
                c1374850llwNewTab.LJ = c424940Gef;
                c1374850llwNewTab.LIZJ();
                c1366810lYy.LIZIZ.addTab(c1374850llwNewTab);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1366810lYy.LIZIZ.getTabView(i), new ACListenerS41S0200000_29(c1374850llwNewTab, c1366810lYy, 20));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1366810lYy.LIZIZ.getTabView(i), new ATListenerS451S0200000_29(c1366810lYy, c424940Gef, 1));
                c1366810lYy.LJIILJJIL.LIZ(c1366810lYy, list.size(), i);
                if (i == 0) {
                    c1366810lYy.LJIILJJIL.LIZLLL(c424940Gef, c1366810lYy.LIZ);
                }
                c1366810lYy.LJFF.setText(list.get(0).getName());
            }
            if (C0RKJ.LIZ(c1366810lYy.LIZ)) {
                TimonTransmit.android_view_View_post(c1366810lYy.LIZIZ, new ARunnableS365S0100000_29(c1366810lYy, 2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$89(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1366840lZ1 c1366840lZ1 = (C1366840lZ1) aObserverS259S0100000_29.l0;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        c1366840lZ1.getClass();
        if (liveDataWrapper != null) {
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            EffectChannelResponse effectChannelResponse = (EffectChannelResponse) liveDataWrapper.LIZ;
            c1366840lZ1.d = effectChannelResponse;
            if (status == LiveDataWrapper.STATUS.LOADING) {
                AVStatusView aVStatusView = c1366840lZ1.g;
                aVStatusView.setVisibility(0);
                aVStatusView.setStatus(0);
                return;
            }
            if (status == LiveDataWrapper.STATUS.ERROR) {
                AVStatusView aVStatusView2 = c1366840lZ1.g;
                aVStatusView2.setVisibility(0);
                aVStatusView2.setStatus(2);
                return;
            }
            if (status != LiveDataWrapper.STATUS.SUCCESS) {
                return;
            }
            if (effectChannelResponse == null) {
                AVStatusView aVStatusView3 = c1366840lZ1.g;
                aVStatusView3.setVisibility(0);
                aVStatusView3.setStatus(1);
                return;
            }
            c1366840lZ1.g.LIZIZ();
            C1366880lZ5 c1366880lZ5 = c1366840lZ1.e;
            c1366880lZ5.w = c1366840lZ1.k;
            EffectChannelResponse effectChannelResponse2 = c1366840lZ1.d;
            if (Lists.isEmpty(effectChannelResponse2.getCategoryResponseList())) {
                int i = 0;
                for (int i2 = 0; i2 < effectChannelResponse2.getAllCategoryEffects().size(); i2++) {
                    StickerWrapper stickerWrapperLIZ = StickerWrapper.LIZ(effectChannelResponse2.getAllCategoryEffects().get(i2), c1366880lZ5.q);
                    InterfaceC1366860lZ3 interfaceC1366860lZ3 = c1366880lZ5.x;
                    if ((interfaceC1366860lZ3 == null || !interfaceC1366860lZ3.LJJZ(stickerWrapperLIZ.a)) && (c1366880lZ5.w || !C739500Ssr.LJIIIZ(stickerWrapperLIZ.a))) {
                        c1366880lZ5.r.put(i, false);
                        c1366880lZ5.s.put(i, stickerWrapperLIZ);
                        i++;
                    }
                }
                c1366880lZ5.notifyDataSetChanged();
            } else {
                c1366880lZ5.setData(effectChannelResponse2.getCategoryResponseList());
            }
            if (Lists.isEmpty(c1366840lZ1.d.getCategoryResponseList())) {
                ((LiveData) C1375450lmu.LIZIZ(c1366840lZ1.getActivity()).a.getValue()).setValue(Boolean.FALSE);
            }
            ((LiveData) C1375450lmu.LIZIZ(c1366840lZ1.getActivity()).e.getValue()).setValue(c1366840lZ1.d.getCategoryResponseList());
        }
    }

    public static final void onChanged$92(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme;
        VideoItemParams videoItemParams2;
        String aid2;
        Aweme aweme2;
        C1353540lDZ bullet = (C1353540lDZ) obj;
        Intrinsics.checkNotNullParameter(bullet, "bullet");
        if (!TextUtils.isEmpty(bullet.LIZIZ)) {
            String str = bullet.LIZIZ;
            VideoItemParams videoItemParams3 = ((BarragePresenter) aObserverS259S0100000_29.l0).d;
            if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(str, aid2, false, 2, null)) {
                return;
            }
        }
        if (!bullet.LIZ && (videoItemParams2 = ((BarragePresenter) aObserverS259S0100000_29.l0).q) != null) {
            videoItemParams2.LJJLIIIJLJLI(false);
        }
        BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
        barragePresenter.e0(barragePresenter.q);
        if (C8244033v.LIZ()) {
            VideoItemParams videoItemParams4 = ((BarragePresenter) aObserverS259S0100000_29.l0).d;
            if (videoItemParams4 == null || (aweme = videoItemParams4.getAweme()) == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            if (TextUtils.isEmpty(bullet.LIZIZ) || Objects.equals(bullet.LIZIZ, aid)) {
                BarragePresenter barragePresenter2 = (BarragePresenter) aObserverS259S0100000_29.l0;
                boolean z = bullet.LIZ;
                barragePresenter2.getClass();
                if (C19452010wl.LIZIZ.LIZLLL().LJ() && (videoItemParams = barragePresenter2.d) != null) {
                    videoItemParams.LJJLIIIJLJLI(z);
                }
                ((BarragePresenter) aObserverS259S0100000_29.l0).f0(bullet.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$100(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        String aid;
        String uid;
        RenamedLruCache<String, List<C1384110m0s>> renamedLruCache;
        List<C1384110m0s> list;
        List<C1384110m0s> mutableList;
        String uid2;
        String uid3;
        User userLIZ;
        androidx.core.util.Pair data = (androidx.core.util.Pair) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((BarragePresenter) aObserverS259S0100000_29.l0).c0()) {
            Integer num = (Integer) data.second;
            int currentPosition = 0;
            if (num != null && num.intValue() == 0) {
                BarragePresenter barragePresenter = (BarragePresenter) aObserverS259S0100000_29.l0;
                C1384180m0z c1384180m0z = barragePresenter.n;
                if (c1384180m0z != null) {
                    String eventType = barragePresenter.h;
                    Aweme aweme = barragePresenter.j;
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    User curUser = AccountProxyService.userService().getCurUser();
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    if (!TextUtils.isEmpty(eventType) && !TextUtils.isEmpty(aid)) {
                        if (curUser != null) {
                            uid = curUser.getUid();
                        } else {
                            uid = null;
                        }
                        if (!TextUtils.isEmpty(uid) && (renamedLruCache = c1384180m0z.e.get(eventType)) != null && (list = renamedLruCache.get(aid)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
                            for (Object obj2 : mutableList) {
                                C1384110m0s c1384110m0s = (C1384110m0s) obj2;
                                if (c1384110m0s.LIZIZ() == 2) {
                                    C1383950m0c c1383950m0cLJFF = c1384110m0s.LJFF();
                                    if (c1383950m0cLJFF != null && (userLIZ = c1383950m0cLJFF.LIZ()) != null) {
                                        uid2 = userLIZ.getUid();
                                    } else {
                                        uid2 = null;
                                    }
                                    if (curUser != null) {
                                        uid3 = curUser.getUid();
                                    } else {
                                        uid3 = null;
                                    }
                                    if (TextUtils.equals(uid2, uid3)) {
                                        if (obj2 != null) {
                                            mutableList.remove(obj2);
                                            RenamedLruCache<String, List<C1384110m0s>> renamedLruCache2 = c1384180m0z.e.get(eventType);
                                            if (renamedLruCache2 != null) {
                                                renamedLruCache2.put(aid, mutableList);
                                            }
                                            c1384180m0z.b.setValue(new Triple<>(1, aid, obj2));
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C1384110m0s c1384110m0s2 = new C1384110m0s();
            C1383950m0c c1383950m0c = new C1383950m0c();
            c1383950m0c.LIZIZ(AccountProxyService.userService().getCurUser());
            c1384110m0s2.LJIIIIZZ(c1383950m0c);
            c1384110m0s2.LIZJ(2);
            BarragePresenter barragePresenter2 = (BarragePresenter) aObserverS259S0100000_29.l0;
            C1384180m0z c1384180m0z2 = barragePresenter2.n;
            if (c1384180m0z2 == null) {
                return;
            }
            String str = barragePresenter2.h;
            Aweme aweme2 = barragePresenter2.j;
            BarrageListView barrageListView = barragePresenter2.f10928m;
            if (barrageListView != null) {
                currentPosition = barrageListView.getCurrentPosition();
            }
            c1384180m0z2.Yk1(str, aweme2, c1384110m0s2, currentPosition, ((BarragePresenter) aObserverS259S0100000_29.l0).a0());
        }
    }

    public static final void onChanged$129(AObserverS259S0100000_29 aObserverS259S0100000_29, Object obj) {
        C1374850llw tabAt;
        C1367150lZW c1367150lZW = (C1367150lZW) aObserverS259S0100000_29.l0;
        c1367150lZW.getClass();
        Map mapLIZ = DataFunctionsKt.LIZ((List) obj);
        Set<Map.Entry> setEntrySet = mapLIZ.entrySet();
        if (c1367150lZW.c.getTabCount() != setEntrySet.size()) {
            int size = setEntrySet.size();
            ArrayList arrayList = new ArrayList();
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((EffectCategoryResponse) ((Map.Entry) it.next()).getKey()).getName());
            }
            C1363740lU1.LIZ(c1367150lZW.c, size, arrayList);
            c1367150lZW.c.removeAllTabs();
            ((ArrayList) c1367150lZW.h).clear();
            int i = 0;
            for (Map.Entry entry : setEntrySet) {
                ((ArrayList) c1367150lZW.h).add(entry.getKey());
                AppCompatActivity appCompatActivity = c1367150lZW.e;
                EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) entry.getKey();
                C0SYB c0syb = c1367150lZW.o;
                final C1369710lde c1369710lde = new C1369710lde(appCompatActivity);
                if (TextUtils.isEmpty(effectCategoryResponse.getIcon_normal_url())) {
                    c1369710lde.setText(effectCategoryResponse.getName());
                } else {
                    c1369710lde.setImage(effectCategoryResponse.getIcon_normal_url());
                }
                if (c0syb != null && i != 0) {
                    ((C0SY5) c0syb).LIZ.LJIIIIZZ(effectCategoryResponse.getId(), effectCategoryResponse.getTags(), effectCategoryResponse.getTagsUpdateTime(), new IIsTagNeedUpdatedListener() { // from class: X.0lZa
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                        public final void onTagNeedNotUpdate() {
                            c1369710lde.LIZ(false);
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                        public final void onTagNeedUpdate() {
                            c1369710lde.LIZ(true);
                        }
                    });
                }
                C1374850llw c1374850llwNewTab = c1367150lZW.c.newTab();
                c1374850llwNewTab.LJ = c1369710lde;
                c1374850llwNewTab.LIZJ();
                C2235331CUe c2235331CUe = c1374850llwNewTab.LJII;
                if (c2235331CUe != null) {
                    c2235331CUe.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1367150lZW.e, R.color.__res_0x7f061c39));
                }
                c1367150lZW.c.addTab(c1374850llwNewTab, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS17S0201000_29(c1374850llwNewTab, c1367150lZW, i, 2));
                i++;
            }
            if (!setEntrySet.isEmpty() && (tabAt = c1367150lZW.c.getTabAt(0)) != null) {
                TimonTransmit.android_view_View_post(c1367150lZW.c, new ARunnableS162S0200000_29(c1367150lZW, tabAt, 3));
            }
            c1367150lZW.c.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0lZb
                @Override // X.InterfaceC1367340lZp
                public final void LIZ(C1374850llw c1374850llw) {
                }
            });
        }
        final List<T> list = c1367150lZW.g.f3277m;
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = mapLIZ.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) ((Map.Entry) it2.next()).getValue()).iterator();
            boolean z = false;
            while (it3.hasNext()) {
                arrayList2.add(it3.next());
                z = true;
            }
            if (z) {
                FilterBean filterBean = new FilterBean();
                filterBean.setName("LINE");
                filterBean.setId(-1);
                arrayList2.add(filterBean);
            }
        }
        if (arrayList2.size() > 0 && ((FilterBean) arrayList2.get(arrayList2.size() - 1)).getName().equals("LINE")) {
            arrayList2.remove(arrayList2.size() - 1);
        }
        c1367150lZW.g.f3277m = arrayList2;
        if (!CollectionUtils.isEmpty(arrayList2) && c1367150lZW.f3276m == null) {
            c1367150lZW.f3276m = c1367150lZW.p.LJIL().observeOn(AndroidSchedulers.mainThread()).subscribe(c1367150lZW.n, C567970M9g.LIZ);
        }
        DiffUtil.calculateDiff(new DiffUtil.Callback(list, arrayList2) { // from class: X.0lWL
            public final List<FilterBean> a;
            public final List<FilterBean> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                this.a = list;
                this.b = arrayList2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i2, int i3) {
                return this.a.get(i2).equals(this.b.get(i3));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                if (i2 != i3 && this.a.get(i2).getId() != this.b.get(i3).getId()) {
                    return false;
                }
                return true;
            }
        }, true).dispatchUpdatesTo(c1367150lZW.g);
        ((SimpleItemAnimator) c1367150lZW.d.getItemAnimator()).setSupportsChangeAnimations(false);
        FilterBean filterBean2 = c1367150lZW.k;
        if (filterBean2 != null) {
            c1367150lZW.g.LLLLLJLJLL(filterBean2);
            c1367150lZW.LIZIZ(c1367150lZW.k);
            c1367150lZW.k = null;
        }
    }
}
