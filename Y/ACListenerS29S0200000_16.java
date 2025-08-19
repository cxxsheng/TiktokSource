package Y;

import X.AbstractC839410Wpc;
import X.C0QPV;
import X.C0QPW;
import X.C0QPY;
import X.C0QQ6;
import X.C0QQ9;
import X.C0QQB;
import X.C0QS6;
import X.C0QTC;
import X.C0QTL;
import X.C0QTM;
import X.C0QTP;
import X.C0QTQ;
import X.C0QWZ;
import X.C0R1H;
import X.C0R50;
import X.C0WPQ;
import X.C0XKU;
import X.C0XNL;
import X.C1129330fNw;
import X.C1129390fO2;
import X.C1350340l8P;
import X.C1361390lQE;
import X.C1496380ovx;
import X.C1637800sc3;
import X.C1638570sdI;
import X.C1667130tNM;
import X.C16G3;
import X.C16G4;
import X.C16GB;
import X.C1773190w8Q;
import X.C19604611gH;
import X.C19621411iz;
import X.C19621911j4;
import X.C19632011kh;
import X.C19638311li;
import X.C19639311ls;
import X.C19639411lt;
import X.C19642611mP;
import X.C19680911sa;
import X.C19681011sb;
import X.C19688511to;
import X.C19688811tr;
import X.C19923712qe;
import X.C19924012qh;
import X.C1AQS;
import X.C1EK9;
import X.C1G4K;
import X.C1G4O;
import X.C20231413zB;
import X.C20576615Wv;
import X.C212765188a;
import X.C212768188d;
import X.C2190321Ah9;
import X.C2190401AhH;
import X.C2191731AjQ;
import X.C2191791AjW;
import X.C2191801AjX;
import X.C2191811AjY;
import X.C2218641Blj;
import X.C2268221DjV;
import X.C2324991Fss;
import X.C677900Qbh;
import X.C679420Qe9;
import X.C680010Qf6;
import X.C680020Qf7;
import X.C680150QfK;
import X.C681460QhR;
import X.C681810Qi0;
import X.C684870Qmw;
import X.C685610Qo8;
import X.C687670QrS;
import X.C695070R8c;
import X.C700790RUc;
import X.C700800RUd;
import X.C738010SqS;
import X.C810660VkL;
import X.C841410Wsq;
import X.C845170Wyu;
import X.C968060bBp;
import X.C968390bCM;
import X.InterfaceC21338518Vw;
import X.InterfaceC2191751AjS;
import X.InterfaceC2243381CkX;
import X.InterfaceC2258911DMw;
import X.InterfaceC497700JWz;
import X.InterfaceC674670QRq;
import X.InterfaceC675170QTo;
import X.InterfaceC677120QaR;
import X.InterfaceC677890Qbg;
import X.InterfaceC678470Qcc;
import X.InterfaceC678890QdI;
import X.InterfaceC679410Qe8;
import X.InterfaceC681430QhO;
import X.InterfaceC687550QrG;
import X.InterfaceC709600Rlj;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV3;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadButtonItemWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup.BetaApplyButtonItemWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.minigameplaybutton.NewMiniGameWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.minigamebar.MiniGameBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.officialaccount.AudienceGameOfficialAccountWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameDetailInfoItemWidgetV3;
import com.bytedance.android.gamecp.business.gamedetail.component.relativeminigame.RelativeMiniGameWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download.TitleBetaApplyDownloadButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.signup.TitleBetaApplySignupButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.reserverbtn.TitleReserveButtonWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.legacy.bargain.view.GameItemData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.recommend.RecommendGoodsViewHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashBottomLayerManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.SplashSkipView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentViewHolder;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.c2recommend.helper.C2HeaderSearchUtils;
import com.ss.android.ugc.aweme.c2recommend.view.C2TopSearchBar;
import com.ss.android.ugc.aweme.choosemusic.activity.ChooseMusicActivity;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.scene.ChooseMusicScene;
import com.ss.android.ugc.aweme.choosemusic.utils.MusicInnerVBoost;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.screencapture.ScreenCaptureDialogFragment;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailAdapter;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.homepage.popview.dialog.bottom.BottomPopViewBuilder;
import com.ss.android.ugc.aweme.homepage.popview.dialog.center.CenterPopViewBuilder;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.CoverImageView;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialCardViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.TrendsMaterial;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class ACListenerS29S0200000_16 implements View.OnClickListener {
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
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$0(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$1(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$1(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$10(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$10(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$11(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$11(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$12(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$12(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$13(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$13(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$14(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$14(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$15(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$15(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$16(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$16(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$17(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$17(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$18(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$18(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$19(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$19(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$2(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$2(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$20(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$20(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$21(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$21(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$22(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$22(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$23(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$23(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$24(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$24(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$25(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$25(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$26(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$26(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$27(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$27(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$28(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$28(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$29(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$29(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$3(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$3(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$30(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$30(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$31(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$31(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$32(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$32(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$33(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$33(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$34(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$34(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$35(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$35(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$36(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$36(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$37(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$37(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$38(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$38(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$39(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$39(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$4(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$4(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$40(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$40(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$41(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$41(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$42(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$42(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$43(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$43(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$44(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$44(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$45(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$45(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$46(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$46(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$47(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$47(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$48(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$48(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$49(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$49(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$5(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$5(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$50(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$50(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$51(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$51(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$52(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$52(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$53(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$53(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$54(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$54(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$55(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$55(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$56(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$56(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$57(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$57(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$58(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$58(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$59(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$59(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$6(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$6(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$60(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$60(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$61(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$61(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$62(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$62(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$63(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$63(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$64(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$64(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$65(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$65(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$66(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$66(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$67(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$67(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$67(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$68(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$68(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$68(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$69(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$69(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$69(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$7(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$7(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$70(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$70(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$70(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$71(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$71(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$71(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$72(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$72(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$72(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$73(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$73(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$73(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$74(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$74(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$74(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$75(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$75(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$75(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$8(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$8(aCListenerS29S0200000_16, view);
        }
    }

    public static final void onClick$9(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS29S0200000_16, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0200000_16.class.getName());
            LIZ$9(aCListenerS29S0200000_16, view);
        }
    }

    public static void LIZ$11(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        String strLIZ = ((C968060bBp) aCListenerS29S0200000_16.l0).LIZ();
        if (strLIZ != null) {
            ((RelativeMiniGameWidget) aCListenerS29S0200000_16.l1).sendIntent(new C0QPW(strLIZ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.relativeminigame.RelativeMiniGameWidget$onUpdate$6$1", "com_bytedance_android_gamecp_business_gamedetail_component_relativeminigame_RelativeMiniGameWidget$onUpdate$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC674670QRq clickListener = ((C1637800sc3) aCListenerS29S0200000_16.l0).getClickListener();
        if (clickListener != null) {
            NormalGiftMessage normalGiftMessage = (NormalGiftMessage) aCListenerS29S0200000_16.l1;
            String str = ((C1638570sdI) normalGiftMessage).R;
            if (str == null) {
                str = "";
            }
            clickListener.onAvatarClickEvent(str, normalGiftMessage);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.TogetherComboView$loadTrayHeadImage$3", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_TogetherComboView$loadTrayHeadImage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        String ecomProductDetailSchema = ((C845170Wyu) aCListenerS29S0200000_16.l0).LIZ.getEcomProductDetailSchema();
        if (ecomProductDetailSchema != null) {
            SmartRouter.buildRoute(((RecommendGoodsViewHolder) aCListenerS29S0200000_16.l1).getContext(), ecomProductDetailSchema).open();
        }
        ((RecommendGoodsViewHolder) aCListenerS29S0200000_16.l1).h2(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.out9.rec2.RecommendGoodsViewHolder$onBind$1", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_outline_recommend_RecommendGoodsViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC21338518Vw styleListener = ((AwemeSplashBottomLayerManager) aCListenerS29S0200000_16.l0).LIZ.getStyleListener();
        if (styleListener != null) {
            styleListener.LIZJ(((SplashSkipView) aCListenerS29S0200000_16.l1).getLastUpRwaX(), ((SplashSkipView) aCListenerS29S0200000_16.l1).getLastUpRwaY());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.AwemeSplashBottomLayerManager$bindSkipView$1", "com_bytedance_ies_ugc_aweme_commercialize_splash_core_mask_AwemeSplashBottomLayerManager$bindSkipView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((AdCommentViewHolder) aCListenerS29S0200000_16.l0).d.LIZLLL(((FeedBackModel) aCListenerS29S0200000_16.l1).getFeedBackId(), "click_review_reply_button");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.fra.AdCommentViewHolder$bind$6", "com_ss_android_ugc_aweme_ad_comment_fragment_AdCommentViewHolder$bind$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((AdCommentViewHolder) aCListenerS29S0200000_16.l0).d.LIZLLL(((FeedBackModel) aCListenerS29S0200000_16.l1).getFeedBackId(), "click_review_comment");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.fra.AdCommentViewHolder$bind$7", "com_ss_android_ugc_aweme_ad_comment_fragment_AdCommentViewHolder$bind$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$23(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C2218641Blj.LJIIJJI(((SearchSynthesisBulletActivity) aCListenerS29S0200000_16.l0).d.LJIIIZ);
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportOption$1$1$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportOption$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$24(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C2218641Blj.LJIIJJI(((SearchSynthesisBulletActivity) aCListenerS29S0200000_16.l0).d.LJIIIZ);
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportOption$1$singleSelectionPanelView$1$1$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportOption$1$singleSelectionPanelView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$26(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C2218641Blj.LJIIJJI(((SearchSynthesisBulletActivity) aCListenerS29S0200000_16.l0).d.LJIIIZ);
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportShareAction$1$execute$1$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportShareAction$1$execute$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$27(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C2218641Blj.LJIIJJI(((SearchSynthesisBulletActivity) aCListenerS29S0200000_16.l0).d.LJIIIZ);
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$createReportShareAction$1$execute$singleSelectionPanelView$1$1$1", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$createReportShareAction$1$execute$singleSelectionPanelView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        MusicInnerVBoost.LIZ();
        ((ChooseMusicActivity) aCListenerS29S0200000_16.l0).finish();
        ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) aCListenerS29S0200000_16.l1;
        if (chooseMusicRequest != null) {
            ((ChooseMusicActivity) aCListenerS29S0200000_16.l0).W3(chooseMusicRequest, "click_blank");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.act.ChooseMusicActivity$onCreate$3$2", "com_ss_android_ugc_aweme_choosemusic_activity_ChooseMusicActivity$onCreate$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        MusicInnerVBoost.LIZ();
        ((ChooseMusicScene) aCListenerS29S0200000_16.l0).finish();
        ((ChooseMusicScene) aCListenerS29S0200000_16.l0).LLJJIJIL((ChooseMusicRequest) aCListenerS29S0200000_16.l1, "click_blank");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.sce.ChooseMusicScene$onActivityCreated$2$2", "com_ss_android_ugc_aweme_choosemusic_scene_ChooseMusicScene$onActivityCreated$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191791AjW) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongCover);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindPreviewModeSong$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindPreviewModeSong$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191791AjW) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongInfo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindPreviewModeSong$2", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindPreviewModeSong$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191801AjX) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongCover);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindSongWithCopyRight$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindSongWithCopyRight$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191801AjX) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongInfo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindSongWithCopyRight$2", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindSongWithCopyRight$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191811AjY) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongCover);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindOnlyBeSeenModeSong$1", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindOnlyBeSeenModeSong$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$43(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C2191811AjY) aCListenerS29S0200000_16.l0).doClick(view);
        InterfaceC2191751AjS interfaceC2191751AjS = ((C2191731AjQ) aCListenerS29S0200000_16.l1).j;
        if (interfaceC2191751AjS != null) {
            interfaceC2191751AjS.onTouchAreaClick(DialogTouchArea.ListSongInfo);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindOnlyBeSeenModeSong$2", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailSongHolder$bindOnlyBeSeenModeSong$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        BottomPopViewBuilder bottomPopViewBuilder = (BottomPopViewBuilder) aCListenerS29S0200000_16.l0;
        if (bottomPopViewBuilder.LJIJ) {
            bottomPopViewBuilder.LJIIJ(PopViewCloseType.CLICK_OUTSIDE_CLOSE);
            ((DuxBasicPanel) aCListenerS29S0200000_16.l1).dismissAllowingStateLoss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.bot.BottomPopViewBuilder$build$1$2", "com_ss_android_ugc_aweme_homepage_popview_dialog_bottom_BottomPopViewBuilder$build$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC677120QaR interfaceC677120QaR = ((CenterPopViewBuilder) aCListenerS29S0200000_16.l0).LJIILL;
        if (interfaceC677120QaR != null) {
            interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS29S0200000_16.l1, PopViewClickType.CLOSE);
        }
        ((CenterPopViewBuilder) aCListenerS29S0200000_16.l0).LJIIJ(PopViewCloseType.CLOSE_BY_X_BTN);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.cen.CenterPopViewBuilder$setCloseIcon$1", "com_ss_android_ugc_aweme_homepage_popview_dialog_center_CenterPopViewBuilder$setCloseIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC677120QaR interfaceC677120QaR = ((CenterPopViewBuilder) aCListenerS29S0200000_16.l0).LJIILL;
        if (interfaceC677120QaR != null) {
            interfaceC677120QaR.LIZ((InterfaceC2243381CkX) aCListenerS29S0200000_16.l1, PopViewClickType.CLOSE);
        }
        ((CenterPopViewBuilder) aCListenerS29S0200000_16.l0).LJIIJ(PopViewCloseType.CLOSE_BY_X_BTN);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.di.cen.CenterPopViewBuilder$setCloseIcon$2", "com_ss_android_ugc_aweme_homepage_popview_dialog_center_CenterPopViewBuilder$setCloseIcon$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String str;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter = (DraggableMiniAppRecyclerViewAdapter) aCListenerS29S0200000_16.l0;
        c cVar = draggableMiniAppRecyclerViewAdapter.a;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCListenerS29S0200000_16.l1;
        if (draggableMiniAppRecyclerViewAdapter.d == DraggableMiniAppRecyclerViewAdapter.DraggingMiniAppType.RECENT_USED) {
            str = "recently";
        } else {
            str = "collection";
        }
        String simpleName = null;
        cVar.LLLLL(landingPageMiniAppInfo, str, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.DraggableMiniAppRecyclerViewAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_DraggableMiniAppRecyclerViewAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        c cVar = (c) aCListenerS29S0200000_16.l0;
        C19924012qh c19924012qh = (C19924012qh) ((C19923712qe) aCListenerS29S0200000_16.l1);
        cVar.LLLLL(c19924012qh.LIZLLL, "recommend", c19924012qh.LIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.ada.MiniAppLandingPageAdapter$onBindViewHolder$3", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_adapter_MiniAppLandingPageAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aCListenerS29S0200000_16.l0;
        MiniAppLandingPageUtil.LIZIZ(miniAppLandingPageActivityV2, miniAppLandingPageActivityV2.L, miniAppLandingPageActivityV2.Z, miniAppLandingPageActivityV2.f11252O, (MiniAppDiamondInfo) aCListenerS29S0200000_16.l1, miniAppLandingPageActivityV2.P);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initDiamondView$1$1$1", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2$initDiamondView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aCListenerS29S0200000_16.l0;
        MiniAppLandingPageUtil.LIZIZ(miniAppLandingPageActivityV2, miniAppLandingPageActivityV2.L, miniAppLandingPageActivityV2.Z, miniAppLandingPageActivityV2.f11252O, (MiniAppDiamondInfo) aCListenerS29S0200000_16.l1, miniAppLandingPageActivityV2.P);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initDiamondView$1$1$2", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2$initDiamondView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C695070R8c) aCListenerS29S0200000_16.l1).h.W0(false);
        ((C695070R8c) aCListenerS29S0200000_16.l1).h.iE0(new C0R50("fetch ktv res cancel"));
        ((CompositeDisposable) aCListenerS29S0200000_16.l0).dispose();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.GoNextFactoryFactory$1", "com_ss_android_ugc_aweme_shortvideo_GoNextFactoryFactory$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C677900Qbh c677900Qbh = (C677900Qbh) aCListenerS29S0200000_16.l0;
        ViewGroup viewGroup = c677900Qbh.LIZJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view2 = c677900Qbh.LIZ;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS29S0200000_16.l1).getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LJIILIIL("font");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$Style$initView$2", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$Style$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0)) {
            C687670QrS c687670QrS = ((AIImageExpandScene) aCListenerS29S0200000_16.l1).e;
            if (c687670QrS != null) {
                c687670QrS.dismiss();
            }
            ((AIImageExpandScene) aCListenerS29S0200000_16.l1).getUiActions().LIZ.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aie6.AIImageExpandScene$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_tools_infini_aiediting_AIImageExpandScene$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((Function0) aCListenerS29S0200000_16.l0).invoke();
        C1G4K.LJFF(((C1G4O) aCListenerS29S0200000_16.l1).getCreationData(), Integer.valueOf(((C1G4O) aCListenerS29S0200000_16.l1).LJJJJLI()), "poi");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.InfiniTagViewPagerHelper$setupEmptyView$1", "com_ss_android_ugc_aweme_tools_infini_tag_InfiniTagViewPagerHelper$setupEmptyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC675170QTo interfaceC675170QTo = ((NLEVideoTrackAdapter) aCListenerS29S0200000_16.l0).l;
        if (interfaceC675170QTo != null) {
            C1EK9 c1ek9 = (C1EK9) aCListenerS29S0200000_16.l1;
            interfaceC675170QTo.LIZ(c1ek9, c1ek9.c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.ba.NLEVideoTrackAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_base_NLEVideoTrackAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$67(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        TrendsDetailMaterialCardShootBtnPresenter.Companion.LIZIZ(((TrendsDetailMaterialCardShootBtnPresenter) aCListenerS29S0200000_16.l0).getContext(), ((TrendsDetailMaterialCardShootBtnPresenter) aCListenerS29S0200000_16.l0).g, (TrendsMaterial) aCListenerS29S0200000_16.l1, "button");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.pre.TrendsDetailMaterialCardShootBtnPresenter$onBind$1", "com_ss_android_ugc_aweme_trends_presenter_TrendsDetailMaterialCardShootBtnPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$68(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((TrendsDetailMaterialCardViewHolder) aCListenerS29S0200000_16.l0).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TrendsDetailMaterialCardShootBtnPresenter.Companion.LIZIZ(context, ((TrendsDetailMaterialCardViewHolder) aCListenerS29S0200000_16.l0).l2(), (TrendsMaterial) aCListenerS29S0200000_16.l1, "banner");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMaterialCardViewHolder$onBindClickJump$2", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMaterialCardViewHolder$onBindClickJump$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$69(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((TrendsDetailMusicCardViewHolder) aCListenerS29S0200000_16.l0).s2((Music) aCListenerS29S0200000_16.l1);
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIIZILJ((Music) aCListenerS29S0200000_16.l1, ((TrendsDetailMusicCardViewHolder) aCListenerS29S0200000_16.l0).q2(), "other");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$bindMusicInfoContainer$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$bindMusicInfoContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$73(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        CoverImageView coverImageView;
        C1AQS c1aqs;
        C0QS6 c0qs6;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0) && (c1aqs = (coverImageView = (CoverImageView) aCListenerS29S0200000_16.l1).h) != null && (c0qs6 = coverImageView.g) != null) {
            c0qs6.LIZJ(c1aqs);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.cov.CoverImageView$addAnchorViewWithAnim$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_minilunaplayer_views_cover_CoverImageView$addAnchorViewWithAnim$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((AudienceGameOfficialAccountWidget) aCListenerS29S0200000_16.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str = ((C19680911sa) aCListenerS29S0200000_16.l1).LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        } else {
            str2 = str;
        }
        C0XKU.LIZ(context, str2, C19604611gH.LIZ(str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_AudienceGameOfficialAccountWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((AudienceGameOfficialAccountWidget) aCListenerS29S0200000_16.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str = ((C19680911sa) aCListenerS29S0200000_16.l1).LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        } else {
            str2 = str;
        }
        C0XKU.LIZ(context, str2, C19604611gH.LIZ(str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.officialaccount.AudienceGameOfficialAccountWidget$onUpdate$4$1", "com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_AudienceGameOfficialAccountWidget$onUpdate$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        ReplyInfo replyInfo;
        String str;
        String str2;
        CommentReplyDetail commentReplyDetail;
        ((CommentReplyListAdapter) aCListenerS29S0200000_16.l0).LLLLLILLIL(((C19688511to) aCListenerS29S0200000_16.l1).getAdapterPosition());
        CommentReplyListAdapter commentReplyListAdapter = (CommentReplyListAdapter) aCListenerS29S0200000_16.l0;
        C19688511to c19688511to = (C19688511to) aCListenerS29S0200000_16.l1;
        int adapterPosition = c19688511to.getAdapterPosition();
        ArrayList<CommentReplyDetail> arrayList = commentReplyListAdapter.c;
        String simpleName = null;
        if (arrayList != null && (commentReplyDetail = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, adapterPosition)) != null) {
            replyInfo = commentReplyDetail.k;
        } else {
            replyInfo = null;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        ImageView imageView = c19688511to.i;
        Pair[] pairArr = new Pair[3];
        String str3 = "";
        if (replyInfo == null || (str = replyInfo.b) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("comment_id", str);
        if (replyInfo != null && (str2 = replyInfo.a) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("reply_id", str3);
        pairArr[2] = TuplesKt.to("reply_level", "level2");
        GamecpTracker.LJIIZILJ(imageView, "comment_reply_more_click", MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.0QTl
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 4;
            }
        }, false, 48);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentReplyListAdapter$initChildReplyItem$3", "com_bytedance_android_gamecp_business_comment_adapter_CommentReplyListAdapter$initChildReplyItem$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        Boolean boolValueOf;
        String str;
        boolean zBooleanValue;
        CommentReplyDetail commentReplyDetail;
        ReplyInfo replyInfo;
        CommentReplyDetail commentReplyDetail2;
        ArrayList<CommentReplyDetail> arrayList = ((CommentReplyListAdapter) aCListenerS29S0200000_16.l0).c;
        String simpleName = null;
        if (arrayList != null && (commentReplyDetail2 = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList, ((C19688811tr) aCListenerS29S0200000_16.l1).getAdapterPosition())) != null) {
            boolValueOf = Boolean.valueOf(commentReplyDetail2.e);
        } else {
            boolValueOf = null;
        }
        ArrayList<CommentReplyDetail> arrayList2 = ((CommentReplyListAdapter) aCListenerS29S0200000_16.l0).c;
        if (arrayList2 != null && (commentReplyDetail = (CommentReplyDetail) CollectionsKt___CollectionsKt.getOrNull(arrayList2, ((C19688811tr) aCListenerS29S0200000_16.l1).getAdapterPosition())) != null && (replyInfo = commentReplyDetail.k) != null) {
            str = replyInfo.a;
        } else {
            str = null;
        }
        Function3<? super Integer, ? super String, ? super Boolean, Unit> function3 = ((CommentReplyListAdapter) aCListenerS29S0200000_16.l0).i;
        Integer numValueOf = Integer.valueOf(((C19688811tr) aCListenerS29S0200000_16.l1).getAdapterPosition());
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        function3.invoke(numValueOf, str, Boolean.valueOf(zBooleanValue));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentReplyListAdapter$initReplyListBottomItem$1", "com_bytedance_android_gamecp_business_comment_adapter_CommentReplyListAdapter$initReplyListBottomItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((OrderGameDetailInfoItemWidgetV3) aCListenerS29S0200000_16.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strLJII = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        String str = "";
        if (strLJII == null) {
            strLJII = "";
        }
        String strLJII2 = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        if (strLJII2 != null) {
            str = strLJII2;
        }
        C0XKU.LIZ(context, strLJII, C19604611gH.LIZ(str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.orderbasicinfo.OrderGameDetailInfoItemWidgetV3$updateOfficialAccount$1", "com_bytedance_android_gamecp_business_gamedetail_component_orderbasicinfo_OrderGameDetailInfoItemWidgetV3$updateOfficialAccount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("TitleBetaApplyDownloadButtonWidget")) {
            GameCPLogger.LIZJ("TitleBetaApplyDownloadButtonWidget", "btnBetaApplyDownload double click");
        } else {
            TitleBetaApplyDownloadButtonWidget titleBetaApplyDownloadButtonWidget = (TitleBetaApplyDownloadButtonWidget) aCListenerS29S0200000_16.l0;
            Context context = titleBetaApplyDownloadButtonWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C19639411lt c19639411lt = (C19639411lt) aCListenerS29S0200000_16.l1;
            titleBetaApplyDownloadButtonWidget.sendIntent(new C19621411iz(context, c19639411lt.LIZJ, c19639411lt.LJFF, c19639411lt.LJ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.bet.do.TitleBetaApplyDownloadButtonWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_titlebar_betaapply_download_TitleBetaApplyDownloadButtonWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("TitleBetaApplySignupButtonWidget")) {
            GameCPLogger.LIZJ("TitleBetaApplySignupButtonWidget", "betaApplyButton double click");
        } else {
            TitleBetaApplySignupButtonWidget titleBetaApplySignupButtonWidget = (TitleBetaApplySignupButtonWidget) aCListenerS29S0200000_16.l0;
            Context context = titleBetaApplySignupButtonWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C19639311ls c19639311ls = (C19639311ls) aCListenerS29S0200000_16.l1;
            titleBetaApplySignupButtonWidget.sendIntent(new C19621911j4(context, c19639311ls.LIZJ, c19639311ls.LJ, c19639311ls.LIZIZ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.bet.sig2.TitleBetaApplySignupButtonWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_titlebar_betaapply_signup_TitleBetaApplySignupButtonWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("TitleReserveButtonWidget")) {
            GameCPLogger.LIZJ("TitleReserveButtonWidget", "ReserveButton double click");
        } else {
            ((TitleReserveButtonWidget) aCListenerS29S0200000_16.l0).sendIntent(new C0QPV(!((C0QPY) aCListenerS29S0200000_16.l1).LIZ, 0));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.reserverbtn.TitleReserveButtonWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_titlebar_reserverbtn_TitleReserveButtonWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        boolean z;
        String simpleName;
        TitleReserveButtonWidget titleReserveButtonWidget = (TitleReserveButtonWidget) aCListenerS29S0200000_16.l0;
        Long lLIZ = ((C19642611mP) aCListenerS29S0200000_16.l1).LIZ();
        if (lLIZ != null && lLIZ.longValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        titleReserveButtonWidget.sendIntent(new C0QPV(z, 0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.reserverbtn.TitleReserveButtonWidget$updateReserveBtn$1", "com_bytedance_android_gamecp_business_gamedetail_component_titlebar_reserverbtn_TitleReserveButtonWidget$updateReserveBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C0QTQ c0qtq = (C0QTQ) aCListenerS29S0200000_16.l0;
        if (c0qtq.LIZLLL) {
            ((C0QTP) aCListenerS29S0200000_16.l1).b.al1(new C0QTM(c0qtq.LJ));
        } else {
            ((C0QTP) aCListenerS29S0200000_16.l1).b.al1(new C0QTL(c0qtq.LJ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AcbAnnounceAdapter$ViewHolder$updateUi$1", "com_bytedance_android_live_broadcast_view_AcbAnnounceAdapter$ViewHolder$updateUi$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C212768188d c212768188d = (C212768188d) aCListenerS29S0200000_16.l0;
        if (c212768188d.LIZIZ) {
            GroupChooseVM groupChooseVM = ((C212765188a) aCListenerS29S0200000_16.l1).b;
            if (groupChooseVM != null) {
                groupChooseVM.Zk1(new C0QQB(c212768188d.LIZJ));
            }
        } else {
            GroupChooseVM groupChooseVM2 = ((C212765188a) aCListenerS29S0200000_16.l1).b;
            if (groupChooseVM2 != null) {
                groupChooseVM2.Zk1(new C0QQ9(c212768188d.LIZJ));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.GroupChooseAdapter$ViewHolder$updateUi$1", "com_bytedance_android_live_broadcast_view_GroupChooseAdapter$ViewHolder$updateUi$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((AudienceGameDetailInfoWidgetV4) aCListenerS29S0200000_16.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strLJII = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        String str = "";
        if (strLJII == null) {
            strLJII = "";
        }
        String strLJII2 = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        if (strLJII2 != null) {
            str = strLJII2;
        }
        C0XKU.LIZ(context, strLJII, C19604611gH.LIZ(str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV4$updateOfficialAccount$1", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidgetV4$updateOfficialAccount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$25(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        DialogFragment dialogFragment;
        aCListenerS29S0200000_16.getClass();
        ALog.d("search_bullet", "SearchSynthesisBulletActivity.onClick: 1434 ");
        C2218641Blj.LJII(((SearchSynthesisBulletActivity) aCListenerS29S0200000_16.l0).d.LJIIIZ);
        Fragment fragment = (Fragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element;
        if (fragment != null && fragment.isVisible() && (dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element) != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.SearchSynthesisBulletActivity$showNovelTranscodeCloseBottomPanel$content$1$1$2", "com_ss_android_ugc_aweme_bullet_SearchSynthesisBulletActivity$showNovelTranscodeCloseBottomPanel$content$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0)) {
            Lazy lazy = C2HeaderSearchUtils.LIZ;
            Context context = ((C2TopSearchBar) aCListenerS29S0200000_16.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2HeaderSearchUtils.LIZ(context, ((C2TopSearchBar) aCListenerS29S0200000_16.l1).g, "input");
            Iterator it = ((ArrayList) ((C2TopSearchBar) aCListenerS29S0200000_16.l1).i).iterator();
            while (it.hasNext()) {
                ((InterfaceC678470Qcc) it.next()).LIZIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.v.C2TopSearchBar$init$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2recommend_view_C2TopSearchBar$init$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        Context context = ((AudienceGameDetailInfoWidgetV3) aCListenerS29S0200000_16.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strLJII = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        String str = "";
        if (strLJII == null) {
            strLJII = "";
        }
        String strLJII2 = ((C19681011sb) aCListenerS29S0200000_16.l1).LJII();
        if (strLJII2 != null) {
            str = strLJII2;
        }
        C0XKU.LIZ(context, strLJII, C19604611gH.LIZ(str));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV3$updateOfficialAccount$1", "com_bytedance_android_gamecp_business_gamedetail_component_basicinfo_AudienceGameDetailInfoWidgetV3$updateOfficialAccount$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC2258911DMw interfaceC2258911DMwLLLLLJIL = ((ChooseMusicActivity) aCListenerS29S0200000_16.l0).LLLLLJIL();
        if (((ChooseMusicActivity) aCListenerS29S0200000_16.l0).c == ChooseMusicActivity.Type.Normal && (interfaceC2258911DMwLLLLLJIL instanceof ChooseMusicFragment)) {
            ((ChooseMusicFragment) interfaceC2258911DMwLLLLLJIL).uV();
        } else {
            MusicInnerVBoost.LIZ();
            ((ChooseMusicActivity) aCListenerS29S0200000_16.l0).finish();
        }
        ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) aCListenerS29S0200000_16.l1;
        if (chooseMusicRequest != null) {
            ((ChooseMusicActivity) aCListenerS29S0200000_16.l0).W3(chooseMusicRequest, "change_music_exit");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.act.ChooseMusicActivity$onCreate$2$1", "com_ss_android_ugc_aweme_choosemusic_activity_ChooseMusicActivity$onCreate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        FragmentManager supportFragmentManager;
        String simpleName;
        Fragment fragment = ((ChooseMusicScene) aCListenerS29S0200000_16.l0).c;
        if (fragment == null || (supportFragmentManager = fragment.getChildFragmentManager()) == null) {
            Activity activityRequireActivity = ((ChooseMusicScene) aCListenerS29S0200000_16.l0).requireActivity();
            Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        }
        Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById instanceof ChooseMusicFragment) {
            ((ChooseMusicFragment) fragmentFindFragmentById).uV();
        } else {
            MusicInnerVBoost.LIZ();
            ((ChooseMusicScene) aCListenerS29S0200000_16.l0).finish();
        }
        ((ChooseMusicScene) aCListenerS29S0200000_16.l0).LLJJIJIL((ChooseMusicRequest) aCListenerS29S0200000_16.l1, "change_music_exit");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.sce.ChooseMusicScene$onActivityCreated$4", "com_ss_android_ugc_aweme_choosemusic_scene_ChooseMusicScene$onActivityCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS29S0200000_16 aCListenerS29S0200000_16, final View view) {
        String string;
        String string2;
        String string3;
        String string4;
        aCListenerS29S0200000_16.getClass();
        view.setEnabled(false);
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0QSF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setEnabled(true);
            }
        }, 800L);
        ScreenCaptureDialogFragment screenCaptureDialogFragment = (ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1;
        ShoppingGuideViewModel shoppingGuideViewModel = screenCaptureDialogFragment.viewModel;
        Context context = screenCaptureDialogFragment.getContext();
        Bundle arguments = ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getArguments();
        String string5 = null;
        if (arguments != null) {
            string = arguments.getString("session_id");
        } else {
            string = null;
        }
        Bundle arguments2 = ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_from");
        } else {
            string2 = null;
        }
        Bundle arguments3 = ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("previous_page");
        } else {
            string3 = null;
        }
        Bundle arguments4 = ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getArguments();
        if (arguments4 != null) {
            string4 = arguments4.getString("enter_bot_method");
        } else {
            string4 = null;
        }
        Bundle arguments5 = ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getArguments();
        if (arguments5 != null) {
            string5 = arguments5.getString("op_type");
        }
        SmartRouter.buildRoute(((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).getActivity(), C2324991Fss.LIZ(shoppingGuideViewModel, context, null, null, null, null, string, null, null, string2, string3, string4, string5, -1L)).open();
        ((ScreenCaptureDialogFragment) aCListenerS29S0200000_16.l1).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS29S0200000_16.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.scr45.ScreenCaptureDialogFragment$onViewCreated$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_commerce_sdk_assistant_screencapture_ScreenCaptureDialogFragment$onViewCreated$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        DislikeEntityStructOpt dislikeEntityStructOpt = (DislikeEntityStructOpt) aCListenerS29S0200000_16.l0;
        if (dislikeEntityStructOpt != null) {
            List<DislikeEntityStructOpt> list = C679420Qe9.LIZ;
            int adapterPosition = ((C841410Wsq) aCListenerS29S0200000_16.l1).getAdapterPosition();
            Set<Integer> set = C679420Qe9.LIZIZ;
            if (set.contains(Integer.valueOf(adapterPosition))) {
                set.remove(Integer.valueOf(adapterPosition));
                ((ArrayList) C679420Qe9.LIZ).remove(dislikeEntityStructOpt);
            } else {
                set.add(Integer.valueOf(adapterPosition));
                ((ArrayList) C679420Qe9.LIZ).add(dislikeEntityStructOpt);
            }
            InterfaceC679410Qe8 interfaceC679410Qe8 = C679420Qe9.LIZLLL;
            if (interfaceC679410Qe8 != null) {
                interfaceC679410Qe8.LIZ();
            }
            ((C841410Wsq) aCListenerS29S0200000_16.l1).h2();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.demension.ContentViewHolder$bind$1", "com_ss_android_ugc_aweme_dislike_demension_ContentViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("BetaApplyDownloadButtonItemWidget")) {
            GameCPLogger.LIZJ("BetaApplyDownloadButtonItemWidget", "btnBetaApplyDownload double click");
        } else {
            BetaApplyDownloadButtonItemWidget betaApplyDownloadButtonItemWidget = (BetaApplyDownloadButtonItemWidget) aCListenerS29S0200000_16.l0;
            C19632011kh c19632011kh = (C19632011kh) aCListenerS29S0200000_16.l1;
            betaApplyDownloadButtonItemWidget.getClass();
            Context context = betaApplyDownloadButtonItemWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            betaApplyDownloadButtonItemWidget.sendIntent(new C19621411iz(context, c19632011kh.LIZJ, c19632011kh.LJI, c19632011kh.LJ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.bet.do.BetaApplyDownloadButtonItemWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_betaapply_download_BetaApplyDownloadButtonItemWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String enterFrom;
        String simpleName;
        SmartRouter.buildRoute(((FeedMusicPlaylistDetailAdapter.FeedMusicPlaylistDetailHeadHolder) aCListenerS29S0200000_16.l0).itemView.getContext(), ((BannerStruct) aCListenerS29S0200000_16.l1).getSchema()).open();
        InterfaceC2191751AjS interfaceC2191751AjS = ((FeedMusicPlaylistDetailAdapter.FeedMusicPlaylistDetailHeadHolder) aCListenerS29S0200000_16.l0).q;
        if (interfaceC2191751AjS == null || (enterFrom = interfaceC2191751AjS.getEnterFrom()) == null) {
            enterFrom = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("click_page", "playlist_anchor");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_activity_banner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBannerClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailHeadHolder$bindBanner$1$2", "com_ss_android_ugc_aweme_dsp_anchor_FeedMusicPlaylistDetailAdapter$FeedMusicPlaylistDetailHeadHolder$bindBanner$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        SmartRouter.buildRoute(((C2190401AhH) aCListenerS29S0200000_16.l0).v.getContext(), ((BannerStruct) aCListenerS29S0200000_16.l1).getSchema()).open();
        String simpleName = null;
        PublishPlaylistAnchorInfo anchorInfo = ((C2190401AhH) aCListenerS29S0200000_16.l0).v.v1(null, null);
        Iterator<Object> it = ((C2190401AhH) aCListenerS29S0200000_16.l0).x.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() instanceof SongListInfo) {
                i++;
            }
        }
        String title = ((BannerStruct) aCListenerS29S0200000_16.l1).getTitle();
        if (title == null) {
            title = "";
        }
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C2190321Ah9.LIZIZ(eventMapBuilderNewBuilder, anchorInfo.f);
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilderNewBuilder.appendParam("num_of_playlist", i);
        eventMapBuilderNewBuilder.appendParam("playlist_activity_name", title);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_activity_banner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistBannerClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/anchor/PublishPlaylistAnchorInfo;ILjava/lang/String;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.an.PublishPlaylistAdapter$CampaignBannerViewHolder$bind$1", "com_ss_android_ugc_aweme_dsp_anchor_PublishPlaylistAdapter$CampaignBannerViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C1350340l8P) aCListenerS29S0200000_16.l0).z.invoke(DialogTouchArea.ListSongCover);
        ((C1350340l8P) aCListenerS29S0200000_16.l0).y.invoke(((MusicDiversion) aCListenerS29S0200000_16.l1).getLunaSongId(), ((MusicDiversion) aCListenerS29S0200000_16.l1).getHitStrategy(), ((MusicDiversion) aCListenerS29S0200000_16.l1).getHitStrategyV2());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.GuideUseLunaCollectSongListAdapter$CollectMusicViewHolder$bindData$2", "com_ss_android_ugc_aweme_dsp_luna_GuideUseLunaCollectSongListAdapter$CollectMusicViewHolder$bindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((C1350340l8P) aCListenerS29S0200000_16.l0).z.invoke(DialogTouchArea.ListSongInfo);
        ((C1350340l8P) aCListenerS29S0200000_16.l0).y.invoke(((MusicDiversion) aCListenerS29S0200000_16.l1).getLunaSongId(), ((MusicDiversion) aCListenerS29S0200000_16.l1).getHitStrategy(), ((MusicDiversion) aCListenerS29S0200000_16.l1).getHitStrategyV2());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.GuideUseLunaCollectSongListAdapter$CollectMusicViewHolder$bindData$3", "com_ss_android_ugc_aweme_dsp_luna_GuideUseLunaCollectSongListAdapter$CollectMusicViewHolder$bindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        Editable text;
        ((BaseTextStickerInputLayoutV3) aCListenerS29S0200000_16.l0).LJIJ();
        InterfaceC677890Qbg interfaceC677890Qbg = ((C738010SqS) aCListenerS29S0200000_16.l1).LIZJ;
        String simpleName = null;
        if (interfaceC677890Qbg != null) {
            TextStickerEditText mEditText = ((BaseTextStickerInputLayoutV3) aCListenerS29S0200000_16.l0).getMEditText();
            if (mEditText != null) {
                text = mEditText.getText();
            } else {
                text = null;
            }
            interfaceC677890Qbg.LIZ(String.valueOf(text));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.BaseTextStickerInputLayoutV3$ReadText$initView$1", "com_ss_android_ugc_aweme_editSticker_text_BaseTextStickerInputLayoutV3$ReadText$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0) && ((C1667130tNM) aCListenerS29S0200000_16.l1).LJIIIIZZ.LIZLLL()) {
            EventMapBuilder eventMapBuilderLIZ = ((C1667130tNM) aCListenerS29S0200000_16.l1).LIZ();
            eventMapBuilderLIZ.appendParam("quit_method", "back");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("survey_quit", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPanel$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_interestselection_QuestionPanel$special$$inlined$setDebounceClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.interestselection.QuestionPanel$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_interestselection_QuestionPanel$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("BetaApplyButtonItemWidget")) {
            GameCPLogger.LIZJ("BetaApplyButtonItemWidget", "btnBetaApplyDownload double click");
        } else {
            BetaApplyButtonItemWidget betaApplyButtonItemWidget = (BetaApplyButtonItemWidget) aCListenerS29S0200000_16.l0;
            Context context = betaApplyButtonItemWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C19638311li c19638311li = (C19638311li) aCListenerS29S0200000_16.l1;
            betaApplyButtonItemWidget.sendIntent(new C19621911j4(context, c19638311li.LIZJ, c19638311li.LJ, c19638311li.LIZIZ));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.bet.sig2.BetaApplyButtonItemWidget$onUpdate$2$1", "com_bytedance_android_gamecp_business_gamedetail_component_betaapply_signup_BetaApplyButtonItemWidget$onUpdate$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aCListenerS29S0200000_16.l0;
        int i = miniAppLandingPageActivityV2.L;
        String subSource = miniAppLandingPageActivityV2.Z;
        String schema = ((MiniAppOrderListResponse) aCListenerS29S0200000_16.l1).getSchema();
        HomePageLandingParam homePageLandingParam = ((MiniAppLandingPageActivityV2) aCListenerS29S0200000_16.l0).P;
        Intrinsics.checkNotNullParameter(subSource, "subSource");
        Intrinsics.checkNotNullParameter(homePageLandingParam, "homePageLandingParam");
        SmartRouter.buildRoute(miniAppLandingPageActivityV2, MiniAppLandingPageUtil.LIZJ(i, subSource, schema, homePageLandingParam)).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", C20231413zB.LJII(i));
        eventMapBuilderNewBuilder.appendParam("click_position", "deep_module");
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C20231413zB.LJJIIZI("mp_landing_page_click_more", mapBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initUpdateView$3$2", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppLandingPageActivityV2$initUpdateView$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        MutableLiveData<Boolean> mutableLiveData;
        String str;
        String simpleName;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        C20576615Wv c20576615Wv = ((LifeServiceMultiCommentLynxIndicatorView) aCListenerS29S0200000_16.l0).n;
        if (c20576615Wv != null && (mutableLiveData3 = c20576615Wv.a) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
            C20576615Wv c20576615Wv2 = ((LifeServiceMultiCommentLynxIndicatorView) aCListenerS29S0200000_16.l0).n;
            if (c20576615Wv2 != null && (mutableLiveData4 = c20576615Wv2.a) != null) {
                mutableLiveData4.setValue(Boolean.FALSE);
            }
            ((RemoteImageView) aCListenerS29S0200000_16.l1).setActualImageResource(R.drawable.__res_0x7f08346a);
        } else {
            C20576615Wv c20576615Wv3 = ((LifeServiceMultiCommentLynxIndicatorView) aCListenerS29S0200000_16.l0).n;
            if (c20576615Wv3 != null && (mutableLiveData = c20576615Wv3.a) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            ((RemoteImageView) aCListenerS29S0200000_16.l1).setActualImageResource(R.drawable.__res_0x7f083466);
        }
        C20576615Wv c20576615Wv4 = ((LifeServiceMultiCommentLynxIndicatorView) aCListenerS29S0200000_16.l0).n;
        if (c20576615Wv4 != null && (mutableLiveData2 = c20576615Wv4.a) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            str = "voice";
        } else {
            str = "silence";
        }
        C16G3 c16g3 = ((LifeServiceMultiCommentLynxIndicatorView) aCListenerS29S0200000_16.l0).v;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        C16GB.LIZIZ("rate_item_voice", c16g3, eventMapBuilderNewBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.LifeServiceMultiCommentLynxIndicatorView$initView$2$1", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_LifeServiceMultiCommentLynxIndicatorView$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        MutableLiveData<Boolean> mutableLiveData;
        String str;
        String simpleName;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        C20576615Wv c20576615Wv = ((C16G4) aCListenerS29S0200000_16.l0).s;
        if (c20576615Wv != null && (mutableLiveData3 = c20576615Wv.a) != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
            C20576615Wv c20576615Wv2 = ((C16G4) aCListenerS29S0200000_16.l0).s;
            if (c20576615Wv2 != null && (mutableLiveData4 = c20576615Wv2.a) != null) {
                mutableLiveData4.setValue(Boolean.FALSE);
            }
            ((RemoteImageView) aCListenerS29S0200000_16.l1).setActualImageResource(R.drawable.__res_0x7f08346a);
        } else {
            C20576615Wv c20576615Wv3 = ((C16G4) aCListenerS29S0200000_16.l0).s;
            if (c20576615Wv3 != null && (mutableLiveData = c20576615Wv3.a) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            ((RemoteImageView) aCListenerS29S0200000_16.l1).setActualImageResource(R.drawable.__res_0x7f083466);
        }
        C20576615Wv c20576615Wv4 = ((C16G4) aCListenerS29S0200000_16.l0).s;
        if (c20576615Wv4 != null && (mutableLiveData2 = c20576615Wv4.a) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
            str = "voice";
        } else {
            str = "silence";
        }
        Map<String, String> trackParams = ((C16G4) aCListenerS29S0200000_16.l0).getTrackParams();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        C16GB.LIZ(eventMapBuilderNewBuilder, "rate_item_voice", trackParams);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.LifeServiceCommentLynxIndicatorView$initView$2$1", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_LifeServiceCommentLynxIndicatorView$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0)) {
            ((C681810Qi0) aCListenerS29S0200000_16.l1).e.getEditReportModel().setHasUsedCameraSwitch(Boolean.TRUE);
            C681810Qi0 c681810Qi0 = (C681810Qi0) aCListenerS29S0200000_16.l1;
            C680150QfK c680150QfK = c681810Qi0.f;
            KProperty<?>[] kPropertyArr = C681810Qi0.g;
            ((C0R1H) c680150QfK.getValue(c681810Qi0, kPropertyArr[0])).Ah1(false);
            C681810Qi0 c681810Qi02 = (C681810Qi0) aCListenerS29S0200000_16.l1;
            ((InterfaceC687550QrG) c681810Qi02.f.getValue(c681810Qi02, kPropertyArr[0])).RD(false, C1496380ovx.LIZ("bpea-camera_tools_record_toolbar_switch"), "shoot_icon", false);
            C685610Qo8.LIZ = true;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec.ImageSearchRecordDockBarSlotItem$bindView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_record_ImageSearchRecordDockBarSlotItem$bindView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String strLIZ;
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("NewMiniGameWidget")) {
            GameCPLogger.LIZJ("NewMiniGameWidget", "miniGameButton double click");
        } else {
            C968060bBp c968060bBpLIZ = ((C968390bCM) aCListenerS29S0200000_16.l0).LIZ();
            if (c968060bBpLIZ != null && (strLIZ = c968060bBpLIZ.LIZ()) != null) {
                ((NewMiniGameWidget) aCListenerS29S0200000_16.l1).k4(new C0QPW(strLIZ));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.minigameplaybutton.NewMiniGameWidget$onUpdate$4$1", "com_bytedance_android_gamecp_business_gamedetail_component_convertbtn_minigameplaybutton_NewMiniGameWidget$onUpdate$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        LinearLayout linearLayout = ((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).j;
        if (linearLayout != null && linearLayout.getChildCount() == 3) {
            CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), ((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).getString(R.string.__res_0x7f111191, 3));
        } else {
            ((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).LLJJIJIIJIL((List) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element);
            ((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).LLJJJIL((List) ((Ref.ObjectRef) aCListenerS29S0200000_16.l1).element);
            ((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).getUiActions().LJ.invoke(((ChapterDetailEditScene) aCListenerS29S0200000_16.l0).l);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha42.edi.ChapterDetailEditScene$initKnowledgeDetailView$2$3", "com_ss_android_ugc_aweme_shortvideo_edit_chapterdetail_edit_ChapterDetailEditScene$initKnowledgeDetailView$2$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C1361390lQE mColor = ((TextStickerInputLayoutV3) aCListenerS29S0200000_16.l0).getMColor();
        ColorSelectLayout colorSelectLayout = mColor.LIZIZ;
        if (colorSelectLayout != null) {
            colorSelectLayout.setSelectColorView(mColor.LIZ);
        }
        ViewGroup viewGroup = ((C677900Qbh) aCListenerS29S0200000_16.l1).LIZJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view2 = ((C677900Qbh) aCListenerS29S0200000_16.l1).LIZ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS29S0200000_16.l0).getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LJIILIIL("color");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$Style$initView$1", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$Style$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        Function1<? super Boolean, Boolean> function1;
        String simpleName;
        C680020Qf7 c680020Qf7 = (C680020Qf7) aCListenerS29S0200000_16.l0;
        boolean z = c680020Qf7.LJIIJJI;
        if (!z) {
            if (c680020Qf7.LJIIL) {
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context context = (Context) aCListenerS29S0200000_16.l1;
                C1773190w8Q.LIZLLL(c1773190w8Q, context, context.getResources().getString(R.string.__res_0x7f1173e7)).LIZ();
            }
        } else {
            C680010Qf6 c680010Qf6 = c680020Qf7.LIZIZ;
            if (!c680010Qf6.LJIIL && ((function1 = c680010Qf6.LJIIIIZZ) == null || !function1.invoke(Boolean.valueOf(z)).booleanValue())) {
                final C680020Qf7 c680020Qf72 = (C680020Qf7) aCListenerS29S0200000_16.l0;
                C680010Qf6 c680010Qf62 = c680020Qf72.LIZIZ;
                final boolean zIsAccessibilityFocused = c680020Qf72.LJIIIIZZ.isAccessibilityFocused();
                c680020Qf72.LJII.animate().rotationBy(-180).setDuration(200L).withStartAction(new Runnable() { // from class: X.0Qf9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!zIsAccessibilityFocused) {
                            c680020Qf72.LJII.setEnabled(false);
                        }
                    }
                }).withEndAction(new Runnable() { // from class: X.0Qf8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c680020Qf72.LJII.setRotation(0.0f);
                        if (!zIsAccessibilityFocused) {
                            c680020Qf72.LJII.setEnabled(true);
                        }
                    }
                }).start();
                Function1<? super View, Unit> function12 = c680010Qf62.LJI;
                if (function12 != null) {
                    function12.invoke(c680020Qf72.LJII);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.mai.StickerCameraReverseView$initView$5", "com_ss_android_ugc_aweme_sticker_view_internal_main_StickerCameraReverseView$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String strLIZ;
        String simpleName;
        aCListenerS29S0200000_16.getClass();
        if (C0WPQ.LIZJ("MiniGameBarWidget")) {
            GameCPLogger.LIZJ("MiniGameBarWidget", "miniGameButton double click");
        } else {
            C968060bBp c968060bBpLIZ = ((C968390bCM) aCListenerS29S0200000_16.l0).LIZ();
            if (c968060bBpLIZ != null && (strLIZ = c968060bBpLIZ.LIZ()) != null) {
                ((MiniGameBarWidget) aCListenerS29S0200000_16.l1).sendIntent(new C0QPW(strLIZ));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.minigamebar.MiniGameBarWidget$onUpdate$4$1", "com_bytedance_android_gamecp_business_gamedetail_component_minigamebar_MiniGameBarWidget$onUpdate$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$71(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        int adapterPosition = ((C1129390fO2) aCListenerS29S0200000_16.l0).getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < ((ArrayList) ((C1129330fNw) aCListenerS29S0200000_16.l1).a).size()) {
            GameItemData gameItemData = (GameItemData) ((ArrayList) ((C1129330fNw) aCListenerS29S0200000_16.l1).a).get(adapterPosition);
            C0QTC<GameItemData> c0qtc = ((C1129330fNw) aCListenerS29S0200000_16.l1).b;
            if (c0qtc != null) {
                Intrinsics.checkNotNull(view);
                c0qtc.LIZ(view, gameItemData);
            }
            ((C1129330fNw) aCListenerS29S0200000_16.l1).getClass();
            C1129330fNw.LLLLIL("mp_click", gameItemData);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.v.MiniGameImportDialogViewWrapper$GameListAdapter$onCreateViewHolder$1", "com_bytedance_android_ug_legacy_bargain_view_MiniGameImportDialogViewWrapper$GameListAdapter$onCreateViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$72(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        InterfaceC681430QhO interfaceC681430QhO = (InterfaceC681430QhO) aCListenerS29S0200000_16.l0;
        if (interfaceC681430QhO != null) {
            interfaceC681430QhO.LJIJI(((C681460QhR) aCListenerS29S0200000_16.l1).LJI.k);
        }
        Effect effect = (Effect) ((C681460QhR) aCListenerS29S0200000_16.l1).LIZIZ.stickerChanges().LJIJJ().getValue();
        if (effect != null) {
            ((C681460QhR) aCListenerS29S0200000_16.l1).LIZ.LIZJ(effect);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.mim1.personalEffect.PersonalEffectView$2", "com_ss_android_ugc_aweme_sticker_types_mimoji_personalEffect_PersonalEffectView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$74(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        C700800RUd c700800RUd;
        int i;
        int adapterPosition = ((C700790RUc) aCListenerS29S0200000_16.l0).getAdapterPosition();
        if (adapterPosition != -1 && (i = (c700800RUd = (C700800RUd) aCListenerS29S0200000_16.l1).f) != adapterPosition) {
            if (!FileUtils.LIZJ(((EffectModel) ((ArrayList) c700800RUd.b).get(adapterPosition)).resDir)) {
                adapterPosition = -1;
            }
            c700800RUd.f = adapterPosition;
            C700800RUd c700800RUd2 = (C700800RUd) aCListenerS29S0200000_16.l1;
            InterfaceC678890QdI interfaceC678890QdI = c700800RUd2.e;
            if (interfaceC678890QdI != null) {
                interfaceC678890QdI.LIZ((EffectModel) ((ArrayList) c700800RUd2.b).get(((C700790RUc) aCListenerS29S0200000_16.l0).getAdapterPosition()));
                c700800RUd2.notifyItemChanged(i);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.p.ef.sty.EffectPoiStyleItemAdapter$ViewHolder$3", "com_ss_android_ugc_gamora_editor_sticker_poi_effect_style_EffectPoiStyleItemAdapter$ViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$75(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String simpleName;
        ((AbstractC839410Wpc) aCListenerS29S0200000_16.l0).LIZJ();
        if (!((C810660VkL) aCListenerS29S0200000_16.l1).D1()) {
            for (C810660VkL c810660VkL : ((AbstractC839410Wpc) aCListenerS29S0200000_16.l0).getItemViews()) {
                c810660VkL.setItemSelected(Intrinsics.areEqual(view, c810660VkL));
            }
        }
        AbstractC839410Wpc abstractC839410Wpc = (AbstractC839410Wpc) aCListenerS29S0200000_16.l0;
        abstractC839410Wpc.LIZJ();
        if (abstractC839410Wpc.l != null) {
            Iterator it = ((ArrayList) abstractC839410Wpc.k).iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C810660VkL c810660VkL2 = (C810660VkL) next;
                    if (c810660VkL2.D1()) {
                        C0QQ6 c0qq6 = abstractC839410Wpc.l;
                        if (c0qq6 != null) {
                            c0qq6.LIZ(c810660VkL2, i);
                        }
                    } else {
                        i = i2;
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
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2.v.CustomSelectionPanelView$setItems$1$1$1", "com_ss_android_ugc_aweme_c2feed_view_CustomSelectionPanelView$setItems$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        String word;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0200000_16.l0)) {
            C2TopSearchBar c2TopSearchBar = (C2TopSearchBar) aCListenerS29S0200000_16.l1;
            if (c2TopSearchBar.g == null) {
                Lazy lazy = C2HeaderSearchUtils.LIZ;
                Context context = c2TopSearchBar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C2HeaderSearchUtils.LIZ(context, ((C2TopSearchBar) aCListenerS29S0200000_16.l1).g, "input");
                Iterator it = ((ArrayList) ((C2TopSearchBar) aCListenerS29S0200000_16.l1).i).iterator();
                while (it.hasNext()) {
                    ((InterfaceC678470Qcc) it.next()).LIZIZ();
                }
            } else {
                Lazy lazy2 = C2HeaderSearchUtils.LIZ;
                Context context2 = c2TopSearchBar.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Word word2 = ((C2TopSearchBar) aCListenerS29S0200000_16.l1).g;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, "//search");
                if (word2 != null) {
                    word = word2.getWord();
                } else {
                    word = null;
                }
                smartRouteBuildRoute.withParam("keyword", word);
                smartRouteBuildRoute.withParam("search_from", "homepage_square_search_bar_inner");
                smartRouteBuildRoute.withParam("needBack2Origin", 1);
                smartRouteBuildRoute.withParam("type", "experience");
                smartRouteBuildRoute.withParam("tab_index", 1);
                smartRouteBuildRoute.withParam("enter_from", "homepage_square");
                smartRouteBuildRoute.withParam("search_entrance_style", "input");
                smartRouteBuildRoute.withParam("is_search_button", ProfileManager.VERSION);
                smartRouteBuildRoute.withParam("previous_page", "homepage_square");
                smartRouteBuildRoute.open();
                Iterator it2 = ((ArrayList) ((C2TopSearchBar) aCListenerS29S0200000_16.l1).i).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC678470Qcc) it2.next()).LIZ();
                }
            }
            ((C2TopSearchBar) aCListenerS29S0200000_16.l1).H1();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.v.C2TopSearchBar$init$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_c2recommend_view_C2TopSearchBar$init$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$70(ACListenerS29S0200000_16 aCListenerS29S0200000_16, View view) {
        Context context;
        String strLIZIZ;
        Context context2;
        String string;
        ((C684870Qmw) aCListenerS29S0200000_16.l0).LIZIZ.LIZ(String.valueOf(((FaceStickerBean) aCListenerS29S0200000_16.l1).getStickerId()));
        InterfaceC497700JWz commerceService = C2268221DjV.LIZ().getCommerceService();
        TextView textView = ((C684870Qmw) aCListenerS29S0200000_16.l0).LJ;
        String simpleName = null;
        if (textView != null) {
            context = textView.getContext();
        } else {
            context = null;
        }
        FaceStickerCommerceBean faceStickerCommerceBean = ((FaceStickerBean) aCListenerS29S0200000_16.l1).getFaceStickerCommerceBean();
        if (faceStickerCommerceBean != null) {
            strLIZIZ = faceStickerCommerceBean.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!commerceService.openAdOpenUrl(context, strLIZIZ, false)) {
            InterfaceC497700JWz commerceService2 = C2268221DjV.LIZ().getCommerceService();
            TextView textView2 = ((C684870Qmw) aCListenerS29S0200000_16.l0).LJ;
            if (textView2 != null) {
                context2 = textView2.getContext();
            } else {
                context2 = null;
            }
            C684870Qmw c684870Qmw = (C684870Qmw) aCListenerS29S0200000_16.l0;
            FaceStickerCommerceBean faceStickerCommerceBean2 = ((FaceStickerBean) aCListenerS29S0200000_16.l1).getFaceStickerCommerceBean();
            if (faceStickerCommerceBean2 != null) {
                string = faceStickerCommerceBean2.LIZLLL();
            } else {
                string = null;
            }
            String strValueOf = String.valueOf(((FaceStickerBean) aCListenerS29S0200000_16.l1).getStickerId());
            c684870Qmw.getClass();
            if (!TextUtils.isEmpty(string)) {
                Uri.Builder builderAppendQueryParameter = Uri.parse(string).buildUpon().appendQueryParameter("enter_from", "commerce_sticker_button");
                if (TextUtils.isEmpty(strValueOf)) {
                    strValueOf = "";
                }
                string = builderAppendQueryParameter.appendQueryParameter("sticker_id", strValueOf).build().toString();
            }
            commerceService2.openAdWebUrl(context2, string, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0200000_16.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.com2.CommerceStickerGoodsInfo$showCommerceSticker$1", "com_ss_android_ugc_aweme_sticker_types_commerce_CommerceStickerGoodsInfo$showCommerceSticker$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS29S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS29S0200000_16(X.C677900Qbh r2, com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3 r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 61 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS29S0200000_16.<init>(X.0Qbh, com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3, int):void");
    }

    public ACListenerS29S0200000_16(AbstractC839410Wpc abstractC839410Wpc, C810660VkL c810660VkL, int i, int i2) {
        this.$t = i2;
        this.l0 = abstractC839410Wpc;
        this.l1 = c810660VkL;
    }
}
