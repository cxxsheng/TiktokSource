package X;

import android.content.Context;
import android.net.Uri;
import android.view.Window;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.goldboxentrance.container.view.LynxGoldBoxHybridView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.fansclub.FansClubContextService;
import com.bytedance.android.live.profit.fansclub.FansClubDataService;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.FansClubRepository;
import com.bytedance.android.live.profit.fansclub.FansClubScope;
import com.bytedance.android.live.profit.fansclub.panel.FansClubPanelService;
import com.bytedance.android.live.profit.fansclub.panel.FansClubPanelTypes;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.DoubleEntranceMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.FollowMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.LeftEcomFansClubMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.LeftLiveFansClubMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.RightCommonVipViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.RightVipMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleCommonVipViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleEcomFansClubMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleEntranceMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleLiveFansClubMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.SingleVipMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.TipMVIViewModel;
import com.bytedance.android.live.profit.fansclub.widget.entrance.scope.EntranceScope;
import com.bytedance.android.live.profit.format.ProfitFormatScope;
import com.bytedance.android.live.profit.format.ProfitFormatService;
import com.bytedance.android.live.profit.format.voicechat.rtc.ProfitRTCService;
import com.bytedance.android.live.profit.livepet.LivePetService;
import com.bytedance.android.live.profit.livepet.aio.AioLivePetServiceImpl;
import com.bytedance.android.live.profit.livepet.container.LivePetContainerScope;
import com.bytedance.android.live.profit.livepet.container.LivePetInstanceLoader;
import com.bytedance.android.live.profit.livepet.container.LivePetMessageDispatcher;
import com.bytedance.android.live.profit.lottery.LotteryIconModel;
import com.bytedance.android.live.profit.lottery.LotteryLoaderService;
import com.bytedance.android.live.profit.lottery.LotteryPluginStore;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryScope;
import com.bytedance.android.live.profit.lottery.LotteryViewModel;
import com.bytedance.android.live.profit.player.PlayerService;
import com.bytedance.android.live.profit.profitCheck.ProfitCheckServiceImpl;
import com.bytedance.android.live.profit.profitCheck.ProfitReportMessageService;
import com.bytedance.android.live.profit.redpacket.LuckyBoxClientService;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.live.profit.redpacket.RedPacketIconModelLoadService;
import com.bytedance.android.live.profit.redpacket.RedPacketRepository;
import com.bytedance.android.live.profit.redpacket.RedPacketScope;
import com.bytedance.android.live.profit.redpacket.RedPacketViewModel;
import com.bytedance.android.live.profit.scoreboard.ScoreboardApiClient;
import com.bytedance.android.live.profit.scoreboard.ScoreboardBannerController;
import com.bytedance.android.live.profit.scoreboard.ScoreboardEventTracker;
import com.bytedance.android.live.profit.scoreboard.ScoreboardExternalServiceFacade;
import com.bytedance.android.live.profit.scoreboard.ScoreboardImClient;
import com.bytedance.android.live.profit.scoreboard.ScoreboardInvitationHandler;
import com.bytedance.android.live.profit.scoreboard.ScoreboardMatchManager;
import com.bytedance.android.live.profit.scoreboard.ScoreboardScope;
import com.bytedance.android.live.profit.scoreboard.ScoreboardSeiClient;
import com.bytedance.android.live.profit.taskcenter.TaskCenterScope;
import com.bytedance.android.live.profit.taskcenter.preload.TaskApiPreloadService;
import com.bytedance.android.live.profit.vip.VipContextService;
import com.bytedance.android.live.profit.vip.VipRepository;
import com.bytedance.android.live.profit.vip.VipScope;
import com.bytedance.android.live.profit.vote.VoteScope;
import com.bytedance.android.live.profit.vote.model.VoteService;
import com.bytedance.android.live.profit.vote.toolbar.VoteToolbarBehavior;
import com.bytedance.android.live.profit.vote.transfer.VoteMessageClient;
import com.bytedance.android.live.profit.vote.ui.VoteIconModel;
import com.bytedance.android.live.profit.vote.ui.VoteViewModel;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.vip.view.VipEmojiTemplatePanel;
import com.bytedance.android.livesdk.rank.RankScope;
import com.bytedance.android.livesdk.rank.award.RankListAwardService;
import com.bytedance.android.livesdk.revenue.service.ui.IRevFloatingBannerManager;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17QP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QP implements ModuleManifest, ServiceFactory {
    public static final C17QP LIZIZ = new C17QP();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(FansClubContextService.class, Collections.singleton(InterfaceC1614080rzn.class), this, 0), new ServiceDescriptor(FansClubDataService.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(FansClubRepository.class, Collections.singleton(C17WW.class), this, 2), new ServiceDescriptor(C17WM.class, SetsKt__SetsKt.emptySet(), this, 3), new ServiceDescriptor(C17WO.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(FansClubPanelService.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(C17XF.class, SetsKt__SetsKt.emptySet(), this, 6), new ServiceDescriptor(EntranceMVIFacade.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(DoubleEntranceMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 8), new ServiceDescriptor(C21084517We.class, SetsKt__SetsKt.emptySet(), this, 9), new ServiceDescriptor(FollowMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 10), new ServiceDescriptor(LeftEcomFansClubMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 11), new ServiceDescriptor(LeftLiveFansClubMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 12), new ServiceDescriptor(RightCommonVipViewModel.class, SetsKt__SetsKt.emptySet(), this, 13), new ServiceDescriptor(RightVipMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 14), new ServiceDescriptor(SingleCommonVipViewModel.class, SetsKt__SetsKt.emptySet(), this, 15), new ServiceDescriptor(SingleEcomFansClubMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 16), new ServiceDescriptor(SingleEntranceMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 17), new ServiceDescriptor(SingleLiveFansClubMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 18), new ServiceDescriptor(SingleVipMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 19), new ServiceDescriptor(TipMVIViewModel.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(ProfitRTCService.class, Collections.singleton(InterfaceC21243017xx.class), this, 21), new ServiceDescriptor(AioLivePetServiceImpl.class, Collections.singleton(InterfaceC21063917Og.class), this, 22), new ServiceDescriptor(LivePetInstanceLoader.class, SetsKt__SetsKt.emptySet(), this, 23), new ServiceDescriptor(C21061217Nf.class, SetsKt__SetsKt.emptySet(), this, 24), new ServiceDescriptor(LivePetMessageDispatcher.class, SetsKt__SetsKt.emptySet(), this, 25), new ServiceDescriptor(C17QX.class, Collections.singleton(C17R1.class), this, 26), new ServiceDescriptor(LotteryIconModel.class, SetsKt__SetsKt.emptySet(), this, 27), new ServiceDescriptor(LotteryPluginStore.class, SetsKt__SetsKt.emptySet(), this, 28), new ServiceDescriptor(LotteryRepository.class, SetsKt__SetsKt.emptySet(), this, 29), new ServiceDescriptor(C21071817Rh.class, SetsKt__SetsKt.emptySet(), this, 30), new ServiceDescriptor(C21060417Mx.class, SetsKt__SetsKt.emptySet(), this, 31), new ServiceDescriptor(LotteryViewModel.class, SetsKt__SetsKt.emptySet(), this, 32), new ServiceDescriptor(LuckyBoxClientService.class, Collections.singleton(C17SC.class), this, 33), new ServiceDescriptor(RedPacketHybridService.class, SetsKt__SetsKt.emptySet(), this, 34), new ServiceDescriptor(RedPacketIconModelLoadService.class, SetsKt__SetsKt.emptySet(), this, 35), new ServiceDescriptor(RedPacketRepository.class, SetsKt__SetsKt.emptySet(), this, 36), new ServiceDescriptor(RedPacketViewModel.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(C17QR.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(ScoreboardApiClient.class, SetsKt__SetsKt.emptySet(), this, 39), new ServiceDescriptor(ScoreboardBannerController.class, Collections.singleton(InterfaceC21088117Xo.class), this, 40), new ServiceDescriptor(ScoreboardEventTracker.class, SetsKt__SetsKt.emptySet(), this, 41), new ServiceDescriptor(ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl.class, SetsKt__SetsKt.emptySet(), this, 42), new ServiceDescriptor(ScoreboardImClient.class, SetsKt__SetsKt.emptySet(), this, 43), new ServiceDescriptor(ScoreboardInvitationHandler.class, SetsKt__SetsKt.emptySet(), this, 44), new ServiceDescriptor(ScoreboardMatchManager.class, Collections.singleton(InterfaceC21088917Xw.class), this, 45), new ServiceDescriptor(C17QY.class, Collections.singleton(C17Y0.class), this, 46), new ServiceDescriptor(ScoreboardSeiClient.class, SetsKt__SetsKt.emptySet(), this, 47), new ServiceDescriptor(C17QJ.class, SetsKt__SetsKt.emptySet(), this, 48), new ServiceDescriptor(C21230417vv.class, Collections.singleton(InterfaceC1481910oYc.class), this, 49), new ServiceDescriptor(TaskApiPreloadService.class, Collections.singleton(C17QF.class), this, 50), new ServiceDescriptor(VipContextService.class, Collections.singleton(InterfaceC1576830r1i.class), this, 51), new ServiceDescriptor(C1635640sYZ.class, SetsKt__SetsKt.emptySet(), this, 52), new ServiceDescriptor(C1636300sZd.class, SetsKt__SetsKt.emptySet(), this, 53), new ServiceDescriptor(VipRepository.class, SetsKt__SetsKt.emptySet(), this, 54), new ServiceDescriptor(C21060717Na.class, SetsKt__SetsKt.emptySet(), this, 55), new ServiceDescriptor(C21060917Nc.class, Collections.singleton(InterfaceC309410Bxo.class), this, 56), new ServiceDescriptor(C17QT.class, SetsKt__SetsKt.emptySet(), this, 57), new ServiceDescriptor(VoteService.class, SetsKt__SetsKt.emptySet(), this, 58), new ServiceDescriptor(VoteToolbarBehavior.class, SetsKt__SetsKt.emptySet(), this, 59), new ServiceDescriptor(C1636860saX.class, SetsKt__SetsKt.emptySet(), this, 60), new ServiceDescriptor(VoteMessageClient.class, SetsKt__SetsKt.emptySet(), this, 61), new ServiceDescriptor(VoteIconModel.class, SetsKt__SetsKt.emptySet(), this, 62), new ServiceDescriptor(C17NY.class, SetsKt__SetsKt.emptySet(), this, 63), new ServiceDescriptor(VoteViewModel.class, SetsKt__SetsKt.emptySet(), this, 64), new ServiceDescriptor(C939200aRH.class, Collections.singleton(IBackendHandler.class), this, 65), new ServiceDescriptor(C17QS.class, SetsKt__SetsKt.emptySet(), this, 66), new ServiceDescriptor(C1486700ogL.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1148620ft3.class, InterfaceC1148640ft5.class}), this, 67), new ServiceDescriptor(C17R0.class, Collections.singleton(IBackendHandler.class), this, 68), new ServiceDescriptor(C17QQ.class, Collections.singleton(InterfaceC1931707ai.class), this, 69), new ServiceDescriptor(C17QZ.class, SetsKt__SetsKt.emptySet(), this, 70), new ServiceDescriptor(ProfitFormatService.class, Collections.singleton(InterfaceC21244417yB.class), this, 71), new ServiceDescriptor(C929970aCO.class, Collections.singleton(IBackendHandler.class), this, 72), new ServiceDescriptor(ProfitCheckServiceImpl.class, Collections.singleton(InterfaceC1413680mmZ.class), this, 73), new ServiceDescriptor(C1418230mtu.class, SetsKt__SetsKt.emptySet(), this, 74), new ServiceDescriptor(C1418260mtx.class, SetsKt__SetsKt.emptySet(), this, 75), new ServiceDescriptor(C21070917Qy.class, Collections.singleton(IBackendHandler.class), this, 76), new ServiceDescriptor(ScoreboardExternalServiceFacade.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1474600oMp.class, C0ZW8.class}), this, 77), new ServiceDescriptor(C939170aRE.class, Collections.singleton(IBackendHandler.class), this, 78), new ServiceDescriptor(C1148600ft1.class, Collections.singleton(InterfaceC1115340f1N.class), this, 79), new ServiceDescriptor(C17R4.class, Collections.singleton(C17R5.class), this, 80), new ServiceDescriptor(C17NA.class, SetsKt__SetsKt.emptySet(), this, 81), new ServiceDescriptor(EntranceDataSource.class, SetsKt__SetsKt.emptySet(), this, 82), new ServiceDescriptor(C17MK.class, SetsKt__SetsKt.emptySet(), this, 83), new ServiceDescriptor(LivePetService.class, Collections.singleton(InterfaceC1639840sfL.class), this, 84), new ServiceDescriptor(LotteryLoaderService.class, SetsKt__SetsKt.emptySet(), this, 85), new ServiceDescriptor(C1644690snA.class, Collections.singleton(InterfaceC1951207dr.class), this, 86), new ServiceDescriptor(PlayerService.class, Collections.singleton(InterfaceC1604640rkZ.class), this, 87), new ServiceDescriptor(ProfitReportMessageService.class, SetsKt__SetsKt.emptySet(), this, 88), new ServiceDescriptor(C17NT.class, SetsKt__SetsKt.emptySet(), this, 89), new ServiceDescriptor(C17I4.class, SetsKt__SetsKt.emptySet(), this, 90), new ServiceDescriptor(C17MM.class, SetsKt__SetsKt.emptySet(), this, 91), new ServiceDescriptor(C17HA.class, SetsKt__SetsKt.emptySet(), this, 92), new ServiceDescriptor(C17NU.class, SetsKt__SetsKt.emptySet(), this, 93), new ServiceDescriptor(C17MO.class, SetsKt__SetsKt.emptySet(), this, 94), new ServiceDescriptor(C21069117Qg.class, Collections.singleton(C06W1.class), this, 95), new ServiceDescriptor(RankListAwardService.class, SetsKt__SetsKt.emptySet(), this, 96)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{FansClubScope.class, EntranceScope.class, ProfitFormatScope.class, LivePetContainerScope.class, LotteryScope.class, RedPacketScope.class, ScoreboardScope.class, TaskCenterScope.class, VipScope.class, VoteScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class, RankScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, FansClubScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6]});
        }
        if (Intrinsics.areEqual(scopeCls, EntranceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20]});
        }
        if (Intrinsics.areEqual(scopeCls, ProfitFormatScope.class)) {
            return Collections.singletonList(this.LIZ[21]);
        }
        if (Intrinsics.areEqual(scopeCls, LivePetContainerScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[22], serviceDescriptorArr3[23], serviceDescriptorArr3[24], serviceDescriptorArr3[25]});
        }
        if (Intrinsics.areEqual(scopeCls, LotteryScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr4 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr4[26], serviceDescriptorArr4[27], serviceDescriptorArr4[28], serviceDescriptorArr4[29], serviceDescriptorArr4[30], serviceDescriptorArr4[31], serviceDescriptorArr4[32]});
        }
        if (Intrinsics.areEqual(scopeCls, RedPacketScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr5 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr5[33], serviceDescriptorArr5[34], serviceDescriptorArr5[35], serviceDescriptorArr5[36], serviceDescriptorArr5[37], serviceDescriptorArr5[38]});
        }
        if (Intrinsics.areEqual(scopeCls, ScoreboardScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr6 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr6[39], serviceDescriptorArr6[40], serviceDescriptorArr6[41], serviceDescriptorArr6[42], serviceDescriptorArr6[43], serviceDescriptorArr6[44], serviceDescriptorArr6[45], serviceDescriptorArr6[46], serviceDescriptorArr6[47]});
        }
        if (Intrinsics.areEqual(scopeCls, TaskCenterScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr7 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr7[48], serviceDescriptorArr7[49], serviceDescriptorArr7[50]});
        }
        if (Intrinsics.areEqual(scopeCls, VipScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr8 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr8[51], serviceDescriptorArr8[52], serviceDescriptorArr8[53], serviceDescriptorArr8[54]});
        }
        if (Intrinsics.areEqual(scopeCls, VoteScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr9 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr9[55], serviceDescriptorArr9[56], serviceDescriptorArr9[57], serviceDescriptorArr9[58], serviceDescriptorArr9[59], serviceDescriptorArr9[60], serviceDescriptorArr9[61], serviceDescriptorArr9[62], serviceDescriptorArr9[63], serviceDescriptorArr9[64]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr10 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr10[65], serviceDescriptorArr10[66], serviceDescriptorArr10[67], serviceDescriptorArr10[68], serviceDescriptorArr10[69], serviceDescriptorArr10[70], serviceDescriptorArr10[71], serviceDescriptorArr10[72], serviceDescriptorArr10[73], serviceDescriptorArr10[74], serviceDescriptorArr10[75], serviceDescriptorArr10[76], serviceDescriptorArr10[77], serviceDescriptorArr10[78], serviceDescriptorArr10[79]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr11 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr11[80], serviceDescriptorArr11[81], serviceDescriptorArr11[82], serviceDescriptorArr11[83], serviceDescriptorArr11[84], serviceDescriptorArr11[85], serviceDescriptorArr11[86], serviceDescriptorArr11[87], serviceDescriptorArr11[88], serviceDescriptorArr11[89], serviceDescriptorArr11[90], serviceDescriptorArr11[91], serviceDescriptorArr11[92], serviceDescriptorArr11[93], serviceDescriptorArr11[94]});
        }
        if (Intrinsics.areEqual(scopeCls, RankScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr12 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr12[95], serviceDescriptorArr12[96]});
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new FansClubContextService(((RevenueInstanceScope) C17W8.LIZJ(context, FansClubScope.class, "inst")).getRevenueInstance(), (FansClubScope) C17W8.LIZJ(context, FansClubScope.class, "myScope"), (FansClubRepository) C17W8.LIZJ(context, FansClubRepository.class, "repository"), (FansClubDataService) C17W8.LIZJ(context, FansClubDataService.class, "dataService"), (FansClubPanelService) C17W8.LIZJ(context, FansClubPanelService.class, "panelService"), (C17XF) C17W8.LIZJ(context, C17XF.class, "widgetService"));
            case 1:
                return new FansClubDataService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (FansClubRepository) C17W8.LIZJ(context, FansClubRepository.class, "repository"), ((RevenueInstanceScope) C17W8.LIZJ(context, FansClubScope.class, "inst")).getRevenueInstance());
            case 2:
                return new FansClubRepository((C17NA) C17W8.LIZJ(context, C17NA.class, "loaderService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 3:
                return new C17WM((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (FansClubRepository) C17W8.LIZJ(context, FansClubRepository.class, "repo"), ((RevenueInstanceScope) C17W8.LIZJ(context, FansClubScope.class, "inst")).getRevenueInstance());
            case 4:
                final InterfaceC1605870rmY revenueInstance = ((RevenueInstanceScope) C17W8.LIZJ(context, FansClubScope.class, "inst")).getRevenueInstance();
                final FansClubPanelService fansClubPanelService = (FansClubPanelService) C17W8.LIZJ(context, FansClubPanelService.class, "service");
                final FansClubRepository fansClubRepository = (FansClubRepository) C17W8.LIZJ(context, FansClubRepository.class, "repo");
                final C17WM c17wm = (C17WM) C17W8.LIZJ(context, C17WM.class, "lynxConfigService");
                final C17NA c17na = (C17NA) C17W8.LIZJ(context, C17NA.class, "loader");
                final InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService");
                final InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService");
                return new C07VH(revenueInstance, fansClubPanelService, fansClubRepository, c17wm, c17na, interfaceC1640640sgd, interfaceC1642330sjM) { // from class: X.17WO
                    public final InterfaceC1605870rmY a;
                    public final FansClubPanelService b;
                    public final FansClubRepository c;
                    public final C17WM d;
                    public final C17NA e;
                    public final InterfaceC1640640sgd f;
                    public final InterfaceC1642330sjM g;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        final Episode episodeMa0;
                        Map<String, String> mapLJFF;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        FansClubPanelService fansClubPanelService2 = this.b;
                        final Context context2 = this.g.getContext();
                        C17WV<C17WU> c17wv = new C17WV<C17WU>(context2) { // from class: X.17WQ
                            public final Context LIZ;

                            {
                                Intrinsics.checkNotNullParameter(context2, "context");
                                this.LIZ = context2;
                            }

                            @Override // X.C17WV
                            public final C21084417Wd LIZ(FansClubEntranceParams entranceParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                return new C17WU();
                            }

                            @Override // X.C17WV
                            public final boolean LIZIZ(int i, FansClubEntranceParams entranceParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                if (i != FansClubPanelTypes.Lynx.ordinal() && i != FansClubPanelTypes.Web.ordinal()) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.C17WV
                            public final InterfaceC957220auL LIZJ(int i, FansClubEntranceParams entranceParams, C21084417Wd c21084417Wd) {
                                C17WU panelParams = (C17WU) c21084417Wd;
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                if (i == FansClubPanelTypes.Lynx.ordinal()) {
                                    return new InterfaceC957220auL(this.LIZ, panelParams.LIZ.LIZJ()) { // from class: X.17MT
                                        public final Context LIZ;
                                        public final Uri LIZIZ;

                                        @Override // X.InterfaceC957220auL
                                        public final void show() {
                                            LIZ(null);
                                        }

                                        @Override // X.InterfaceC957220auL
                                        public final void LIZ(Function1<? super Uri, ? extends Uri> function1) {
                                            Uri uriBuild;
                                            Uri uriInvoke;
                                            if (!this.LIZIZ.getQueryParameterNames().contains("height")) {
                                                uriBuild = this.LIZIZ.buildUpon().appendQueryParameter("height", "500").build();
                                                Intrinsics.checkNotNull(uriBuild);
                                            } else {
                                                uriBuild = this.LIZIZ;
                                            }
                                            if (function1 != null && (uriInvoke = function1.invoke(uriBuild)) != null) {
                                                uriBuild = uriInvoke;
                                            }
                                            ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(this.LIZ, uriBuild, null);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            this.LIZ = context;
                                            this.LIZIZ = uri;
                                        }
                                    };
                                }
                                if (i == FansClubPanelTypes.Web.ordinal()) {
                                    Context context3 = this.LIZ;
                                    Uri uriBuild = AnnieHelper.createH5SchemeByUrl(panelParams.LIZIZ.toString()).buildUpon().appendQueryParameter("type", "popup").appendQueryParameter("gravity", "bottom").build();
                                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                                    return new InterfaceC957220auL(context3, uriBuild) { // from class: X.17MT
                                        public final Context LIZ;
                                        public final Uri LIZIZ;

                                        @Override // X.InterfaceC957220auL
                                        public final void show() {
                                            LIZ(null);
                                        }

                                        @Override // X.InterfaceC957220auL
                                        public final void LIZ(Function1<? super Uri, ? extends Uri> function1) {
                                            Uri uriBuild2;
                                            Uri uriInvoke;
                                            if (!this.LIZIZ.getQueryParameterNames().contains("height")) {
                                                uriBuild2 = this.LIZIZ.buildUpon().appendQueryParameter("height", "500").build();
                                                Intrinsics.checkNotNull(uriBuild2);
                                            } else {
                                                uriBuild2 = this.LIZIZ;
                                            }
                                            if (function1 != null && (uriInvoke = function1.invoke(uriBuild2)) != null) {
                                                uriBuild2 = uriInvoke;
                                            }
                                            ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(this.LIZ, uriBuild2, null);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(context3, "context");
                                            Intrinsics.checkNotNullParameter(uriBuild, "uri");
                                            this.LIZ = context3;
                                            this.LIZIZ = uriBuild;
                                        }
                                    };
                                }
                                return null;
                            }
                        };
                        fansClubPanelService2.getClass();
                        if (!fansClubPanelService2.c) {
                            ((ArrayList) fansClubPanelService2.d).add(c17wv);
                        }
                        FansClubPanelService fansClubPanelService3 = this.b;
                        final Context context3 = this.g.getContext();
                        C17WV<C21084117Wa> c17wv2 = new C17WV<C21084117Wa>(context3) { // from class: X.17WS
                            public final Context LIZ;

                            {
                                Intrinsics.checkNotNullParameter(context3, "context");
                                this.LIZ = context3;
                            }

                            @Override // X.C17WV
                            public final C21084417Wd LIZ(FansClubEntranceParams entranceParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                return new C21084117Wa();
                            }

                            @Override // X.C17WV
                            public final boolean LIZIZ(int i, FansClubEntranceParams entranceParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                if (i == FansClubPanelTypes.Redirect.ordinal()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C17WV
                            public final InterfaceC957220auL LIZJ(int i, FansClubEntranceParams entranceParams, C21084417Wd c21084417Wd) {
                                C21084117Wa panelParams = (C21084117Wa) c21084417Wd;
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                return new InterfaceC957220auL(this.LIZ, panelParams.LIZ) { // from class: X.17MH
                                    public final Context LIZ;
                                    public final String LIZIZ;

                                    @Override // X.InterfaceC957220auL
                                    public final void LIZ(Function1<? super Uri, ? extends Uri> function1) {
                                    }

                                    @Override // X.InterfaceC957220auL
                                    public final void show() {
                                        ((C17AI) C1486800ogV.LIZ(C17AI.class)).na(this.LIZ, this.LIZIZ);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Intrinsics.checkNotNullParameter(schema, "schema");
                                        this.LIZ = context;
                                        this.LIZIZ = schema;
                                    }
                                };
                            }
                        };
                        fansClubPanelService3.getClass();
                        if (!fansClubPanelService3.c) {
                            ((ArrayList) fansClubPanelService3.d).add(c17wv2);
                        }
                        C17NA c17na2 = this.e;
                        if (c17na2.c.ye1()) {
                            episodeMa0 = c17na2.c.ma0();
                        } else {
                            episodeMa0 = null;
                        }
                        C17NA c17na3 = this.e;
                        c17na3.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (!DouPlusUtil.LIZLLL(c17na3.getDataCenter()) && !DouPlusUtil.LIZJ(c17na3.getDataCenter())) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        } else {
                            if (DouPlusUtil.LIZJ(c17na3.getDataCenter())) {
                                mapLJFF = DouPlusUtil.LJ(c17na3.getDataCenter());
                                Intrinsics.checkNotNull(mapLJFF);
                            } else {
                                c17na3.getDataCenter();
                                mapLJFF = DouPlusUtil.LJFF(c17na3.getDataCenter());
                                Intrinsics.checkNotNull(mapLJFF);
                            }
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLJFF));
                        }
                        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        linkedHashMap.put("live_ad", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        this.b.LIZ(new InterfaceC21084317Wc(this.c, this.d) { // from class: X.17WN
                            public final C17WW LIZ;
                            public final C17WM LIZIZ;

                            {
                                Intrinsics.checkNotNullParameter(repo, "repo");
                                Intrinsics.checkNotNullParameter(lynxConfigService, "lynxConfigService");
                                this.LIZ = repo;
                                this.LIZIZ = lynxConfigService;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.InterfaceC21084317Wc
                            public final void LIZ(FansClubEntranceParams entranceParams, C21084417Wd panelParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                FansClubEntranceParams.Page page = entranceParams.LIZ;
                                Intrinsics.checkNotNullParameter(page, "page");
                                if (C17SV.LIZ()) {
                                    if (page != FansClubEntranceParams.Page.Default && page != FansClubEntranceParams.Page.VIP && page != FansClubEntranceParams.Page.FansClub) {
                                        return;
                                    }
                                } else if (page != FansClubEntranceParams.Page.Default) {
                                    return;
                                }
                                if (panelParams instanceof C17WU) {
                                    C17WU c17wu = (C17WU) panelParams;
                                    Uri uri = Uri.parse((String) this.LIZ.LJII().c);
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                    C1641610siC c1641610siC = new C1641610siC(uri);
                                    c17wu.getClass();
                                    c17wu.LIZIZ = c1641610siC;
                                    Uri uriLIZ = this.LIZIZ.LIZ(entranceParams.LIZ);
                                    if (uriLIZ != null) {
                                        c17wu.LIZ = new C1641610siC(uriLIZ);
                                    }
                                }
                            }
                        });
                        this.b.LIZ(new InterfaceC21084317Wc(this.a, this.g, this.c, linkedHashMap) { // from class: X.17WL
                            public final InterfaceC1605870rmY LIZ;
                            public final InterfaceC1642330sjM LIZIZ;
                            public final C17WW LIZJ;
                            public final Map<String, String> LIZLLL;

                            @Override // X.InterfaceC21084317Wc
                            public final void LIZ(FansClubEntranceParams entranceParams, C21084417Wd panelParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                if (panelParams instanceof C17WU) {
                                    C17WU c17wu = (C17WU) panelParams;
                                    LIZIZ(this, entranceParams, c17wu.LIZ.LIZLLL("url"));
                                    LIZIZ(this, entranceParams, c17wu.LIZ.LIZLLL("fallback_url").LIZLLL("url"));
                                    LIZIZ(this, entranceParams, c17wu.LIZIZ);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:171:0x03f9  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public static final void LIZIZ(X.C17WL r12, com.bytedance.android.live.profit.fansclub.FansClubEntranceParams r13, X.C1641610siC r14) {
                                /*
                                    Method dump skipped, instructions count: 1035
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C17WL.LIZIZ(X.17WL, com.bytedance.android.live.profit.fansclub.FansClubEntranceParams, X.0siC):void");
                            }

                            {
                                Intrinsics.checkNotNullParameter(inst, "inst");
                                Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
                                Intrinsics.checkNotNullParameter(repo, "repo");
                                Intrinsics.checkNotNullParameter(linkedHashMap, "liveAdParams");
                                this.LIZ = inst;
                                this.LIZIZ = roomDataService;
                                this.LIZJ = repo;
                                this.LIZLLL = linkedHashMap;
                            }
                        });
                        FansClubPanelService fansClubPanelService4 = this.b;
                        final InterfaceC1642330sjM interfaceC1642330sjM2 = this.g;
                        final InterfaceC1640640sgd interfaceC1640640sgd2 = this.f;
                        fansClubPanelService4.LIZ(new InterfaceC21084317Wc(episodeMa0, interfaceC1642330sjM2, interfaceC1640640sgd2) { // from class: X.17WP
                            public final IEpisode LIZ;
                            public final InterfaceC1642330sjM LIZIZ;
                            public final InterfaceC1640640sgd LIZJ;

                            @Override // X.InterfaceC21084317Wc
                            public final void LIZ(FansClubEntranceParams entranceParams, C21084417Wd panelParams) {
                                long id;
                                String idString;
                                String secUid;
                                IBaseUser ownerExt;
                                IBaseUser ownerExt2;
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                if ((this.LIZ != null || this.LIZJ.ar0()) && (panelParams instanceof C17WU)) {
                                    C1641610siC c1641610siC = ((C17WU) panelParams).LIZIZ;
                                    IBaseUser currentUser = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser();
                                    IEpisode iEpisode = this.LIZ;
                                    if (iEpisode != null) {
                                        id = iEpisode.getRoomIdExt();
                                    } else {
                                        id = this.LIZIZ.k6().getId();
                                    }
                                    c1641610siC.LIZIZ("room_id", String.valueOf(id));
                                    IEpisode iEpisode2 = this.LIZ;
                                    if (iEpisode2 == null || (ownerExt2 = iEpisode2.getOwnerExt()) == null || (idString = ownerExt2.getIdString()) == null) {
                                        IBaseUser owner = this.LIZIZ.k6().getOwner();
                                        if (owner != null) {
                                            idString = owner.getIdString();
                                        } else {
                                            idString = null;
                                        }
                                    }
                                    c1641610siC.LIZIZ("anchor_id", idString);
                                    IEpisode iEpisode3 = this.LIZ;
                                    String str = "";
                                    if (iEpisode3 == null || (ownerExt = iEpisode3.getOwnerExt()) == null || (secUid = ownerExt.getSecUid()) == null) {
                                        IBaseUser owner2 = this.LIZIZ.k6().getOwner();
                                        if (owner2 == null) {
                                            secUid = "";
                                        } else {
                                            secUid = owner2.getSecUid();
                                        }
                                    }
                                    c1641610siC.LIZIZ("sec_anchor_id", secUid);
                                    c1641610siC.LIZIZ("user_id", currentUser.getIdString());
                                    String secUid2 = currentUser.getSecUid();
                                    if (secUid2 != null) {
                                        str = secUid2;
                                    }
                                    c1641610siC.LIZIZ("sec_user_id", str);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(interfaceC1642330sjM2, "roomDataService");
                                Intrinsics.checkNotNullParameter(interfaceC1640640sgd2, "vsService");
                                this.LIZ = episodeMa0;
                                this.LIZIZ = interfaceC1642330sjM2;
                                this.LIZJ = interfaceC1640640sgd2;
                            }
                        });
                        this.b.LIZ(new InterfaceC21084317Wc() { // from class: X.17WR
                            @Override // X.InterfaceC21084317Wc
                            public final void LIZ(FansClubEntranceParams entranceParams, C21084417Wd panelParams) {
                                Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
                                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                                FansClubEntranceParams.Page page = entranceParams.LIZ;
                                Intrinsics.checkNotNullParameter(page, "page");
                                if (page == FansClubEntranceParams.Page.FansGroup && (panelParams instanceof C21084117Wa)) {
                                    C21084117Wa c21084117Wa = (C21084117Wa) panelParams;
                                    String str = (String) C17SV.LJIILLIIL.getValue(null, C17SV.LIZ[14]);
                                    c21084117Wa.getClass();
                                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                                    c21084117Wa.LIZ = str;
                                }
                            }
                        });
                    }

                    {
                        Intrinsics.checkNotNullParameter(revenueInstance, "inst");
                        Intrinsics.checkNotNullParameter(fansClubPanelService, "service");
                        Intrinsics.checkNotNullParameter(fansClubRepository, "repo");
                        Intrinsics.checkNotNullParameter(c17wm, "lynxConfigService");
                        Intrinsics.checkNotNullParameter(c17na, "loader");
                        Intrinsics.checkNotNullParameter(interfaceC1640640sgd, "vsService");
                        Intrinsics.checkNotNullParameter(interfaceC1642330sjM, "roomDataService");
                        this.a = revenueInstance;
                        this.b = fansClubPanelService;
                        this.c = fansClubRepository;
                        this.d = c17wm;
                        this.e = c17na;
                        this.f = interfaceC1640640sgd;
                        this.g = interfaceC1642330sjM;
                    }
                };
            case 5:
                return new FansClubPanelService((C17WM) C17W8.LIZJ(context, C17WM.class, "lynxConfigService"), (InterfaceC1644100smD) C17W8.LIZJ(context, InterfaceC1644100smD.class, "paidLiveService"));
            case 6:
                return new C17XF();
            case 7:
                return new EntranceMVIFacade((EntranceScope) C17W8.LIZJ(context, EntranceScope.class, "scope"));
            case 8:
                return new DoubleEntranceMVIViewModel((LeftLiveFansClubMVIViewModel) C17W8.LIZJ(context, LeftLiveFansClubMVIViewModel.class, "leftLiveFansClubVM"), (LeftEcomFansClubMVIViewModel) C17W8.LIZJ(context, LeftEcomFansClubMVIViewModel.class, "leftEcomFansClubVM"), (RightVipMVIViewModel) C17W8.LIZJ(context, RightVipMVIViewModel.class, "rightVipVM"), (RightCommonVipViewModel) C17W8.LIZJ(context, RightCommonVipViewModel.class, "commonRightVipVM"));
            case 9:
                return new C21084517We((FollowMVIViewModel) C17W8.LIZJ(context, FollowMVIViewModel.class, "followVM"), (SingleEntranceMVIViewModel) C17W8.LIZJ(context, SingleEntranceMVIViewModel.class, "singleEntranceVM"), (DoubleEntranceMVIViewModel) C17W8.LIZJ(context, DoubleEntranceMVIViewModel.class, "doubleEntranceVM"), (TipMVIViewModel) C17W8.LIZJ(context, TipMVIViewModel.class, "tipVM"));
            case 10:
                Object objLIZJ = C17W8.LIZJ(context, EntranceScope.class, "inst");
                return new FollowMVIViewModel(((RevenueInstanceScope) objLIZJ).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 11:
                return new LeftEcomFansClubMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case 12:
                return new LeftLiveFansClubMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case 13:
                return new RightCommonVipViewModel();
            case 14:
                return new RightVipMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case 15:
                return new SingleCommonVipViewModel();
            case 16:
                return new SingleEcomFansClubMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new SingleEntranceMVIViewModel((SingleLiveFansClubMVIViewModel) C17W8.LIZJ(context, SingleLiveFansClubMVIViewModel.class, "liveFansClubVM"), (SingleEcomFansClubMVIViewModel) C17W8.LIZJ(context, SingleEcomFansClubMVIViewModel.class, "ecomFansClubVM"), (SingleVipMVIViewModel) C17W8.LIZJ(context, SingleVipMVIViewModel.class, "vipVM"), (SingleCommonVipViewModel) C17W8.LIZJ(context, SingleCommonVipViewModel.class, "commonVipVM"));
            case 18:
                return new SingleLiveFansClubMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case 19:
                return new SingleVipMVIViewModel(((RevenueInstanceScope) C17W8.LIZJ(context, EntranceScope.class, "inst")).getRevenueInstance());
            case 20:
                return new TipMVIViewModel();
            case 21:
                return new ProfitRTCService();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new AioLivePetServiceImpl((C21061217Nf) C17W8.LIZJ(context, C21061217Nf.class, "layoutManager"), (LivePetMessageDispatcher) C17W8.LIZJ(context, LivePetMessageDispatcher.class, "messageDispatcher"), ((LivePetContainerScope) C17W8.LIZJ(context, LivePetContainerScope.class, "widget")).getWidget());
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new LivePetInstanceLoader((LivePetMessageDispatcher) C17W8.LIZJ(context, LivePetMessageDispatcher.class, "messageDispatcher"), ((LivePetContainerScope) C17W8.LIZJ(context, LivePetContainerScope.class, "widget")).getWidget());
            case 24:
                return new C21061217Nf(((LivePetContainerScope) C17W8.LIZJ(context, LivePetContainerScope.class, "dataCenter")).getDataCenter());
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new LivePetMessageDispatcher((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case 26:
                LotteryScope lotteryScope = (LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "ctx");
                return new C17QX((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "myScope"), lotteryScope.getLotteryContext(), (LotteryPluginStore) C17W8.LIZJ(context, LotteryPluginStore.class, "pluginStore"), lotteryScope.getRevenueInstance());
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new LotteryIconModel((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryScope"), ((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryContext")).getLotteryContext(), (LotteryViewModel) C17W8.LIZJ(context, LotteryViewModel.class, "lotteryViewModel"), (InterfaceC1628150sMU) C17W8.LIZJ(context, InterfaceC1628150sMU.class, "stiService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 28:
                return new LotteryPluginStore(((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "context")).getLotteryContext(), (LotteryRepository) C17W8.LIZJ(context, LotteryRepository.class, "lotteryRepository"));
            case 29:
                return new LotteryRepository(((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryContext")).getLotteryContext(), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1628320sMl) C17W8.LIZJ(context, InterfaceC1628320sMl.class, "wrdsService"));
            case 30:
                return new C21071817Rh(((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryContext")).getLotteryContext(), (LotteryPluginStore) C17W8.LIZJ(context, LotteryPluginStore.class, "lotteryPluginStore"), (LotteryRepository) C17W8.LIZJ(context, LotteryRepository.class, "lotteryRepository"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 31:
                return new C21060417Mx(((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryContext")).getLotteryContext(), (InterfaceC1640520sgR) C17W8.LIZJ(context, InterfaceC1640520sgR.class, "toolbarManagerProvider"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 32:
                return new LotteryViewModel(((LotteryScope) C17W8.LIZJ(context, LotteryScope.class, "lotteryContext")).getLotteryContext(), (LotteryRepository) C17W8.LIZJ(context, LotteryRepository.class, "lotteryRepository"));
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new LuckyBoxClientService();
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new RedPacketHybridService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (RedPacketViewModel) C17W8.LIZJ(context, RedPacketViewModel.class, "redPacketViewModel"), (RedPacketRepository) C17W8.LIZJ(context, RedPacketRepository.class, "redPacketRepository"));
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new RedPacketIconModelLoadService((RedPacketScope) C17W8.LIZJ(context, RedPacketScope.class, "redPacketScope"), (RedPacketViewModel) C17W8.LIZJ(context, RedPacketViewModel.class, "viewModel"), (C17QR) C17W8.LIZJ(context, C17QR.class, "redPacketDressService"), (InterfaceC1628150sMU) C17W8.LIZJ(context, InterfaceC1628150sMU.class, "stiService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (RedPacketHybridService) C17W8.LIZJ(context, RedPacketHybridService.class, "redPackerHybridService"), (RedPacketRepository) C17W8.LIZJ(context, RedPacketRepository.class, "redPacketRepository"), (InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"), (LuckyBoxClientService) C17W8.LIZJ(context, LuckyBoxClientService.class, "clientService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"));
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new RedPacketRepository((RedPacketScope) C17W8.LIZJ(context, RedPacketScope.class, "redPacketScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new RedPacketViewModel((RedPacketRepository) C17W8.LIZJ(context, RedPacketRepository.class, "repository"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C17QR();
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new ScoreboardApiClient((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC21088717Xu) C17W8.LIZJ(context, InterfaceC21088717Xu.class, "gameService"));
            case 40:
                return new ScoreboardBannerController((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"), (IRevFloatingBannerManager) C17W8.LIZJ(context, IRevFloatingBannerManager.class, "floatingBannerManager"), (InterfaceC21088717Xu) C17W8.LIZJ(context, InterfaceC21088717Xu.class, "gameService"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new ScoreboardEventTracker((ILinkService) C17W8.LIZJ(context, ILinkService.class, "linkService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC21088917Xw) C17W8.LIZJ(context, InterfaceC21088917Xw.class, "matchManager"), (InterfaceC21088717Xu) C17W8.LIZJ(context, InterfaceC21088717Xu.class, "gameService"), (C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"));
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new ScoreboardExternalServiceFacade.ScoreboardExternalServiceImpl((ScoreboardExternalServiceFacade) C17W8.LIZJ(context, ScoreboardExternalServiceFacade.class, "facade"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC21088917Xw) C17W8.LIZJ(context, InterfaceC21088917Xw.class, "matchManager"), (InterfaceC21088117Xo) C17W8.LIZJ(context, InterfaceC21088117Xo.class, "bannerController"), (ScoreboardApiClient) C17W8.LIZJ(context, ScoreboardApiClient.class, "apiClient"), (C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"));
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new ScoreboardImClient((C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new ScoreboardInvitationHandler((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"), (InterfaceC21088717Xu) C17W8.LIZJ(context, InterfaceC21088717Xu.class, "gameService"), (ScoreboardApiClient) C17W8.LIZJ(context, ScoreboardApiClient.class, "apiClient"), (ScoreboardEventTracker) C17W8.LIZJ(context, ScoreboardEventTracker.class, "eventTracker"));
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new ScoreboardMatchManager((C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"), (ScoreboardApiClient) C17W8.LIZJ(context, ScoreboardApiClient.class, "apiClient"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C17QY((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new ScoreboardSeiClient((C17Y0) C17W8.LIZJ(context, C17Y0.class, "repository"), (InterfaceC21066517Pg) C17W8.LIZJ(context, InterfaceC21066517Pg.class, "seiService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 48:
                return new C17QJ();
            case 49:
                return new C21230417vv((TaskCenterScope) C17W8.LIZJ(context, TaskCenterScope.class, "myScope"), ((RevenueInstanceScope) C17W8.LIZJ(context, TaskCenterScope.class, "inst")).getRevenueInstance());
            case 50:
                return new TaskApiPreloadService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 51:
                return new VipContextService(((RevenueInstanceScope) C17W8.LIZJ(context, VipScope.class, "inst")).getRevenueInstance(), (VipScope) C17W8.LIZJ(context, VipScope.class, "myScope"), (VipRepository) C17W8.LIZJ(context, VipRepository.class, "repository"), (C1635640sYZ) C17W8.LIZJ(context, C1635640sYZ.class, "dataService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 52:
                return new C1635640sYZ((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (VipRepository) C17W8.LIZJ(context, VipRepository.class, "repository"));
            case 53:
                final InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService");
                return new C07VH(interfaceC1642330sjM2) { // from class: X.0sZd
                    public final InterfaceC1642330sjM a;

                    @Override // X.C07VH
                    public final void onStart() {
                        FragmentActivity fragmentActivityLIZIZ;
                        Window window;
                        IRoom iRoomK6 = this.a.k6();
                        if (((Boolean) C0Q68.LIZIZ.getValue(null, C0Q68.LIZ[0])).booleanValue() && iRoomK6.getRoomVisibilityRange() == 5 && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a.getContext())) != null && (window = fragmentActivityLIZIZ.getWindow()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
                        }
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        FragmentActivity fragmentActivityLIZIZ;
                        Window window;
                        if (this.a.k6().getRoomVisibilityRange() == 5 && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a.getContext())) != null && (window = fragmentActivityLIZIZ.getWindow()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1642330sjM2, "roomDataService");
                        this.a = interfaceC1642330sjM2;
                    }
                };
            case 54:
                return new VipRepository(((RevenueInstanceScope) C17W8.LIZJ(context, VipScope.class, "inst")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"), (InterfaceC1635660sYb) C17W8.LIZJ(context, InterfaceC1635660sYb.class, "hostTeamManager"), (InterfaceC1644100smD) C17W8.LIZJ(context, InterfaceC1644100smD.class, "paidLiveService"));
            case 55:
                return new C21060717Na((C17QT) C17W8.LIZJ(context, C17QT.class, "voteRepository"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C17NW) C17W8.LIZJ(context, C17NW.class, "ktvRoomService"));
            case 56:
                return new C21060917Nc((VoteScope) C17W8.LIZJ(context, VoteScope.class, "scope"), ((RevenueInstanceScope) C17W8.LIZJ(context, VoteScope.class, "inst")).getRevenueInstance(), (C17QT) C17W8.LIZJ(context, C17QT.class, "voteRepository"), (C21060717Na) C17W8.LIZJ(context, C21060717Na.class, "etHelper"));
            case 57:
                return new C17QT();
            case 58:
                return new VoteService((VoteMessageClient) C17W8.LIZJ(context, VoteMessageClient.class, "messageClient"), (C1636860saX) C17W8.LIZJ(context, C1636860saX.class, "apiClient"), (C17QT) C17W8.LIZJ(context, C17QT.class, "repo"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C939170aRE) C17W8.LIZJ(context, C939170aRE.class, "backendHandler"));
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return new VoteToolbarBehavior((C1636860saX) C17W8.LIZJ(context, C1636860saX.class, "apiClient"), (C17QT) C17W8.LIZJ(context, C17QT.class, "repo"), (C17NY) C17W8.LIZJ(context, C17NY.class, "panelHandler"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C17NW) C17W8.LIZJ(context, C17NW.class, "ktvRoomService"));
            case 60:
                return new C1636860saX((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 61:
                return new VoteMessageClient((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case BaseNotice.CREATOR /* 62 */:
                return new VoteIconModel((VoteViewModel) C17W8.LIZJ(context, VoteViewModel.class, "viewModel"), (C17NY) C17W8.LIZJ(context, C17NY.class, "panelHandler"), (InterfaceC1628150sMU) C17W8.LIZJ(context, InterfaceC1628150sMU.class, "stiService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C21060717Na) C17W8.LIZJ(context, C21060717Na.class, "etHelper"));
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return new C17NY((C17QT) C17W8.LIZJ(context, C17QT.class, "voteRepository"), (VoteMessageClient) C17W8.LIZJ(context, VoteMessageClient.class, "voteMessageClient"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C17NW) C17W8.LIZJ(context, C17NW.class, "ktvRoomService"), (C21060717Na) C17W8.LIZJ(context, C21060717Na.class, "etHelper"));
            case 64:
                return new VoteViewModel((C17QT) C17W8.LIZJ(context, C17QT.class, "repo"), (C21060717Na) C17W8.LIZJ(context, C21060717Na.class, "etHelper"));
            case 65:
                return new C939200aRH();
            case 66:
                return new C07VH() { // from class: X.17QS
                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [X.17oU] */
                    @Override // X.C07VH
                    public final void onStart() {
                        ((InterfaceC21068717Qc) C658270Pl8.LIZ(InterfaceC21068717Qc.class)).EP(new Behavior() { // from class: X.17oU
                            @Override // com.lynx.tasm.behavior.Behavior
                            public final LynxUI<?> createUI(LynxContext context2) {
                                Intrinsics.checkNotNullParameter(context2, "context");
                                return new LynxGoldBoxHybridView(context2);
                            }
                        });
                    }
                };
            case 67:
                return new C1486700ogL();
            case 68:
                return new C17R0();
            case 69:
                return new C17QQ((C17O1) C17W8.LIZJ(context, C17O1.class, "roomService"));
            case 70:
                return new C17QZ();
            case 71:
                return new ProfitFormatService();
            case 72:
                return new C929970aCO();
            case 73:
                return new ProfitCheckServiceImpl((C17O1) C17W8.LIZJ(context, C17O1.class, "roomService"), (InterfaceC1486810ogW) C17W8.LIZJ(context, InterfaceC1486810ogW.class, "userService"));
            case 74:
                return new C1418230mtu((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"));
            case 75:
                return new C1418260mtx((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"));
            case 76:
                return new C21070917Qy();
            case 77:
                return new ScoreboardExternalServiceFacade();
            case 78:
                return new C939170aRE();
            case 79:
                return new InterfaceC1115340f1N() { // from class: X.0ft1
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.InterfaceC1115340f1N
                    public final VipEmojiTemplatePanel c80(String requestPage, String authorId, boolean z) {
                        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
                        Intrinsics.checkNotNullParameter(authorId, "authorId");
                        VipEmojiTemplatePanel.Companion.getClass();
                        return C1148570fsy.LIZ(requestPage, authorId, z);
                    }
                };
            case 80:
                return new C17R4(((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance(), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1650790sx0) C17W8.LIZJ(context, InterfaceC1650790sx0.class, "giftDynamicPanelLynxBehaviorService"));
            case 81:
                return new C17NA((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"));
            case 82:
                return new EntranceDataSource(((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            case 83:
                return new C17MK((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"));
            case 84:
                return new LivePetService((InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope"), ((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "revenueInstance")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 85:
                return new LotteryLoaderService((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instanceScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"));
            case 86:
                return new C1644690snA(((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 87:
                return new PlayerService(((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"));
            case 88:
                return new ProfitReportMessageService((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case 89:
                return new C17NT((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"), (InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"), (InterfaceC1628150sMU) C17W8.LIZJ(context, InterfaceC1628150sMU.class, "stiService"));
            case 90:
                return new C17I4((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"), (ScoreboardExternalServiceFacade) C17W8.LIZJ(context, ScoreboardExternalServiceFacade.class, "facade"));
            case 91:
                return new C17MM((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"));
            case 92:
                return new C17HA((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"));
            case 93:
                return new C17NU((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "scope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 94:
                return new C17MO((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instanceScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 95:
                return new C21069117Qg((RankScope) C17W8.LIZJ(context, RankScope.class, "myScope"), ((RevenueInstanceScope) C17W8.LIZJ(context, RankScope.class, "inst")).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return new RankListAwardService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
