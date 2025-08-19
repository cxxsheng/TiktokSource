package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.AvatarLiveInfo;
import com.bytedance.android.livesdkapi.depend.model.live.SlimRoom;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.monitorV2.util.TouchUtil;
import com.bytedance.android.xr.common.notification.XrPushStashReason;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xqKeva$2;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xrAppEnvapi$2;
import com.bytedance.android.xr.impl.notification.MissCallNotificationUtils$xrDouyinApi$2;
import com.bytedance.android.xr.utils.XrApiUtilsKt$xrApplog$2;
import com.bytedance.android.xr.utils.XrApiUtilsKt$xrToastUtils$2;
import com.bytedance.android.xr.utils.XrBaseKevaUtils$kevaFactory$2;
import com.bytedance.android.xrtc.host.storage.XQKevaImpl$keva$2;
import com.bytedance.commerce.base.context.ApplicationUtil$application$2;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited;
import com.bytedance.ies.dmt.ui.widget.DmtRefreshLimited$getter$1;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl$Companion$manager$2;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor$videoPlayTaskService$2;
import com.ss.android.ugc.aweme.comment.experiment.CommentLeadFastCommentHintSetting;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentSurprise;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.FastCommentEmojiBar;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.bottominput.FollowFeedBottomCommentInputActionModule;
import com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputActionModule;
import com.ss.android.ugc.aweme.feed.bottominput.FollowFeedFastCommentInputPresenter;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager$feedAwemeGroup$2;
import com.ss.android.ugc.aweme.feed.experiment.FollowSkyLightDynCtrlSetting;
import com.ss.android.ugc.aweme.feed.experiment.FollowSkyLightDynCtrlSetting$config$2;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedMobDataContributor;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$Companion$DEFAULT$1;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mDataFetcher$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mFeedErrorOrEmptyViewProvider$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mFullScreenXTabConfig$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mMobDataContributor$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactoryAdapter$mSkyViewProvider$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$closeSkyLightEvent$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$extensions$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$keveRepo$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$mFullScreenFragmentPanel$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$titleViewModel$2;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.feed.presenter.SkylightRequestType;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$pausePlay$1;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$resumePlay$1;
import com.ss.android.ugc.aweme.feed.ui.AvatarBorderViewController$2;
import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout$callBack$1;
import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout$scrollPredicate$1;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate;
import com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate$followPageCoverView$2;
import com.ss.android.ugc.aweme.follow.experiment.data.FollowFeedColdStartOptConfig;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter$gson$2;
import com.ss.android.ugc.aweme.follow.monitor.FollowMonitorException;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.follow.preload.FeedFollowAsyncInflater;
import com.ss.android.ugc.aweme.follow.preload.FeedFollowAsyncInflater$asyncInflate$run$1;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.forward.model.ForwardDetail;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.model.RecommendConfig;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getDataFetcher$1;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getMobDataContributor$1;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotXTabExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedApi;
import com.ss.android.ugc.aweme.main.MainBottomTabShadowStateChangedEvent;
import com.ss.android.ugc.aweme.main.guide.FollowTabBubbleGuideHelperImpl;
import com.ss.android.ugc.aweme.metrics.ClickVideoPlayEvent;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiPureAwemeFeedModel;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import com.ss.android.ugc.aweme.setting.JankDataManagerSetting;
import com.ss.android.ugc.aweme.setting.JankDataManagerSetting$delay$2;
import com.ss.android.ugc.aweme.setting.JankDataManagerSetting$enable$2;
import com.ss.android.ugc.aweme.setting.JankDataManagerSetting$setting$2;
import com.ss.android.ugc.aweme.setting.JankDataSettingType;
import com.ss.android.ugc.aweme.trade.goods.utils.GoodsMobUtils;
import com.ss.android.ugc.aweme.utils.KtExtensionsKt;
import com.ss.android.ugc.aweme.views.DmtGradientDrawableTextView;
import com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.android.ugc.vcd.Vcd;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1401, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1401 {
    public static C20234613zh LIZ;

    public static void LIZ() {
        if (!HtsFollowTwoColumnsAb.LIZ() && !C674802dT.LIZ && !App32BitPreloadOpt.LIZ()) {
            CrashlyticsWrapper.log("FollowFeedPreloadClassExperiment", "invoke() start");
            Task.callInBackground(new Callable() { // from class: X.0H5B
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    CrashlyticsWrapper.log("FollowFeedPreloadClassExperiment", "invoke() start inner");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        new IClassPreloadContainer() { // from class: X.14DG
                            @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                            public final Class<?>[] doPreloadClasses() {
                                return new Class[]{FollowColdStartOptManager.class, FollowFeedColdStartOptConfig.class, FollowTabBubbleGuideHelperImpl.class, C19874812il.class, C19875312iq.class, C19875112io.class, C19875312iq.class, C19876512j2.class, C19876612j3.class, C941200aUV.class, ITTCJPayCallback.class, TouchUtil.class, C335001Bp.class, C1399940mQP.class, C285520B0x.class, NoDoubleClickUtils.class, C20236413zz.class, C1299460joL.class, C1679670tha.class, C1384070m0o.class, C1384080m0p.class, C1006590cBy.class, C21403518ik.class, GsonGetter.class, GsonGetter$gson$2.class, C20221313xY.class, C1015390cQA.class, C1023920cdv.class, C20218813x9.class, C20220113xM.class, FollowFeedList.class, C20220013xL.class, C20220313xO.class, C20220713xS.class, C197700ii.class, FollowMonitorException.class, FollowFeedListWrapper.class, CallableC20220213xN.class, C20217813wz.class, C20217513ww.class, C20221513xa.class, C20221613xb.class, InterfaceC1012760cLv.class, TabLayout.class, TabLayout.Tab.class, TabLayout.BaseOnTabSelectedListener.class, TabLayout.OnTabSelectedListener.class, LottieOnCompositionLoadedListener.class, MainBottomTabShadowStateChangedEvent.State.class, C1BKR.class, DmtDefaultStatus.Builder.class, ButtonStyle.class, DmtDefaultStatus.class, C0L2B.class, AlertDialog.Builder.class, C979103lS.class, C928050a9I.class, C19897512mQ.class, C19897512mQ.class, AbstractC2250051CvI.class, C20270914Dg.class, FullScreenFeedFragment.class, C1009030cFu.class, FullScreenFeedFragment$keveRepo$2.class, FullScreenFeedFragment$mFullScreenFragmentPanel$2.class, FullScreenFeedFragment$extensions$2.class, C1004270c8E.class, FullScreenFeedFragment$closeSkyLightEvent$2.class, FullScreenFeedFragment$titleViewModel$2.class, FullFeedExtensionsFactory.class, C1009220cGD.class, SkyViewProvider.class, FeedMobDataContributor.class, C1008830cFa.class, FeedDataPresenterProvider.class, FeedErrorOrEmptyViewProvider.class, ViewOnClickListenerC1008910cFi.class, InterfaceC1009080cFz.class, C1009230cGE.class, RunnableC1009000cFr.class, C963560b4Z.class, C1008750cFS.class, RunnableC1009010cFs.class, FullFeedExtensionsFactory.Companion.class, RunnableC1004210c88.class, RunnableC1004200c87.class, FullFeedExtensionsFactory$Companion$DEFAULT$1.class, FullFeedExtensionsFactoryAdapter.class, C1009310cGM.class, HotSpotXTabExtensionsFactory.class, C14DR.class, HotSpotXTabExtensionsFactory$getDataFetcher$1.class, HotSpotXTabExtensionsFactory$getMobDataContributor$1.class, HotSpotXTabExtensionsFactory$getMobDataContributor$1.class, HotSpotXTabExtensionsFactory$getSkyViewProvider$1.class, C1B1P.class, FullFeedExtensionsFactoryAdapter$mDataFetcher$2.class, FullFeedExtensionsFactoryAdapter$mFeedErrorOrEmptyViewProvider$2.class, FullFeedExtensionsFactoryAdapter$mMobDataContributor$2.class, FullFeedExtensionsFactoryAdapter$mSkyViewProvider$2.class, FullFeedExtensionsFactoryAdapter$mFullScreenXTabConfig$2.class, C1009100cG1.class, C14DS.class, C562600LvD.class, FollowSkylightRefreshStatusAndAction.class, C141Y.class, FeedFollowAsyncInflater.class, C14DQ.class, FeedFollowAsyncInflater$asyncInflate$run$1.class, C14DH.class, LiveSkyLightTouchEventFrameLayout.class, LiveSkyLightTouchEventFrameLayout$callBack$1.class, LiveSkyLightTouchEventFrameLayout$scrollPredicate$1.class, VcdTopFlowView.class, C0B8X.class, Vcd.class, IVcdApi.class, ViewOnClickListenerC808690VhA.class, RefreshTrigger.class, AnonymousClass1411.class, C141P.class, C808350Vgc.class, C808400Vgh.class, C1503305no.class, C20212613w9.class, C20192413st.class, FollowFeedLastReadViewDelegate.class, C20192513su.class, C20174113pw.class, C1399890mQK.class, C19914612pB.class, C141Q.class, AnonymousClass1435.class, FollowSkyLightLogger.class, C1120920fAN.class, C20270814Df.class, C939740aS9.class, C141X.class, C20271014Dh.class, C14DY.class, C141A.class, SkylightRequestType.class, C2046607tF.class, AbstractC20223613xv.class, C20235013zl.class, C141U.class, AbstractC202426142j.class, C141I.class, C19304310Xm.class, RecyclerView.OnItemTouchListener.class, C858520XfL.class, C1517905qA.class, ViewKt.class, C20270714De.class, OneShotPreDrawListener.class, OneShotPreDrawListener.Companion.class, FragmentPagerAdapter.class, AbstractC840270Wr0.class, C840280Wr1.class, C840320Wr5.class, C840290Wr2.class, C0WTC.class, C840300Wr3.class, RunnableC840310Wr4.class, C202429142m.class, C345101Fm.class, C202431142o.class, C142W.class, LiveFeedApi.class, C1125370fHY.class, C142X.class, C0IST.class, C266430APm.class, C1119590f8E.class, C1290230jZS.class, C1119580f8D.class, C1290370jZg.class, C1290140jZJ.class, FollowSkyLightLogger.SkyLightRequest.class, C01LA.class, ObservableZip.ZipCoordinator.class, AnonymousClass1419.class, C1633210sUe.class, AvatarLiveInfo.class, C930890aDs.class, InterfaceC273890Ahc.class, VSRoomLog.class, VSRoomLog.Companion.class, C271630Ady.class, C14DO.class, C14DP.class, C189200hL.class, FollowFeedLastReadViewDelegate$followPageCoverView$2.class, C20212513w8.class, C03CA.class, ViewOnClickListenerC13377055g.class, ViewOnClickListenerC20212713wA.class, RunnableC1232930i52.class, AnonymousClass1400.class, C19331210dH.class, C19331510dK.class, C784800Ujj.class, C1102804Cx.class, ViewOnClickListenerC2147508Ms.class, InterfaceC19325910cQ.class, InterfaceC19331610dL.class, C0W32.class, C1146250fpE.class, C1146020for.class, InterfaceC19353310gq.class, C821390W3y.class, C19354910h6.class, C784820Ujl.class, C928630aAE.class, C19377310ki.class, RecommendConfig.class, InterfaceC192227102c.class, InterfaceC19325110cI.class, C784810Ujk.class, C105T.class, C1334180kiL.class, DmtRefreshLimited.class, RunnableC1327650kXo.class, KtExtensionsKt.class, DmtRefreshLimited$getter$1.class, C497920JXv.class, C959703iK.class, C188700hG.class, MonitorCache.class, MonitorCache.RemoveOldestMap.class, RunnableC20222013xf.class, RunnableC20221413xZ.class, C02G1.class, C20219313xE.class, RunnableC20222113xg.class, C20222313xi.class, C986390bfO.class, RecyclerView.LayoutParams.class, C1EJ2.class, C858650XfY.class, C19893112li.class, Tc21VideoTimerUtils$pausePlay$1.class, AwemeModelManager$feedAwemeGroup$2.class, JankDataManagerSetting.class, JankDataSettingType.class, JankDataManagerSetting$setting$2.class, JankDataManagerSetting$enable$2.class, JankDataManagerSetting$delay$2.class, InterfaceC19826312aw.class, C19826012at.class, C19826212av.class, C19826212av.class, C19826112au.class, FollowFeedBottomCommentInputActionModule.class, C19423910sE.class, C1073940dwb.class, C1073930dwa.class, C1074110dws.class, C1073970dwe.class, C1073990dwg.class, C1074000dwh.class, C1073980dwf.class, C1073950dwc.class, CommentLeadFastCommentHintSetting.class, C1074060dwn.class, C1074040dwl.class, C1074100dwr.class, C1074080dwp.class, CommentMobParameters.class, CommentEffectEgg.class, CommentSurprise.class, C1073220dvR.class, ForwardDetail.class, FollowFeedFastCommentInputActionModule.class, FollowFeedFastCommentInputPresenter.class, C1074020dwj.class, C1073960dwd.class, C1073830dwQ.class, C1073840dwR.class, C1073860dwT.class, C1073870dwU.class, FastCommentEmojiBar.class, FollowFeedFastCommentInputPresenter.AnonymousClass1.class, C1074050dwm.class, C1074030dwk.class, C1074090dwq.class, C1074070dwo.class, C140L.class, C140G.class, C140F.class, AwemeExtension.class, SubscribersKt.class, C1023950cdy.class, C356201Jt.class, C20209413vd.class, C20080413ap.class, XrPushStashReason.class, XrApiUtilsKt$xrApplog$2.class, XrApiUtilsKt$xrToastUtils$2.class, MissCallNotificationUtils.class, MissCallNotificationUtils$xrDouyinApi$2.class, MissCallNotificationUtils$xrAppEnvapi$2.class, MissCallNotificationUtils$xqKeva$2.class, AbstractC1812260x9R.class, C1830510xcs.class, XQKevaImpl$keva$2.class, C1824710xTW.class, C1813190xAw.class, XrBaseKevaUtils$kevaFactory$2.class, C20270314Da.class, C14DL.class, C14DM.class, ViewTreeObserverOnGlobalLayoutListenerC1383305Mu.class, C1383005Mr.class, ViewKt.AnonymousClass1.class, C14DJ.class, C14DK.class, ViewKt.C2428441.class, C14DN.class, C14DV.class, ILayoutParamsEnv.class, EasyReflectKt.class, C14DW.class, C945210aay.class, C14DX.class, MainThreadDisposable.class, ViewOnClickListenerC2225508h0.class, ObservableThrottleFirstTimed.DebounceTimedObserver.class, RunnableC23441090i.class, ApplicationUtil$application$2.class, C808510Vgs.class, C01YJ.class, C01YK.class, C808270VgU.class, C20270614Dd.class, DmtGradientDrawableTextView.class, C20270414Db.class, C14DU.class, ArgumentsBuilder.class, C14DZ.class, LiveVSLog.class, C930870aDq.class, InterfaceC937570aOe.class, C14DT.class, C1425405bF.class, C563650Lwu.class, RunnableC563640Lwt.class, C3088011n.class, AvatarBorderViewController$2.class, C879120YTz.class, C0YU1.class, C879110YTy.class, C0YU0.class, C0YU4.class, StaggeredGridLayoutManager.LayoutParams.class, SlimRoom.class, C20270514Dc.class, C14DI.class, C19283410Pl.class, C1556000qU7.class, FollowSkyLightDynCtrlSetting.class, C2006907mq.class, FollowSkyLightDynCtrlSetting$config$2.class, BaseFeedsAnchor$videoPlayTaskService$2.class, C0UW7.class, CallableC1033770cto.class, C835910Wjy.class, C835900Wjx.class, ParamsBundle.class, InterfaceC1914730zoi.class, VideoScalingParams.class, OnShowHeightChangeListener.class, C207643167a.class, PoiBundle.class, ISearchJson.class, C1192580h1x.class, PoiMobConstants.class, C16AX.class, C19818012Zb.class, C19818112Zc.class, C1913910znO.class, C1913900znN.class, C1489200okN.class, GoodsMobUtils.class, PoiMobUtils.class, C439640H5r.class, C0H2R.class, C167J.class, C20745915zy.class, PoiPureAwemeFeedModel.class, C207613165w.class, C1504080p8N.class, C1534150pus.class, C1534170puu.class, C041T.class, C1488430oj8.class, PoiCoordinate.class, C1489510oks.class, PoiCoordinate.CoordinateType.class, C0BEH.class, C1028470clG.class, PoiDetail.class, C1903760zX1.class, ImmersionBar.class, C467460IEr.class, C21567819Mb.class, AnchorsServiceImpl$Companion$manager$2.class, C1323410kQy.class, Tc21VideoTimerUtils$resumePlay$1.class, ClickVideoPlayEvent.class, C1700840uFj.class, C1700820uFh.class, C435501fy.class, C1400220mQr.class, InterfaceC1670250tSO.class, C1275640jBv.class, C1275650jBw.class, C1275620jBt.class, C1275630jBu.class, C1530050poG.class};
                            }
                        }.doPreloadClasses();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.cla10.FollowFeedPreloadClassManager$invoke$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("catch exception: ");
                        sb.append(th.getMessage());
                        CrashlyticsWrapper.log("FollowFeedPreloadClassExperiment", StringBuilderCache.release(sb));
                        Ensure.ensureNotReachHere(th, "FollowFeedPreloadClassManager'exception");
                    }
                    CrashlyticsWrapper.log("FollowFeedPreloadClassExperiment", "invoke() run() doPreloadClasses cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", thread: " + ThreadMethodProxy.currentThread());
                    return Unit.INSTANCE;
                }
            });
            if (((Boolean) BootFinishOptLowDeviceAB.LIZJ.getValue()).booleanValue()) {
                return;
            }
            LIZ = new C20234613zh();
        }
    }
}
