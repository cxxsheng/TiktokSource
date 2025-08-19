package Y;

import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.C03DN;
import X.C03XD;
import X.C04CP;
import X.C0DG5;
import X.C0E4R;
import X.C1013403qz;
import X.C1014403r9;
import X.C1021840caZ;
import X.C1050920dLT;
import X.C10880047f;
import X.C1101904Co;
import X.C1226010hts;
import X.C1362680lSJ;
import X.C142P;
import X.C14HE;
import X.C1690980tzp;
import X.C1695730u7U;
import X.C16EO;
import X.C19259510Gg;
import X.C19353610gt;
import X.C2002107m4;
import X.C2127408Ez;
import X.C21629519e6;
import X.C23646098f;
import X.C2399211IpI;
import X.C2401111IsM;
import X.C565630M0g;
import X.C709902j8;
import X.C788780Uq9;
import X.C807780Vfh;
import X.C845903Cc;
import X.C931703do;
import X.C932603dx;
import X.C953303hI;
import X.InterfaceC1021830caY;
import X.InterfaceC1659530tB6;
import X.InterfaceC20123613hn;
import X.InterfaceC986203mb;
import X.RunnableC1012603qr;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabliveGuideFragment;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ad.AdLiveWindowSession;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchPhotoAlbumTagPresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basic.component.MPFTabRefreshComponent;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.AdSlidesPhotoIndicator;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.components.EVideoTaskComponent;
import com.ss.android.ugc.aweme.detail.jingxuan.JxPadCleanModeComponent;
import com.ss.android.ugc.aweme.detail.jingxuan.PadCleanModeComponent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.music.SearchMusicPlayModule;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.RelationFeedWaterFallComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.guide.FollowTabPinTopGuideComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.danmaku.presenter.FeedDanmakuPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.presenter.FeedAISearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.antiaddictionavoidopt.AntiAddictionAvoidComponent;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.component.PadAutoNextComponent;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.subtitle.FeedSubtitlePresenter;
import com.ss.android.ugc.aweme.feed.tetris.component.MARecommendFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowPlayProgressComponent;
import com.ss.android.ugc.aweme.fps.AppLaunchFpsReportHelp;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MFTaskPageComponent;
import com.ss.android.ugc.aweme.homepage.tab.container.MFHomeContainerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot.MRMainTabClickComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFErrorHandlerTriggerComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFPageReportComponent;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent;
import com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFLauncherPageStateComponent;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussEdgeTransView;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.GroupChatComponent;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.cover.LACommonCoverPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.TipsPresenter2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoHighlightPresenter;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pinch.component.PinchComponent;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectBusinessOwner;
import com.ss.android.ugc.campaign.coin.task.common.UgFeedActionListenerComponent;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.push.permission_dialog.popupnotice.PushPermissionFollowTabComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class AObjectS141S0100000_1 implements Observer {
    public final int $t;
    public Object l0;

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
        }
    }

    public static final void onChanged$28(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((Function0) aObjectS141S0100000_1.l0).invoke();
    }

    public static final void onChanged$30(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((FollowTabPinTopGuideComponent) aObjectS141S0100000_1.l0).LJJZ();
    }

    public static final void onChanged$31(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((FollowTabPinTopGuideComponent) aObjectS141S0100000_1.l0).LJJZ();
    }

    public static final void onChanged$40(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((MARecommendFeedComponent) aObjectS141S0100000_1.l0).getClass();
    }

    public static final void onChanged$49(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((HotSpotDiscussEdgeTransView) aObjectS141S0100000_1.l0).LIZ();
    }

    public static final void onChanged$63(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((Observer) aObjectS141S0100000_1.l0).onChanged(obj);
    }

    public static final void onChanged$68(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((Function0) aObjectS141S0100000_1.l0).invoke();
    }

    public AObjectS141S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$18(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        JxPadCleanModeComponent jxPadCleanModeComponent = (JxPadCleanModeComponent) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(cleanModeCommand);
        jxPadCleanModeComponent.LJL(cleanModeCommand);
    }

    public static final void onChanged$2(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        FragmentActivity activity = ((Fragment) aObjectS141S0100000_1.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onChanged$39(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((MARecommendFeedComponent) aObjectS141S0100000_1.l0).onFeedCacheEvent(((Number) obj).intValue());
    }

    public static final void onChanged$43(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        MFHomeContainerComponent mFHomeContainerComponent = (MFHomeContainerComponent) aObjectS141S0100000_1.l0;
        C1014403r9 c1014403r9 = mFHomeContainerComponent.o;
        if (c1014403r9 != null) {
            mFHomeContainerComponent.YC0(c1014403r9.LIZ, "auto_resume_on_tab_change");
        }
    }

    public static final void onChanged$5(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((TextView) aObjectS141S0100000_1.l0).setText((String) obj);
    }

    public static final void onChanged$66(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((ImageView) aObjectS141S0100000_1.l0).setImageBitmap((Bitmap) obj);
    }

    public static final void onChanged$75(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        PushPermissionFollowTabComponent pushPermissionFollowTabComponent = (PushPermissionFollowTabComponent) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        bool.booleanValue();
        pushPermissionFollowTabComponent.getClass();
    }

    public static final void onChanged$84(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if ("HOME".equals(obj)) {
            ((MRMainTabClickComponent) aObjectS141S0100000_1.l0).Fl0();
        }
    }

    public static final void onChanged$10(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        View view = ((C0E4R) aObjectS141S0100000_1.l0).getQuery().find(R.id.eh3).view();
        Intrinsics.checkNotNull(num);
        view.setVisibility(num.intValue());
    }

    public static final void onChanged$15(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Float f = (Float) obj;
        SmartImageView smartImageView = (SmartImageView) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(f);
        smartImageView.setAlpha(f.floatValue());
    }

    public static final void onChanged$16(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        AdSlidesPhotoIndicator adSlidesPhotoIndicator = ((C10880047f) aObjectS141S0100000_1.l0).a;
        if (adSlidesPhotoIndicator != null) {
            Intrinsics.checkNotNull(num);
            adSlidesPhotoIndicator.setPosition(num.intValue());
        }
    }

    public static final void onChanged$19(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        IPadCommonService iPadCommonService = (IPadCommonService) ((PadCleanModeComponent) aObjectS141S0100000_1.l0).j.getValue();
        if (iPadCommonService != null) {
            iPadCommonService.LJIIIZ(cleanModeCommand.LIZ ? 1 : 0);
        }
    }

    public static final void onChanged$20(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        final View viewLJJIJL;
        final Boolean bool = (Boolean) obj;
        CachalotFeedViewModule cachalotFeedViewModule = ((SearchMusicPlayModule) aObjectS141S0100000_1.l0).i;
        if (cachalotFeedViewModule != null && (viewLJJIJL = cachalotFeedViewModule.LJJIJL()) != null) {
            final SearchMusicPlayModule searchMusicPlayModule = (SearchMusicPlayModule) aObjectS141S0100000_1.l0;
            TimonTransmit.android_view_View_post(viewLJJIJL, new Runnable() { // from class: X.03i5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int height;
                    View view = viewLJJIJL;
                    int paddingLeft = view.getPaddingLeft();
                    int paddingTop = viewLJJIJL.getPaddingTop();
                    int paddingRight = viewLJJIJL.getPaddingRight();
                    if (bool.booleanValue()) {
                        height = ((View) searchMusicPlayModule.k.getValue()).getHeight();
                    } else {
                        height = 0;
                    }
                    view.setPadding(paddingLeft, paddingTop, paddingRight, height);
                }
            });
        }
    }

    public static final void onChanged$29(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((Function1) aObjectS141S0100000_1.l0).invoke(Long.valueOf(((FeedPlayProgressParam) obj).LJ()));
    }

    public static final void onChanged$3(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            ((View) aObjectS141S0100000_1.l0).setVisibility(0);
        }
    }

    public static final void onChanged$34(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedAISearchEntrancePresenter feedAISearchEntrancePresenter = (FeedAISearchEntrancePresenter) aObjectS141S0100000_1.l0;
            if (feedAISearchEntrancePresenter.videoItemParams != null) {
                feedAISearchEntrancePresenter.U("ai_publish_view_more_button_show");
                feedAISearchEntrancePresenter.T("ai_chat_button_show");
            }
        }
    }

    public static final void onChanged$36(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String aid;
        Aweme currentAweme = ((PadAutoNextComponent) aObjectS141S0100000_1.l0).getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, obj)) {
            ((PadAutoNextComponent) aObjectS141S0100000_1.l0).LJLJJLL();
        }
    }

    public static final void onChanged$47(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String str = (String) obj;
        if (str != null && !Intrinsics.areEqual(str, ((MPFLauncherPageStateComponent) aObjectS141S0100000_1.l0).a)) {
            ((MPFLauncherPageStateComponent) aObjectS141S0100000_1.l0).a = str;
            PageExecutionHelper.INSTANCE.toggle(PageExecutionType.MAIN_TAB_CLICK);
        }
    }

    public static final void onChanged$48(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        HotSpotDiscussView hotSpotDiscussView = (HotSpotDiscussView) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(num);
        hotSpotDiscussView.setState(num.intValue());
    }

    public static final void onChanged$52(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((View) aObjectS141S0100000_1.l0).setVisibility(8);
        }
    }

    public static final void onChanged$53(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((View) aObjectS141S0100000_1.l0).setVisibility(8);
        } else {
            ((View) aObjectS141S0100000_1.l0).setVisibility(0);
        }
    }

    public static final void onChanged$56(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        TipsPresenter2 tipsPresenter2 = (TipsPresenter2) ((TipsPresenter) aObjectS141S0100000_1.l0);
        TimonTransmit.android_view_View_post(tipsPresenter2.getView(), new RunnableC1012603qr(tipsPresenter2));
    }

    public static final void onChanged$6(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((View) aObjectS141S0100000_1.l0).setVisibility(8);
        }
    }

    public static final void onChanged$60(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ((PinchComponent) aObjectS141S0100000_1.l0).a.feedViewPagerContext().LJIILLIIL(((Boolean) ((Pair) obj).getFirst()).booleanValue());
    }

    public static final void onChanged$65(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ImageView imageView = (ImageView) aObjectS141S0100000_1.l0;
        if (zBooleanValue) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public static final void onChanged$69(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner;
        if (((Boolean) ((Pair) obj).getSecond()).booleanValue() && (pendantSatisfactionCollectBusinessOwner = (PendantSatisfactionCollectBusinessOwner) ((UgFeedActionListenerComponent) aObjectS141S0100000_1.l0).k.getValue()) != null) {
            pendantSatisfactionCollectBusinessOwner.LIZIZ();
        }
    }

    public static final void onChanged$70(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner;
        if (((C788780Uq9) obj).LIZIZ && (pendantSatisfactionCollectBusinessOwner = (PendantSatisfactionCollectBusinessOwner) ((UgFeedActionListenerComponent) aObjectS141S0100000_1.l0).k.getValue()) != null) {
            pendantSatisfactionCollectBusinessOwner.LIZIZ();
        }
    }

    public static final void onChanged$71(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        int i;
        FrameLayout frameLayout = (FrameLayout) aObjectS141S0100000_1.l0;
        if (((Integer) obj).intValue() > 0) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
    }

    public static final void onChanged$72(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        float f;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            View view = (View) aObjectS141S0100000_1.l0;
            if (bool.booleanValue()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view.setAlpha(f);
        }
    }

    public static final void onChanged$73(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            View view = (View) aObjectS141S0100000_1.l0;
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$76(AObjectS141S0100000_1 aObjectS141S0100000_1, final Object obj) {
        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
        final Observer observer = (Observer) aObjectS141S0100000_1.l0;
        archTaskExecutor.postToMainThread(new Runnable() { // from class: X.03lz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                observer.onChanged(obj);
            }
        });
    }

    public static final void onChanged$77(AObjectS141S0100000_1 aObjectS141S0100000_1, final Object obj) {
        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
        final Observer observer = (Observer) aObjectS141S0100000_1.l0;
        archTaskExecutor.postToMainThread(new Runnable() { // from class: X.03m0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                observer.onChanged(obj);
            }
        });
    }

    public static final void onChanged$81(AObjectS141S0100000_1 aObjectS141S0100000_1, final Object obj) {
        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
        final Observer observer = (Observer) aObjectS141S0100000_1.l0;
        archTaskExecutor.postToMainThread(new Runnable() { // from class: X.03m1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                observer.onChanged(obj);
            }
        });
    }

    public static final void onChanged$9(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        int i;
        View view = (View) aObjectS141S0100000_1.l0;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    public static final void onChanged$0(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && ((View) aObjectS141S0100000_1.l0) != null) {
            if (bool.booleanValue()) {
                ((View) aObjectS141S0100000_1.l0).animate().alpha(0.5f).setDuration(300L).start();
            } else {
                ((View) aObjectS141S0100000_1.l0).animate().alpha(1.0f).setDuration(300L).start();
            }
        }
    }

    public static final void onChanged$17(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Aweme awemeAl1 = C2002107m4.al1(((EVideoTaskComponent) aObjectS141S0100000_1.l0).LJJLIIJ());
        if (!((EVideoTaskComponent) aObjectS141S0100000_1.l0).j.contains(awemeAl1.getAid())) {
            ((EVideoTaskComponent) aObjectS141S0100000_1.l0).j.add(awemeAl1.getAid());
        }
    }

    public static final void onChanged$21(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        int iIntValue;
        String string;
        Integer num = (Integer) obj;
        PlaylistAddSongFragment playlistAddSongFragment = (PlaylistAddSongFragment) aObjectS141S0100000_1.l0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        TextView textView = playlistAddSongFragment.G;
        if (textView != null) {
            if (iIntValue <= 0) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1160ab);
            } else {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1160aa, Integer.valueOf(iIntValue));
            }
            textView.setText(string);
        }
    }

    public static final void onChanged$22(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 2 && ((C931703do) aObjectS141S0100000_1.l0).hasBind()) {
                C931703do c931703do = (C931703do) aObjectS141S0100000_1.l0;
                c931703do.X(c931703do.g);
            }
        }
    }

    public static final void onChanged$26(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Fragment fragmentPc1;
        if (!((Boolean) obj).booleanValue()) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null) {
                fragmentPc1 = iMFPageAbility.Pc1();
            } else {
                fragmentPc1 = null;
            }
            if (Intrinsics.areEqual(fragmentPc1, ((AlienCardTemplateComponent) aObjectS141S0100000_1.l0).getFragment())) {
                ((AlienCardTemplateComponent) aObjectS141S0100000_1.l0).LJLLLL();
            }
        }
    }

    public static final void onChanged$27(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Fragment fragmentPc1;
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            fragmentPc1 = iMFPageAbility.Pc1();
        } else {
            fragmentPc1 = null;
        }
        if (Intrinsics.areEqual(fragmentPc1, ((AlienCardTemplateComponent) aObjectS141S0100000_1.l0).getFragment())) {
            ((AlienCardTemplateComponent) aObjectS141S0100000_1.l0).LJLLLL();
        }
    }

    public static final void onChanged$33(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (((CleanModeCommand) obj).LIZ) {
            View view = ((FeedAISearchEntrancePresenter) aObjectS141S0100000_1.l0).b;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = ((FeedAISearchEntrancePresenter) aObjectS141S0100000_1.l0).b;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    public static final void onChanged$35(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        C932603dx c932603dx = (C932603dx) obj;
        if (c932603dx != null) {
            int i = C03DN.LIZ[c932603dx.LIZJ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((AntiAddictionAvoidComponent) aObjectS141S0100000_1.l0).LJJZ(c932603dx.LIZ);
                    C2399211IpI.LIZIZ.LJIJJ(c932603dx.LIZ);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ((AntiAddictionAvoidComponent) aObjectS141S0100000_1.l0).LJJZ(c932603dx.LIZIZ);
        }
    }

    public static final void onChanged$38(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        DuxTextView duxTextView;
        if (((Boolean) obj).booleanValue()) {
            DuxTextView duxTextView2 = ((FeedSubtitlePresenter) aObjectS141S0100000_1.l0).b;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
                return;
            }
            return;
        }
        if (C23646098f.LIZ() || (duxTextView = ((FeedSubtitlePresenter) aObjectS141S0100000_1.l0).b) == null) {
            return;
        }
        duxTextView.setVisibility(8);
    }

    public static final void onChanged$4(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        C0DG5 c0dg5 = (C0DG5) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(num);
        int iIntValue = num.intValue();
        ViewGroup.LayoutParams layoutParams = c0dg5.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0dg5, layoutParams);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0dg5, new FrameLayout.LayoutParams(-1, iIntValue));
    }

    public static final void onChanged$42(AObjectS141S0100000_1 aObjectS141S0100000_1, Object tabId) {
        C1013403qz c1013403qz;
        FragmentActivity activity = ((MFTaskPageComponent) aObjectS141S0100000_1.l0).getActivity();
        if (activity != null && (c1013403qz = (C1013403qz) ViewModelProviders.of(activity).get(C1013403qz.class)) != null) {
            Intrinsics.checkNotNull(tabId);
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c1013403qz.a.setValue(tabId);
        }
    }

    public static final void onChanged$44(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String pagerNameByIndex;
        Integer num = (Integer) obj;
        if (num != null) {
            MFErrorHandlerTriggerComponent mFErrorHandlerTriggerComponent = (MFErrorHandlerTriggerComponent) aObjectS141S0100000_1.l0;
            num.intValue();
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = mFErrorHandlerTriggerComponent.getActivity();
            c565630M0g.getClass();
            pagerNameByIndex = C565630M0g.LIZ(activity).getPagerNameByIndex(num.intValue());
        } else {
            pagerNameByIndex = null;
        }
        if (Intrinsics.areEqual(pagerNameByIndex, "page_feed")) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FM7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C1FME> list = C1FM2.LIZ;
                    C1FM2.LIZ(C1FM0.LIZ);
                }
            });
        }
    }

    public static final void onChanged$54(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            View view = ((LACompilationScrollPresenter) aObjectS141S0100000_1.l0).y;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = num.intValue() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view2 = ((LACompilationScrollPresenter) aObjectS141S0100000_1.l0).y;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onChanged$55(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            View view = ((LACommonCoverPresenter) aObjectS141S0100000_1.l0).l;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = num.intValue() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view2 = ((LACommonCoverPresenter) aObjectS141S0100000_1.l0).l;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    public static final void onChanged$57(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup viewGroup;
        if (((Boolean) obj).booleanValue()) {
            C2127408Ez c2127408Ez = (C2127408Ez) aObjectS141S0100000_1.l0;
            VideoItemParams videoItemParams = c2127408Ez.videoItemParams;
            if (videoItemParams != null) {
                c2127408Ez.V(videoItemParams);
                return;
            }
            return;
        }
        View view = ((C2127408Ez) aObjectS141S0100000_1.l0).getView();
        if (!(view instanceof FrameLayout) || (viewGroup = (ViewGroup) view) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
    }

    public static final void onChanged$58(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Aweme aweme;
        Aweme aweme2;
        VideoItemParams videoItemParams = ((FeedLVideoHighlightPresenter) aObjectS141S0100000_1.l0).videoItemParams;
        String eventType = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (C1695730u7U.LJJIII(aweme)) {
            C1690980tzp c1690980tzp = C1690980tzp.LIZ;
            VideoItemParams videoItemParams2 = ((FeedLVideoHighlightPresenter) aObjectS141S0100000_1.l0).videoItemParams;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            } else {
                aweme2 = null;
            }
            VideoItemParams videoItemParams3 = ((FeedLVideoHighlightPresenter) aObjectS141S0100000_1.l0).videoItemParams;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            }
            c1690980tzp.onHighLightPlayEvent(aweme2, eventType);
        }
    }

    public static final void onChanged$62(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        View viewFindViewWithTag = ((View) aObjectS141S0100000_1.l0).findViewWithTag("block");
        if (viewFindViewWithTag != null) {
            if (bool.booleanValue()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewWithTag, R.id.desc)).setText(R.string.__res_0x7f11b4ac);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewWithTag, R.id.desc)).setText(R.string.__res_0x7f110e13);
            }
        }
    }

    public static final void onChanged$64(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Object next;
        if (((Integer) obj).intValue() <= 0) {
            Iterator<T> it = ((InterfaceC986203mb) aObjectS141S0100000_1.l0).getItems().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (C19259510Gg.LIZIZ(((BaseFlowFeed) next).getAweme())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            FamiliarFeed familiarFeed = (FamiliarFeed) next;
            if (familiarFeed != null) {
                ((InterfaceC986203mb) aObjectS141S0100000_1.l0).Js(familiarFeed);
            }
        }
    }

    public static final void onChanged$67(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GlobalPopupManager [registerIdleCompensate]: scroll state idle compensation : ");
            sb.append(num);
            GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
            GlobalPopupManager.LJIIJJI();
            NextLiveData nextLiveData = (NextLiveData) aObjectS141S0100000_1.l0;
            if (nextLiveData != null) {
                nextLiveData.removeObserver(aObjectS141S0100000_1);
            }
        }
    }

    public static final void onChanged$74(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            ViewGroup.LayoutParams layoutParams = ((View) aObjectS141S0100000_1.l0).getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                View view = (View) aObjectS141S0100000_1.l0;
                marginLayoutParams.topMargin = num.intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }

    public static final void onChanged$8(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (obj != null) {
            View view = (View) aObjectS141S0100000_1.l0;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setPadding(0, ExtensionsKt.LIZ(40), 0, 0);
        }
    }

    public static final void onChanged$82(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        boolean recommendTabIsSelected = HomePageTabActivityVMKt.getRecommendTabIsSelected((HomePageTabActivityVM) ViewModelProviders.of((FragmentActivity) aObjectS141S0100000_1.l0).get(HomePageTabActivityVM.class));
        Integer numValueOf = Integer.valueOf(((Aweme) obj).hashCode());
        globalGrayManager.getClass();
        GlobalGrayManager.LIZLLL(numValueOf, recommendTabIsSelected);
    }

    public static final void onChanged$83(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null && ((View) aObjectS141S0100000_1.l0) != null) {
            if (bool.booleanValue()) {
                ((View) aObjectS141S0100000_1.l0).animate().alpha(0.5f).setDuration(300L).start();
            } else {
                ((View) aObjectS141S0100000_1.l0).animate().alpha(1.0f).setDuration(300L).start();
            }
        }
    }

    public static final void onChanged$1(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams;
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            FrameLayout frameLayout = ((LiveInnerTabliveGuideFragment) aObjectS141S0100000_1.l0).g;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.width = (int) (marginLayoutParams.height * (iIntValue / iIntValue2));
                if ((marginLayoutParams instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams) != null) {
                    layoutParams.gravity = 1;
                }
                FrameLayout frameLayout2 = ((LiveInnerTabliveGuideFragment) aObjectS141S0100000_1.l0).g;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
                }
            }
        }
    }

    public static final void onChanged$11(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Float f = (Float) obj;
        SimpleDraweeView simpleDraweeViewQ0 = ((ECWindowDialogStyledBackgroundPresenter) aObjectS141S0100000_1.l0).q0();
        float f2 = -((ECWindowDialogStyledBackgroundPresenter) aObjectS141S0100000_1.l0).o0().getHeight();
        Intrinsics.checkNotNull(f);
        simpleDraweeViewQ0.setTranslationY(f2 * f.floatValue());
        ((View) ((ECWindowDialogStyledBackgroundPresenter) aObjectS141S0100000_1.l0).j.getValue()).setTranslationY((-((ECWindowDialogStyledBackgroundPresenter) aObjectS141S0100000_1.l0).o0().getHeight()) * f.floatValue());
    }

    public static final void onChanged$12(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (iIntValue != 0 && iIntValue2 != 0) {
                int iDip2Px = (int) UIUtils.dip2Px(((AdLiveWindowSession) aObjectS141S0100000_1.l0).LIZ.getContext(), 92.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(((AdLiveWindowSession) aObjectS141S0100000_1.l0).LIZ.getContext(), 152.0f);
                ViewGroup.LayoutParams layoutParams = ((AdLiveWindowSession) aObjectS141S0100000_1.l0).LIZ.getLayoutParams();
                if (layoutParams != null) {
                    if (iIntValue > iIntValue2) {
                        layoutParams.width = iDip2Px2;
                        layoutParams.height = (iDip2Px2 * iIntValue2) / iIntValue;
                    } else {
                        layoutParams.width = iDip2Px;
                        layoutParams.height = (iDip2Px * iIntValue2) / iIntValue;
                    }
                }
                ((AdLiveWindowSession) aObjectS141S0100000_1.l0).LIZ.requestLayout();
            }
        }
    }

    public static final void onChanged$13(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        CharSequence text;
        SearchPhotoAlbumTagPresenter searchPhotoAlbumTagPresenter;
        TextView textView;
        Integer num = (Integer) obj;
        String string = ((SearchPhotoAlbumTagPresenter) aObjectS141S0100000_1.l0).getQContext().context().getString(R.string.__res_0x7f117959, String.valueOf(num.intValue() + 1), String.valueOf(((SearchPhotoAlbumTagPresenter) aObjectS141S0100000_1.l0).l));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextView textView2 = ((SearchPhotoAlbumTagPresenter) aObjectS141S0100000_1.l0).k;
        if (textView2 != null) {
            text = textView2.getText();
        } else {
            text = null;
        }
        if (!TextUtils.equals(string, text) && (textView = (searchPhotoAlbumTagPresenter = (SearchPhotoAlbumTagPresenter) aObjectS141S0100000_1.l0).k) != null) {
            textView.setText(searchPhotoAlbumTagPresenter.getQContext().context().getString(R.string.__res_0x7f117959, String.valueOf(num.intValue() + 1), String.valueOf(((SearchPhotoAlbumTagPresenter) aObjectS141S0100000_1.l0).l)));
        }
    }

    public static final void onChanged$14(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Fragment fragment;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        View tabView = null;
        if (bottomTabAbility != null) {
            tabView = bottomTabAbility.getTabView("homepage_home");
        }
        if (zBooleanValue && (fragment = ((MPFTabRefreshComponent) aObjectS141S0100000_1.l0).getFragment()) != null && fragment.getActivity() != null && tabView != null) {
            Rect rect = new Rect();
            tabView.getGlobalVisibleRect(rect);
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            Fragment fragment2 = ((MPFTabRefreshComponent) aObjectS141S0100000_1.l0).getFragment();
            Intrinsics.checkNotNull(fragment2);
            FragmentActivity activity = fragment2.getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLJJIJIL = c2401111IsM.LJJIJIL(activity, rect);
            FrameLayout frameLayout = ((MPFTabRefreshComponent) aObjectS141S0100000_1.l0).a;
            if (frameLayout != null) {
                frameLayout.addView(viewLJJIJIL, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public static final void onChanged$23(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        List<FamiliarFeed> items;
        String authorUid;
        C1050920dLT c1050920dLT = (C1050920dLT) obj;
        InterfaceC986203mb interfaceC986203mbLIZIZ = ((RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0).b.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : items) {
                Aweme aweme = ((BaseFlowFeed) obj2).getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(authorUid, c1050920dLT.LIZ) && c1050920dLT.LIZJ == 1) {
                    arrayList.add(obj2);
                }
            }
            RelationFeedWaterFallComponent relationFeedWaterFallComponent = (RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = relationFeedWaterFallComponent.b.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null) {
                    interfaceC986203mbLIZIZ2.Js(familiarFeed);
                }
            }
        }
    }

    public static final void onChanged$24(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        List<FamiliarFeed> items;
        String authorUid;
        User user = (User) obj;
        if (user != null && user.userNotSee == 1 && (interfaceC986203mbLIZIZ = ((RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0).b.LIZIZ()) != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : items) {
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj2;
                Aweme aweme = baseFlowFeed.getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(authorUid, user.getUid()) && !C21629519e6.LJJJZ(baseFlowFeed.getAweme())) {
                    arrayList.add(obj2);
                }
            }
            RelationFeedWaterFallComponent relationFeedWaterFallComponent = (RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = relationFeedWaterFallComponent.b.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null) {
                    interfaceC986203mbLIZIZ2.Js(familiarFeed);
                }
            }
        }
    }

    public static final void onChanged$25(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        List<FamiliarFeed> items;
        String authorUid;
        C845903Cc c845903Cc = (C845903Cc) obj;
        InterfaceC986203mb interfaceC986203mbLIZIZ = ((RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0).b.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && (items = interfaceC986203mbLIZIZ.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : items) {
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj2;
                Aweme aweme = baseFlowFeed.getAweme();
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(authorUid, c845903Cc.LIZ) && c845903Cc.LIZIZ == 1 && C21629519e6.LJJJZ(baseFlowFeed.getAweme())) {
                    arrayList.add(obj2);
                }
            }
            RelationFeedWaterFallComponent relationFeedWaterFallComponent = (RelationFeedWaterFallComponent) aObjectS141S0100000_1.l0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = relationFeedWaterFallComponent.b.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null) {
                    interfaceC986203mbLIZIZ2.Js(familiarFeed);
                }
            }
        }
    }

    public static final void onChanged$32(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = ((FeedDanmakuPresenter) aObjectS141S0100000_1.l0).getView().getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            FeedDanmakuPresenter feedDanmakuPresenter = (FeedDanmakuPresenter) aObjectS141S0100000_1.l0;
            if (C14HE.LJIIJJI() < ((Number) feedDanmakuPresenter.a.getValue()).intValue()) {
                marginLayoutParams.topMargin = ((Number) feedDanmakuPresenter.a.getValue()).intValue();
            } else {
                marginLayoutParams.topMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedDanmakuPresenter.getView(), marginLayoutParams);
        }
    }

    public static final void onChanged$37(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String uid;
        C953303hI c953303hI = (C953303hI) obj;
        for (Aweme aweme : ((InterfaceC1659530tB6) aObjectS141S0100000_1.l0).feedDataContext().v3()) {
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, c953303hI.LIZ)) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    author2.specialFollowStatus = c953303hI.LIZIZ;
                }
                if (((InterfaceC1659530tB6) aObjectS141S0100000_1.l0).getFeedParamP().getSpecialFollowStatus() != null) {
                    ((InterfaceC1659530tB6) aObjectS141S0100000_1.l0).getFeedParamP().setSpecialFollowStatus(Integer.valueOf(c953303hI.LIZIZ));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$41(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        QLiveData<Pair<Float, String>> qLiveData;
        Pair data = (Pair) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Object awemeId = data.getSecond();
        if (C709902j8.LIZ(awemeId, C16EO.LIZIZ(((FollowPlayProgressComponent) aObjectS141S0100000_1.l0).getCurrentAweme())) && ((Number) data.getFirst()).floatValue() > 50.0f) {
            C142P c142p = C142P.LIZ;
            if (C142P.LJIIIIZZ()) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                if (C142P.LJIIIIZZ()) {
                    C142P.LJIILJJIL.add(awemeId);
                }
                FeedItemFragmentVM feedItemFragmentVM = ((FollowPlayProgressComponent) aObjectS141S0100000_1.l0).j;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.v2) != null) {
                    qLiveData.removeObserver(aObjectS141S0100000_1);
                }
            }
        }
    }

    public static final void onChanged$45(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String str;
        Integer num = (Integer) obj;
        MFPageReportComponent mFPageReportComponent = (MFPageReportComponent) aObjectS141S0100000_1.l0;
        if (mFPageReportComponent.a) {
            mFPageReportComponent.a = false;
        } else {
            AppLaunchFpsReportHelp.LJFF = true;
        }
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) mFPageReportComponent.d.getValue();
        Intrinsics.checkNotNull(num);
        int iIl1 = abstractC21633419ej.il1(num.intValue());
        if (30 == iIl1) {
            ((MFPageReportComponent) aObjectS141S0100000_1.l0).getClass();
        }
        ((MFPageReportComponent) aObjectS141S0100000_1.l0).getClass();
        if (iIl1 != 0) {
            if (iIl1 != 1) {
                if (iIl1 != 7) {
                    if (iIl1 != 31) {
                        if (iIl1 != 34) {
                            if (iIl1 == 39) {
                                str = "homepage_hangout";
                            } else {
                                return;
                            }
                        } else {
                            str = "homepage_trending";
                        }
                    } else {
                        str = "homepage_learn";
                    }
                } else {
                    str = "homepage_fresh";
                }
            } else {
                str = "homepage_follow";
            }
        } else {
            str = "homepage_hot";
        }
        ((MFPageReportComponent) aObjectS141S0100000_1.l0).b.put(str, Boolean.FALSE);
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(str);
        if (interfaceC20123613hnLIZJ.isValid()) {
            interfaceC20123613hnLIZJ.LIZ();
        }
    }

    public static final void onChanged$46(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String strCurrentShowTab;
        Boolean bool = (Boolean) obj;
        MFSwipeRefreshComponent mFSwipeRefreshComponent = (MFSwipeRefreshComponent) aObjectS141S0100000_1.l0;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        mFSwipeRefreshComponent.getClass();
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_video_hotsoon")) {
            TextView textView = mFSwipeRefreshComponent.n;
            Intrinsics.checkNotNull(textView, "null cannot be cast to non-null type android.widget.TextView");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mFSwipeRefreshComponent.getActivity().getResources(), R.color.__res_0x7f060005));
        }
        TextView textView2 = mFSwipeRefreshComponent.n;
        if (textView2 != null) {
            if (zBooleanValue) {
                Intrinsics.checkNotNull(textView2, "null cannot be cast to non-null type android.widget.TextView");
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mFSwipeRefreshComponent.getActivity().getResources(), R.color.__res_0x7f060005));
            } else {
                Intrinsics.checkNotNull(textView2, "null cannot be cast to non-null type android.widget.TextView");
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mFSwipeRefreshComponent.getActivity().getResources(), R.color.ConstBGInverse));
            }
        }
    }

    public static final void onChanged$51(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        String eventType;
        String aid;
        Aweme aweme;
        if (((Boolean) obj).booleanValue()) {
            C1226010hts c1226010hts = (C1226010hts) aObjectS141S0100000_1.l0;
            if (c1226010hts.videoItemParams != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                VideoItemParams videoItemParams = c1226010hts.videoItemParams;
                String eventType2 = null;
                if (videoItemParams != null) {
                    eventType = videoItemParams.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                VideoItemParams videoItemParams2 = c1226010hts.videoItemParams;
                if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_format");
                eventMapBuilderNewBuilder.appendParam("item_from", "feed_quick_publish");
                VideoItemParams videoItemParams3 = c1226010hts.videoItemParams;
                if (videoItemParams3 != null) {
                    eventType2 = videoItemParams3.getEventType();
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", eventType2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("format_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.feed.group.presenter.FeedEnterFormatEntrancePresenter", "com.ss.android.ugc.aweme.im.feed.group.presenter.FeedEnterFormatEntrancePresenter", "mobEvent", "(Ljava/lang/String;)V", "0");
            }
        }
    }

    public static final void onChanged$59(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() && ((C1362680lSJ) aObjectS141S0100000_1.l0).getView().getVisibility() != 0) {
            ViewExtensionsKt.LJIIIIZZ(((C1362680lSJ) aObjectS141S0100000_1.l0).getView());
        } else {
            if (bool.booleanValue() || ((C1362680lSJ) aObjectS141S0100000_1.l0).getView().getVisibility() != 0) {
                return;
            }
            ViewExtensionsKt.makeGone(((C1362680lSJ) aObjectS141S0100000_1.l0).getView());
        }
    }

    public static final void onChanged$61(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        View view2;
        Pair pair = (Pair) obj;
        Fragment fragmentP = ((PinchComponent) aObjectS141S0100000_1.l0).a.getFragmentP();
        BottomSpace bottomSpace = null;
        if (fragmentP != null && (view2 = fragmentP.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._00y_res_0x7f0aafb6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        Fragment fragmentP2 = ((PinchComponent) aObjectS141S0100000_1.l0).a.getFragmentP();
        if (fragmentP2 != null && (view = fragmentP2.getView()) != null) {
            bottomSpace = (BottomSpace) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (bottomSpace != null) {
                bottomSpace.setVisibility(8);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        if (bottomSpace == null) {
            return;
        }
        bottomSpace.setVisibility(0);
    }

    public static final void onChanged$7(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Float f = (Float) obj;
        if (f.floatValue() > 0.0f) {
            ViewGroup viewGroup = (ViewGroup) aObjectS141S0100000_1.l0;
            if (viewGroup != null) {
                viewGroup.setAlpha(1 - RangesKt___RangesKt.coerceAtMost(f.floatValue() * 2, 1.0f));
                if (viewGroup.getAlpha() > 0.0f) {
                    viewGroup.setVisibility(0);
                } else {
                    viewGroup.setVisibility(8);
                }
                viewGroup.requestLayout();
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) aObjectS141S0100000_1.l0;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setAlpha(1.0f);
        viewGroup2.setVisibility(0);
    }

    public static final void onChanged$78(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        Aweme aweme;
        String aid;
        boolean zLIZLLL;
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && (aid = (aweme = ((C03XD) aObjectS141S0100000_1.l0).videoItemParams.getAweme()).getAid()) != null) {
            PoiServiceImpl.LLJJJJLIIL().LJJJJZ(aid);
            FeedRootModuleConfig feedRootModuleConfig = ((C03XD) aObjectS141S0100000_1.l0).a;
            if (feedRootModuleConfig != null) {
                zLIZLLL = feedRootModuleConfig.LIZLLL();
            } else {
                zLIZLLL = false;
            }
            PoiMobServiceImpl.LJJIJIL().LJIIIIZZ(aweme, ((C03XD) aObjectS141S0100000_1.l0).videoItemParams.getEventType(), !zLIZLLL);
            if (Intrinsics.areEqual(PoiServiceImpl.LLJJJJLIIL().LJIJI(aid), Boolean.FALSE)) {
                PoiMobServiceImpl.LJJIJIL().LJIILL(aweme);
            }
        }
    }

    public static final void onChanged$79(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C807780Vfh) aObjectS141S0100000_1.l0).T(1.0f);
            ((ImageView) ((C807780Vfh) aObjectS141S0100000_1.l0).getQuery().find(R.id._0hl_res_0x7f0aac99).view()).setVisibility(8);
        } else {
            ((C807780Vfh) aObjectS141S0100000_1.l0).T(0.0f);
            ((ImageView) ((C807780Vfh) aObjectS141S0100000_1.l0).getQuery().find(R.id._0hl_res_0x7f0aac99).view()).setVisibility(0);
        }
    }

    public static final void onChanged$50(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnConversation: before ");
        sb.append(((ConcurrentHashSet) ((GroupChatComponent) aObjectS141S0100000_1.l0).j.getValue()).size());
        IMLog.LIZIZ("BaseImComponent", StringBuilderCache.release(sb));
        if (!((ConcurrentHashSet) ((GroupChatComponent) aObjectS141S0100000_1.l0).j.getValue()).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ConcurrentHashSet) ((GroupChatComponent) aObjectS141S0100000_1.l0).j.getValue()).iterator();
            while (it.hasNext()) {
                Function1 function1 = (Function1) it.next();
                Intrinsics.checkNotNull(obj);
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    IMLog.LIZIZ("BaseImComponent", "doOnConversation: do success");
                    arrayList.add(function1);
                } else {
                    IMLog.LIZIZ("BaseImComponent", "doOnConversation: do fail");
                }
            }
            GroupChatComponent groupChatComponent = (GroupChatComponent) aObjectS141S0100000_1.l0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((ConcurrentHashSet) groupChatComponent.j.getValue()).remove(it2.next());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doOnConversation: after ");
            sb2.append(((ConcurrentHashSet) ((GroupChatComponent) aObjectS141S0100000_1.l0).j.getValue()).size());
            IMLog.LIZIZ("BaseImComponent", StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$80(AObjectS141S0100000_1 aObjectS141S0100000_1, Object obj) {
        ViewGroup viewGroup;
        C04CP c04cp;
        TextView deleteText;
        ViewGroup viewGroup2;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            C1101904Co c1101904Co = (C1101904Co) aObjectS141S0100000_1.l0;
            if (!c1101904Co.LIZIZ && c1101904Co.LIZ.getFloatViewConfig().LJJIIZ == 1) {
                C1101904Co c1101904Co2 = (C1101904Co) aObjectS141S0100000_1.l0;
                C04CP c04cp2 = c1101904Co2.LIZLLL;
                Integer numValueOf = null;
                if (c04cp2 != null) {
                    ViewParent parent = c1101904Co2.LIZ.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c04cp2);
                    }
                }
                float statusBarHeight = UIUtils.getStatusBarHeight(((C1101904Co) aObjectS141S0100000_1.l0).LIZ.getContext()) + UIUtils.dip2Px(((C1101904Co) aObjectS141S0100000_1.l0).LIZ.getContext(), 44.0f);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete bg height:");
                sb.append(statusBarHeight);
                campaignLogger.i("FloatViewLayout", StringBuilderCache.release(sb));
                ViewParent parent2 = ((C1101904Co) aObjectS141S0100000_1.l0).LIZ.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    C1101904Co c1101904Co3 = (C1101904Co) aObjectS141S0100000_1.l0;
                    Context context = c1101904Co3.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1101904Co3.LIZLLL = new C04CP(context);
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, (int) statusBarHeight);
                    SpannableString spannableString = c1101904Co3.LIZ.getFloatViewConfig().LJJIIZI;
                    if (spannableString != null && (c04cp = c1101904Co3.LIZLLL) != null && (deleteText = c04cp.getDeleteText()) != null) {
                        deleteText.setText(spannableString);
                    }
                    C04CP c04cp3 = c1101904Co3.LIZLLL;
                    if (c04cp3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04cp3, layoutParams);
                    }
                    viewGroup.addView(c1101904Co3.LIZLLL);
                    c1101904Co3.LIZ.bringToFront();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add mDeleteBgView to rootView ");
                    C04CP c04cp4 = c1101904Co3.LIZLLL;
                    if (c04cp4 != null) {
                        numValueOf = Integer.valueOf(c04cp4.getHeight());
                    }
                    sb2.append(numValueOf);
                    campaignLogger.i("FloatViewLayout", StringBuilderCache.release(sb2));
                    c1101904Co3.LIZIZ = true;
                    return;
                }
                return;
            }
            return;
        }
        C1101904Co c1101904Co4 = (C1101904Co) aObjectS141S0100000_1.l0;
        if (!c1101904Co4.LIZIZ) {
            return;
        }
        c1101904Co4.LIZIZ = false;
    }
}
