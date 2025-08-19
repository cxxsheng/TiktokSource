package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C02GX;
import X.C07VH;
import X.C1020003s3;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1641400shr;
import X.C1641790siU;
import X.C1641900sif;
import X.C1641980sin;
import X.C1642720sjz;
import X.C1643690slY;
import X.C1643700slZ;
import X.C1643710sla;
import X.C1643770slg;
import X.C1643860slp;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1645770sou;
import X.C1646400spv;
import X.C1646420spx;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1646760sqV;
import X.C1646970sqq;
import X.C1647180srB;
import X.C1647370srU;
import X.C1647460srd;
import X.C1647600srr;
import X.C1648170ssm;
import X.C1648290ssy;
import X.C1649020su9;
import X.C1649250suW;
import X.C1649330sue;
import X.C1649600sv5;
import X.C1649690svE;
import X.C1649700svF;
import X.C1649980svh;
import X.C1650010svk;
import X.C1650130svw;
import X.C1650180sw1;
import X.C1650320swF;
import X.C1650530swa;
import X.C1650630swk;
import X.C1650730swu;
import X.C1650780swz;
import X.C1651830syg;
import X.C1651840syh;
import X.C1651850syi;
import X.C1651860syj;
import X.C1651910syo;
import X.C1651930syq;
import X.C1651950sys;
import X.C1651970syu;
import X.C1652130szA;
import X.C1652140szB;
import X.C1652180szF;
import X.C1652290szQ;
import X.C1652300szR;
import X.C1652330szU;
import X.C1652520szn;
import X.C1652550szq;
import X.C2044907sy;
import X.C21102517bI;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21117817dl;
import X.C21120317eA;
import X.C21201417rF;
import X.C21223317um;
import X.C658270Pl8;
import X.C774580UJx;
import X.C781420UeH;
import X.C960600azn;
import X.InterfaceC1162204Zt;
import X.InterfaceC1413680mmZ;
import X.InterfaceC1486810ogW;
import X.InterfaceC1639050se4;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1647930ssO;
import X.InterfaceC1650740swv;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118217dp;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import X.InterfaceC21218017tv;
import X.InterfaceC824070WEg;
import Y.AComparatorS83S0000000_32;
import android.content.Context;
import android.util.LongSparseArray;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IBaseGift;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftExposureAnimInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftPanelAssetDownloadDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftLongComboHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.GiftPanelIconSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.ImageType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CardStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ChangeTopicViewPagerPositionEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClearGiftSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CounterData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftComboState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelDataExtra;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.IncrementalUpdatePanelGiftList;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemDataType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnLocateGiftRequestReceived;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftListSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowGiftExposureAnim;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowProbCountErrorTipsEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicChangeSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdatePanelGiftList;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListFilterService;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPagingService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMostlyUsedDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.ComboStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS317S0300000_43;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftMVIVerticalListViewModel extends AbstractC21113517d4<GiftListViewState, GiftVerticalState, GiftAction> implements C07VH {
    public final PropListService A;
    public final C1651910syo B;
    public final C1645770sou C;
    public final IRoom C1;
    public long C2;
    public Long C3;
    public final GiftPanelMonitorService D;
    public final C1647600srr E;
    public final C1646400spv F;
    public final C1647370srU G;
    public final InterfaceC21218017tv G2;
    public final Map<Integer, IntRange> G3;
    public final SendGiftService H;
    public final GiftListSortDataStore H0;
    public final boolean H1;
    public int H2;
    public final Map<Integer, Map<Integer, IntRange>> H3;
    public final GiftExtraRepo I;

    /* renamed from: J, reason: collision with root package name */
    public final GiftConfirmService f6502J;
    public final C1650530swa K;
    public final C1641400shr L;
    public final GiftScrollDataStore L0;
    public boolean L1;
    public final C1650010svk M;
    public final GiftListPanelRepository N;

    /* renamed from: O, reason: collision with root package name */
    public final InterfaceC1643320skx f6503O;
    public final GiftPanelViewPreloadService P;
    public final GiftPanelAssetDownloadDataStore P0;
    public final GiftLongComboHelper P1;
    public int P2;
    public RefreshGiftListSource P3;
    public final GiftDialogStateDataStore Q;
    public final C1650130svw R;
    public final GiftListFilterService S;
    public final GiftCardDataStore T;
    public final C1651840syh T1;
    public final CompositeDisposable T2;
    public final GiftMVICarnivalDataStore U;
    public final GiftListPagingService V;
    public final C1649250suW V0;
    public C1652290szQ V1;
    public final Set<Long> V2;
    public GiftTopViewState.Mode V3;
    public final GiftGroupCardDataStore W;

    /* renamed from: X, reason: collision with root package name */
    public final GiftDataStorageService f6504X;

    /* renamed from: Y, reason: collision with root package name */
    public final GiftTopicDataStore f6505Y;
    public final C1643860slp Z;
    public final InterfaceC1647930ssO b1;
    public C1652520szn b2;
    public C960600azn b4;
    public final GiftSearchDataStore g1;
    public final List<IProp> g2;
    public final Set<BaseMVIDataStore<?>> k4;
    public long o3;
    public final GiftMostlyUsedDataStore p1;
    public final Map<Integer, Integer> p2;
    public final LocateGiftInfo u;
    public final C1647180srB u1;
    public final C1651850syi u2;
    public final C1649020su9 v;
    public final GiftTabDataStore v1;
    public final Map<Integer, IntRange> v2;
    public final InterfaceC1642330sjM w;
    public final DataCenter x;
    public final C1650180sw1 x1;
    public final Map<Integer, IntRange> x2;
    public final C1647460srd y;
    public final String y1;
    public boolean y2;
    public final C1643770slg z;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.k4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06d4 A[PHI: r0
      0x06d4: PHI (r0v161 java.lang.String) = (r0v160 java.lang.String), (r0v163 java.lang.String) binds: [B:274:0x06cc, B:270:0x06b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x08d8  */
    /* JADX WARN: Type inference failed for: r0v128, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r0v131, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r0v149, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r0v180, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r0v230, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r0v296, types: [T, X.0sow] */
    /* JADX WARN: Type inference failed for: r1v65, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r36v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v23, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r5v33, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r5v39, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r5v54, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r5v63, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /* JADX WARN: Type inference failed for: r5v69, types: [T, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.CardType] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJLL(final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel r47, X.C1651970syu r48, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r49, final int r50, java.util.Set r51, kotlin.ranges.IntRange r52, int r53, int r54, boolean r55, int r56) {
        /*
            Method dump skipped, instructions count: 2632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJLL(com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel, X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, java.util.Set, kotlin.ranges.IntRange, int, int, boolean, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0477, code lost:
    
        r1 = ((java.lang.Number) X.AbstractC1652570szs.LIZIZ(r0.getVisualStatus())).intValue();
        r14 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0490, code lost:
    
        if ((r1 & r14.getDISABLE()) == r14.getDISABLE()) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0492, code lost:
    
        r34 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04a8, code lost:
    
        if (r45.C2 != r34.getId()) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04ac, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04b0, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x04ba, code lost:
    
        if ((r34.getReqExtraType() & 2) != 2) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x04c0, code lost:
    
        if (r45.C2 != (-1)) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x04c2, code lost:
    
        r0 = r45.C3;
        r16 = r34.getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04c8, code lost:
    
        if (r0 == null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04d0, code lost:
    
        if (r0.longValue() != r16) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04d2, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("intercept syncGiftExtra since gift ");
        r1.append(r45.C3);
        r1.append(" already pre-requested");
        X.C21223317um.LJ("GiftMVIVerticalListViewModel", com.bytedance.memoryx.StringBuilderCache.release(r1), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04ee, code lost:
    
        r45.b1.LIZ();
        r14 = r45.I;
        r12 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(java.lang.Long.valueOf(r34.getId()));
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("setSelected_");
        r1.append(r52);
        r14.LJJ(r12, com.bytedance.memoryx.StringBuilderCache.release(r1), null, kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(139));
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x051e, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0527, code lost:
    
        X.C1651970syu.LJIIIZ(r0.getItemStatus(), com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus.SELECTED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x052e, code lost:
    
        X.C1651970syu.LJIIIZ(r0.getSelectedStatus(), r50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0531, code lost:
    
        r45.Q.LJIJJ(com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus.SELECT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x054a, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus() == 0) goto L562;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x054c, code lost:
    
        r12 = r45.C;
        r0 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getId();
        r14 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus();
        r12.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x057a, code lost:
    
        r12.LJJLI("livesdk_distinct_mystery_gift_click", X.C1645770sou.LJIJJ(r14, r0), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0580, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0583, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0588, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.CLICK) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x058c, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0592, code lost:
    
        if (r50 != com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0595, code lost:
    
        r41 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0598, code lost:
    
        r41 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x059c, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect(r48, r49, r51, r53, r41, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x05ad, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x05b0, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x05b5, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollEffect(r48, r49, r51, r53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x05bb, code lost:
    
        r12 = new java.util.LinkedHashMap();
        r15 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x05d2, code lost:
    
        if (r15.getBizType() == 0) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x05d4, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x05d6, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x05e5, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LJFF() == false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05e7, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05e8, code lost:
    
        r12.put("gift_id", java.lang.String.valueOf(r15.getId()));
        r12.put("gift_name", r15.getName());
        r12.put("gift_price", java.lang.String.valueOf(r15.getDiamondCount()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x060b, code lost:
    
        if (r14 != false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x060d, code lost:
    
        r26 = "0";
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x060f, code lost:
    
        r12.put("is_normal_gift", r26);
        r12.put("diamond_count", java.lang.String.valueOf(((com.bytedance.android.live.recharge.IRechargeService) com.bytedance.android.live.utility.ServiceManager.LJIIJ(com.bytedance.android.live.recharge.IRechargeService.class)).rechargeCenter().getAvailableDiamonds()));
        ((X.C17AI) X.C1486800ogV.LIZ(X.C17AI.class)).sendEventToAllJsBridges("giftPanelSelectEvent", r12);
        r0 = X.C1644670sn8.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0640, code lost:
    
        if (r0 == null) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0642, code lost:
    
        r1 = r0.dl1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0646, code lost:
    
        if (r1 == null) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0648, code lost:
    
        r1.setValue(java.lang.Integer.valueOf(r49));
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0650, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0652, code lost:
    
        r45.b4 = new X.C960600azn(r34.getId(), r21, r52);
        r45.C2 = r34.getId();
        r45.Q.LJIILLIIL(r34, r49, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0670, code lost:
    
        r45.L0.LJIIJJI(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0674, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0676, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0678, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x067a, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x067c, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x067e, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0680, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x06a7, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r9).LIZJ()).LJ(r49);
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0799, code lost:
    
        r1 = ((java.lang.Number) X.AbstractC1652570szs.LIZIZ(r0.getVisualStatus())).intValue();
        r14 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x07b2, code lost:
    
        if ((r1 & r14.getDISABLE()) == r14.getDISABLE()) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x07b4, code lost:
    
        r34 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x07ca, code lost:
    
        if (r45.C2 != r34.getId()) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x07ce, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x07d2, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x07dc, code lost:
    
        if ((r34.getReqExtraType() & 2) != 2) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x07e2, code lost:
    
        if (r45.C2 != (-1)) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x07e4, code lost:
    
        r0 = r45.C3;
        r16 = r34.getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x07ea, code lost:
    
        if (r0 == null) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x07f2, code lost:
    
        if (r0.longValue() != r16) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x07f4, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("intercept syncGiftExtra since gift ");
        r1.append(r45.C3);
        r1.append(" already pre-requested");
        X.C21223317um.LJ("GiftMVIVerticalListViewModel", com.bytedance.memoryx.StringBuilderCache.release(r1), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0810, code lost:
    
        r45.b1.LIZ();
        r12 = r45.I;
        r1 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(java.lang.Long.valueOf(r34.getId()));
        r15 = com.bytedance.memoryx.StringBuilderCache.get();
        r15.append("setSelected_");
        r15.append(r52);
        r12.LJJ(r1, com.bytedance.memoryx.StringBuilderCache.release(r15), null, kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(139));
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x083f, code lost:
    
        X.C1651970syu.LJIIIZ(r0.getItemStatus(), com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus.SELECTED);
        X.C1651970syu.LJIIIZ(r0.getSelectedStatus(), r50);
        r45.Q.LJIJJ(com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus.SELECT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0868, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus() == 0) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x086a, code lost:
    
        r12 = r45.C;
        r0 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getId();
        r14 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0890, code lost:
    
        r12.getClass();
        r12.LJJLI("livesdk_distinct_mystery_gift_click", X.C1645770sou.LJIJJ(r14, r0), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x089e, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x08a6, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.CLICK) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x08aa, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x08b0, code lost:
    
        if (r50 != com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x08b3, code lost:
    
        r41 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x08b6, code lost:
    
        r41 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x08ba, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect(r48, r49, r51, r53, r41, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x08cb, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollEffect(r48, r49, r51, r53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x08d3, code lost:
    
        r12 = new java.util.LinkedHashMap();
        r15 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x08ea, code lost:
    
        if (r15.getBizType() == 0) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x08ec, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x08ee, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x08fd, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LJFF() == false) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x08ff, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0900, code lost:
    
        r12.put("gift_id", java.lang.String.valueOf(r15.getId()));
        r12.put("gift_name", r15.getName());
        r12.put("gift_price", java.lang.String.valueOf(r15.getDiamondCount()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0923, code lost:
    
        if (r14 != false) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0925, code lost:
    
        r26 = "0";
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0927, code lost:
    
        r12.put("is_normal_gift", r26);
        r12.put("diamond_count", java.lang.String.valueOf(((com.bytedance.android.live.recharge.IRechargeService) com.bytedance.android.live.utility.ServiceManager.LJIIJ(com.bytedance.android.live.recharge.IRechargeService.class)).rechargeCenter().getAvailableDiamonds()));
        ((X.C17AI) X.C1486800ogV.LIZ(X.C17AI.class)).sendEventToAllJsBridges("giftPanelSelectEvent", r12);
        r0 = X.C1644670sn8.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0958, code lost:
    
        if (r0 == null) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x095a, code lost:
    
        r1 = r0.dl1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x095e, code lost:
    
        if (r1 == null) goto L337;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0960, code lost:
    
        r1.setValue(java.lang.Integer.valueOf(r49));
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0967, code lost:
    
        r45.b4 = new X.C960600azn(r34.getId(), r21, r52);
        r45.C2 = r34.getId();
        r45.Q.LJIILLIIL(r34, r49, false);
        r45.L0.LJIIJJI(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0989, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x098b, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0a6c, code lost:
    
        r1 = ((java.lang.Number) X.AbstractC1652570szs.LIZIZ(r0.getVisualStatus())).intValue();
        r10 = com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.VisualStatus.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0a85, code lost:
    
        if ((r1 & r10.getDISABLE()) == r10.getDISABLE()) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0a87, code lost:
    
        r14 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0a9d, code lost:
    
        if (r45.C2 != r14.getId()) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0aa1, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0aa5, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0aaf, code lost:
    
        if ((r14.getReqExtraType() & 2) != 2) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0ab5, code lost:
    
        if (r45.C2 != (-1)) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0ab7, code lost:
    
        r0 = r45.C3;
        r17 = r14.getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0abd, code lost:
    
        if (r0 == null) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x0ac5, code lost:
    
        if (r0.longValue() != r17) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0ac7, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("intercept syncGiftExtra since gift ");
        r1.append(r45.C3);
        r1.append(" already pre-requested");
        X.C21223317um.LJ("GiftMVIVerticalListViewModel", com.bytedance.memoryx.StringBuilderCache.release(r1), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0ae3, code lost:
    
        r45.b1.LIZ();
        r10 = r45.I;
        r1 = kotlin.collections.CollectionsKt__CollectionsJVMKt.listOf(java.lang.Long.valueOf(r14.getId()));
        r15 = com.bytedance.memoryx.StringBuilderCache.get();
        r15.append("setSelected_");
        r15.append(r52);
        r10.LJJ(r1, com.bytedance.memoryx.StringBuilderCache.release(r15), null, kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(139));
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0b18, code lost:
    
        X.C1651970syu.LJIIIZ(r0.getItemStatus(), com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemStatus.SELECTED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0b1f, code lost:
    
        X.C1651970syu.LJIIIZ(r0.getSelectedStatus(), r50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0b22, code lost:
    
        r45.Q.LJIJJ(com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus.SELECT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0b3b, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus() == 0) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0b3d, code lost:
    
        r10 = r45.C;
        r0 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getId();
        r12 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ().getMysteryShopStatus();
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0b63, code lost:
    
        r10.getClass();
        r10.LJJLI("livesdk_distinct_mystery_gift_click", X.C1645770sou.LJIJJ(r12, r0), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0b71, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0b74, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0b79, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.CLICK) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0b7d, code lost:
    
        if (r50 == com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.GROUP) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0b83, code lost:
    
        if (r50 != com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus.LOCATE) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0b86, code lost:
    
        r36 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0b89, code lost:
    
        r36 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0b8b, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0b8e, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect(r48, r49, r51, r53, r36, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0b9f, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0ba2, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0ba5, code lost:
    
        LJJIIJZLJL(new com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollEffect(r48, r49, r51, r53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0bab, code lost:
    
        r1 = new java.util.LinkedHashMap();
        r18 = ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0bc2, code lost:
    
        if (r18.getBizType() == 0) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0bc4, code lost:
    
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0bc7, code lost:
    
        r17 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0bd7, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r0.getItemData())).LJFF() == false) goto L438;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0bd9, code lost:
    
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0bdb, code lost:
    
        r1.put("gift_id", java.lang.String.valueOf(r18.getId()));
        r1.put("gift_name", r18.getName());
        r1.put("gift_price", java.lang.String.valueOf(r18.getDiamondCount()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0bfe, code lost:
    
        if (r17 != false) goto L441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0c00, code lost:
    
        r26 = "0";
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0c02, code lost:
    
        r1.put("is_normal_gift", r26);
        r1.put("diamond_count", java.lang.String.valueOf(((com.bytedance.android.live.recharge.IRechargeService) com.bytedance.android.live.utility.ServiceManager.LJIIJ(com.bytedance.android.live.recharge.IRechargeService.class)).rechargeCenter().getAvailableDiamonds()));
        ((X.C17AI) X.C1486800ogV.LIZ(X.C17AI.class)).sendEventToAllJsBridges("giftPanelSelectEvent", r1);
        r0 = X.C1644670sn8.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0c33, code lost:
    
        if (r0 == null) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0c35, code lost:
    
        r1 = r0.dl1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0c39, code lost:
    
        if (r1 == null) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0c3b, code lost:
    
        r1.setValue(java.lang.Integer.valueOf(r49));
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0c42, code lost:
    
        r45.b4 = new X.C960600azn(r14.getId(), r21, r52);
        r45.C2 = r14.getId();
        r45.Q.LJIILLIIL(r14, r49, r10);
        r45.L0.LJIIJJI(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0c61, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0c63, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0c65, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0c67, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0c69, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0c8e, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r9).LIZJ()).LJ(r49);
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0327 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06a7 A[Catch: all -> 0x06b3, TryCatch #8 {all -> 0x06b3, blocks: (B:232:0x0682, B:234:0x068c, B:240:0x069d, B:242:0x06a7, B:243:0x06b2), top: B:510:0x0406 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x06dd A[Catch: all -> 0x06e9, TryCatch #26 {all -> 0x06e9, blocks: (B:252:0x06d1, B:254:0x06dd, B:255:0x06e8, B:248:0x06b7, B:250:0x06c3), top: B:541:0x03d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x09b2 A[Catch: all -> 0x09be, TryCatch #11 {all -> 0x09be, blocks: (B:342:0x098d, B:344:0x0997, B:350:0x09a8, B:352:0x09b2, B:353:0x09bd), top: B:513:0x072b }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x09e8 A[Catch: all -> 0x0c9a, TryCatch #55 {all -> 0x0c9a, blocks: (B:362:0x09dc, B:364:0x09e8, B:365:0x09f3, B:358:0x09c2, B:360:0x09ce, B:370:0x0a01, B:457:0x0c6b, B:459:0x0c75, B:463:0x0c84, B:465:0x0c8e, B:466:0x0c99), top: B:597:0x06ec }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0c8e A[Catch: all -> 0x0c9a, TryCatch #55 {all -> 0x0c9a, blocks: (B:362:0x09dc, B:364:0x09e8, B:365:0x09f3, B:358:0x09c2, B:360:0x09ce, B:370:0x0a01, B:457:0x0c6b, B:459:0x0c75, B:463:0x0c84, B:465:0x0c8e, B:466:0x0c99), top: B:597:0x06ec }] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0cc3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r46, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r47, int r48, int r49, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus r50, int r51, java.lang.String r52, int r53, boolean r54) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJLIIIL(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, int, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus, int, java.lang.String, int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0b0c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0b08 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0189  */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v54, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r71v0, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r72, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r73, X.C1643700slZ r74, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r75, boolean r76, boolean r77) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJLIIJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, X.0slZ, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:337:0x0ab0, code lost:
    
        r12 = r10.getTopicPagerListData();
        r2 = (X.C21117817dl) r12;
        r21 = ((X.C21117817dl) r12).LIZJ().iterator();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0ac9, code lost:
    
        if (r21.hasNext() == false) goto L960;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0acb, code lost:
    
        r10 = r21.next();
        r20 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0ad1, code lost:
    
        if (r11 >= 0) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0ad3, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0ad6, code lost:
    
        r10 = (com.bytedance.android.anya.MVIState) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0ad8, code lost:
    
        new X.C1651970syu(0).LJIIIIZZ(r10);
        r9 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData) r10).getItemDataList();
        r2 = (X.C21117817dl) r9;
        r19 = ((X.C21117817dl) r9).LIZJ().iterator();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0afd, code lost:
    
        if (r19.hasNext() == false) goto L963;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0aff, code lost:
    
        r8 = r19.next();
        r18 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0b05, code lost:
    
        if (r2 >= 0) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0b07, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0b0a, code lost:
    
        r8 = (com.bytedance.android.anya.MVIState) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0b23, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r8).getItemData())).LIZJ().getId() != r24) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0b26, code lost:
    
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0b31, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) == false) goto L962;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0b33, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0b3f, code lost:
    
        r11 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0b4a, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L958;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0b4c, code lost:
    
        ((X.C21120317eA) r15.LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0b5a, code lost:
    
        new X.C1651970syu(0).LJIIIIZZ(r8);
        r5 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0b6e, code lost:
    
        if ((!r8.modifiedProperties.isEmpty()) == false) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0b70, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r4).LIZJ()).LJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0b7c, code lost:
    
        new X.C1651970syu(0).LJIIIIZZ(r8);
        r4 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0bba, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0bbc, code lost:
    
        ((X.C21120317eA) r15.LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0bc5, code lost:
    
        r7 = r14;
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0bdc, code lost:
    
        r7 = r14;
        r4 = -1;
        r5 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:759:0x1832, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:761:0x183b, code lost:
    
        if ((!r8.modifiedProperties.isEmpty()) != false) goto L762;
     */
    /* JADX WARN: Code restructure failed: missing block: B:762:0x183d, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r4).LIZJ()).LJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:763:0x1848, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:764:0x1849, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:766:0x1852, code lost:
    
        if ((!r8.modifiedProperties.isEmpty()) != false) goto L767;
     */
    /* JADX WARN: Code restructure failed: missing block: B:767:0x1854, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r9).LIZJ()).LJ(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:768:0x185f, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:769:0x1860, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:771:0x1869, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) != false) goto L772;
     */
    /* JADX WARN: Code restructure failed: missing block: B:772:0x186b, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:773:0x1876, code lost:
    
        throw r1;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x08d2  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0a1a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0a33 A[PHI: r2 r5 r7 r26
      0x0a33: PHI (r2v350 int) = (r2v320 int), (r2v394 int) binds: [B:314:0x0a1a, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0a33: PHI (r5v96 int) = (r5v93 int), (r5v106 int) binds: [B:314:0x0a1a, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0a33: PHI (r7v48 int) = (r7v36 int), (r7v52 int) binds: [B:314:0x0a1a, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0a33: PHI (r26v8 int) = (r26v0 int), (r26v9 int) binds: [B:314:0x0a1a, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0bc7 A[EDGE_INSN: B:954:0x0bc7->B:377:0x0bc7 BREAK  A[LOOP:9: B:321:0x0a4b->B:361:0x0b55], PHI: r2 r5 r7 r26
      0x0bc7: PHI (r2v348 int) = (r2v351 int), (r2v384 int), (r2v394 int) binds: [B:954:0x0bc7, B:376:0x0bc5, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0bc7: PHI (r5v94 int) = (r5v96 int), (r5v98 int), (r5v106 int) binds: [B:954:0x0bc7, B:376:0x0bc5, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0bc7: PHI (r7v46 int) = (r7v48 int), (r7v49 int), (r7v52 int) binds: [B:954:0x0bc7, B:376:0x0bc5, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]
      0x0bc7: PHI (r26v6 int) = (r26v8 int), (r26v8 int), (r26v9 int) binds: [B:954:0x0bc7, B:376:0x0bc5, B:319:0x0a31] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0be1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x19eb  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x0bc7 A[EDGE_INSN: B:954:0x0bc7->B:377:0x0bc7 BREAK  A[LOOP:9: B:321:0x0a4b->B:361:0x0b55], SYNTHETIC] */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /* renamed from: LJJLIIIJLLLLLLLZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r69, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r70, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction r71) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 6645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJII(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction):void");
    }

    @Override // X.C07VH
    public final void onStop() {
        this.T2.clear();
        this.C2 = -1L;
        C1648170ssm.LIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJL() {
        /*
            r5 = this;
            X.0szQ r0 = r5.V1
            r3 = 0
            if (r0 == 0) goto L12
            com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r0 = r0.LIZ
            if (r0 == 0) goto L12
            long r1 = r0.getBuffGiftId()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L1f
        L12:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore r0 = r5.Q
            com.bytedance.android.livesdk.gift.model.IGift r0 = r0.LJIIJ()
            if (r0 == 0) goto L1e
            long r3 = r0.getId()
        L1e:
            r1 = r3
        L1f:
            X.0srd r0 = r5.y
            java.util.List<X.0stt> r0 = r0.e
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r4 = r0.iterator()
        L29:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r3 = r4.next()
            X.0stt r3 = (X.InterfaceC1648860stt) r3
            com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore r0 = r5.Q
            int r0 = r0.LJIILIIL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.LIZJ(r1, r0)
            goto L29
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJL():void");
    }

    @Override // X.C07VH
    public final void onStart() {
        this.P1.LIZ();
        this.C2 = -1L;
        ReadOnlyProperty readOnlyProperty = C1646420spx.LJJIII;
        KProperty<?>[] kPropertyArr = C1646420spx.LIZ;
        DiamondConfig diamondConfig = null;
        this.H2 = ((C1646970sqq) readOnlyProperty.getValue(null, kPropertyArr[26])).LIZ();
        this.P2 = ((C1646970sqq) readOnlyProperty.getValue(null, kPropertyArr[26])).LIZIZ();
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIILJJIL.getValue()).booleanValue()) {
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            diamondConfig = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
        }
        C1648170ssm.LIZ = diamondConfig;
        this.C3 = this.M.h.LIZJ;
    }

    public static void LJJLIIIJL(Context context) {
        ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(context, C1646450sq0.LIZLLL());
    }

    public static String LJJJI(int i) {
        if (i != 15 && i != 17) {
            return "";
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118d9f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftListViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(92);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public final int LJJJJI(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.z.d).get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int LJJJIL(int i) {
        if (C1646440spz.LJIILIIL().LJ()) {
            GiftDataStorageService giftDataStorageService = this.f6504X;
            if (giftDataStorageService == null) {
                return 0;
            }
            Integer num = (Integer) ((LinkedHashMap) giftDataStorageService.i).get(Integer.valueOf(i));
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
        Integer num2 = (Integer) ((LinkedHashMap) this.p2).get(Integer.valueOf(i));
        if (num2 == null) {
            return 0;
        }
        return num2.intValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GiftVerticalState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 354);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS916S0100000_32.invoke(c21116617dZ);
        map.put(GiftListBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 340);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS927S0100000_43.invoke(c21116617dZ2);
        map2.put(GiftListBusinessState.GiftSelected.class, c21116617dZ2.LIZ);
        ALambdaS927S0100000_43 aLambdaS927S0100000_432 = new ALambdaS927S0100000_43(this, 341);
        HashMap map3 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ3 = new C21116617dZ();
        aLambdaS927S0100000_432.invoke(c21116617dZ3);
        map3.put(GiftListBusinessState.GiftCombo.class, c21116617dZ3.LIZ);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) throws Throwable {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        GiftVerticalState giftVerticalState = new GiftVerticalState();
        ((ArrayList) this.g2).clear();
        ((ArrayList) this.g2).addAll(this.A.b);
        C1643700slZ c1643700slZWh1 = this.N.Wh1(this.V0.i);
        InterfaceC21118517ds<GiftVerticalState, GiftPanelDataExtra> panelDataExtra = giftVerticalState.getPanelDataExtra();
        GiftPanelDataExtra giftPanelDataExtra = new GiftPanelDataExtra(c1643700slZWh1.LIZJ, c1643700slZWh1.LIZIZ, c1643700slZWh1.LIZLLL, c1643700slZWh1.LJ);
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(panelDataExtra, giftPanelDataExtra);
        LJJLIIJ(c1651970syu, giftVerticalState, c1643700slZWh1, this.V0.i, true, false);
        return giftVerticalState;
    }

    public final void LJLJJI(int i, int i2) {
        if (C1646440spz.LJIILIIL().LJ()) {
            GiftDataStorageService giftDataStorageService = this.f6504X;
            if (giftDataStorageService != null) {
                giftDataStorageService.i.put(Integer.valueOf(i), Integer.valueOf(i2));
                return;
            }
            return;
        }
        this.p2.put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftVerticalState state = (GiftVerticalState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118217dp<GiftTabDataStore, C1650320swF> interfaceC21118217dpLJIIJJI = this.v1.LJIIJJI();
        GiftTabDataStore giftTabDataStore = this.v1;
        c21109317cO.LIZLLL(interfaceC21118217dpLJIIJJI, (InterfaceC21118217dp) giftTabDataStore.l.getValue(giftTabDataStore, GiftTabDataStore.p[1]), new ALambdaS642S0200000_32(this, state, 7));
        c21109317cO.LJ(this.I.LJIJ(), new ALambdaS608S0200000_32(this, state, 22));
        if (C1646760sqV.LIZLLL()) {
            c21109317cO.LJ(this.W.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 23));
        }
        if (C1646450sq0.LJII().LIZJ()) {
            c21109317cO.LJ(this.T.LJIIIZ(), new ALambdaS608S0200000_32(this, state, 24));
        }
        if (C1646450sq0.LJII().LIZLLL()) {
            InterfaceC21118217dp<GiftCardDataStore, DIYGiftCardInfo> interfaceC21118217dpLJIIJ = this.T.LJIIJ();
            GiftCardDataStore giftCardDataStore = this.T;
            c21109317cO.LIZLLL(interfaceC21118217dpLJIIJ, (InterfaceC21118217dp) giftCardDataStore.n.getValue(giftCardDataStore, GiftCardDataStore.u[4]), new ALambdaS642S0200000_32(this, state, 8));
        }
        c21109317cO.LIZLLL(this.f6505Y.LJIIZILJ(), this.f6505Y.LJIILJJIL(), new ALambdaS642S0200000_32(state, this, 9));
        c21109317cO.LJ(this.f6505Y.LJIILIIL(), new ALambdaS608S0200000_32(this, state, 25));
        c21109317cO.LJ(this.I.LJIIZILJ(), new ALambdaS608S0200000_32(this, state, 26));
        c21109317cO.LJ(this.g1.LJIIIZ(), new ALambdaS608S0200000_32(state, this, 27));
    }

    public final void LJJIL(final C1651970syu<GiftVerticalState> c1651970syu, final GiftVerticalState giftVerticalState) {
        this.U.LJIIIIZZ();
        InterfaceC21117017dd comboState = giftVerticalState.getComboState();
        new C1651970syu(0);
        GiftComboState giftComboState = (GiftComboState) ((AbstractC21117617dj) comboState).LIZJ();
        C1651970syu.LJIIIZ(giftComboState.getComboNum(), 0);
        C1651970syu.LJIIIZ(giftComboState.getComboStatus(), ComboState.IDLE);
        C1651970syu.LJIIIZ(giftComboState.getPositionX(), 0);
        C1651970syu.LJIIIZ(giftComboState.getPositionY(), 0);
        Function5<ItemListData, Integer, Integer, Integer, Integer, Unit> function5 = new Function5<ItemListData, Integer, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$clearCombo$$inlined$modifyListDataWithRule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            /* JADX WARN: Finally extract failed */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(ItemListData itemListData, Integer num, Integer num2, Integer num3, Integer num4) {
                ItemListData itemListData2 = itemListData;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                int iIntValue4 = num4.intValue();
                Intrinsics.checkNotNullParameter(itemListData2, "itemListData");
                C1651970syu c1651970syu2 = c1651970syu;
                InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
                c1651970syu2.getClass();
                if (AbstractC1652570szs.LIZ(panelList) > iIntValue) {
                    AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
                    MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
                    try {
                        new C1651970syu(0);
                        PagerListData pagerListData = (PagerListData) mVIState;
                        if (iIntValue3 != -1) {
                            if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > iIntValue3) {
                                InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                                MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(iIntValue3);
                                try {
                                    new C1651970syu(0);
                                    CounterData counterData = (CounterData) mVIState2;
                                    if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > iIntValue2) {
                                        InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                        MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            C1651970syu.LJIIIZ(((ItemListData) mVIState3).getItemStatus(), ItemStatus.SELECTED);
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                            }
                                        } catch (Throwable th) {
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                    }
                                } catch (Throwable th2) {
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                    }
                                    throw th2;
                                }
                            }
                        } else if (iIntValue4 != -1) {
                            if (AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData()) > iIntValue4) {
                                InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                                MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(iIntValue4);
                                try {
                                    new C1651970syu(0);
                                    TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                    if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > iIntValue2) {
                                        InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                        MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            C1651970syu.LJIIIZ(((ItemListData) mVIState5).getItemStatus(), ItemStatus.SELECTED);
                                            if (!mVIState5.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                            }
                                        } catch (Throwable th3) {
                                            if (!mVIState5.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                            }
                                            throw th3;
                                        }
                                    }
                                    if (!mVIState4.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                    }
                                } catch (Throwable th4) {
                                    if (!mVIState4.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                    }
                                    throw th4;
                                }
                            }
                        } else if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > iIntValue2) {
                            InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                            MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(iIntValue2);
                            try {
                                new C1651970syu(0);
                                C1651970syu.LJIIIZ(((ItemListData) mVIState6).getItemStatus(), ItemStatus.SELECTED);
                                if (!mVIState6.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                }
                            } catch (Throwable th5) {
                                if (!mVIState6.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                }
                                throw th5;
                            }
                        }
                    } finally {
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
        abstractC1652570szs.getClass();
        int i = 0;
        for (Object obj : AbstractC1652270szO.LIZJ(panelList)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PagerListData pagerListData = (PagerListData) obj;
            int i3 = 0;
            for (Object obj2 : AbstractC1652270szO.LIZJ(pagerListData.getItemDataList())) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ItemListData itemListData = (ItemListData) obj2;
                if (AbstractC1652570szs.LIZIZ(itemListData.getItemStatus()) == ItemStatus.GONE) {
                    function5.invoke(itemListData, Integer.valueOf(i), Integer.valueOf(i3), -1, -1);
                }
                i3 = i4;
            }
            int i5 = 0;
            for (Object obj3 : AbstractC1652270szO.LIZJ(pagerListData.getCounterDataList())) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i7 = 0;
                for (Object obj4 : AbstractC1652270szO.LIZJ(((CounterData) obj3).getItemDataList())) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData2 = (ItemListData) obj4;
                    if (AbstractC1652570szs.LIZIZ(itemListData2.getItemStatus()) == ItemStatus.GONE) {
                        function5.invoke(itemListData2, Integer.valueOf(i), Integer.valueOf(i7), Integer.valueOf(i5), -1);
                    }
                    i7 = i8;
                }
                i5 = i6;
            }
            int i9 = 0;
            for (Object obj5 : AbstractC1652270szO.LIZJ(pagerListData.getTopicPagerListData())) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i11 = 0;
                for (Object obj6 : AbstractC1652270szO.LIZJ(((TopicPagerListData) obj5).getItemDataList())) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData3 = (ItemListData) obj6;
                    if (AbstractC1652570szs.LIZIZ(itemListData3.getItemStatus()) == ItemStatus.GONE) {
                        function5.invoke(itemListData3, Integer.valueOf(i), Integer.valueOf(i11), -1, Integer.valueOf(i9));
                    }
                    i11 = i12;
                }
                i9 = i10;
            }
            i = i2;
        }
        this.P1.LIZ();
        C1649020su9 c1649020su9 = this.v;
        GiftTransaction giftTransaction = c1649020su9.i;
        if (giftTransaction != null) {
            giftTransaction.finish();
        }
        c1649020su9.i = null;
        this.Q.LJIJI(ComboStatus.IDLE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x029c, code lost:
    
        r13 = (com.bytedance.android.anya.MVIState) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x029e, code lost:
    
        new X.C1651970syu(0);
        r12 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CounterData) r13).getItemDataList();
        r1 = (X.C21117817dl) r12;
        r18 = ((X.C21117817dl) r12).LIZJ().iterator();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02c0, code lost:
    
        if (r18.hasNext() == false) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02c2, code lost:
    
        r10 = r18.next();
        r17 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02c8, code lost:
    
        if (r11 >= 0) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02ca, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02cd, code lost:
    
        r10 = (com.bytedance.android.anya.MVIState) r10;
        r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r10;
        r2 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02d4, code lost:
    
        if (r2 == null) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02e6, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r1.getItemData())).LIZIZ != r2.LIZIZ) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02e9, code lost:
    
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02f4, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02f6, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0302, code lost:
    
        r14 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0305, code lost:
    
        new X.C1651970syu(0);
        r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r10;
        r2 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0310, code lost:
    
        if (r2 == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0312, code lost:
    
        X.C1651970syu.LJIIIZ(r1.getItemData(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0319, code lost:
    
        r3.element = r6;
        r9.element = r11;
        r27.element = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0329, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x032b, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x033e, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0340, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x034d, code lost:
    
        r15 = r1.getTopicPagerListData();
        r1 = (X.C21117817dl) r15;
        r20 = ((X.C21117817dl) r15).LIZJ().iterator();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0366, code lost:
    
        if (r20.hasNext() == false) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0368, code lost:
    
        r13 = r20.next();
        r19 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x036e, code lost:
    
        if (r14 >= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0370, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0373, code lost:
    
        r13 = (com.bytedance.android.anya.MVIState) r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0375, code lost:
    
        new X.C1651970syu(0);
        r12 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData) r13).getItemDataList();
        r1 = (X.C21117817dl) r12;
        r18 = ((X.C21117817dl) r12).LIZJ().iterator();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0397, code lost:
    
        if (r18.hasNext() == false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0399, code lost:
    
        r10 = r18.next();
        r17 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x039f, code lost:
    
        if (r11 >= 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03a1, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03a4, code lost:
    
        r10 = (com.bytedance.android.anya.MVIState) r10;
        r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r10;
        r2 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x03ab, code lost:
    
        if (r2 == null) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03bd, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r1.getItemData())).LIZIZ != r2.LIZIZ) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03c0, code lost:
    
        r11 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03cb, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x03cd, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03d9, code lost:
    
        r14 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03dc, code lost:
    
        new X.C1651970syu(0);
        r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r10;
        r2 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03e7, code lost:
    
        if (r2 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x03e9, code lost:
    
        X.C1651970syu.LJIIIZ(r1.getItemData(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03f0, code lost:
    
        r3.element = r6;
        r9.element = r11;
        r26.element = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0400, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0402, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0415, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0417, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0422, code lost:
    
        r22 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0425, code lost:
    
        r23 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0442, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x044b, code lost:
    
        if ((!r12.modifiedProperties.isEmpty()) != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x044d, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r11).LIZJ()).LJ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0458, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0459, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0462, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) != false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0464, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x046f, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0470, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0472, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0474, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0476, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x047f, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0481, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x048c, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x048d, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0496, code lost:
    
        if ((!r10.modifiedProperties.isEmpty()) != false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0498, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r12).LIZJ()).LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04a3, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04a4, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x04a6, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04a8, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04b1, code lost:
    
        if ((!r13.modifiedProperties.isEmpty()) != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04b3, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r15).LIZJ()).LJ(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04be, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x04bf, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x04ca, code lost:
    
        if ((!r5.modifiedProperties.isEmpty()) != false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x04cc, code lost:
    
        ((X.C21120317eA) r7.LIZJ()).LJ(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x04d5, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0247, code lost:
    
        new X.C1651970syu(0);
        r1 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) r12;
        r2 = r0.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0252, code lost:
    
        if (r2 == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0254, code lost:
    
        X.C1651970syu.LJIIIZ(r1.getItemData(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x025b, code lost:
    
        r3.element = r6;
        r9.element = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0267, code lost:
    
        if ((!r12.modifiedProperties.isEmpty()) == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0269, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r11).LIZJ()).LJ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0276, code lost:
    
        r15 = r1.getCounterDataList();
        r1 = (X.C21117817dl) r15;
        r20 = ((X.C21117817dl) r15).LIZJ().iterator();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x028f, code lost:
    
        if (r20.hasNext() == false) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0291, code lost:
    
        r13 = r20.next();
        r19 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0297, code lost:
    
        if (r14 >= 0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0299, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZI(final X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r41, final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJZZI(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState):void");
    }

    public final void LJJIZ(final C1651970syu<GiftVerticalState> c1651970syu, final GiftVerticalState giftVerticalState, ClearGiftSource clearGiftSource) {
        C1651830syg.LIZJ(this.Q, this.y, clearGiftSource, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$clearSelected$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1651970syu<GiftVerticalState> c1651970syu2 = c1651970syu;
                final GiftVerticalState giftVerticalState2 = giftVerticalState;
                Function5<ItemListData, Integer, Integer, Integer, Integer, Unit> function5 = new Function5<ItemListData, Integer, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$clearSelected$1$run$$inlined$modifyListDataWithRule$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    /* JADX WARN: Finally extract failed */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(ItemListData itemListData, Integer num, Integer num2, Integer num3, Integer num4) {
                        ItemListData itemListData2 = itemListData;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        int iIntValue3 = num3.intValue();
                        int iIntValue4 = num4.intValue();
                        Intrinsics.checkNotNullParameter(itemListData2, "itemListData");
                        C1651970syu c1651970syu3 = c1651970syu2;
                        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState2.getPanelList();
                        c1651970syu3.getClass();
                        if (AbstractC1652570szs.LIZ(panelList) > iIntValue) {
                            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState2.getPanelList();
                            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
                            try {
                                new C1651970syu(0);
                                PagerListData pagerListData = (PagerListData) mVIState;
                                if (iIntValue3 != -1) {
                                    if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > iIntValue3) {
                                        InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                                        MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(iIntValue3);
                                        try {
                                            new C1651970syu(0);
                                            CounterData counterData = (CounterData) mVIState2;
                                            if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > iIntValue2) {
                                                InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                                MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                                                try {
                                                    new C1651970syu(0);
                                                    C1651970syu.LJIIIZ(((ItemListData) mVIState3).getItemStatus(), ItemStatus.IDLE);
                                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                                    }
                                                } catch (Throwable th) {
                                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                            }
                                        } catch (Throwable th2) {
                                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                            }
                                            throw th2;
                                        }
                                    }
                                } else if (iIntValue4 != -1) {
                                    if (AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData()) > iIntValue4) {
                                        InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                                        MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(iIntValue4);
                                        try {
                                            new C1651970syu(0);
                                            TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                            if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > iIntValue2) {
                                                InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                                MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(iIntValue2);
                                                try {
                                                    new C1651970syu(0);
                                                    C1651970syu.LJIIIZ(((ItemListData) mVIState5).getItemStatus(), ItemStatus.IDLE);
                                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                                    }
                                                } catch (Throwable th3) {
                                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                                    }
                                                    throw th3;
                                                }
                                            }
                                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                            }
                                        } catch (Throwable th4) {
                                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                            }
                                            throw th4;
                                        }
                                    }
                                } else if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > iIntValue2) {
                                    InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                                    MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(iIntValue2);
                                    try {
                                        new C1651970syu(0);
                                        C1651970syu.LJIIIZ(((ItemListData) mVIState6).getItemStatus(), ItemStatus.IDLE);
                                        if (!mVIState6.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                        }
                                    } catch (Throwable th5) {
                                        if (!mVIState6.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                        }
                                        throw th5;
                                    }
                                }
                            } finally {
                                if (!mVIState.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                AbstractC1652570szs abstractC1652570szs = c1651970syu2.LIZIZ;
                InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState2.getPanelList();
                abstractC1652570szs.getClass();
                int i = 0;
                for (Object obj : AbstractC1652270szO.LIZJ(panelList)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PagerListData pagerListData = (PagerListData) obj;
                    int i3 = 0;
                    for (Object obj2 : AbstractC1652270szO.LIZJ(pagerListData.getItemDataList())) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ItemListData itemListData = (ItemListData) obj2;
                        if (AbstractC1652570szs.LIZIZ(itemListData.getItemStatus()) != ItemStatus.IDLE) {
                            function5.invoke(itemListData, Integer.valueOf(i), Integer.valueOf(i3), -1, -1);
                        }
                        i3 = i4;
                    }
                    int i5 = 0;
                    for (Object obj3 : AbstractC1652270szO.LIZJ(pagerListData.getCounterDataList())) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int i7 = 0;
                        for (Object obj4 : AbstractC1652270szO.LIZJ(((CounterData) obj3).getItemDataList())) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ItemListData itemListData2 = (ItemListData) obj4;
                            if (AbstractC1652570szs.LIZIZ(itemListData2.getItemStatus()) != ItemStatus.IDLE) {
                                function5.invoke(itemListData2, Integer.valueOf(i), Integer.valueOf(i7), Integer.valueOf(i5), -1);
                            }
                            i7 = i8;
                        }
                        i5 = i6;
                    }
                    int i9 = 0;
                    for (Object obj5 : AbstractC1652270szO.LIZJ(pagerListData.getTopicPagerListData())) {
                        int i10 = i9 + 1;
                        if (i9 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int i11 = 0;
                        for (Object obj6 : AbstractC1652270szO.LIZJ(((TopicPagerListData) obj5).getItemDataList())) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ItemListData itemListData3 = (ItemListData) obj6;
                            if (AbstractC1652570szs.LIZIZ(itemListData3.getItemStatus()) != ItemStatus.IDLE) {
                                function5.invoke(itemListData3, Integer.valueOf(i), Integer.valueOf(i11), -1, Integer.valueOf(i9));
                            }
                            i11 = i12;
                        }
                        i9 = i10;
                    }
                    i = i2;
                }
                final C1651970syu<GiftVerticalState> c1651970syu3 = c1651970syu;
                final GiftVerticalState giftVerticalState3 = giftVerticalState;
                Function5<ItemListData, Integer, Integer, Integer, Integer, Unit> function52 = new Function5<ItemListData, Integer, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$clearSelected$1$run$$inlined$modifyListDataWithRule$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    /* JADX WARN: Finally extract failed */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(ItemListData itemListData4, Integer num, Integer num2, Integer num3, Integer num4) {
                        ItemListData itemListData5 = itemListData4;
                        int iIntValue = num.intValue();
                        int iIntValue2 = num2.intValue();
                        int iIntValue3 = num3.intValue();
                        int iIntValue4 = num4.intValue();
                        Intrinsics.checkNotNullParameter(itemListData5, "itemListData");
                        C1651970syu c1651970syu4 = c1651970syu3;
                        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList2 = giftVerticalState3.getPanelList();
                        c1651970syu4.getClass();
                        if (AbstractC1652570szs.LIZ(panelList2) > iIntValue) {
                            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState3.getPanelList();
                            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
                            try {
                                new C1651970syu(0);
                                PagerListData pagerListData2 = (PagerListData) mVIState;
                                if (iIntValue3 != -1) {
                                    if (AbstractC1652570szs.LIZ(pagerListData2.getCounterDataList()) > iIntValue3) {
                                        InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData2.getCounterDataList();
                                        MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(iIntValue3);
                                        try {
                                            new C1651970syu(0);
                                            CounterData counterData = (CounterData) mVIState2;
                                            if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > iIntValue2) {
                                                InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                                MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                                                try {
                                                    new C1651970syu(0);
                                                    C1651970syu.LJIIIZ(((ItemListData) mVIState3).getSelectedStatus(), SelectedStatus.IDLE);
                                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                                    }
                                                } catch (Throwable th) {
                                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                            }
                                        } catch (Throwable th2) {
                                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                            }
                                            throw th2;
                                        }
                                    }
                                } else if (iIntValue4 != -1) {
                                    if (AbstractC1652570szs.LIZ(pagerListData2.getTopicPagerListData()) > iIntValue4) {
                                        InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData2.getTopicPagerListData();
                                        MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(iIntValue4);
                                        try {
                                            new C1651970syu(0);
                                            TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                            if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > iIntValue2) {
                                                InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                                MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(iIntValue2);
                                                try {
                                                    new C1651970syu(0);
                                                    C1651970syu.LJIIIZ(((ItemListData) mVIState5).getSelectedStatus(), SelectedStatus.IDLE);
                                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                                    }
                                                } catch (Throwable th3) {
                                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                                    }
                                                    throw th3;
                                                }
                                            }
                                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                            }
                                        } catch (Throwable th4) {
                                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                            }
                                            throw th4;
                                        }
                                    }
                                } else if (AbstractC1652570szs.LIZ(pagerListData2.getItemDataList()) > iIntValue2) {
                                    InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData2.getItemDataList();
                                    MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(iIntValue2);
                                    try {
                                        new C1651970syu(0);
                                        C1651970syu.LJIIIZ(((ItemListData) mVIState6).getSelectedStatus(), SelectedStatus.IDLE);
                                        if (!mVIState6.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                        }
                                    } catch (Throwable th5) {
                                        if (!mVIState6.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                        }
                                        throw th5;
                                    }
                                }
                            } finally {
                                if (!mVIState.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                AbstractC1652570szs abstractC1652570szs2 = c1651970syu3.LIZIZ;
                InterfaceC21118117do<GiftVerticalState, PagerListData> panelList2 = giftVerticalState3.getPanelList();
                abstractC1652570szs2.getClass();
                int i13 = 0;
                for (Object obj7 : AbstractC1652270szO.LIZJ(panelList2)) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    PagerListData pagerListData2 = (PagerListData) obj7;
                    int i15 = 0;
                    for (Object obj8 : AbstractC1652270szO.LIZJ(pagerListData2.getItemDataList())) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ItemListData itemListData4 = (ItemListData) obj8;
                        if (AbstractC1652570szs.LIZIZ(itemListData4.getSelectedStatus()) != SelectedStatus.IDLE) {
                            function52.invoke(itemListData4, Integer.valueOf(i13), Integer.valueOf(i15), -1, -1);
                        }
                        i15 = i16;
                    }
                    int i17 = 0;
                    for (Object obj9 : AbstractC1652270szO.LIZJ(pagerListData2.getCounterDataList())) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int i19 = 0;
                        for (Object obj10 : AbstractC1652270szO.LIZJ(((CounterData) obj9).getItemDataList())) {
                            int i20 = i19 + 1;
                            if (i19 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ItemListData itemListData5 = (ItemListData) obj10;
                            if (AbstractC1652570szs.LIZIZ(itemListData5.getSelectedStatus()) != SelectedStatus.IDLE) {
                                function52.invoke(itemListData5, Integer.valueOf(i13), Integer.valueOf(i19), Integer.valueOf(i17), -1);
                            }
                            i19 = i20;
                        }
                        i17 = i18;
                    }
                    int i21 = 0;
                    for (Object obj11 : AbstractC1652270szO.LIZJ(pagerListData2.getTopicPagerListData())) {
                        int i22 = i21 + 1;
                        if (i21 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int i23 = 0;
                        for (Object obj12 : AbstractC1652270szO.LIZJ(((TopicPagerListData) obj11).getItemDataList())) {
                            int i24 = i23 + 1;
                            if (i23 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ItemListData itemListData6 = (ItemListData) obj12;
                            if (AbstractC1652570szs.LIZIZ(itemListData6.getSelectedStatus()) != SelectedStatus.IDLE) {
                                function52.invoke(itemListData6, Integer.valueOf(i13), Integer.valueOf(i23), -1, Integer.valueOf(i21));
                            }
                            i23 = i24;
                        }
                        i21 = i22;
                    }
                    i13 = i14;
                }
            }
        });
    }

    public final void LJJJJJ(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, LocateGiftInfo locateGiftInfo) {
        if (locateGiftInfo.getTargetPageType() != 0) {
            int iIntValue = -1;
            for (Map.Entry entry : ((LinkedHashMap) this.z.d).entrySet()) {
                if (((Number) entry.getValue()).intValue() == locateGiftInfo.getTargetPageType()) {
                    iIntValue = ((Number) entry.getKey()).intValue();
                }
            }
            if (iIntValue != -1) {
                InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
                c1651970syu.getClass();
                ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue();
                LJJLIIIIJ(c1651970syu, giftVerticalState, iIntValue, true, "click");
            }
        }
    }

    public final List LJLIL(int i, List list, boolean z) {
        List mutableList;
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (z) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(1));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSortedWith) {
                if (((C1651860syj) obj).LIZ.getType() != 3) {
                    arrayList.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS83S0000000_32(2));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listSortedWith2) {
                if (((C1651860syj) obj2).LIZ.getType() != 3) {
                    arrayList2.add(obj2);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        if (orNull != null) {
            mutableList.add(i, orNull);
        }
        return mutableList;
    }

    public static void LJLJJL(final C1651970syu c1651970syu, final GiftVerticalState giftVerticalState, final long j) {
        Function5<ItemListData, Integer, Integer, Integer, Integer, Unit> function5 = new Function5<ItemListData, Integer, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$updatePropsExpireTime$$inlined$modifyListDataWithRule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            /* JADX WARN: Finally extract failed */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(ItemListData itemListData, Integer num, Integer num2, Integer num3, Integer num4) {
                ItemListData itemListData2 = itemListData;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                int iIntValue4 = num4.intValue();
                Intrinsics.checkNotNullParameter(itemListData2, "itemListData");
                C1651970syu c1651970syu2 = c1651970syu;
                InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
                c1651970syu2.getClass();
                if (AbstractC1652570szs.LIZ(panelList) > iIntValue) {
                    AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
                    MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
                    try {
                        new C1651970syu(0);
                        PagerListData pagerListData = (PagerListData) mVIState;
                        if (iIntValue3 != -1) {
                            if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > iIntValue3) {
                                InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                                MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(iIntValue3);
                                try {
                                    new C1651970syu(0);
                                    CounterData counterData = (CounterData) mVIState2;
                                    if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > iIntValue2) {
                                        InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                        MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            ItemListData itemListData3 = (ItemListData) mVIState3;
                                            InterfaceC21118517ds<ItemListData, C1651860syj> itemData = itemListData3.getItemData();
                                            long j2 = ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData)).LIZLLL - j;
                                            if (j2 > 0) {
                                                C1651970syu.LJIIIZ(itemListData3.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData), null, j2, 0, 0, null, 67108855));
                                            } else {
                                                C1651970syu.LJIIIZ(itemListData3.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData), null, j2, 0, 0, null, 67108855));
                                                C1651970syu.LJIIIZ(itemListData3.getVisualStatus(), Integer.valueOf(VisualStatus.INSTANCE.getDISABLE()));
                                            }
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                            }
                                        } catch (Throwable th) {
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                    }
                                } catch (Throwable th2) {
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                    }
                                    throw th2;
                                }
                            }
                        } else if (iIntValue4 != -1) {
                            if (AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData()) > iIntValue4) {
                                InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                                MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(iIntValue4);
                                try {
                                    new C1651970syu(0);
                                    TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                    if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > iIntValue2) {
                                        InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                        MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            ItemListData itemListData4 = (ItemListData) mVIState5;
                                            InterfaceC21118517ds<ItemListData, C1651860syj> itemData2 = itemListData4.getItemData();
                                            long j3 = ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData2)).LIZLLL - j;
                                            if (j3 > 0) {
                                                C1651970syu.LJIIIZ(itemListData4.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData2), null, j3, 0, 0, null, 67108855));
                                            } else {
                                                C1651970syu.LJIIIZ(itemListData4.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData2), null, j3, 0, 0, null, 67108855));
                                                C1651970syu.LJIIIZ(itemListData4.getVisualStatus(), Integer.valueOf(VisualStatus.INSTANCE.getDISABLE()));
                                            }
                                            if (!mVIState5.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                            }
                                        } catch (Throwable th3) {
                                            if (!mVIState5.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                            }
                                            throw th3;
                                        }
                                    }
                                    if (!mVIState4.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                    }
                                } catch (Throwable th4) {
                                    if (!mVIState4.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue4);
                                    }
                                    throw th4;
                                }
                            }
                        } else if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > iIntValue2) {
                            InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                            MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(iIntValue2);
                            try {
                                new C1651970syu(0);
                                ItemListData itemListData5 = (ItemListData) mVIState6;
                                InterfaceC21118517ds<ItemListData, C1651860syj> itemData3 = itemListData5.getItemData();
                                long j4 = ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData3)).LIZLLL - j;
                                if (j4 > 0) {
                                    C1651970syu.LJIIIZ(itemListData5.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData3), null, j4, 0, 0, null, 67108855));
                                } else {
                                    C1651970syu.LJIIIZ(itemListData5.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemData3), null, j4, 0, 0, null, 67108855));
                                    C1651970syu.LJIIIZ(itemListData5.getVisualStatus(), Integer.valueOf(VisualStatus.INSTANCE.getDISABLE()));
                                }
                                if (!mVIState6.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                }
                            } catch (Throwable th5) {
                                if (!mVIState6.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                }
                                throw th5;
                            }
                        }
                    } finally {
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
        abstractC1652570szs.getClass();
        int i = 0;
        for (Object obj : AbstractC1652270szO.LIZJ(panelList)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PagerListData pagerListData = (PagerListData) obj;
            int i3 = 0;
            for (Object obj2 : AbstractC1652270szO.LIZJ(pagerListData.getItemDataList())) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ItemListData itemListData = (ItemListData) obj2;
                if (((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getGiftEndingTime() > 0 || ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LJI.LIZLLL > 0) {
                    function5.invoke(itemListData, Integer.valueOf(i), Integer.valueOf(i3), -1, -1);
                }
                i3 = i4;
            }
            int i5 = 0;
            for (Object obj3 : AbstractC1652270szO.LIZJ(pagerListData.getCounterDataList())) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i7 = 0;
                for (Object obj4 : AbstractC1652270szO.LIZJ(((CounterData) obj3).getItemDataList())) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData2 = (ItemListData) obj4;
                    if (((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData())).LIZ.getGiftEndingTime() > 0 || ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData())).LJI.LIZLLL > 0) {
                        function5.invoke(itemListData2, Integer.valueOf(i), Integer.valueOf(i7), Integer.valueOf(i5), -1);
                    }
                    i7 = i8;
                }
                i5 = i6;
            }
            int i9 = 0;
            for (Object obj5 : AbstractC1652270szO.LIZJ(pagerListData.getTopicPagerListData())) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i11 = 0;
                for (Object obj6 : AbstractC1652270szO.LIZJ(((TopicPagerListData) obj5).getItemDataList())) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ItemListData itemListData3 = (ItemListData) obj6;
                    if (((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData())).LIZ.getGiftEndingTime() > 0 || ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData())).LJI.LIZLLL > 0) {
                        function5.invoke(itemListData3, Integer.valueOf(i), Integer.valueOf(i11), -1, Integer.valueOf(i9));
                    }
                    i11 = i12;
                }
                i9 = i10;
            }
            i = i2;
        }
    }

    public final void LJJL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, IncrementalUpdatePanelGiftList incrementalUpdatePanelGiftList) throws Throwable {
        boolean z;
        String uri;
        C1643690slY c1643690slYLIZLLL = this.N.LIZLLL(incrementalUpdatePanelGiftList.getReceiverType(), incrementalUpdatePanelGiftList.getPageType(), incrementalUpdatePanelGiftList.getTopicId());
        if (c1643690slYLIZLLL != null && (!c1643690slYLIZLLL.LJ.isEmpty())) {
            c1643690slYLIZLLL.LIZIZ.size();
            List<Long> list = c1643690slYLIZLLL.LJ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(((Number) it.next()).longValue(), null);
                if (iGiftLJIIIIZZ != null) {
                    arrayList.add(iGiftLJIIIIZZ);
                }
            }
            int i = 0;
            LJJJJIZL(c1651970syu, giftVerticalState, incrementalUpdatePanelGiftList.getPageType(), (int) incrementalUpdatePanelGiftList.getTopicId(), arrayList, false);
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
            int i2 = 0;
            int iLIZ = 0;
            for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
                i++;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState = (MVIState) obj;
                InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) mVIState).getTabType();
                c1651970syu.getClass();
                if (((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue() == incrementalUpdatePanelGiftList.getPageType()) {
                    try {
                        new C1651970syu(0);
                        iLIZ = AbstractC1652570szs.LIZ(((PagerListData) mVIState).getItemDataList());
                    } finally {
                        if (!mVIState.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                        }
                    }
                }
                i2 = i;
            }
            this.D.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            DiamondConfig diamondConfig = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
            Iterator it2 = arrayList.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IGift iGift = (IGift) next;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("display_by_server", iGift.isDisplayedOnPanel());
                GiftPreviewInfo giftPreviewInfo = iGift.getGiftPreviewInfo();
                if (giftPreviewInfo != null && giftPreviewInfo.getLockStatus() == GiftPreviewInfo.UNLOCKED) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("lock", !z);
                jSONObject.put("position", i3 + iLIZ);
                String name = iGift.getName();
                if (name == null) {
                    name = "";
                }
                jSONObject.put("gift_name", name);
                jSONObject.put("gift_id", iGift.getId());
                IImageModel leftLogo = iGift.getLeftLogo();
                if (leftLogo == null || (uri = leftLogo.getUri()) == null) {
                    uri = "";
                }
                jSONObject.put("gift_label_uri", uri);
                jSONObject.put("gift_bottom_text", ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iGift.getBottomText(), "").toString());
                if (iGift.getDiamondCount() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iGift.getDiamondCount());
                    sb.append(' ');
                    sb.append(diamondConfig.LIZIZ);
                    jSONObject.put("gift_bottom_text", StringBuilderCache.release(sb));
                } else {
                    jSONObject.put("gift_bottom_text", C1621630sBy.LJJIII(R.string.__res_0x7f11a156));
                }
                linkedHashMap.put(String.valueOf(iGift.getId()), jSONObject);
                i3 = i4;
            }
            ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.GIFT_LIST_INFO, linkedHashMap, null);
        }
        LJJIJIL(c1651970syu, giftVerticalState, incrementalUpdatePanelGiftList.getPageType(), (int) incrementalUpdatePanelGiftList.getTopicId(), c1643690slYLIZLLL);
    }

    public final void LJJJLL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, UpdatePanelGiftList updatePanelGiftList) throws Throwable {
        boolean z;
        LocateGiftInfo locateGiftInfo;
        GiftPanelDataExtra giftPanelDataExtra;
        Object next;
        int i;
        boolean z2;
        List<C1649700svF> list;
        InterfaceC21118117do<PagerListData, ItemListData> itemDataList;
        long roomId;
        long jLJJIJ;
        IRoom room;
        List<IGiftPage> list2;
        Object next2;
        Object next3;
        InterfaceC21118117do<PagerListData, ItemListData> itemDataList2;
        InterfaceC21118117do<PagerListData, ItemListData> itemDataList3;
        C1643700slZ c1643700slZWh1 = this.N.Wh1(updatePanelGiftList.getReceiverType());
        List<IGiftPage> list3 = c1643700slZWh1.LIZ;
        if (list3 != null && !list3.isEmpty() && this.V0.i == updatePanelGiftList.getReceiverType()) {
            z = false;
        } else {
            z = true;
        }
        Pair<Integer, Long> pair = new Pair<>(-1, -3L);
        C1651970syu<GiftVerticalState> c1651970syu2 = c1651970syu;
        if (!z && (list2 = c1643700slZWh1.LIZ) != null && !list2.isEmpty()) {
            InterfaceC21118517ds<GiftVerticalState, GiftPanelDataExtra> panelDataExtra = giftVerticalState.getPanelDataExtra();
            c1651970syu2.getClass();
            giftPanelDataExtra = (GiftPanelDataExtra) AbstractC1652570szs.LIZIZ(panelDataExtra);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            AbstractC1652270szO<STATE, ?> abstractC1652270szO = c1651970syu2.LIZIZ;
            InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
            abstractC1652270szO.getClass();
            Iterator it = AbstractC1652270szO.LIZJ(panelList).iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((Number) AbstractC1652570szs.LIZIZ(((PagerListData) next2).getTabType())).intValue() == 1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            PagerListData pagerListData = (PagerListData) next2;
            if (pagerListData != null && (itemDataList3 = pagerListData.getItemDataList()) != null) {
                Iterator it2 = AbstractC1652270szO.LIZJ(itemDataList3).iterator();
                while (it2.hasNext()) {
                    arrayList.add(Long.valueOf(((C1651860syj) AbstractC1652570szs.LIZIZ(((ItemListData) it2.next()).getItemData())).LIZIZ));
                }
            }
            c1651970syu2 = c1651970syu2;
            LJJLIIJ(c1651970syu2, giftVerticalState, c1643700slZWh1, updatePanelGiftList.getReceiverType(), true, true);
            AbstractC1652270szO<STATE, ?> abstractC1652270szO2 = c1651970syu2.LIZIZ;
            InterfaceC21118117do<GiftVerticalState, PagerListData> panelList2 = giftVerticalState.getPanelList();
            abstractC1652270szO2.getClass();
            Iterator it3 = AbstractC1652270szO.LIZJ(panelList2).iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (((Number) AbstractC1652570szs.LIZIZ(((PagerListData) next3).getTabType())).intValue() == 1) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            PagerListData pagerListData2 = (PagerListData) next3;
            if (pagerListData2 != null && (itemDataList2 = pagerListData2.getItemDataList()) != null) {
                Iterator it4 = AbstractC1652270szO.LIZJ(itemDataList2).iterator();
                while (it4.hasNext()) {
                    arrayList2.add(Long.valueOf(((C1651860syj) AbstractC1652570szs.LIZIZ(((ItemListData) it4.next()).getItemData())).LIZIZ));
                }
            }
            Iterator it5 = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (it5.hasNext()) {
                    long jLongValue = ((Number) it5.next()).longValue();
                    if (i2 >= arrayList2.size()) {
                        pair = new Pair<>(Integer.valueOf(i2), -1L);
                        break;
                    } else if (i2 >= arrayList.size()) {
                        pair = new Pair<>(Integer.valueOf(i2), -2L);
                        break;
                    } else {
                        if (((Number) arrayList2.get(i2)).longValue() != jLongValue) {
                            pair = new Pair<>(Integer.valueOf(i2), arrayList2.get(i2));
                            break;
                        }
                        i2++;
                    }
                } else {
                    pair = new Pair<>(-1, -3L);
                    break;
                }
            }
            GiftPanelMonitorService giftPanelMonitorService = this.D;
            long j = this.C2;
            giftPanelMonitorService.getClass();
            if (!(!giftPanelMonitorService.G.isEmpty())) {
                C1650730swu c1650730swu = giftPanelMonitorService.I;
                if (c1650730swu != null) {
                    if (c1650730swu.LJ != 1) {
                        giftPanelMonitorService.G.put("display_list_change_type", "not_gift_tab");
                        locateGiftInfo = null;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        if (j != c1650730swu.LIZ) {
                            sb.append("select_gift,");
                        }
                        int iIndexOf = arrayList2.indexOf(Long.valueOf(c1650730swu.LIZ));
                        if (iIndexOf != c1650730swu.LIZIZ) {
                            sb.append("select_position,");
                        }
                        int i3 = (c1650730swu.LIZIZ / 4) * 4;
                        int iMin = Math.min(i3 + 11, Math.min(arrayList.size(), arrayList2.size()));
                        if (i3 <= iMin) {
                            for (int i4 = i3; i4 < arrayList2.size() && i4 < arrayList.size(); i4++) {
                                if (((Number) arrayList.get(i4)).longValue() != ((Number) arrayList2.get(i4)).longValue()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("display list changed, range=[");
                                    sb2.append(i3);
                                    sb2.append(',');
                                    sb2.append(iMin);
                                    sb2.append("] index=");
                                    sb2.append(i4);
                                    locateGiftInfo = null;
                                    C21223317um.LJ("ttlive_gift_panel_metrics", StringBuilderCache.release(sb2), null);
                                    if (i4 != -1) {
                                        sb.append("display_list");
                                    }
                                } else {
                                    locateGiftInfo = null;
                                    if (i4 == iMin) {
                                        break;
                                    }
                                }
                            }
                            locateGiftInfo = null;
                            giftPanelMonitorService.G.put("display_list_change_type", StringsKt__StringsKt.removeSuffix(sb, Constants.ACCEPT_TIME_SEPARATOR_SP).toString());
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("check display list: changeType=");
                            sb3.append((Object) sb);
                            sb3.append(", giftId:");
                            sb3.append(j);
                            sb3.append("->");
                            sb3.append(c1650730swu.LIZ);
                            sb3.append(", pos:");
                            sb3.append(c1650730swu.LIZIZ);
                            sb3.append("->");
                            sb3.append(iIndexOf);
                            C21223317um.LIZ("ttlive_gift_panel_metrics", StringBuilderCache.release(sb3));
                        } else {
                            locateGiftInfo = null;
                            giftPanelMonitorService.G.put("display_list_change_type", StringsKt__StringsKt.removeSuffix(sb, Constants.ACCEPT_TIME_SEPARATOR_SP).toString());
                            StringBuilder sb32 = StringBuilderCache.get();
                            sb32.append("check display list: changeType=");
                            sb32.append((Object) sb);
                            sb32.append(", giftId:");
                            sb32.append(j);
                            sb32.append("->");
                            sb32.append(c1650730swu.LIZ);
                            sb32.append(", pos:");
                            sb32.append(c1650730swu.LIZIZ);
                            sb32.append("->");
                            sb32.append(iIndexOf);
                            C21223317um.LIZ("ttlive_gift_panel_metrics", StringBuilderCache.release(sb32));
                        }
                    }
                } else {
                    locateGiftInfo = null;
                    giftPanelMonitorService.G.put("display_list_change_type", "no_select");
                }
            } else {
                locateGiftInfo = null;
            }
        } else {
            locateGiftInfo = null;
            giftPanelDataExtra = null;
        }
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList3 = giftVerticalState.getPanelList();
        c1651970syu2.getClass();
        if (AbstractC1652570szs.LIZ(panelList3) == 0) {
            boolean z3 = C1641790siU.LIZ;
            C1649250suW c1649250suW = this.V0;
            IBaseUser toUser = c1649250suW.h;
            int iLIZLLL = this.H.LIZLLL(c1649250suW.i);
            Intrinsics.checkNotNullParameter(toUser, "toUser");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_scene", iLIZLLL);
            jSONObject.put("is_send_all_mic", C1648290ssy.LJIJ() ? 1 : 0);
            List<IBaseUser> listLJ = C1648290ssy.LJ();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator<T> it6 = listLJ.iterator();
            while (it6.hasNext()) {
                arrayList3.add(((IBaseUserBase) it6.next()).getIdString());
            }
            jSONObject.put("user_identifier", C1641790siU.LIZ(arrayList3));
            jSONObject.put("to_user_identifier", C1641980sin.LIZLLL().getValue());
            JSONObject jSONObject2 = new JSONObject();
            Object idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = C1641790siU.LIZIZ();
            if (interfaceC1642330sjMLIZIZ != null && (room = interfaceC1642330sjMLIZIZ.k6()) != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            jSONObject2.put("room_id", roomId);
            if (idString == null) {
                idString = 0L;
            }
            jSONObject2.put("user_id", idString);
            jSONObject2.put("to_user_id", toUser.getIdString());
            InterfaceC1642330sjM interfaceC1642330sjMLIZIZ2 = C1641790siU.LIZIZ();
            if (interfaceC1642330sjMLIZIZ2 != null) {
                jLJJIJ = interfaceC1642330sjMLIZIZ2.LJJIJ();
            } else {
                jLJJIJ = 0;
            }
            if (jLJJIJ > 0) {
                jSONObject2.put("stay_room_duration", System.currentTimeMillis() - jLJJIJ);
            } else {
                jSONObject2.put("stay_room_duration", 0);
            }
            LiveTracingMonitor.LJ("ttlive_gift_panel_empty_status", LiveTracingMonitor.EventModule.LIVE_GIFT, jSONObject, jSONObject2, new JSONObject());
        }
        AbstractC1652270szO<STATE, ?> abstractC1652270szO3 = c1651970syu2.LIZIZ;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList4 = giftVerticalState.getPanelList();
        abstractC1652270szO3.getClass();
        Iterator it7 = AbstractC1652270szO.LIZJ(panelList4).iterator();
        while (true) {
            if (it7.hasNext()) {
                next = it7.next();
                if (((Number) AbstractC1652570szs.LIZIZ(((PagerListData) next).getTabType())).intValue() == 1) {
                    break;
                }
            } else {
                next = locateGiftInfo;
                break;
            }
        }
        PagerListData pagerListData3 = (PagerListData) next;
        if (pagerListData3 != null && (itemDataList = pagerListData3.getItemDataList()) != null) {
            Iterator it8 = AbstractC1652270szO.LIZJ(itemDataList).iterator();
            i = 0;
            while (it8.hasNext()) {
                it8.next();
                i++;
            }
        } else {
            i = 0;
        }
        this.D.LJIIIIZZ(c1643700slZWh1.LIZ);
        GiftPanelMonitorService giftPanelMonitorService2 = this.D;
        int i5 = this.S.g;
        C1649250suW c1649250suW2 = this.V0;
        IBaseUser iBaseUser = c1649250suW2.h;
        GiftListPanelRepository giftListPanelRepository = this.N;
        ReceiverType receiverType = c1649250suW2.i;
        giftListPanelRepository.getClass();
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        C1643710sla c1643710sla = (C1643710sla) ((LinkedHashMap) giftListPanelRepository.g).get(receiverType);
        if (c1643710sla != null && (list = c1643710sla.LIZ) != null && (!list.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        giftPanelMonitorService2.LIZJ(c1643700slZWh1, i, i5, pair, iBaseUser, z2, giftPanelDataExtra);
        C1647600srr c1647600srr = this.E;
        LocateGiftInfo locateGiftInfo2 = c1647600srr.p;
        if (locateGiftInfo2 != null) {
            Intrinsics.checkNotNull(locateGiftInfo2);
            if (locateGiftInfo2.getTargetGiftId() > 0) {
                C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
                if (c1642720sjzLIZLLL != null) {
                    LocateGiftInfo locateGiftInfo3 = c1647600srr.p;
                    Intrinsics.checkNotNull(locateGiftInfo3);
                    c1642720sjzLIZLLL.LIZ(new OnLocateGiftRequestReceived(locateGiftInfo3, 1));
                }
                c1647600srr.p = locateGiftInfo;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0428 A[Catch: all -> 0x04aa, TryCatch #6 {all -> 0x04aa, blocks: (B:105:0x02b3, B:106:0x02c1, B:103:0x02a2, B:200:0x0499, B:107:0x02c2, B:109:0x02ce, B:111:0x02d8, B:113:0x02eb, B:114:0x02ef, B:116:0x0308, B:199:0x048b, B:160:0x03cb, B:161:0x03d9, B:162:0x03da, B:164:0x03e4, B:166:0x03ee, B:168:0x03f8, B:170:0x0408, B:172:0x040c, B:174:0x041a, B:175:0x0422, B:177:0x0428, B:192:0x0475, B:178:0x042f, B:180:0x0439, B:182:0x0449, B:184:0x044d, B:186:0x045b, B:187:0x0463, B:189:0x0469, B:193:0x047d, B:118:0x030e, B:121:0x0325, B:123:0x032d, B:125:0x033b, B:126:0x033f, B:128:0x035b, B:130:0x0361, B:132:0x0367, B:134:0x036b, B:136:0x0371, B:138:0x0377, B:139:0x037b, B:141:0x037f, B:143:0x0385, B:144:0x038a, B:146:0x038e, B:148:0x0394, B:150:0x039a, B:151:0x03a2, B:153:0x03a8, B:154:0x03ac), top: B:221:0x016a, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0469 A[Catch: all -> 0x04aa, TryCatch #6 {all -> 0x04aa, blocks: (B:105:0x02b3, B:106:0x02c1, B:103:0x02a2, B:200:0x0499, B:107:0x02c2, B:109:0x02ce, B:111:0x02d8, B:113:0x02eb, B:114:0x02ef, B:116:0x0308, B:199:0x048b, B:160:0x03cb, B:161:0x03d9, B:162:0x03da, B:164:0x03e4, B:166:0x03ee, B:168:0x03f8, B:170:0x0408, B:172:0x040c, B:174:0x041a, B:175:0x0422, B:177:0x0428, B:192:0x0475, B:178:0x042f, B:180:0x0439, B:182:0x0449, B:184:0x044d, B:186:0x045b, B:187:0x0463, B:189:0x0469, B:193:0x047d, B:118:0x030e, B:121:0x0325, B:123:0x032d, B:125:0x033b, B:126:0x033f, B:128:0x035b, B:130:0x0361, B:132:0x0367, B:134:0x036b, B:136:0x0371, B:138:0x0377, B:139:0x037b, B:141:0x037f, B:143:0x0385, B:144:0x038a, B:146:0x038e, B:148:0x0394, B:150:0x039a, B:151:0x03a2, B:153:0x03a8, B:154:0x03ac), top: B:221:0x016a, inners: #5 }] */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /* renamed from: LJJLIIIJLJLI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(X.C21102717bK<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r25, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r26, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJI(X.17bK, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction):void");
    }

    public static int LJJJ(C1651970syu c1651970syu, GiftVerticalState giftVerticalState, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i == -1) {
            return 0;
        }
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
        c1651970syu.getClass();
        if (AbstractC1652570szs.LIZ(panelList) > i2) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i2);
            try {
                new C1651970syu(0);
                PagerListData pagerListData = (PagerListData) mVIState;
                if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > i) {
                    InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                    int i5 = 0;
                    int i6 = 0;
                    for (Object obj : ((C21117817dl) counterDataList).LIZJ()) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        MVIState mVIState2 = (MVIState) obj;
                        try {
                            new C1651970syu(0);
                            CounterData counterData = (CounterData) mVIState2;
                            if (i6 < i) {
                                int iLIZ = AbstractC1652570szs.LIZ(counterData.getItemDataList());
                                if (iLIZ % 4 == 0) {
                                    i3 = iLIZ / 4;
                                } else {
                                    i3 = (iLIZ / 4) + 1;
                                }
                                i5 += i3;
                                if (!mVIState2.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(i6);
                                }
                                i6 = i7;
                            } else {
                                return i5;
                            }
                        } finally {
                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(i6);
                            }
                        }
                    }
                    i4 = i5;
                }
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                }
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i2);
                }
            }
        }
        return i4;
    }

    public final void LJJJLIIL(int i, GiftVerticalState giftVerticalState, IntRange intRange, IntRange intRange2) {
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
        STATE state = (STATE) ((List) abstractC21117617dj.LIZJ()).get(i);
        try {
            C1651970syu c1651970syu = new C1651970syu(0);
            c1651970syu.LIZ = state;
            PagerListData pagerListData = (PagerListData) state;
            int iLIZ = AbstractC1652570szs.LIZ(pagerListData.getCounterDataList());
            Iterator<Integer> it = C1651950sys.LIZIZ(intRange, intRange2).iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue < iLIZ && iIntValue >= 0) {
                    AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
                    InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                    abstractC1652570szs.getClass();
                    CounterData counterData = (CounterData) AbstractC1652270szO.LIZLLL(counterDataList, iIntValue);
                    this.C.LJJIIZ(AbstractC1652570szs.LIZ(counterData.getItemDataList()), iIntValue + 1, (String) AbstractC1652570szs.LIZIZ(counterData.getSectionName()));
                }
            }
        } finally {
            if (!state.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(kotlin.Pair r16, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r17, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftListSource r18, int r19) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJJL(kotlin.Pair, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshGiftListSource, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r16, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJLI(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJLJI(final C1651970syu<GiftVerticalState> c1651970syu, final GiftVerticalState state, boolean z, List<Long> refreshGiftId) {
        final int selectedPagePosition;
        final int selectedPosition;
        final int selectCounterPosition;
        final int topicPagerPosition;
        GiftListBusinessState.GiftSelected giftSelected;
        GiftListBusinessState.GiftSelected giftSelected2;
        GiftListBusinessState.GiftSelected giftSelected3;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(refreshGiftId, "refreshGiftId");
        InterfaceC21102317bG interfaceC21102317bGLJIIJ = c1651970syu.LJIIJ(state);
        boolean z2 = interfaceC21102317bGLJIIJ instanceof GiftListBusinessState.GiftSelected;
        GiftListBusinessState.GiftSelected giftSelected4 = null;
        if (z2) {
            giftSelected4 = (GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ;
        }
        if (giftSelected4 != null) {
            selectedPagePosition = giftSelected4.getSelectedPagePosition();
        } else {
            selectedPagePosition = -1;
        }
        if (z2 && (giftSelected3 = (GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ) != null) {
            selectedPosition = giftSelected3.getSelectedPosition();
        } else {
            selectedPosition = -1;
        }
        if (z2 && (giftSelected2 = (GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ) != null) {
            selectCounterPosition = giftSelected2.getSelectCounterPosition();
        } else {
            selectCounterPosition = -1;
        }
        if (z2 && (giftSelected = (GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ) != null) {
            topicPagerPosition = giftSelected.getTopicPagerPosition();
        } else {
            topicPagerPosition = -1;
        }
        String idString = this.V0.h.getIdString();
        this.T.LJIILIIL();
        Function5<C1651860syj, Integer, Integer, Integer, Integer, Unit> function5 = new Function5<C1651860syj, Integer, Integer, Integer, Integer, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$updateGiftIcon$modifyAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(C1651860syj c1651860syj, Integer num, Integer num2, Integer num3, Integer num4) {
                C1651860syj data = c1651860syj;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                int iIntValue4 = num4.intValue();
                Intrinsics.checkNotNullParameter(data, "data");
                if (iIntValue != selectedPagePosition || iIntValue2 != selectedPosition || selectCounterPosition != iIntValue3 || topicPagerPosition == iIntValue4) {
                    C1651970syu<GiftVerticalState> c1651970syu2 = c1651970syu;
                    InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = state.getPanelList();
                    c1651970syu2.getClass();
                    if (iIntValue < AbstractC1652570szs.LIZ(panelList)) {
                        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) state.getPanelList();
                        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(iIntValue);
                        try {
                            new C1651970syu(0);
                            PagerListData pagerListData = (PagerListData) mVIState;
                            if (iIntValue3 != -1 && iIntValue3 < AbstractC1652570szs.LIZ(pagerListData.getCounterDataList())) {
                                InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                                MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(iIntValue3);
                                try {
                                    new C1651970syu(0);
                                    CounterData counterData = (CounterData) mVIState2;
                                    if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > iIntValue2 && iIntValue2 >= 0) {
                                        InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                        MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            C1651970syu.LJIIIZ(((ItemListData) mVIState3).getItemData(), data);
                                        } finally {
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                            }
                                        }
                                    }
                                } finally {
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(iIntValue3);
                                    }
                                }
                            }
                            if (iIntValue4 != -1 && iIntValue4 < AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData())) {
                                InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                                MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(iIntValue3);
                                try {
                                    new C1651970syu(0);
                                    TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                    if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > iIntValue2 && iIntValue2 >= 0) {
                                        InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                        MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(iIntValue2);
                                        try {
                                            new C1651970syu(0);
                                            C1651970syu.LJIIIZ(((ItemListData) mVIState5).getItemData(), data);
                                        } finally {
                                            if (!mVIState5.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(iIntValue2);
                                            }
                                        }
                                    }
                                } finally {
                                    if (!mVIState4.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(iIntValue3);
                                    }
                                }
                            }
                            if (iIntValue2 >= 0 && iIntValue2 < AbstractC1652570szs.LIZ(pagerListData.getItemDataList())) {
                                InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                                MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(iIntValue2);
                                try {
                                    new C1651970syu(0);
                                    C1651970syu.LJIIIZ(((ItemListData) mVIState6).getItemData(), data);
                                } finally {
                                    if (!mVIState6.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(iIntValue2);
                                    }
                                }
                            }
                            if (!mVIState.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                            }
                        } catch (Throwable th) {
                            if (!mVIState.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(iIntValue);
                            }
                            throw th;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        AbstractC1652270szO<STATE, ?> abstractC1652270szO = c1651970syu.LIZIZ;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = state.getPanelList();
        abstractC1652270szO.getClass();
        int i = 0;
        for (Object obj : AbstractC1652270szO.LIZJ(panelList)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PagerListData pagerListData = (PagerListData) obj;
            List listLIZJ = AbstractC1652270szO.LIZJ(pagerListData.getItemDataList());
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listLIZJ) {
                if (AbstractC1652570szs.LIZIZ(((ItemListData) obj2).getItemDataType()) == ItemDataType.NORMAL_ITEM) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1651860syj c1651860syjLJJJJ = LJJJJ(abstractC1652270szO, state, (ItemListData) next, ((Number) AbstractC1652570szs.LIZIZ(pagerListData.getTabType())).intValue(), i, -1, -1, i3, refreshGiftId, idString, z, this.V0.i, size);
                if (c1651860syjLJJJJ != null) {
                    function5.invoke(c1651860syjLJJJJ, Integer.valueOf(i), Integer.valueOf(i3), -1, -1);
                }
                i3 = i4;
            }
            List listLIZJ2 = AbstractC1652270szO.LIZJ(pagerListData.getCounterDataList());
            int size2 = listLIZJ2.size();
            int i5 = 0;
            for (Object obj3 : listLIZJ2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i7 = 0;
                for (Object obj4 : AbstractC1652270szO.LIZJ(((CounterData) obj3).getItemDataList())) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1651860syj c1651860syjLJJJJ2 = LJJJJ(abstractC1652270szO, state, (ItemListData) obj4, ((Number) AbstractC1652570szs.LIZIZ(pagerListData.getTabType())).intValue(), i, i5, -1, i7, refreshGiftId, idString, z, this.V0.i, size2);
                    if (c1651860syjLJJJJ2 != null) {
                        function5.invoke(c1651860syjLJJJJ2, Integer.valueOf(i), Integer.valueOf(i7), Integer.valueOf(i5), -1);
                    }
                    i7 = i8;
                }
                i5 = i6;
            }
            List listLIZJ3 = AbstractC1652270szO.LIZJ(pagerListData.getTopicPagerListData());
            int size3 = listLIZJ3.size();
            int i9 = 0;
            for (Object obj5 : listLIZJ3) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int i11 = 0;
                for (Object obj6 : AbstractC1652270szO.LIZJ(((TopicPagerListData) obj5).getItemDataList())) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1651860syj c1651860syjLJJJJ3 = LJJJJ(abstractC1652270szO, state, (ItemListData) obj6, ((Number) AbstractC1652570szs.LIZIZ(pagerListData.getTabType())).intValue(), i, -1, i9, i11, refreshGiftId, idString, z, this.V0.i, size3);
                    if (c1651860syjLJJJJ3 != null) {
                        function5.invoke(c1651860syjLJJJJ3, Integer.valueOf(i), Integer.valueOf(i11), -1, Integer.valueOf(i9));
                    }
                    i11 = i12;
                }
                i9 = i10;
            }
            i = i2;
        }
    }

    public final void LJJJJZI(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, Map<Integer, IntRange> map, Map<Integer, IntRange> map2) {
        for (Map.Entry<Integer, IntRange> entry : map2.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            IntRange value = entry.getValue();
            if (!Intrinsics.areEqual(value, new IntRange(-1, -1))) {
                IntRange intRange = map.get(Integer.valueOf(iIntValue));
                if (intRange == null) {
                    intRange = new IntRange(-1, -1);
                }
                LJJJJLL(this, c1651970syu, giftVerticalState, i, C1651950sys.LIZIZ(intRange, value), value, iIntValue, 0, false, 96);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJIJLIJ(long j, IGiftExposureAnimInfo iGiftExposureAnimInfo, int i, int i2, int i3) {
        long jLongValue;
        HashMap map;
        int i4;
        String str;
        if (iGiftExposureAnimInfo == null || iGiftExposureAnimInfo.getAssetUrl() == null) {
            return false;
        }
        IntRange intRange = (IntRange) ((LinkedHashMap) this.x2).get(Integer.valueOf(i));
        if (intRange != null && i == i2 && intRange.contains(i3)) {
            String frequencyKey = iGiftExposureAnimInfo.getFrequencyKey();
            int interval = iGiftExposureAnimInfo.getInterval();
            Long showTime = iGiftExposureAnimInfo.getShowTime();
            if (showTime != null) {
                jLongValue = showTime.longValue();
            } else {
                jLongValue = 0;
            }
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            HashMap map2 = (HashMap) C1649330sue.LJLJJLL.getValue(null, C1649330sue.LIZ[83]);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.get(currentUserId) == null) {
                map2.put(currentUserId, new HashMap());
                map = (HashMap) map2.get(currentUserId);
            } else {
                map = (HashMap) map2.get(currentUserId);
            }
            C2044907sy c2044907sy = new C2044907sy(0);
            try {
                Gson gson = new Gson();
                if (map == null || (str = (String) map.get(String.valueOf(j))) == null) {
                    str = "";
                }
                Object objFromJson = gson.fromJson(str, C2044907sy.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                c2044907sy = (C2044907sy) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.h.gif17", "chgiexp6fre", "java/lang/Exception", ProfileManager.VERSION);
            }
            long time = new Date().getTime();
            if (C1020003s3.LIZ(c2044907sy.LIZ, frequencyKey)) {
                i4 = c2044907sy.LIZJ;
                time = c2044907sy.LIZIZ;
            } else {
                i4 = 0;
            }
            if (C21102517bI.LIZ(interval, time)) {
                if (i4 < jLongValue) {
                    return true;
                }
            } else if (jLongValue > 0) {
                return true;
            }
        }
        return false;
    }

    @Deprecated(message = "该功能已下线")
    public final void LJJJLZIJ(int i, C1651970syu c1651970syu, GiftVerticalState giftVerticalState, IntRange intRange, IntRange intRange2) {
        IGiftExposureAnimInfo giftExposureAnimInfo;
        if (Intrinsics.areEqual(intRange2, new IntRange(-1, -1))) {
            return;
        }
        Iterator<Integer> it = C1651950sys.LIZIZ(intRange, intRange2).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue >= 0) {
                AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
                InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
                abstractC1652570szs.getClass();
                if (AbstractC1652570szs.LIZ(panelList) > i) {
                    InterfaceC21118117do<PagerListData, ItemListData> itemDataList = ((PagerListData) AbstractC1652270szO.LIZLLL(giftVerticalState.getPanelList(), i)).getItemDataList();
                    if (AbstractC1652570szs.LIZ(itemDataList) > iIntValue) {
                        IImageModel assetUrl = null;
                        if (1 != 0 && itemDataList != null) {
                            ItemListData itemListData = (ItemListData) AbstractC1652270szO.LIZLLL(itemDataList, iIntValue);
                            long j = ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZIZ;
                            GiftExtraInfo giftExtraInfoLJIIJ = this.I.LJIIJ(j);
                            if (giftExtraInfoLJIIJ != null) {
                                giftExposureAnimInfo = giftExtraInfoLJIIJ.getGiftExposureAnimInfo();
                            } else {
                                giftExposureAnimInfo = null;
                            }
                            if (AbstractC1652570szs.LIZIZ(itemListData.getItemStatus()) != ItemStatus.SELECTED && LJJIJLIJ(j, giftExposureAnimInfo, i, i, iIntValue)) {
                                if (giftExposureAnimInfo != null) {
                                    assetUrl = giftExposureAnimInfo.getAssetUrl();
                                }
                                LJJIIJZLJL(new ShowGiftExposureAnim(i, iIntValue, assetUrl, -1, -1));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLJ(X.C1651970syu r35, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r36, int r37, int r38, int r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJLJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, int, int):void");
    }

    public final void LJJIJIL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, C1643690slY c1643690slY) {
        int i3;
        MVIState mVIState;
        boolean z;
        boolean z2;
        boolean z3;
        int i4 = 0;
        if (c1643690slY != null) {
            if (!c1643690slY.LIZJ.isEmpty() && ((IBaseGift) CollectionsKt___CollectionsKt.last((List) c1643690slY.LIZJ)).getId() != c1643690slY.LIZLLL) {
                z = false;
            } else {
                z = true;
            }
            if (C1646760sqV.LJI() && (!this.Z.LIZ(i).isEmpty())) {
                int i5 = 0;
                for (Object obj : (Iterable) ((AbstractC21117617dj) giftVerticalState.getPanelList()).LIZJ()) {
                    int i6 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    mVIState = (MVIState) obj;
                    InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) mVIState).getTabType();
                    c1651970syu.getClass();
                    if (((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue() == i) {
                        try {
                            new C1651970syu(i4);
                            InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = ((PagerListData) mVIState).getTopicPagerListData();
                            int i7 = 0;
                            for (Object obj2 : ((C21117817dl) topicPagerListData).LIZJ()) {
                                int i8 = i7 + 1;
                                if (i7 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                MVIState mVIState2 = (MVIState) obj2;
                                if (((Number) AbstractC1652570szs.LIZIZ(((TopicPagerListData) mVIState2).getTopicId())).intValue() == i2) {
                                    try {
                                        new C1651970syu(i4);
                                        TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState2;
                                        InterfaceC21118517ds<TopicPagerListData, Boolean> hasMoreData = topicPagerListData2.getHasMoreData();
                                        if (!z) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        C1651970syu.LJIIIZ(hasMoreData, Boolean.valueOf(z3));
                                        if (!z) {
                                            InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList = topicPagerListData2.getItemDataList();
                                            ItemListData itemListData = new ItemListData();
                                            new C1651970syu(0);
                                            C1651970syu.LJIIIZ(itemListData.getItemDataType(), ItemDataType.BOTTOM_LOADING);
                                            C1651970syu.LIZJ(itemDataList, itemListData);
                                        }
                                        if (!mVIState2.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i7);
                                        }
                                    } catch (Throwable th) {
                                        if (!mVIState2.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i7);
                                        }
                                        throw th;
                                    }
                                }
                                i7 = i8;
                                i4 = 0;
                            }
                        } finally {
                        }
                    }
                    i5 = i6;
                    i4 = 0;
                }
                return;
            }
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
            int i9 = 0;
            for (Object obj3 : (Iterable) abstractC21117617dj.LIZJ()) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState3 = (MVIState) obj3;
                InterfaceC21118517ds<PagerListData, Integer> tabType2 = ((PagerListData) mVIState3).getTabType();
                c1651970syu.getClass();
                if (((Number) AbstractC1652570szs.LIZIZ(tabType2)).intValue() == i) {
                    try {
                        new C1651970syu(0);
                        PagerListData pagerListData = (PagerListData) mVIState3;
                        InterfaceC21118517ds<PagerListData, Boolean> hasMoreData2 = pagerListData.getHasMoreData();
                        if (!z) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C1651970syu.LJIIIZ(hasMoreData2, Boolean.valueOf(z2));
                        if (!z) {
                            InterfaceC21118117do<PagerListData, ItemListData> itemDataList2 = pagerListData.getItemDataList();
                            ItemListData itemListData2 = new ItemListData();
                            new C1651970syu(0);
                            C1651970syu.LJIIIZ(itemListData2.getItemDataType(), ItemDataType.BOTTOM_LOADING);
                            C1651970syu.LIZJ(itemDataList2, itemListData2);
                        }
                        if (!mVIState3.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i9);
                        }
                    } finally {
                        if (!mVIState3.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i9);
                        }
                    }
                }
                i9 = i10;
            }
            return;
        }
        if (C1646760sqV.LJI() && (!this.Z.LIZ(i).isEmpty())) {
            AbstractC21117617dj abstractC21117617dj2 = (AbstractC21117617dj) giftVerticalState.getPanelList();
            int i11 = 0;
            for (Object obj4 : (Iterable) abstractC21117617dj2.LIZJ()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MVIState mVIState4 = (MVIState) obj4;
                InterfaceC21118517ds<PagerListData, Integer> tabType3 = ((PagerListData) mVIState4).getTabType();
                c1651970syu.getClass();
                if (((Number) AbstractC1652570szs.LIZIZ(tabType3)).intValue() == i) {
                    try {
                        new C1651970syu(0);
                        InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData3 = ((PagerListData) mVIState4).getTopicPagerListData();
                        int i13 = 0;
                        for (Object obj5 : ((C21117817dl) topicPagerListData3).LIZJ()) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            MVIState mVIState5 = (MVIState) obj5;
                            if (((Number) AbstractC1652570szs.LIZIZ(((TopicPagerListData) mVIState5).getTopicId())).intValue() == i2) {
                                try {
                                    new C1651970syu(0);
                                    C1651970syu.LJIIIZ(((TopicPagerListData) mVIState5).getHasMoreData(), Boolean.FALSE);
                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData3).LIZJ()).LJ(i13);
                                    }
                                } catch (Throwable th2) {
                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData3).LIZJ()).LJ(i13);
                                    }
                                    throw th2;
                                }
                            }
                            i13 = i14;
                        }
                        if (!mVIState4.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj2.LIZJ()).LJ(i11);
                        }
                    } finally {
                        if (!mVIState4.modifiedProperties.isEmpty()) {
                            ((C21120317eA) abstractC21117617dj2.LIZJ()).LJ(i11);
                        }
                    }
                }
                i11 = i12;
            }
            return;
        }
        AbstractC21117617dj abstractC21117617dj3 = (AbstractC21117617dj) giftVerticalState.getPanelList();
        i3 = 0;
        for (Object obj6 : (Iterable) abstractC21117617dj3.LIZJ()) {
            int i15 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            mVIState = (MVIState) obj6;
            InterfaceC21118517ds<PagerListData, Integer> tabType4 = ((PagerListData) mVIState).getTabType();
            c1651970syu.getClass();
            if (((Number) AbstractC1652570szs.LIZIZ(tabType4)).intValue() == i) {
                try {
                    new C1651970syu(0);
                    C1651970syu.LJIIIZ(((PagerListData) mVIState).getHasMoreData(), Boolean.FALSE);
                    if (!mVIState.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj3.LIZJ()).LJ(i3);
                    }
                } finally {
                    if (!mVIState.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj3.LIZJ()).LJ(i3);
                    }
                }
            }
            i3 = i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(X.C1651970syu r20, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r21, int r22, boolean r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJLIIIIJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, boolean, java.lang.String):void");
    }

    public final void LJJLIIIJJI(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, boolean z, String str) {
        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
        c1651970syu.getClass();
        if (i != ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue()) {
            LJJIZ(c1651970syu, giftVerticalState, ClearGiftSource.ChangeTab);
            LJJLIIIIJ(c1651970syu, giftVerticalState, i, z, str);
        }
    }

    public final void LJJLIIIJILLIZJL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, TopicChangeSource topicChangeSource, boolean z) {
        if (i2 != -1) {
            InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
            c1651970syu.getClass();
            if (i2 < AbstractC1652570szs.LIZ(panelList)) {
                if (i != -1) {
                    AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
                    InterfaceC21118117do<GiftVerticalState, PagerListData> panelList2 = giftVerticalState.getPanelList();
                    abstractC1652570szs.getClass();
                    if (i < AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(panelList2, i2)).getTopicPagerListData())) {
                        AbstractC1652570szs abstractC1652570szs2 = c1651970syu.LIZIZ;
                        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList3 = giftVerticalState.getPanelList();
                        abstractC1652570szs2.getClass();
                        int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(((PagerListData) AbstractC1652270szO.LIZLLL(panelList3, i2)).getCurrentTopicPagerPosition())).intValue();
                        AbstractC1652570szs abstractC1652570szs3 = c1651970syu.LIZIZ;
                        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList4 = giftVerticalState.getPanelList();
                        abstractC1652570szs3.getClass();
                        int iIntValue2 = ((Number) AbstractC1652570szs.LIZIZ(((TopicPagerListData) AbstractC1652270szO.LIZLLL(((PagerListData) AbstractC1652270szO.LIZLLL(panelList4, i2)).getTopicPagerListData(), i)).getTopicId())).intValue();
                        if (i != iIntValue) {
                            LJJIZ(c1651970syu, giftVerticalState, ClearGiftSource.ChangeTopicPage);
                            LJJIL(c1651970syu, giftVerticalState);
                            C1652550szq c1652550szqLJFF = C1651970syu.LJFF(giftVerticalState.getPanelList(), i2);
                            AbstractC1652570szs abstractC1652570szs4 = c1652550szqLJFF.LIZIZ;
                            InterfaceC21118517ds<PagerListData, Integer> currentTopicPagerPosition = ((PagerListData) c1652550szqLJFF.LIZ).getCurrentTopicPagerPosition();
                            Integer numValueOf = Integer.valueOf(i);
                            abstractC1652570szs4.getClass();
                            C1651970syu.LJIIIZ(currentTopicPagerPosition, numValueOf);
                            C1652550szq c1652550szqLJFF2 = C1651970syu.LJFF(giftVerticalState.getPanelList(), i2);
                            AbstractC1652570szs abstractC1652570szs5 = c1652550szqLJFF2.LIZIZ;
                            InterfaceC21118517ds<PagerListData, Long> selectedTopicId = ((PagerListData) c1652550szqLJFF2.LIZ).getSelectedTopicId();
                            long j = iIntValue2;
                            Long lValueOf = Long.valueOf(j);
                            abstractC1652570szs5.getClass();
                            C1651970syu.LJIIIZ(selectedTopicId, lValueOf);
                            if (topicChangeSource == TopicChangeSource.SLIDE) {
                                this.f6505Y.selectTopic(j, i2);
                            }
                            if (z) {
                                LJJIIJZLJL(new ChangeTopicViewPagerPositionEffect(i));
                            }
                            IntRange intRange = new IntRange(-1, -1);
                            IntRange intRange2 = (IntRange) ((LinkedHashMap) this.v2).get(Integer.valueOf(i2));
                            if (intRange2 == null) {
                                intRange2 = new IntRange(-1, -1);
                            }
                            LJJJZ(c1651970syu, giftVerticalState, i2, intRange, intRange2, i, false);
                            return;
                        }
                        return;
                    }
                }
                if (topicChangeSource == TopicChangeSource.SLIDE) {
                    this.f6505Y.selectTopic(-1L, i2);
                }
                C1652550szq c1652550szqLJFF3 = C1651970syu.LJFF(giftVerticalState.getPanelList(), i2);
                AbstractC1652570szs abstractC1652570szs6 = c1652550szqLJFF3.LIZIZ;
                InterfaceC21118517ds<PagerListData, Integer> currentTopicPagerPosition2 = ((PagerListData) c1652550szqLJFF3.LIZ).getCurrentTopicPagerPosition();
                abstractC1652570szs6.getClass();
                C1651970syu.LJIIIZ(currentTopicPagerPosition2, -1);
                C1652550szq c1652550szqLJFF4 = C1651970syu.LJFF(giftVerticalState.getPanelList(), i2);
                AbstractC1652570szs abstractC1652570szs7 = c1652550szqLJFF4.LIZIZ;
                InterfaceC21118517ds<PagerListData, Long> selectedTopicId2 = ((PagerListData) c1652550szqLJFF4.LIZ).getSelectedTopicId();
                abstractC1652570szs7.getClass();
                C1651970syu.LJIIIZ(selectedTopicId2, -1L);
            }
        }
    }

    public final void LJJJJIZL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, List<? extends IGift> list, boolean z) throws Throwable {
        int iLIZ;
        Object objLJFF;
        boolean z2;
        InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData;
        int i3;
        MVIState mVIState;
        ItemListData itemListDataPoll;
        if (list.isEmpty()) {
            return;
        }
        int i4 = 0;
        if (!z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((((IGift) obj).getReqExtraType() & 1) == 1) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((IGift) it.next()).getId()));
            }
            if (!arrayList2.isEmpty()) {
                this.b1.LIZ();
                this.I.LJJ(arrayList2, "incrementalUpdateList", null, AFLambdaS330S0000000_32.get$arr$(139));
            }
        }
        this.T.LJIILIIL();
        String idString = this.V0.h.getIdString();
        LongSparseArray<IGift> longSparseArray = new LongSparseArray<>();
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
        int i5 = 0;
        for (Object obj2 : (Iterable) abstractC21117617dj.LIZJ()) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MVIState mVIState2 = (MVIState) obj2;
            InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) mVIState2).getTabType();
            c1651970syu.getClass();
            if (((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue() == i) {
                try {
                    new C1651970syu(i4);
                    PagerListData pagerListData = (PagerListData) mVIState2;
                    ArrayList arrayList3 = new ArrayList();
                    int size = list.size();
                    if (!z) {
                        iLIZ = AbstractC1652570szs.LIZ(pagerListData.getItemDataList());
                    } else {
                        iLIZ = 0;
                    }
                    int i7 = 0;
                    for (IGift iGift : list) {
                        i7++;
                        int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(pagerListData.getTabType())).intValue();
                        C1649250suW c1649250suW = this.V0;
                        try {
                            arrayList3.add(C1651830syg.LJIILJJIL(iGift, new C1651860syj(iGift, 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862), iIntValue, idString, c1649250suW.i, this.I, this.R, this.T, this.G2, this.H1, c1649250suW, this.C1, this.f6503O, this.z, this.N, this.H0, i7 + iLIZ, size + iLIZ));
                            longSparseArray.append(iGift.getId(), iGift);
                        } catch (Throwable th) {
                            th = th;
                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i5);
                            }
                            throw th;
                        }
                    }
                    this.L.LIZ(longSparseArray);
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647370srU.class);
                    } else {
                        objLJFF = null;
                    }
                    C1647370srU c1647370srU = (C1647370srU) objLJFF;
                    if (c1647370srU != null && c1647370srU.LJIIIIZZ()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    if (arrayList3.size() != 0) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C1651860syj c1651860syj = (C1651860syj) it2.next();
                            GiftPanelViewPreloadService giftPanelViewPreloadService = this.P;
                            if (GiftPanelViewPreloadService.k) {
                                giftPanelViewPreloadService.getClass();
                                HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
                                itemListDataPoll = (ItemListData) GiftPreloadManager.LIZ(C1650780swz.LIZJ);
                            } else {
                                itemListDataPoll = giftPanelViewPreloadService.i.poll();
                            }
                            if (itemListDataPoll == null) {
                                itemListDataPoll = new ItemListData();
                            }
                            new C1651970syu(0);
                            C1651970syu.LJIIIZ(itemListDataPoll.getItemData(), c1651860syj);
                            if (c1651860syj.LJ) {
                                C1652130szA c1652130szA = c1651860syj.LJI;
                                if (c1652130szA.LIZIZ == 0 && c1652130szA.LJFF != 4) {
                                    C1651970syu.LJIIIZ(itemListDataPoll.getVisualStatus(), Integer.valueOf(((Number) AbstractC1652570szs.LIZIZ(itemListDataPoll.getVisualStatus())).intValue() | VisualStatus.INSTANCE.getDISABLE()));
                                }
                            }
                            if (C1649690svE.LJ(c1651860syj.LIZ)) {
                                C1651970syu.LJIIIZ(itemListDataPoll.getVisualStatus(), Integer.valueOf(((Number) AbstractC1652570szs.LIZIZ(itemListDataPoll.getVisualStatus())).intValue() | VisualStatus.INSTANCE.getLOCK()));
                            }
                            if (C1649690svE.LJFF(c1651860syj.LIZ)) {
                                C1651970syu.LJIIIZ(itemListDataPoll.getVisualStatus(), Integer.valueOf(((Number) AbstractC1652570szs.LIZIZ(itemListDataPoll.getVisualStatus())).intValue() | VisualStatus.INSTANCE.getLOCK_NORMAL()));
                            }
                            if (!c1651860syj.LJ && C1641980sin.LIZJ(idString, z2, this.y1, this.C1.getAnchorId())) {
                                C1651970syu.LJIIIZ(itemListDataPoll.getVisualStatus(), Integer.valueOf(((Number) AbstractC1652570szs.LIZIZ(itemListDataPoll.getVisualStatus())).intValue() | VisualStatus.INSTANCE.getBAN()));
                            }
                            arrayList4.add(itemListDataPoll);
                        }
                    }
                    if (z) {
                        if (C1646760sqV.LJI() && (!this.Z.LIZ(i).isEmpty())) {
                            topicPagerListData = pagerListData.getTopicPagerListData();
                            i3 = 0;
                            for (Object obj3 : ((C21117817dl) topicPagerListData).LIZJ()) {
                                int i8 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                mVIState = (MVIState) obj3;
                                if (((Number) AbstractC1652570szs.LIZIZ(((TopicPagerListData) mVIState).getTopicId())).intValue() == i2) {
                                    try {
                                        new C1651970syu(0);
                                        C1651970syu.LJII(((TopicPagerListData) mVIState).getItemDataList(), arrayList4);
                                        if (!mVIState.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i3);
                                        }
                                    } finally {
                                    }
                                }
                                i3 = i8;
                            }
                        } else {
                            C1651970syu.LJII(pagerListData.getItemDataList(), arrayList4);
                        }
                    } else if (C1646760sqV.LJI() && (!this.Z.LIZ(i).isEmpty())) {
                        topicPagerListData = pagerListData.getTopicPagerListData();
                        int i9 = 0;
                        for (Object obj4 : ((C21117817dl) topicPagerListData).LIZJ()) {
                            int i10 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            mVIState = (MVIState) obj4;
                            if (((Number) AbstractC1652570szs.LIZIZ(((TopicPagerListData) mVIState).getTopicId())).intValue() == i2) {
                                try {
                                    new C1651970syu(0);
                                    C1651970syu.LIZLLL(((TopicPagerListData) mVIState).getItemDataList(), arrayList4);
                                    if (!mVIState.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i3);
                                    }
                                } finally {
                                }
                            }
                            i9 = i10;
                        }
                    } else {
                        C1651970syu.LIZLLL(pagerListData.getItemDataList(), arrayList4);
                    }
                    if (!mVIState2.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i5);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            i4 = 0;
            i5 = i6;
        }
    }

    public final void LJJJZ(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState state, int i, IntRange intRange, IntRange currentRange, int i2, boolean z) {
        int iIntValue;
        int i3 = -1;
        if (Intrinsics.areEqual(currentRange, new IntRange(-1, -1))) {
            return;
        }
        this.C.LJFF(currentRange);
        C1651850syi c1651850syi = this.u2;
        c1651850syi.getClass();
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(currentRange, "currentRange");
        IntProgression intProgression = (IntProgression) ((LinkedHashMap) c1651850syi.LIZLLL).get(Integer.valueOf(i));
        if (intProgression == null) {
            c1651850syi.LIZLLL.put(Integer.valueOf(i), currentRange);
        } else {
            c1651850syi.LIZLLL.put(Integer.valueOf(i), new IntRange(Math.min(currentRange.getFirst(), intProgression.getFirst()), Math.max(currentRange.getLast(), intProgression.getLast())));
        }
        if (C1651950sys.LIZ(intRange, currentRange).isEmpty()) {
            this.u2.LIZJ(c1651970syu, intRange);
        } else {
            C1651850syi c1651850syi2 = this.u2;
            Set<Integer> diffShowRange = C1651950sys.LIZ(intRange, currentRange);
            c1651850syi2.getClass();
            Intrinsics.checkNotNullParameter(diffShowRange, "diffShowRange");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<Integer> it = diffShowRange.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (((LinkedHashMap) c1651850syi2.LJFF).get(Integer.valueOf(iIntValue2)) != null) {
                    AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
                    InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = state.getPanelList();
                    abstractC1652570szs.getClass();
                    if (AbstractC1652570szs.LIZ(panelList) > i) {
                        InterfaceC21118117do<PagerListData, ItemListData> itemDataList = ((PagerListData) AbstractC1652270szO.LIZLLL(state.getPanelList(), i)).getItemDataList();
                        if (AbstractC1652570szs.LIZ(itemDataList) > iIntValue2 && itemDataList != null && iIntValue2 > i3) {
                            C1651860syj c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(((ItemListData) AbstractC1652270szO.LIZLLL(itemDataList, iIntValue2)).getItemData());
                            C1645770sou c1645770sou = c1651850syi2.LIZ;
                            long j = c1651860syj.LIZIZ;
                            boolean z2 = !c1651860syj.LJ;
                            Integer num = (Integer) ((LinkedHashMap) c1651850syi2.LIZIZ.d).get(Integer.valueOf(i));
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            boolean zLIZ = C1649600sv5.LIZ(c1651860syj);
                            Object obj = ((LinkedHashMap) c1651850syi2.LJFF).get(Integer.valueOf(iIntValue2));
                            Intrinsics.checkNotNull(obj);
                            c1645770sou.LJJJJ(j, z2, iIntValue, i, iIntValue2, zLIZ, ((Number) obj).longValue(), System.currentTimeMillis(), c1651850syi2.LIZJ.invoke(Integer.valueOf(i)).intValue());
                        }
                        AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(state.getPanelList(), i)).getCounterDataList());
                        AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(state.getPanelList(), i)).getTopicPagerListData());
                    }
                    linkedHashSet.add(Integer.valueOf(iIntValue2));
                } else {
                    linkedHashMap.put(Integer.valueOf(iIntValue2), Long.valueOf(System.currentTimeMillis()));
                }
                i3 = -1;
            }
            for (Map.Entry entry : ((LinkedHashMap) c1651850syi2.LJFF).entrySet()) {
                int iIntValue3 = ((Number) entry.getKey()).intValue();
                long jLongValue = ((Number) entry.getValue()).longValue();
                if (!linkedHashSet.contains(Integer.valueOf(iIntValue3))) {
                    linkedHashMap.put(Integer.valueOf(iIntValue3), Long.valueOf(jLongValue));
                }
            }
            ((LinkedHashMap) c1651850syi2.LJFF).clear();
            c1651850syi2.LJFF.putAll(linkedHashMap);
        }
        LJJJJLL(this, c1651970syu, state, i, C1651950sys.LIZIZ(intRange, currentRange), currentRange, 0, i2, z, 16);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0372 A[Catch: all -> 0x039f, TRY_ENTER, TryCatch #5 {all -> 0x039f, blocks: (B:5:0x0033, B:8:0x0046, B:10:0x0050, B:12:0x006e, B:14:0x0078, B:16:0x0086, B:18:0x0090, B:19:0x009b, B:48:0x0161, B:50:0x016b, B:58:0x01c6, B:60:0x01d0, B:113:0x0372, B:115:0x037c, B:117:0x0389, B:119:0x0393, B:120:0x039e, B:21:0x009e, B:23:0x00a8, B:31:0x0103, B:33:0x010d, B:39:0x0131, B:41:0x013b, B:43:0x0149, B:45:0x0153, B:46:0x015e, B:11:0x0066, B:24:0x00be, B:26:0x00d0, B:28:0x00ee, B:30:0x00f8, B:35:0x011b, B:37:0x0125, B:38:0x0130, B:27:0x00e6, B:51:0x0181, B:53:0x0193, B:55:0x01b1, B:57:0x01bb, B:109:0x035c, B:111:0x0366, B:112:0x0371, B:54:0x01a9), top: B:138:0x0033, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0193 A[Catch: all -> 0x0388, TRY_LEAVE, TryCatch #2 {all -> 0x0388, blocks: (B:51:0x0181, B:53:0x0193, B:55:0x01b1, B:57:0x01bb, B:109:0x035c, B:111:0x0366, B:112:0x0371, B:54:0x01a9), top: B:133:0x0181, outer: #5, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f0 A[DONT_GENERATE, PHI: r4
      0x01f0: PHI (r4v7 com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) = 
      (r4v6 com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData)
      (r4v12 com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData)
     binds: [B:65:0x01ee, B:62:0x01e3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLI(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r29, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r30, int r31, int r32, int r33, int r34, int r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJLI(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, int, int, int, int):void");
    }

    public final void LJJLL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, C1651860syj c1651860syj, C1652290szQ c1652290szQ, C1652520szn c1652520szn, C1644440sml c1644440sml) {
        int buffLevel;
        long configId;
        DIYGiftCardInfo dIYGiftCardInfo;
        IGiftBuffInfo iGiftBuffInfo;
        IGiftBuffInfo iGiftBuffInfo2;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
        InterfaceC21118517ds<GiftVerticalState, Integer> currentPagePosition = giftVerticalState.getCurrentPagePosition();
        c1651970syu.getClass();
        C1652550szq c1652550szqLJFF = C1651970syu.LJFF(panelList, ((Number) AbstractC1652570szs.LIZIZ(currentPagePosition)).intValue());
        C1651970syu<T> c1651970syu2 = c1652550szqLJFF.LIZIZ;
        InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) c1652550szqLJFF.LIZ).getTabType();
        c1651970syu2.getClass();
        int iIntValue = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
        C1652550szq c1652550szqLJFF2 = C1651970syu.LJFF(giftVerticalState.getPanelList(), ((Number) AbstractC1652570szs.LIZIZ(giftVerticalState.getCurrentPagePosition())).intValue());
        C1651970syu<T> c1651970syu3 = c1652550szqLJFF2.LIZIZ;
        InterfaceC21118517ds<PagerListData, Long> selectedTopicId = ((PagerListData) c1652550szqLJFF2.LIZ).getSelectedTopicId();
        c1651970syu3.getClass();
        String strLIZIZ = this.Z.LIZIZ(iIntValue, ((Number) AbstractC1652570szs.LIZIZ(selectedTopicId)).longValue());
        int iLJFF = C1651830syg.LJFF(c1651860syj, this.W);
        if (c1651860syj != null) {
            ArrayList<PluginInfo> arrayListLJFF = null;
            DIYGiftCardInfo dIYGiftCardInfo2 = null;
            arrayListLJFF = null;
            if (iLJFF > 1) {
                if (C1646450sq0.LJI()) {
                    C1649020su9 c1649020su9 = this.v;
                    if (c1652290szQ != null) {
                        iGiftBuffInfo2 = c1652290szQ.LIZ;
                    } else {
                        iGiftBuffInfo2 = null;
                    }
                    if (c1652520szn != null) {
                        dIYGiftCardInfo2 = c1652520szn.LIZ;
                    }
                    c1649020su9.LIZIZ(iLJFF, c1651860syj, c1644440sml, iGiftBuffInfo2, dIYGiftCardInfo2, strLIZIZ, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.I, this.H0, this.V3), AFLambdaS351S0000000_53.get$arr$(8));
                    return;
                }
                this.v.LIZ(iLJFF, c1651860syj, c1644440sml, strLIZIZ, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.I, this.H0, this.V3), AFLambdaS351S0000000_53.get$arr$(9));
                return;
            }
            C1649020su9 c1649020su92 = this.v;
            boolean z = false;
            if (c1652290szQ != null && (iGiftBuffInfo = c1652290szQ.LIZ) != null) {
                buffLevel = iGiftBuffInfo.getBuffLevel();
            } else {
                buffLevel = 0;
            }
            if (c1652520szn != null) {
                DIYGiftCardInfo dIYGiftCardInfo3 = c1652520szn.LIZ;
                if (dIYGiftCardInfo3 != null) {
                    arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo3);
                }
                z = true;
            }
            ALambdaS317S0300000_43 aLambdaS317S0300000_43 = new ALambdaS317S0300000_43(this, (GiftMVIVerticalListViewModel) c1651970syu, (C1651970syu<GiftVerticalState>) giftVerticalState, (GiftVerticalState) 3);
            if (c1652520szn != null && (dIYGiftCardInfo = c1652520szn.LIZ) != null) {
                configId = dIYGiftCardInfo.getConfigId();
            } else {
                configId = 0;
            }
            c1649020su92.LIZLLL(i, i2, c1651860syj, buffLevel, arrayListLJFF, z, aLambdaS317S0300000_43, configId, iIntValue, c1644440sml, this.C.u, strLIZIZ, C1651830syg.LJIIIIZZ(c1651860syj.LIZIZ, this.I, this.H0, this.V3));
        }
    }

    public final void LJJLI(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, int i, int i2, int i3, int i4, int i5, C1651860syj c1651860syj, C1644440sml c1644440sml) throws Throwable {
        IGift iGift;
        InterfaceC21118617dt<GiftVerticalState, GiftComboState> comboState = giftVerticalState.getComboState();
        c1651970syu.getClass();
        int iIntValue = i5 - ((Number) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(comboState)).getComboNum())).intValue();
        if (c1651860syj != null && c1651860syj.LJ) {
            C1652130szA c1652130szA = c1651860syj.LJI;
            if (c1652130szA.LJFF != 4 && c1652130szA.LIZIZ < 1) {
                LJJIIJZLJL(new ShowProbCountErrorTipsEffect());
                return;
            }
        }
        LJJLJ(c1651970syu, giftVerticalState, i, i2, iIntValue);
        InterfaceC21117017dd comboState2 = giftVerticalState.getComboState();
        new C1651970syu(0);
        GiftComboState giftComboState = (GiftComboState) ((AbstractC21117617dj) comboState2).LIZJ();
        C1651970syu.LJIIIZ(giftComboState.getComboNum(), Integer.valueOf(i5));
        C1651970syu.LJIIIZ(giftComboState.getComboStatus(), ComboState.ON_LONG_CLICK);
        C1651970syu.LJIIIZ(giftComboState.getPositionX(), Integer.valueOf(i3));
        C1651970syu.LJIIIZ(giftComboState.getPositionY(), Integer.valueOf(i4));
        IGift iGift2 = null;
        if (C1646450sq0.LJII().LIZJ()) {
            IGiftBuffInfo iGiftBuffInfoLJIIJJI = this.T.LJIIJJI();
            if (c1651860syj != null) {
                iGift = c1651860syj.LIZ;
            } else {
                iGift = null;
            }
            this.V1 = GiftBuffCardHelper.Companion.LJII(iGiftBuffInfoLJIIJJI, iGift);
        }
        if (C1646450sq0.LJII().LIZLLL()) {
            DIYGiftCardInfo dIYGiftCardInfoLJIIIIZZ = this.T.LJIIIIZZ();
            if (c1651860syj != null) {
                iGift2 = c1651860syj.LIZ;
            }
            this.b2 = GiftBuffCardHelper.Companion.LJIIIIZZ(dIYGiftCardInfoLJIIIIZZ, iGift2);
        }
        LJJLL(c1651970syu, giftVerticalState, iIntValue, 3, c1651860syj, this.V1, this.b2, c1644440sml);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v145, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v98, types: [T, java.lang.Object] */
    public final void LJJZ(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, final int i, final int i2, boolean z, SelectedStatus selectedStatus, int i3, int i4, final int i5, final int i6) {
        boolean zIsValid;
        long id;
        String name;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtFl1;
        String name2;
        IGift iGift;
        boolean z2;
        IGiftExposureAnimInfo giftExposureAnimInfo;
        GiftExtraInfo giftExtraInfoLJIIJ;
        SeriesGiftsInfo seriesGift;
        IGift iGift2;
        IGift iGift3;
        IImageModel dynamicImgForSelected;
        IGift iGift4;
        IGift iGift5;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = giftVerticalState.getPanelList();
        c1651970syu.getClass();
        if (AbstractC1652570szs.LIZ(panelList) > i) {
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
            MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
            try {
                new C1651970syu(0);
                PagerListData pagerListData = (PagerListData) mVIState;
                if (i3 != -1) {
                    if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > i3) {
                        InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                        MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(i3);
                        try {
                            new C1651970syu(0);
                            CounterData counterData = (CounterData) mVIState2;
                            if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > i2) {
                                InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(i2);
                                try {
                                    new C1651970syu(0);
                                    objectRef.element = AbstractC1652570szs.LIZIZ(((ItemListData) mVIState3).getItemData());
                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(i2);
                                    }
                                } catch (Throwable th) {
                                    if (!mVIState3.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(i2);
                                    }
                                    throw th;
                                }
                            }
                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(i3);
                            }
                        } catch (Throwable th2) {
                            if (!mVIState2.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(i3);
                            }
                            throw th2;
                        }
                    }
                } else if (i4 != -1) {
                    if (AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData()) > i4) {
                        InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                        MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(i4);
                        try {
                            new C1651970syu(0);
                            TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                            if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > i2) {
                                InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(i2);
                                try {
                                    new C1651970syu(0);
                                    objectRef.element = AbstractC1652570szs.LIZIZ(((ItemListData) mVIState5).getItemData());
                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(i2);
                                    }
                                } catch (Throwable th3) {
                                    if (!mVIState5.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(i2);
                                    }
                                    throw th3;
                                }
                            }
                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i4);
                            }
                        } catch (Throwable th4) {
                            if (!mVIState4.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(i4);
                            }
                            throw th4;
                        }
                    }
                } else if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > i2) {
                    InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                    MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(i2);
                    try {
                        new C1651970syu(0);
                        objectRef.element = AbstractC1652570szs.LIZIZ(((ItemListData) mVIState6).getItemData());
                        if (!mVIState6.modifiedProperties.isEmpty()) {
                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(i2);
                        }
                    } catch (Throwable th5) {
                        if (!mVIState6.modifiedProperties.isEmpty()) {
                            ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(i2);
                        }
                        throw th5;
                    }
                }
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
        C1651860syj c1651860syj = (C1651860syj) objectRef.element;
        if (c1651860syj != null && (iGift5 = c1651860syj.LIZ) != null && iGift5.getType() == 3) {
            return;
        }
        C1651860syj c1651860syj2 = (C1651860syj) objectRef.element;
        if (c1651860syj2 != null && (iGift4 = c1651860syj2.LIZ) != null && iGift4.getBizType() == 2) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        C1652550szq c1652550szqLJFF = C1651970syu.LJFF(giftVerticalState.getPanelList(), i);
        AbstractC1652570szs abstractC1652570szs = c1652550szqLJFF.LIZIZ;
        InterfaceC21118517ds<PagerListData, Integer> tabType = ((PagerListData) c1652550szqLJFF.LIZ).getTabType();
        abstractC1652570szs.getClass();
        intRef.element = ((Number) AbstractC1652570szs.LIZIZ(tabType)).intValue();
        C1651860syj c1651860syj3 = (C1651860syj) objectRef.element;
        if (c1651860syj3 != null && (iGift3 = c1651860syj3.LIZ) != null && (dynamicImgForSelected = iGift3.getDynamicImgForSelected()) != null) {
            zIsValid = dynamicImgForSelected.isValid();
        } else {
            zIsValid = false;
        }
        C1651860syj c1651860syj4 = (C1651860syj) objectRef.element;
        if (c1651860syj4 != null && (iGift2 = c1651860syj4.LIZ) != null) {
            id = iGift2.getId();
        } else {
            id = -1;
        }
        SelectedStatus selectedStatus2 = SelectedStatus.SERIES_CARD;
        if (selectedStatus == selectedStatus2 && id > 0 && (giftExtraInfoLJIIJ = this.I.LJIIJ(id)) != null && (seriesGift = giftExtraInfoLJIIJ.getSeriesGift()) != null) {
            name = seriesGift.getName();
        } else {
            name = null;
        }
        C1652550szq c1652550szqLJFF2 = C1651970syu.LJFF(giftVerticalState.getPanelList(), i);
        AbstractC1652570szs abstractC1652570szs2 = c1652550szqLJFF2.LIZIZ;
        InterfaceC21118517ds<PagerListData, Long> selectedTopicId = ((PagerListData) c1652550szqLJFF2.LIZ).getSelectedTopicId();
        abstractC1652570szs2.getClass();
        final String strLIZIZ = this.Z.LIZIZ(intRef.element, ((Number) AbstractC1652570szs.LIZIZ(selectedTopicId)).longValue());
        if (!z) {
            C1645770sou c1645770sou = this.C;
            C1651860syj c1651860syj5 = (C1651860syj) objectRef.element;
            IBaseUser iBaseUser = this.V0.h;
            int i7 = intRef.element;
            int iLJJJIL = LJJJIL(i);
            if (selectedStatus == selectedStatus2) {
                z2 = true;
            } else {
                z2 = false;
            }
            GiftExtraInfo giftExtraInfoLJIIJ2 = this.I.LJIIJ(id);
            if (giftExtraInfoLJIIJ2 != null) {
                giftExposureAnimInfo = giftExtraInfoLJIIJ2.getGiftExposureAnimInfo();
            } else {
                giftExposureAnimInfo = null;
            }
            c1645770sou.LJJIZ(c1651860syj5, i2, iBaseUser, zIsValid, i7, i, iLJJJIL, name, z2, giftExposureAnimInfo, i5, i6, strLIZIZ, this.V3, false, "", "");
            return;
        }
        if (this.y2) {
            return;
        }
        this.y2 = true;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtFl1 = giftContextLIZIZ.fl1()) != null && interfaceC1162204ZtFl1.getValue().longValue() == 0) {
            interfaceC1162204ZtFl1.setValue(Long.valueOf(System.currentTimeMillis()));
            GiftPanelMonitorService giftPanelMonitorService = this.D;
            C1651860syj c1651860syj6 = (C1651860syj) objectRef.element;
            if (c1651860syj6 == null || (iGift = c1651860syj6.LIZ) == null || (name2 = iGift.getName()) == null) {
                name2 = "";
            }
            int i8 = intRef.element;
            int iLIZ = AbstractC1652570szs.LIZ(giftVerticalState.getPanelList());
            giftPanelMonitorService.getClass();
            C1650730swu c1650730swu = new C1650730swu(id, i2, i5, i, i8);
            giftPanelMonitorService.I = c1650730swu;
            HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
            GiftPreloadManager.LIZIZ(new C1649980svh(c1650730swu));
            giftPanelMonitorService.F.put("default_gift_position", String.valueOf(i2));
            giftPanelMonitorService.F.put("default_gift_row", String.valueOf(i5));
            giftPanelMonitorService.F.put("default_gift_name", name2);
            giftPanelMonitorService.F.put("default_tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i8));
            giftPanelMonitorService.F.put("tab_count", String.valueOf(iLIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDefaultGiftSelected ");
            sb.append(giftPanelMonitorService.F);
            C21223317um.LIZ("ttlive_gift_panel_metrics", StringBuilderCache.release(sb));
        }
        C21201417rF.LIZ.getClass();
        final boolean z3 = zIsValid;
        final long j = id;
        C02GX.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$sendGiftPreviewLog$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IGiftExposureAnimInfo giftExposureAnimInfo2;
                GiftMVIVerticalListViewModel giftMVIVerticalListViewModel = this.this$0;
                C1645770sou c1645770sou2 = giftMVIVerticalListViewModel.C;
                C1651860syj c1651860syj7 = objectRef.element;
                int i9 = intRef.element;
                int i10 = i2;
                IBaseUser iBaseUser2 = giftMVIVerticalListViewModel.V0.h;
                boolean z4 = z3;
                int i11 = i;
                int iLJJJIL2 = giftMVIVerticalListViewModel.LJJJIL(i11);
                GiftExtraInfo giftExtraInfoLJIIJ3 = this.this$0.I.LJIIJ(j);
                if (giftExtraInfoLJIIJ3 != null) {
                    giftExposureAnimInfo2 = giftExtraInfoLJIIJ3.getGiftExposureAnimInfo();
                } else {
                    giftExposureAnimInfo2 = null;
                }
                int i12 = i5;
                int i13 = i6;
                String str = strLIZIZ;
                GiftTopViewState.Mode currentTopViewMode = this.this$0.V3;
                c1645770sou2.getClass();
                Intrinsics.checkNotNullParameter(currentTopViewMode, "currentTopViewMode");
                if (c1651860syj7 != null) {
                    if (i12 == -1) {
                        i12 = (i10 / 4) + 1;
                    }
                    if (i13 == -1) {
                        i13 = (i10 % 4) + 1;
                    }
                    if (C1645650soi.LJIIIZ()) {
                        i13 = 5 - i13;
                    }
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("gift_row_location", String.valueOf(i12)), TuplesKt.to("gift_column_location", String.valueOf(i13)));
                    mapMutableMapOf.put("show_type", "call");
                    mapMutableMapOf.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i9));
                    mapMutableMapOf.put("gift_tab_from", String.valueOf(i9));
                    IRoom iRoom = c1645770sou2.r;
                    GiftPanelIconSource giftPanelIconSource = c1651860syj7.LJIILLIIL;
                    C1652330szU c1652330szU = c1651860syj7.LJIJI;
                    c1645770sou2.LJJLIIIIJ(iRoom, c1651860syj7, i10, iBaseUser2, z4, mapMutableMapOf, i9, i11, iLJJJIL2, giftPanelIconSource, c1652330szU.LIZ, c1652330szU.LIZIZ, giftExposureAnimInfo2, str, currentTopViewMode, c1651860syj7.LJIJJLI, false, "", "", c1651860syj7.LJJIFFI);
                }
                return Unit.INSTANCE;
            }
        }, C21201417rF.LIZ().getGiftPreviewLog());
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(final X.C1651970syu r48, final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r49, final int r50, final int r51, final int r52, final int r53, final int r54, final X.C1651860syj r55, final boolean r56, int r57, final X.C1644440sml r58) {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJZ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, int, int, int, int, X.0syj, boolean, int, X.0sml):void");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJIJL(GiftMVIVerticalListViewModel giftMVIVerticalListViewModel, C1651970syu c1651970syu, GiftVerticalState giftVerticalState, C1652300szR c1652300szR, int i, boolean z, String str, int i2, Boolean bool, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, int i3) {
        int unlock;
        boolean zBooleanValue;
        ImageType imageType;
        IImageModel iImageModel;
        String sendButtonText;
        int unlock2;
        boolean zBooleanValue2;
        ImageType imageType2;
        IImageModel iImageModel2;
        String sendButtonText2;
        int unlock3;
        boolean zBooleanValue3;
        ImageType imageType3;
        IImageModel iImageModel3;
        String sendButtonText3;
        IGiftBuffInfo iGiftBuffInfo2 = iGiftBuffInfo;
        DIYGiftCardInfo dIYGiftCardInfo2 = null;
        if ((i3 & 128) != 0) {
            iGiftBuffInfo2 = null;
        }
        if ((i3 & 256) == 0) {
            dIYGiftCardInfo2 = dIYGiftCardInfo;
        }
        giftMVIVerticalListViewModel.getClass();
        InterfaceC21102317bG interfaceC21102317bGLJIIJ = c1651970syu.LJIIJ(giftVerticalState);
        if (interfaceC21102317bGLJIIJ instanceof GiftListBusinessState.GiftSelected) {
            GiftListBusinessState.GiftSelected giftSelected = (GiftListBusinessState.GiftSelected) interfaceC21102317bGLJIIJ;
            int selectedPagePosition = giftSelected.getSelectedPagePosition();
            int selectedPosition = giftSelected.getSelectedPosition();
            int selectCounterPosition = giftSelected.getSelectCounterPosition();
            int topicPagerPosition = giftSelected.getTopicPagerPosition();
            if (AbstractC1652570szs.LIZ(giftVerticalState.getPanelList()) > selectedPagePosition) {
                AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftVerticalState.getPanelList();
                MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(selectedPagePosition);
                try {
                    new C1651970syu(0);
                    PagerListData pagerListData = (PagerListData) mVIState;
                    String str2 = "";
                    if (selectCounterPosition != -1) {
                        if (AbstractC1652570szs.LIZ(pagerListData.getCounterDataList()) > selectCounterPosition) {
                            InterfaceC21118117do<PagerListData, CounterData> counterDataList = pagerListData.getCounterDataList();
                            MVIState mVIState2 = (MVIState) ((C21117817dl) counterDataList).LIZJ().get(selectCounterPosition);
                            try {
                                new C1651970syu(0);
                                CounterData counterData = (CounterData) mVIState2;
                                if (AbstractC1652570szs.LIZ(counterData.getItemDataList()) > selectedPosition) {
                                    InterfaceC21118117do<CounterData, ItemListData> itemDataList = counterData.getItemDataList();
                                    MVIState mVIState3 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(selectedPosition);
                                    try {
                                        new C1651970syu(0);
                                        ItemListData itemListData = (ItemListData) mVIState3;
                                        if (z) {
                                            unlock3 = CardStatus.INSTANCE.getLOCK();
                                        } else {
                                            unlock3 = CardStatus.INSTANCE.getUNLOCK();
                                        }
                                        if (dIYGiftCardInfo2 != null && (sendButtonText3 = dIYGiftCardInfo2.getSendButtonText()) != null) {
                                            str2 = sendButtonText3;
                                        }
                                        if (bool == null) {
                                            zBooleanValue3 = false;
                                        } else {
                                            zBooleanValue3 = bool.booleanValue();
                                        }
                                        try {
                                            C1652180szF c1652180szF = new C1652180szF(unlock3, str, i2, str2, zBooleanValue3, null, null, C1651830syg.LJII(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZIZ, iGiftBuffInfo2, dIYGiftCardInfo2, giftMVIVerticalListViewModel.I), 96);
                                            if (c1652300szR == null || ((((imageType3 = c1652300szR.LIZ) == ImageType.ImageModel || imageType3 == ImageType.DynamicImage) && ((iImageModel3 = c1652300szR.LIZIZ) == null || !iImageModel3.isValid())) || (c1652300szR.LIZ == ImageType.BitMap && c1652300szR.LIZLLL == null))) {
                                                C1651970syu.LJIIIZ(itemListData.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()), TuplesKt.to(Integer.valueOf(i), new C1652300szR(null, ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData())).LIZ.getImage(), null, null, 13)), 0L, 0, 0, c1652180szF, 66060283));
                                            } else {
                                                C1651970syu.LJIIIZ(itemListData.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData()), TuplesKt.to(Integer.valueOf(i), c1652300szR), 0L, 0, 0, c1652180szF, 66060283));
                                            }
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(selectedPosition);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            if (!mVIState3.modifiedProperties.isEmpty()) {
                                                ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(selectedPosition);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                if (!mVIState2.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(selectCounterPosition);
                                }
                            } catch (Throwable th3) {
                                if (!mVIState2.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) counterDataList).LIZJ()).LJ(selectCounterPosition);
                                }
                                throw th3;
                            }
                        }
                    } else if (topicPagerPosition != -1) {
                        if (AbstractC1652570szs.LIZ(pagerListData.getTopicPagerListData()) > topicPagerPosition) {
                            InterfaceC21118117do<PagerListData, TopicPagerListData> topicPagerListData = pagerListData.getTopicPagerListData();
                            MVIState mVIState4 = (MVIState) ((C21117817dl) topicPagerListData).LIZJ().get(topicPagerPosition);
                            try {
                                new C1651970syu(0);
                                TopicPagerListData topicPagerListData2 = (TopicPagerListData) mVIState4;
                                if (AbstractC1652570szs.LIZ(topicPagerListData2.getItemDataList()) > selectedPosition) {
                                    InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList2 = topicPagerListData2.getItemDataList();
                                    MVIState mVIState5 = (MVIState) ((C21117817dl) itemDataList2).LIZJ().get(selectedPosition);
                                    try {
                                        new C1651970syu(0);
                                        ItemListData itemListData2 = (ItemListData) mVIState5;
                                        if (z) {
                                            unlock2 = CardStatus.INSTANCE.getLOCK();
                                        } else {
                                            unlock2 = CardStatus.INSTANCE.getUNLOCK();
                                        }
                                        if (dIYGiftCardInfo2 != null && (sendButtonText2 = dIYGiftCardInfo2.getSendButtonText()) != null) {
                                            str2 = sendButtonText2;
                                        }
                                        if (bool == null) {
                                            zBooleanValue2 = false;
                                        } else {
                                            zBooleanValue2 = bool.booleanValue();
                                        }
                                        C1652180szF c1652180szF2 = new C1652180szF(unlock2, str, i2, str2, zBooleanValue2, null, null, C1651830syg.LJII(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData())).LIZIZ, iGiftBuffInfo2, dIYGiftCardInfo2, giftMVIVerticalListViewModel.I), 96);
                                        if (c1652300szR == null || ((((imageType2 = c1652300szR.LIZ) == ImageType.ImageModel || imageType2 == ImageType.DynamicImage) && ((iImageModel2 = c1652300szR.LIZIZ) == null || !iImageModel2.isValid())) || (c1652300szR.LIZ == ImageType.BitMap && c1652300szR.LIZLLL == null))) {
                                            C1651970syu.LJIIIZ(itemListData2.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData()), TuplesKt.to(Integer.valueOf(i), new C1652300szR(null, ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData())).LIZ.getImage(), null, null, 13)), 0L, 0, 0, c1652180szF2, 66060283));
                                        } else {
                                            C1651970syu.LJIIIZ(itemListData2.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData()), TuplesKt.to(Integer.valueOf(i), c1652300szR), 0L, 0, 0, c1652180szF2, 66060283));
                                        }
                                        if (!mVIState5.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(selectedPosition);
                                        }
                                    } catch (Throwable th4) {
                                        if (!mVIState5.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList2).LIZJ()).LJ(selectedPosition);
                                        }
                                        throw th4;
                                    }
                                }
                                if (!mVIState4.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(topicPagerPosition);
                                }
                            } catch (Throwable th5) {
                                if (!mVIState4.modifiedProperties.isEmpty()) {
                                    ((C21120317eA) ((C21117817dl) topicPagerListData).LIZJ()).LJ(topicPagerPosition);
                                }
                                throw th5;
                            }
                        }
                    } else if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > selectedPosition) {
                        InterfaceC21118117do<PagerListData, ItemListData> itemDataList3 = pagerListData.getItemDataList();
                        MVIState mVIState6 = (MVIState) ((C21117817dl) itemDataList3).LIZJ().get(selectedPosition);
                        try {
                            new C1651970syu(0);
                            ItemListData itemListData3 = (ItemListData) mVIState6;
                            if (z) {
                                unlock = CardStatus.INSTANCE.getLOCK();
                            } else {
                                unlock = CardStatus.INSTANCE.getUNLOCK();
                            }
                            if (dIYGiftCardInfo2 != null && (sendButtonText = dIYGiftCardInfo2.getSendButtonText()) != null) {
                                str2 = sendButtonText;
                            }
                            if (bool == null) {
                                zBooleanValue = false;
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                            C1652180szF c1652180szF3 = new C1652180szF(unlock, str, i2, str2, zBooleanValue, null, null, C1651830syg.LJII(((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData())).LIZIZ, iGiftBuffInfo2, dIYGiftCardInfo2, giftMVIVerticalListViewModel.I), 96);
                            if (c1652300szR == null || ((((imageType = c1652300szR.LIZ) == ImageType.ImageModel || imageType == ImageType.DynamicImage) && ((iImageModel = c1652300szR.LIZIZ) == null || !iImageModel.isValid())) || (c1652300szR.LIZ == ImageType.BitMap && c1652300szR.LIZLLL == null))) {
                                C1651970syu.LJIIIZ(itemListData3.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData()), TuplesKt.to(Integer.valueOf(i), new C1652300szR(null, ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData())).LIZ.getImage(), null, null, 13)), 0L, 0, 0, c1652180szF3, 66060283));
                            } else {
                                C1651970syu.LJIIIZ(itemListData3.getItemData(), C1651860syj.LIZ((C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData()), TuplesKt.to(Integer.valueOf(i), c1652300szR), 0L, 0, 0, c1652180szF3, 66060283));
                            }
                            if (!mVIState6.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(selectedPosition);
                            }
                        } catch (Throwable th6) {
                            if (!mVIState6.modifiedProperties.isEmpty()) {
                                ((C21120317eA) ((C21117817dl) itemDataList3).LIZJ()).LJ(selectedPosition);
                            }
                            throw th6;
                        }
                    }
                } finally {
                    if (!mVIState.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(selectedPagePosition);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1651860syj LJJJJ(X.AbstractC1652270szO<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, ?> r38, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r39, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData r40, int r41, int r42, int r43, int r44, int r45, java.util.List<java.lang.Long> r46, java.lang.String r47, boolean r48, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r49, int r50) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel.LJJJJ(X.0szO, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData, int, int, int, int, int, java.util.List, java.lang.String, boolean, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, int):X.0syj");
    }

    public GiftMVIVerticalListViewModel(LocateGiftInfo locateGiftInfo, C1649020su9 panelSendGiftRepo, InterfaceC1642330sjM roomDataService, DataCenter dataCenter, C1647460srd internalScopeService, C1643770slg giftListService, PropListService propListService, C1651910syo giftTimerService, C1645770sou giftPanelLogService, GiftPanelMonitorService giftPanelMonitorService, C1647600srr openDialogService, C1646400spv sendPreCheckService, GiftReceiverRepoService receiverRepoService, C1647370srU allMicService, SendGiftService giftSendService, GiftExtraRepo giftExtraRepo, GiftConfirmService giftConfirmService, C1650530swa buffRepository, C1641400shr giftPanelListTempRepo, C1650010svk giftPreloaderService, GiftListPanelRepository listPanelRepository, InterfaceC1643320skx giftListRepository, GiftPanelViewPreloadService panelPreloadService, GiftDialogStateDataStore giftDialogStateDataStore, C1650130svw giftDIYDataStore, GiftListFilterService giftListFilterService, GiftCardDataStore cardDataStore, GiftMVICarnivalDataStore giftMVICarnivalDataStore, GiftListPagingService giftListPagingService, GiftGroupCardDataStore giftGroupCardDataStore, GiftDataStorageService dataStorageService, GiftTopicDataStore giftTopicDataStore, C1643860slp giftTopicRepo, GiftListSortDataStore listSortDataStore, GiftScrollDataStore giftScrollDataStore, GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore, C1649250suW receiverService, InterfaceC1647930ssO giftExtraInterfaceMonitor, GiftSearchDataStore giftSearchDataStore, GiftMostlyUsedDataStore giftMostlyUsedDataStore, C1647180srB giftSelectReceiverService, GiftTabDataStore giftTabDataStore, C1650180sw1 propTipService) {
        boolean z;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(panelSendGiftRepo, "panelSendGiftRepo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(propListService, "propListService");
        Intrinsics.checkNotNullParameter(giftTimerService, "giftTimerService");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftPanelMonitorService, "giftPanelMonitorService");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        Intrinsics.checkNotNullParameter(sendPreCheckService, "sendPreCheckService");
        Intrinsics.checkNotNullParameter(receiverRepoService, "receiverRepoService");
        Intrinsics.checkNotNullParameter(allMicService, "allMicService");
        Intrinsics.checkNotNullParameter(giftSendService, "giftSendService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftConfirmService, "giftConfirmService");
        Intrinsics.checkNotNullParameter(buffRepository, "buffRepository");
        Intrinsics.checkNotNullParameter(giftPanelListTempRepo, "giftPanelListTempRepo");
        Intrinsics.checkNotNullParameter(giftPreloaderService, "giftPreloaderService");
        Intrinsics.checkNotNullParameter(listPanelRepository, "listPanelRepository");
        Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
        Intrinsics.checkNotNullParameter(panelPreloadService, "panelPreloadService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftDIYDataStore, "giftDIYDataStore");
        Intrinsics.checkNotNullParameter(giftListFilterService, "giftListFilterService");
        Intrinsics.checkNotNullParameter(cardDataStore, "cardDataStore");
        Intrinsics.checkNotNullParameter(giftMVICarnivalDataStore, "giftMVICarnivalDataStore");
        Intrinsics.checkNotNullParameter(giftListPagingService, "giftListPagingService");
        Intrinsics.checkNotNullParameter(giftGroupCardDataStore, "giftGroupCardDataStore");
        Intrinsics.checkNotNullParameter(dataStorageService, "dataStorageService");
        Intrinsics.checkNotNullParameter(giftTopicDataStore, "giftTopicDataStore");
        Intrinsics.checkNotNullParameter(giftTopicRepo, "giftTopicRepo");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(giftScrollDataStore, "giftScrollDataStore");
        Intrinsics.checkNotNullParameter(giftPanelAssetDownloadDataStore, "giftPanelAssetDownloadDataStore");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftExtraInterfaceMonitor, "giftExtraInterfaceMonitor");
        Intrinsics.checkNotNullParameter(giftSearchDataStore, "giftSearchDataStore");
        Intrinsics.checkNotNullParameter(giftMostlyUsedDataStore, "giftMostlyUsedDataStore");
        Intrinsics.checkNotNullParameter(giftSelectReceiverService, "giftSelectReceiverService");
        Intrinsics.checkNotNullParameter(giftTabDataStore, "giftTabDataStore");
        Intrinsics.checkNotNullParameter(propTipService, "propTipService");
        this.u = locateGiftInfo;
        this.v = panelSendGiftRepo;
        this.w = roomDataService;
        this.x = dataCenter;
        this.y = internalScopeService;
        this.z = giftListService;
        this.A = propListService;
        this.B = giftTimerService;
        this.C = giftPanelLogService;
        this.D = giftPanelMonitorService;
        this.E = openDialogService;
        this.F = sendPreCheckService;
        this.G = allMicService;
        this.H = giftSendService;
        this.I = giftExtraRepo;
        this.f6502J = giftConfirmService;
        this.K = buffRepository;
        this.L = giftPanelListTempRepo;
        this.M = giftPreloaderService;
        this.N = listPanelRepository;
        this.f6503O = giftListRepository;
        this.P = panelPreloadService;
        this.Q = giftDialogStateDataStore;
        this.R = giftDIYDataStore;
        this.S = giftListFilterService;
        this.T = cardDataStore;
        this.U = giftMVICarnivalDataStore;
        this.V = giftListPagingService;
        this.W = giftGroupCardDataStore;
        this.f6504X = dataStorageService;
        this.f6505Y = giftTopicDataStore;
        this.Z = giftTopicRepo;
        this.H0 = listSortDataStore;
        this.L0 = giftScrollDataStore;
        this.P0 = giftPanelAssetDownloadDataStore;
        this.V0 = receiverService;
        this.b1 = giftExtraInterfaceMonitor;
        this.g1 = giftSearchDataStore;
        this.p1 = giftMostlyUsedDataStore;
        this.u1 = giftSelectReceiverService;
        this.v1 = giftTabDataStore;
        this.x1 = propTipService;
        this.y1 = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        this.C1 = roomDataService.k6();
        if (GiftUtilsKt.LJIJJLI() || ((giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        this.H1 = z;
        this.P1 = new GiftLongComboHelper();
        this.T1 = new C1651840syh(locateGiftInfo, new Function8<C1651970syu<GiftVerticalState>, GiftVerticalState, Integer, Integer, Integer, Integer, String, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel$defaultSelectHelper$1
            {
                super(8);
            }

            @Override // kotlin.jvm.functions.Function8
            public /* bridge */ /* synthetic */ Unit invoke(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState giftVerticalState, Integer num, Integer num2, Integer num3, Integer num4, String str, Boolean bool) throws Throwable {
                C1651970syu<GiftVerticalState> GiftDefaultSelectHelper = c1651970syu;
                GiftVerticalState state = giftVerticalState;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                int iIntValue3 = num3.intValue();
                int iIntValue4 = num4.intValue();
                String source = str;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(GiftDefaultSelectHelper, "$this$GiftDefaultSelectHelper");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(source, "source");
                this.this$0.LJLIIIL(GiftDefaultSelectHelper, state, iIntValue, iIntValue2, SelectedStatus.LOCATE, iIntValue3, source, iIntValue4, zBooleanValue);
                return Unit.INSTANCE;
            }
        });
        new ArrayList();
        this.g2 = new ArrayList();
        this.p2 = new LinkedHashMap();
        this.u2 = new C1651850syi(giftPanelLogService, giftListService, new ALambdaS907S0100000_23(this, 5));
        this.v2 = new LinkedHashMap();
        this.x2 = new LinkedHashMap();
        this.C2 = -1L;
        this.G2 = C1652140szB.LIZ();
        this.H2 = 2;
        this.P2 = 4;
        this.T2 = new CompositeDisposable();
        this.V2 = new LinkedHashSet();
        this.G3 = new LinkedHashMap();
        this.H3 = new LinkedHashMap();
        this.P3 = RefreshGiftListSource.OPEN_DIALOG;
        this.V3 = GiftTopViewState.Mode.Default;
        this.k4 = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{cardDataStore, giftDialogStateDataStore, giftExtraRepo, giftGroupCardDataStore, giftTopicDataStore, giftScrollDataStore, giftSearchDataStore, giftTabDataStore});
    }
}
