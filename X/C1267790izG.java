package X;

import Y.ARunnableS155S0000000_27;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper$KEVA$2;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.experiment.LiveClassPreloadOptAB;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.familiar.performance.gson.FamiliarTypeAdapterRuntimeTypeWrapper;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow;
import com.ss.android.ugc.aweme.familiar.widget.CornerExtensionsOperationsPopupWindow$arrowView$2;
import com.ss.android.ugc.aweme.feed.experiment.HideStoreRateExp;
import com.ss.android.ugc.aweme.feed.experiment.HideStoreRateExp$value$2;
import com.ss.android.ugc.aweme.feed.model.xigua.ProtobufXiguaTaskStructV2Adapter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FamiliarLastReadPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FamiliarLastReadModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FamiliarLastReadRootModule;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FamiliarListFetcher;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListFetcher;
import com.ss.android.ugc.aweme.friends.friendlist.repository.FriendListRepository;
import com.ss.android.ugc.aweme.friends.friendlist.repository.QueryFriendListApi;
import com.ss.android.ugc.aweme.friends.friendlist.repository.RelationListFetcher;
import com.ss.android.ugc.aweme.friends.model.FriendSearchHint;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$adapter$2;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$mSearchViewModel$2;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$mStatusViewModel$2;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$prepareSearchAdapter$2;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$searchIMUserAdapter$2;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendInfo$1;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendInfoApi$2;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsCountRequest$observable$1;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$friendsCountRequest$observable$2;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1;
import com.ss.android.ugc.aweme.gc.GcStatisticAB;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMShowPushGuideSetting;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMShowPushGuideSetting$setting$2;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl;
import com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl$Companion$INSTANCE$2;
import com.ss.android.ugc.aweme.praise.IPraiseDialogController;
import com.ss.android.ugc.aweme.praise.IPraiseDialogHelper;
import com.ss.android.ugc.aweme.praise.PraiseDialogSpi;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import com.ss.android.ugc.aweme.sticker.data.BaseTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.KtExtensionsKt;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0izG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267790izG {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static IMemoryMonitor.Type LIZLLL;

    public static boolean LIZIZ() {
        if (!LIZJ && LIZLLL == null) {
            IMemoryMonitor.Type typeLIZLLL = C1262350iqU.LIZIZ().LIZLLL("system_launch");
            LIZLLL = typeLIZLLL;
            if (typeLIZLLL != null) {
                return true;
            }
            return false;
        }
        if (LIZLLL != null) {
            return true;
        }
        return false;
    }

    public static void LIZ() {
        if (LIZJ) {
            return;
        }
        LIZJ = true;
        C1283250jOC.LIZ(2);
        FpsMonitorFactory.LIZ("system_launch_feed_play").stop();
        FpsMonitorFactory.LIZ("system_launch_after_play").LJIIIIZZ(5000L);
        ThreadUtils.LIZJ(5000L, new ARunnableS155S0000000_27(79));
        PublishSubject<TriggerEvent> publishSubject = C1267820izJ.LIZ;
        TriggerEvent triggerEvent = TriggerEvent.ON_FIRST_FEED_FIRST_FRAME;
        C1267820izJ.LIZ(triggerEvent);
        C708902iy.LIZJ(1);
        LiveClassPreloadOptAB.LIZ.getClass();
        if (((Number) LiveClassPreloadOptAB.LIZIZ.getValue()).intValue() == 2) {
            C1140850fgW.LIZ();
        }
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        C01A8.LIZ.getClass();
        if (C01A8.LIZIZ == 1 && C01A7.LIZIZ) {
            long j = C205700k0.LIZ;
            if (j > 0 && !AbstractC20271114Di.LIZIZ) {
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Irr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC20271114Di abstractC20271114Di;
                        int i = C01A7.LIZ;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            abstractC20271114Di = new AbstractC20271114Di() { // from class: X.14Dn
                                                @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                                public final Class<?>[] doPreloadClasses() {
                                                    return null;
                                                }
                                            };
                                        } else {
                                            abstractC20271114Di = new AbstractC20271114Di() { // from class: X.1Iyx
                                                @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                                public final Class<?>[] doPreloadClasses() {
                                                    return new Class[]{DeeplinkVendorHelper.class, DeeplinkVendorHelper$KEVA$2.class, IMNotificationManager.class, C2246751Cpy.class, C2246741Cpx.class, C1679670tha.class, C1384070m0o.class, C1384080m0p.class, C1006590cBy.class, AbstractC1859570yNk.class, AbstractC1867550yac.class, C0VI1.class, BaseDYLoginActivity.class, DYLoginActivity.class, IPraiseDialogHelper.class, PraiseDialogSpi.class, IPraiseDialogController.class, AbstractC19911312oe.class, C19911412of.class, C0XV0.class, C19897012mL.class, C1FQH.class, C1FQL.class, C2310691FQa.class, C1FQT.class, C1FQI.class, C15FN.class, InterfaceC398340Fcr.class, C112H.class, RawFamiliarFriendsViewModel.class, C194794112v.class, C194774112b.class, C112U.class, FriendSearchHint.class, InterfaceC194781112i.class, C194790112r.class, RawFamiliarFriendsViewModel$friendInfoApi$2.class, RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1.class, FriendListRepository.class, FriendListFetcher.class, QueryFriendListApi.class, QueryFriendListApi.Companion.class, FamiliarListFetcher.class, RelationListFetcher.class, AnonymousClass1137.class, FamiliarUserList.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$2.class, CornerExtensionsOperationsPopupWindow.class, C20611315eG.class, RoundedLinearLayout.class, CornerExtensionsOperationsPopupWindow$arrowView$2.class, InterpolatorC699100RNp.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2.class, AnonymousClass1133.class, InterfaceC19405510pG.class, RawFamiliarFriendsFragment.class, C1298130jmC.class, RawFamiliarFriendsFragment$mSearchViewModel$2.class, RawFamiliarFriendsFragment$mStatusViewModel$2.class, RawFamiliarFriendsFragment$adapter$2.class, RawFamiliarFriendsFragment$prepareSearchAdapter$2.class, C112Y.class, C194793112u.class, RawFamiliarFriendsFragment$searchIMUserAdapter$2.class, C112S.class, C194779112g.class, C112Q.class, C112R.class, C0Z3G.class, C784800Ujj.class, InterfaceC19325910cQ.class, C19377310ki.class, C0BM3.class, KtExtensionsKt.class, FamiliarLastReadRootModule.class, FamiliarLastReadModule.class, FamiliarLastReadPresenter.class, C1024510ces.class, C20716415vD.class, C1024500cer.class, InterfaceC1670250tSO.class, C2396751IlK.class, C1081320e8V.class, C1652890t0O.class, C1075900dzl.class, C1074000dwh.class, C929490aBc.class, C09BB.class, C1655110t3y.class, InterfaceC2264711Ddq.class, IBatchDetailView.class, InterfaceC2264641Ddj.class, InterfaceC1668680tPr.class, C1028270ckw.class, InterfaceC1665570tKq.class, InterfaceC2400401IrD.class, InterfaceC2400391IrC.class, InterfaceC2400381IrB.class, C2405221Iyz.class, InterfaceC2405231Iz0.class, C1324270kSM.class, ViewOnTouchListenerC1328590kZK.class, C1665370tKW.class, C2404871IyQ.class, C2404881IyR.class, AbstractC2399261IpN.class, C2399251IpM.class, C748280TGt.class, BaseTrackTimeStamp.class, NormalTrackTimeStamp.class, AbstractC2400411IrE.class, C2400431IrG.class, C2400421IrF.class, C1077610e2W.class, C2269651Dlo.class, C2269641Dln.class, HideStoreRateExp.class, HideStoreRateExp$value$2.class, C187800h7.class, C19911512og.class, C11F6.class, C11F7.class, C2405241Iz1.class, RawFamiliarFriendsViewModel$friendInfo$1.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.AnonymousClass1.class, C1024430cek.class, FamiliarFeedCollectionTypeAdapterFactory.Adapter.class, FamiliarTypeAdapterRuntimeTypeWrapper.class, ProtobufXiguaTaskStructV2Adapter.class, PushGuideManager.class, IMShowPushGuideSetting.class, C15IB.class, C15IC.class, C0FEA.class, C13332053n.class, IMShowPushGuideSetting$setting$2.class, IMomentsService.class, MomentsServiceImpl.class, MomentsServiceImpl$Companion$INSTANCE$2.class, InterfaceC1370090leG.class, C207520162h.class, C21602919Zo.class};
                                                }
                                            };
                                        }
                                    } else {
                                        abstractC20271114Di = new AbstractC20271114Di() { // from class: X.1Iyy
                                            @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                            public final Class<?>[] doPreloadClasses() {
                                                return new Class[]{DeeplinkVendorHelper.class, DeeplinkVendorHelper$KEVA$2.class, IMNotificationManager.class, C2246751Cpy.class, C2246741Cpx.class, C1679670tha.class, C1384070m0o.class, C1384080m0p.class, C1006590cBy.class, AbstractC1859570yNk.class, AbstractC1867550yac.class, C0VI1.class, BaseDYLoginActivity.class, DYLoginActivity.class, IPraiseDialogHelper.class, PraiseDialogSpi.class, IPraiseDialogController.class, AbstractC19911312oe.class, C19911412of.class, C0XV0.class, C19897012mL.class, C1FQH.class, C1FQL.class, C2310691FQa.class, C1FQT.class, C1FQI.class, C15FN.class, InterfaceC398340Fcr.class, C112H.class, RawFamiliarFriendsViewModel.class, C194794112v.class, C194774112b.class, C112U.class, FriendSearchHint.class, InterfaceC194781112i.class, C194790112r.class, RawFamiliarFriendsViewModel$friendInfoApi$2.class, RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1.class, FriendListRepository.class, FriendListFetcher.class, QueryFriendListApi.class, QueryFriendListApi.Companion.class, FamiliarListFetcher.class, RelationListFetcher.class, AnonymousClass1137.class, FamiliarUserList.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$2.class, CornerExtensionsOperationsPopupWindow.class, C20611315eG.class, RoundedLinearLayout.class, CornerExtensionsOperationsPopupWindow$arrowView$2.class, InterpolatorC699100RNp.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2.class, AnonymousClass1133.class, InterfaceC19405510pG.class, RawFamiliarFriendsFragment.class, C1298130jmC.class, RawFamiliarFriendsFragment$mSearchViewModel$2.class, RawFamiliarFriendsFragment$mStatusViewModel$2.class, RawFamiliarFriendsFragment$adapter$2.class, RawFamiliarFriendsFragment$prepareSearchAdapter$2.class, C112Y.class, C194793112u.class, RawFamiliarFriendsFragment$searchIMUserAdapter$2.class, C112S.class, C194779112g.class, C112Q.class, C112R.class, C0Z3G.class, C784800Ujj.class, InterfaceC19325910cQ.class, C19377310ki.class, C0BM3.class, KtExtensionsKt.class, FamiliarLastReadRootModule.class, FamiliarLastReadModule.class, FamiliarLastReadPresenter.class, C1024510ces.class, C20716415vD.class, C1024500cer.class, InterfaceC1670250tSO.class, C2396751IlK.class, C1081320e8V.class, C1652890t0O.class, C1075900dzl.class, C1074000dwh.class, C929490aBc.class, C09BB.class, C1655110t3y.class, InterfaceC2264711Ddq.class, IBatchDetailView.class, InterfaceC2264641Ddj.class, InterfaceC1668680tPr.class, C1028270ckw.class, InterfaceC1665570tKq.class, InterfaceC2400401IrD.class, InterfaceC2400391IrC.class, InterfaceC2400381IrB.class, C2405221Iyz.class, InterfaceC2405231Iz0.class, C1324270kSM.class, ViewOnTouchListenerC1328590kZK.class, C1665370tKW.class, C2404871IyQ.class, C2404881IyR.class, AbstractC2399261IpN.class, C2399251IpM.class, C748280TGt.class, BaseTrackTimeStamp.class, NormalTrackTimeStamp.class, AbstractC2400411IrE.class, C2400431IrG.class, C2400421IrF.class, C1077610e2W.class, C2269651Dlo.class, C2269641Dln.class};
                                            }
                                        };
                                    }
                                } else {
                                    abstractC20271114Di = new AbstractC20271114Di() { // from class: X.1Iyw
                                        @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                        public final Class<?>[] doPreloadClasses() {
                                            return new Class[]{DeeplinkVendorHelper.class, DeeplinkVendorHelper$KEVA$2.class, IMNotificationManager.class, C2246751Cpy.class, C2246741Cpx.class, C1679670tha.class, C1384070m0o.class, C1384080m0p.class, C1006590cBy.class, AbstractC1859570yNk.class, AbstractC1867550yac.class, C0VI1.class, BaseDYLoginActivity.class, DYLoginActivity.class, IPraiseDialogHelper.class, PraiseDialogSpi.class, IPraiseDialogController.class, AbstractC19911312oe.class, C19911412of.class, C0XV0.class, C19897012mL.class, C1FQH.class, C1FQL.class, C2310691FQa.class, C1FQT.class, C1FQI.class, C15FN.class, InterfaceC398340Fcr.class, C112H.class, RawFamiliarFriendsViewModel.class, C194794112v.class, C194774112b.class, C112U.class, FriendSearchHint.class, InterfaceC194781112i.class, C194790112r.class, RawFamiliarFriendsViewModel$friendInfoApi$2.class, RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1.class, FriendListRepository.class, FriendListFetcher.class, QueryFriendListApi.class, QueryFriendListApi.Companion.class, FamiliarListFetcher.class, RelationListFetcher.class, AnonymousClass1137.class, FamiliarUserList.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$2.class, CornerExtensionsOperationsPopupWindow.class, C20611315eG.class, RoundedLinearLayout.class, CornerExtensionsOperationsPopupWindow$arrowView$2.class, InterpolatorC699100RNp.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2.class, AnonymousClass1133.class, InterfaceC19405510pG.class, RawFamiliarFriendsFragment.class, C1298130jmC.class, RawFamiliarFriendsFragment$mSearchViewModel$2.class, RawFamiliarFriendsFragment$mStatusViewModel$2.class, RawFamiliarFriendsFragment$adapter$2.class, RawFamiliarFriendsFragment$prepareSearchAdapter$2.class, C112Y.class, C194793112u.class, RawFamiliarFriendsFragment$searchIMUserAdapter$2.class, C112S.class, C194779112g.class, C112Q.class, C112R.class, C0Z3G.class, C784800Ujj.class, InterfaceC19325910cQ.class, C19377310ki.class, C0BM3.class, KtExtensionsKt.class, FamiliarLastReadRootModule.class, FamiliarLastReadModule.class, FamiliarLastReadPresenter.class, C1024510ces.class, C20716415vD.class, C1024500cer.class, InterfaceC1670250tSO.class, C2396751IlK.class, C1081320e8V.class, C1652890t0O.class, C1075900dzl.class, C1074000dwh.class, C929490aBc.class, C09BB.class, C1655110t3y.class, InterfaceC2264711Ddq.class, IBatchDetailView.class, InterfaceC2264641Ddj.class, InterfaceC1668680tPr.class, C1028270ckw.class, InterfaceC1665570tKq.class, InterfaceC2400401IrD.class, InterfaceC2400391IrC.class, InterfaceC2400381IrB.class, C2405221Iyz.class, InterfaceC2405231Iz0.class, C1324270kSM.class, ViewOnTouchListenerC1328590kZK.class, C1665370tKW.class, C2404871IyQ.class, C2404881IyR.class, AbstractC2399261IpN.class, C2399251IpM.class, C748280TGt.class, BaseTrackTimeStamp.class, NormalTrackTimeStamp.class, AbstractC2400411IrE.class, C2400431IrG.class, C2400421IrF.class, C1077610e2W.class, C2269651Dlo.class, C2269641Dln.class, FamiliarFeedCollectionTypeAdapterFactory.Adapter.class, FamiliarTypeAdapterRuntimeTypeWrapper.class};
                                        }
                                    };
                                }
                            } else {
                                abstractC20271114Di = new AbstractC20271114Di() { // from class: X.1Iyv
                                    @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                    public final Class<?>[] doPreloadClasses() {
                                        return new Class[]{DeeplinkVendorHelper.class, DeeplinkVendorHelper$KEVA$2.class, IMNotificationManager.class, C2246751Cpy.class, C2246741Cpx.class, C1679670tha.class, C1384070m0o.class, C1384080m0p.class, C1006590cBy.class, AbstractC1859570yNk.class, AbstractC1867550yac.class, C0VI1.class, BaseDYLoginActivity.class, DYLoginActivity.class, IPraiseDialogHelper.class, PraiseDialogSpi.class, IPraiseDialogController.class, AbstractC19911312oe.class, C19911412of.class, C0XV0.class, C19897012mL.class, C1FQH.class, C1FQL.class, C2310691FQa.class, C1FQT.class, C1FQI.class, C15FN.class, InterfaceC398340Fcr.class, C112H.class, RawFamiliarFriendsViewModel.class, C194794112v.class, C194774112b.class, C112U.class, FriendSearchHint.class, InterfaceC194781112i.class, C194790112r.class, RawFamiliarFriendsViewModel$friendInfoApi$2.class, RawFamiliarFriendsViewModel$mRegisterRelationChangeWS$1.class, FriendListRepository.class, FriendListFetcher.class, QueryFriendListApi.class, QueryFriendListApi.Companion.class, FamiliarListFetcher.class, RelationListFetcher.class, AnonymousClass1137.class, FamiliarUserList.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$1.class, RawFamiliarFriendsViewModel$friendsCountRequest$observable$2.class, CornerExtensionsOperationsPopupWindow.class, C20611315eG.class, RoundedLinearLayout.class, CornerExtensionsOperationsPopupWindow$arrowView$2.class, InterpolatorC699100RNp.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2.class, AnonymousClass1133.class, InterfaceC19405510pG.class, RawFamiliarFriendsFragment.class, C1298130jmC.class, RawFamiliarFriendsFragment$mSearchViewModel$2.class, RawFamiliarFriendsFragment$mStatusViewModel$2.class, RawFamiliarFriendsFragment$adapter$2.class, RawFamiliarFriendsFragment$prepareSearchAdapter$2.class, C112Y.class, C194793112u.class, RawFamiliarFriendsFragment$searchIMUserAdapter$2.class, C112S.class, C194779112g.class, C112Q.class, C112R.class, C0Z3G.class, C784800Ujj.class, InterfaceC19325910cQ.class, C19377310ki.class, C0BM3.class, KtExtensionsKt.class, FamiliarLastReadRootModule.class, FamiliarLastReadModule.class, FamiliarLastReadPresenter.class, C1024510ces.class, C20716415vD.class, C1024500cer.class, InterfaceC1670250tSO.class, C2396751IlK.class, C1081320e8V.class, C1652890t0O.class, C1075900dzl.class, C1074000dwh.class, C929490aBc.class, C09BB.class, C1655110t3y.class, InterfaceC2264711Ddq.class, IBatchDetailView.class, InterfaceC2264641Ddj.class, InterfaceC1668680tPr.class, C1028270ckw.class, InterfaceC1665570tKq.class, InterfaceC2400401IrD.class, InterfaceC2400391IrC.class, InterfaceC2400381IrB.class, C2405221Iyz.class, InterfaceC2405231Iz0.class, C1324270kSM.class, ViewOnTouchListenerC1328590kZK.class, C1665370tKW.class, C2404871IyQ.class, C2404881IyR.class, AbstractC2399261IpN.class, C2399251IpM.class, C748280TGt.class, BaseTrackTimeStamp.class, NormalTrackTimeStamp.class, AbstractC2400411IrE.class, C2400431IrG.class, C2400421IrF.class, C1077610e2W.class, C2269651Dlo.class, C2269641Dln.class};
                                    }
                                };
                            }
                        } else {
                            abstractC20271114Di = new AbstractC20271114Di() { // from class: X.1Irs
                                @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                                public final Class<?>[] doPreloadClasses() {
                                    return new Class[]{CornerExtensionsOperationsPopupWindow.class, C20611315eG.class, CornerExtensionsOperationsPopupWindow$arrowView$2.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$1.class, CornerExtensionsView$initCornerExtensionsOperationsPopupWindow$2.class};
                                }
                            };
                        }
                        abstractC20271114Di.doPreloadClasses();
                        if (AbstractC20271114Di.LIZ != null) {
                            AbstractC20271114Di.LIZ = Boolean.TRUE;
                        }
                    }
                }, j, TimeUnit.SECONDS);
            }
        }
        C1267750izC.LIZJ(2);
        if (GcStatisticAB.LIZ().LJFF()) {
            if (C1267770izE.LJ == null) {
                synchronized (C1267770izE.class) {
                    if (C1267770izE.LJ == null) {
                        C1267770izE.LJ = new C1267770izE();
                    }
                }
            }
            C1267770izE c1267770izE = C1267770izE.LJ;
            if (!c1267770izE.LIZIZ) {
                c1267770izE.LIZIZ = true;
                c1267770izE.LIZLLL = Math.min(GcStatisticAB.LIZ().LIZLLL(), 100);
                c1267770izE.LIZJ = Math.max(1000L, GcStatisticAB.LIZ().LJ());
                C936300aMb c936300aMbLIZ = C1267750izC.LIZ();
                if (c1267770izE.LIZIZ) {
                    if (c1267770izE.LIZLLL <= 0) {
                        c1267770izE.LIZIZ = false;
                    } else {
                        c1267770izE.LIZ.sendMessageDelayed(c1267770izE.LIZ.obtainMessage(1, 0, 0, c936300aMbLIZ), c1267770izE.LIZJ);
                    }
                }
            }
        }
        AppMonitor.INSTANCE.onFeedFirstFrame();
        C1267800izH.LIZ = true;
    }
}
