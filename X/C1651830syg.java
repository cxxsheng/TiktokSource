package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.model.BuffLockInfo;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClearGiftSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.livesdk.gift.platform.aio.model.containermodel.SelectStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0syg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651830syg {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:167:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0480 A[PHI: r10
      0x0480: PHI (r10v17 java.lang.String) = (r10v16 java.lang.String), (r10v21 java.lang.String), (r10v21 java.lang.String) binds: [B:217:0x047c, B:156:0x034c, B:158:0x0358] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0485 A[PHI: r9 r10
      0x0485: PHI (r9v10 java.lang.String) = (r9v9 java.lang.String), (r9v12 java.lang.String), (r9v12 java.lang.String) binds: [B:220:0x0481, B:161:0x0362, B:163:0x0369] A[DONT_GENERATE, DONT_INLINE]
      0x0485: PHI (r10v18 java.lang.String) = (r10v17 java.lang.String), (r10v20 java.lang.String), (r10v20 java.lang.String) binds: [B:220:0x0481, B:161:0x0362, B:163:0x0369] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06d1 A[PHI: r8
      0x06d1: PHI (r8v15 com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) = 
      (r8v13 com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo)
      (r8v18 com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo)
     binds: [B:337:0x06cf, B:326:0x06a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0a36 A[PHI: r36
      0x0a36: PHI (r36v1 java.lang.String) = 
      (r36v0 java.lang.String)
      (r36v12 java.lang.String)
      (r36v0 java.lang.String)
      (r36v0 java.lang.String)
      (r36v0 java.lang.String)
      (r36v14 java.lang.String)
      (r36v0 java.lang.String)
     binds: [B:342:0x070a, B:358:0x0747, B:467:0x0990, B:469:0x099c, B:471:0x09a2, B:480:0x09c3, B:466:0x098e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0a7a  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0a96  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0ae8  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0a3e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019d A[PHI: r6
      0x019d: PHI (r6v5 java.util.List<com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo>) = 
      (r6v4 java.util.List<com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo>)
      (r6v103 java.util.List<com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo>)
     binds: [B:70:0x0199, B:14:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1651860syj LJIILJJIL(com.bytedance.android.livesdk.gift.model.IGift r49, X.C1651860syj r50, int r51, java.lang.String r52, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType r53, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo r54, X.C1650130svw r55, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore r56, X.InterfaceC21218017tv r57, boolean r58, X.C1649250suW r59, com.bytedance.android.livesdkapi.depend.model.live.IRoom r60, X.InterfaceC1643320skx r61, X.C1643770slg r62, com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository r63, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore r64, int r65, int r66) {
        /*
            Method dump skipped, instructions count: 2796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1651830syg.LJIILJJIL(com.bytedance.android.livesdk.gift.model.IGift, X.0syj, int, java.lang.String, com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo, X.0svw, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore, X.17tv, boolean, X.0suW, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.0skx, X.0slg, com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore, int, int):X.0syj");
    }

    public static boolean LIZ(IGiftBuffInfo iGiftBuffInfo) {
        BuffLockInfo lockInfo;
        boolean z;
        String toast;
        String schema;
        if (iGiftBuffInfo != null && (lockInfo = iGiftBuffInfo.getLockInfo()) != null && lockInfo.getLocked()) {
            BuffLockInfo lockInfo2 = iGiftBuffInfo.getLockInfo();
            if (lockInfo2 != null && (schema = lockInfo2.getSchema()) != null && schema.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String strLJJIIJ = null;
            if (z) {
                InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                BuffLockInfo lockInfo3 = iGiftBuffInfo.getLockInfo();
                if (lockInfo3 != null) {
                    strLJJIIJ = lockInfo3.getSchema();
                }
                Intrinsics.checkNotNull(strLJJIIJ);
                interfaceC824070WEg.S(contextLJI, strLJJIIJ);
                return true;
            }
            BuffLockInfo lockInfo4 = iGiftBuffInfo.getLockInfo();
            if (lockInfo4 != null && (toast = lockInfo4.getToast()) != null) {
                if (toast.length() == 0) {
                    Object[] objArr = new Object[1];
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftBuffInfo.getBuffGiftId(), null);
                    if (iGiftLJIIIIZZ != null) {
                        strLJJIIJ = iGiftLJIIIIZZ.getName();
                    }
                    objArr[0] = strLJJIIJ;
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119928, objArr);
                } else {
                    strLJJIIJ = toast;
                }
            }
            C21198317qk.LIZIZ(strLJJIIJ, 0);
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(DIYGiftCardInfo dIYGiftCardInfo) {
        boolean z;
        String schema;
        if (dIYGiftCardInfo == null) {
            return false;
        }
        boolean z2 = !C1649480sut.LIZJ(dIYGiftCardInfo);
        if (z2) {
            CardLockInfo lockInfo = dIYGiftCardInfo.getLockInfo();
            if (lockInfo != null && (schema = lockInfo.getSchema()) != null && schema.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String toast = null;
            if (z) {
                InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                Context contextLJI = C1621630sBy.LJI();
                Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                CardLockInfo lockInfo2 = dIYGiftCardInfo.getLockInfo();
                if (lockInfo2 != null) {
                    toast = lockInfo2.getSchema();
                }
                Intrinsics.checkNotNull(toast);
                interfaceC824070WEg.S(contextLJI, toast);
            } else {
                CardLockInfo lockInfo3 = dIYGiftCardInfo.getLockInfo();
                if (lockInfo3 != null) {
                    toast = lockInfo3.getToast();
                }
                if ((true ^ TextUtils.isEmpty(toast)) && toast != null) {
                    C21198317qk.LIZIZ(toast, 0);
                    return z2;
                }
            }
        }
        return z2;
    }

    public static AbsPanel LIZLLL(DIYGiftCardInfo dIYGiftCardInfo, IGift iGift) {
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ;
        if (iGift == null) {
            return new C1648320st1();
        }
        C1648840str c1648840strLJIIJJI = ((InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class)).LJIIJJI(iGift);
        String str = "";
        if (iGift.getType() == 13) {
            if (dIYGiftCardInfo != null) {
                c1648840strLJIIJJI.LIZIZ = C1651930syq.LJFF(dIYGiftCardInfo);
                c1648840strLJIIJJI.LJI = dIYGiftCardInfo.getConfigId();
                String cardName = dIYGiftCardInfo.getCardName();
                if (cardName != null) {
                    str = cardName;
                }
            }
            c1648840strLJIIJJI.LIZJ = str;
            return c1648840strLJIIJJI;
        }
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        if (interfaceC1641350shmLIZJ != null && (mapLIZJ = interfaceC1641350shmLIZJ.LIZJ()) != null) {
            Iterator<InterfaceC1642450sjY> it = mapLIZJ.values().iterator();
            while (it.hasNext()) {
                AbsPanel<?> absPanelLJIILLIIL = it.next().LJIILLIIL(iGift);
                if (absPanelLJIILLIIL != null) {
                    if (dIYGiftCardInfo != null) {
                        absPanelLJIILLIIL.LIZIZ = C1651930syq.LJFF(dIYGiftCardInfo);
                        absPanelLJIILLIIL.LJI = dIYGiftCardInfo.getConfigId();
                        String cardName2 = dIYGiftCardInfo.getCardName();
                        if (cardName2 != null) {
                            str = cardName2;
                        }
                    }
                    absPanelLJIILLIIL.LIZJ = str;
                    return absPanelLJIILLIIL;
                }
            }
        }
        return c1648840strLJIIJJI;
    }

    public static int LJFF(C1651860syj c1651860syj, GiftGroupCardDataStore giftGroupCardDataStore) {
        long j;
        C1651190sxe c1651190sxeLJIIIIZZ;
        C1651190sxe c1651190sxeLJIIIIZZ2;
        C1651190sxe c1651190sxeLJIIIIZZ3;
        Intrinsics.checkNotNullParameter(giftGroupCardDataStore, "giftGroupCardDataStore");
        if (c1651860syj != null) {
            j = c1651860syj.LIZIZ;
        } else {
            j = 0;
        }
        if (!C1646760sqV.LIZLLL()) {
            return 1;
        }
        C1651190sxe c1651190sxeLJIIIIZZ4 = giftGroupCardDataStore.LJIIIIZZ();
        if (((c1651190sxeLJIIIIZZ4 == null || c1651190sxeLJIIIIZZ4.LIZIZ() != j) && (c1651860syj == null || !c1651860syj.LJ)) || (c1651190sxeLJIIIIZZ = giftGroupCardDataStore.LJIIIIZZ()) == null || Integer.valueOf(c1651190sxeLJIIIIZZ.LIZ()) == null || (c1651190sxeLJIIIIZZ2 = giftGroupCardDataStore.LJIIIIZZ()) == null || c1651190sxeLJIIIIZZ2.LIZ() <= 0 || (c1651190sxeLJIIIIZZ3 = giftGroupCardDataStore.LJIIIIZZ()) == null) {
            return 1;
        }
        return c1651190sxeLJIIIIZZ3.LIZ();
    }

    public static Map LJI(GiftExtraRepo giftExtraRepo, long j) {
        String bannerGiftInfo;
        boolean z;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(j);
        Object obj = null;
        if (giftExtraInfoLJIIJ == null || (bannerGiftInfo = giftExtraInfoLJIIJ.getBannerGiftInfo()) == null) {
            return null;
        }
        if (bannerGiftInfo.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bannerGiftInfo = null;
        }
        if (bannerGiftInfo == null) {
            return null;
        }
        try {
            C01IF c01if = (C01IF) GsonHelper.get().fromJson(bannerGiftInfo, C01IF.class);
            if (c01if != null) {
                objCreateFailure = c01if.LIZ();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.ut.gif19", "glexfbangii", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Map) obj;
    }

    public static AbsPanel LJIIJ(IGift iGift, C1652520szn c1652520szn) {
        Map<GiftPluginType, InterfaceC1642450sjY> mapLIZJ;
        String cardName;
        String cardName2;
        if (iGift == null) {
            return new C1648320st1();
        }
        C1648840str c1648840strLJIIJJI = ((InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class)).LJIIJJI(iGift);
        long configId = 0;
        String str = "";
        if (iGift.getType() == 13) {
            if (c1652520szn != null) {
                DIYGiftCardInfo dIYGiftCardInfo = c1652520szn.LIZ;
                if (dIYGiftCardInfo != null) {
                    c1648840strLJIIJJI.LIZIZ = C1651930syq.LJFF(dIYGiftCardInfo);
                    DIYGiftCardInfo dIYGiftCardInfo2 = c1652520szn.LIZ;
                    if (dIYGiftCardInfo2 != null) {
                        configId = dIYGiftCardInfo2.getConfigId();
                    }
                    c1648840strLJIIJJI.LJI = configId;
                }
                DIYGiftCardInfo dIYGiftCardInfo3 = c1652520szn.LIZ;
                if (dIYGiftCardInfo3 != null && (cardName2 = dIYGiftCardInfo3.getCardName()) != null) {
                    str = cardName2;
                }
            }
            c1648840strLJIIJJI.LIZJ = str;
            return c1648840strLJIIJJI;
        }
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        if (interfaceC1641350shmLIZJ != null && (mapLIZJ = interfaceC1641350shmLIZJ.LIZJ()) != null) {
            Iterator<InterfaceC1642450sjY> it = mapLIZJ.values().iterator();
            while (it.hasNext()) {
                AbsPanel<?> absPanelLJIILLIIL = it.next().LJIILLIIL(iGift);
                if (absPanelLJIILLIIL != null) {
                    if (c1652520szn != null) {
                        DIYGiftCardInfo dIYGiftCardInfo4 = c1652520szn.LIZ;
                        if (dIYGiftCardInfo4 != null) {
                            absPanelLJIILLIIL.LIZIZ = C1651930syq.LJFF(dIYGiftCardInfo4);
                            DIYGiftCardInfo dIYGiftCardInfo5 = c1652520szn.LIZ;
                            if (dIYGiftCardInfo5 != null) {
                                configId = dIYGiftCardInfo5.getConfigId();
                            }
                            absPanelLJIILLIIL.LJI = configId;
                        }
                        DIYGiftCardInfo dIYGiftCardInfo6 = c1652520szn.LIZ;
                        if (dIYGiftCardInfo6 != null && (cardName = dIYGiftCardInfo6.getCardName()) != null) {
                            str = cardName;
                        }
                    }
                    absPanelLJIILLIIL.LIZJ = str;
                    return absPanelLJIILLIIL;
                }
            }
        }
        return c1648840strLJIIJJI;
    }

    public static String LJIIIZ(long j, DIYGiftCardInfo dIYGiftCardInfo, IGiftBuffInfo iGiftBuffInfo) {
        if (dIYGiftCardInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append('-');
            sb.append(C1651930syq.LIZ(0, C1651930syq.LJFF(dIYGiftCardInfo)));
            return StringBuilderCache.release(sb);
        }
        if (iGiftBuffInfo != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append('-');
            sb2.append(iGiftBuffInfo.getBuffLevel());
            return StringBuilderCache.release(sb2);
        }
        return String.valueOf(j);
    }

    public static String LJ(IGiftBuffInfo iGiftBuffInfo, IGift iGift, GiftExtraRepo giftExtraRepo) {
        long id;
        String name;
        DIYGiftToolbarInfo diyGiftToolbarInfo;
        String giftShowName;
        IGift iGiftLJIIIIZZ;
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        if (iGiftBuffInfo != null && (iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftBuffInfo.getBuffGiftId(), null)) != null) {
            return iGiftLJIIIIZZ.getName();
        }
        if (iGift != null) {
            id = iGift.getId();
        } else {
            id = 0;
        }
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(id);
        if (giftExtraInfoLJIIJ != null && (diyGiftToolbarInfo = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo()) != null && (giftShowName = diyGiftToolbarInfo.getGiftShowName()) != null && !TextUtils.isEmpty(giftShowName)) {
            return giftShowName;
        }
        if (iGift == null || (name = iGift.getName()) == null) {
            return "";
        }
        return name;
    }

    public static int LJII(long j, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        if (iGiftBuffInfo != null) {
            GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(iGiftBuffInfo.getBuffGiftId());
            if (giftExtraInfoLJIIJ == null) {
                return 0;
            }
            return giftExtraInfoLJIIJ.getGiftSelectedStyle();
        }
        if (dIYGiftCardInfo != null) {
            return dIYGiftCardInfo.getGiftSelectedStyle();
        }
        GiftExtraInfo giftExtraInfoLJIIJ2 = giftExtraRepo.LJIIJ(j);
        if (giftExtraInfoLJIIJ2 == null) {
            return 0;
        }
        return giftExtraInfoLJIIJ2.getGiftSelectedStyle();
    }

    public static void LIZJ(GiftDialogStateDataStore giftDialogStateDataStore, C1647460srd internalScopeService, ClearGiftSource source, Runnable action) {
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(internalScopeService, "internalScopeService");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(action, "action");
        giftDialogStateDataStore.LJIJJ(SelectStatus.IDLE);
        Iterator it = ((ArrayList) internalScopeService.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC1648860stt) it.next()).LJIIIIZZ(null, SelectedStatus.CLICK, null);
        }
        action.run();
        if (((Boolean) C0Q6R.LIZIZ.getValue(null, C0Q6R.LIZ[0])).booleanValue() && !C1646760sqV.LIZ()) {
            giftDialogStateDataStore.LJIILLIIL(null, -1, true);
        }
        if (C1646760sqV.LIZ() && source != ClearGiftSource.SelectGift) {
            giftDialogStateDataStore.LJIILLIIL(null, -1, true);
        }
    }

    public static String LJIIIIZZ(long j, GiftExtraRepo giftExtraRepo, GiftListSortDataStore listSortDataStore, GiftTopViewState.Mode currentTopViewMode) {
        IGiftMarketingInfo giftMarketingInfo;
        boolean z;
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(listSortDataStore, "listSortDataStore");
        Intrinsics.checkNotNullParameter(currentTopViewMode, "currentTopViewMode");
        GiftExtraInfo giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(j);
        if (giftExtraInfoLJIIJ != null) {
            giftMarketingInfo = giftExtraInfoLJIIJ.getGiftMarketingInfo();
        } else {
            giftMarketingInfo = null;
        }
        if (C1651550syE.LIZ(listSortDataStore.k, listSortDataStore.LJIIJ(j)) && listSortDataStore.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        if (currentTopViewMode == GiftTopViewState.Mode.Marketing) {
            return "top_scene";
        }
        if ((currentTopViewMode != GiftTopViewState.Mode.BuffContainer && currentTopViewMode != GiftTopViewState.Mode.DIYContainer && currentTopViewMode != GiftTopViewState.Mode.Banner) || ((giftMarketingInfo == null || !C1651550syE.LJ(giftMarketingInfo)) && !z)) {
            return null;
        }
        return "top_scene";
    }

    public static void LJIIL(C1651860syj c1651860syj, int i, String errorMessage, C1649250suW receiverService, SendGiftService giftSendService) {
        IRoom iRoomK6;
        long roomId;
        String str;
        String anchorId;
        long roomId2;
        String anchorId2;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftSendService, "giftSendService");
        if (c1651860syj == null) {
            return;
        }
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ();
        if (interfaceC1642330sjMLJIIIZ != null) {
            iRoomK6 = interfaceC1642330sjMLJIIIZ.k6();
        } else {
            iRoomK6 = null;
        }
        IBaseUser iBaseUser = receiverService.h;
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        int iLIZLLL = giftSendService.LIZLLL(receiverService.i);
        boolean z = C1641790siU.LIZ;
        long j = c1651860syj.LIZIZ;
        boolean z2 = c1651860syj.LJ;
        if (iRoomK6 != null) {
            roomId = iRoomK6.getRoomId();
        } else {
            roomId = 0;
        }
        String str2 = "";
        if (idString == null) {
            str = "";
        } else {
            str = idString;
        }
        if (iRoomK6 == null || (anchorId = iRoomK6.getAnchorId()) == null) {
            anchorId = "";
        }
        C1641790siU.LJIILL(j, j, errorMessage, i, iLIZLLL, roomId, z2, str, C1641980sin.LJ(iBaseUser), anchorId, iBaseUser.getIdString());
        long j2 = c1651860syj.LIZIZ;
        boolean z3 = c1651860syj.LJ;
        if (iRoomK6 != null) {
            roomId2 = iRoomK6.getRoomId();
        } else {
            roomId2 = 0;
        }
        if (idString == null) {
            idString = "";
        }
        if (iRoomK6 != null && (anchorId2 = iRoomK6.getAnchorId()) != null) {
            str2 = anchorId2;
        }
        C1641790siU.LJIILLIIL(j2, j2, errorMessage, i, iLIZLLL, roomId2, z3, idString, C1641980sin.LJ(iBaseUser), str2, iBaseUser.getIdString());
    }

    public static C1645720sop LJIILIIL(GiftListPanelRepository giftListPanelRepository, GiftListSortDataStore giftListSortDataStore, ReceiverType receiverType, IGift iGift, int i) {
        Pair<String, List<C1643760slf>> pairLIZJ = giftListPanelRepository.LIZJ(receiverType);
        List<C1643760slf> second = pairLIZJ.getSecond();
        boolean z = false;
        if (second != null) {
            Iterator<T> it = second.iterator();
            while (it.hasNext()) {
                if (((C1643760slf) it.next()).LIZ.getId() == iGift.getId()) {
                    z = true;
                }
            }
            if (z) {
                if (C1646440spz.LJIILJJIL().contains(pairLIZJ.getFirst()) && i == 1) {
                    if (receiverType == ReceiverType.Anchor) {
                        return new C1645720sop(giftListSortDataStore.n, giftListSortDataStore.k, "strategy_insert", giftListSortDataStore.f6480m, giftListSortDataStore.p);
                    }
                    return new C1645720sop(giftListSortDataStore.n, giftListSortDataStore.k, "strategy_not_insert", giftListSortDataStore.f6480m, giftListSortDataStore.p);
                }
                return new C1645720sop(giftListSortDataStore.n, giftListSortDataStore.k, "strategy_not_insert", giftListSortDataStore.f6480m, giftListSortDataStore.p);
            }
        }
        return new C1645720sop(null, giftListSortDataStore.k, "not_strategy", giftListSortDataStore.f6480m, giftListSortDataStore.p);
    }

    public static boolean LJIIJJI(C1651860syj c1651860syj, C1645770sou giftPanelLogService, C1649250suW receiverService, SendGiftService giftSendService, GiftExtraRepo giftExtraRepo) {
        long lockStatus;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        IGift iGift;
        GiftPreviewInfo giftPreviewInfo;
        String host;
        long id;
        String string;
        IGift iGift2;
        GiftPreviewInfo giftPreviewInfo2;
        String blockSchemeUrl;
        IGift iGift3;
        GiftPreviewInfo giftPreviewInfo3;
        IGift iGift4;
        GiftPreviewInfo giftPreviewInfo4;
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftSendService, "giftSendService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        if (c1651860syj != null && (iGift4 = c1651860syj.LIZ) != null && (giftPreviewInfo4 = iGift4.getGiftPreviewInfo()) != null) {
            lockStatus = giftPreviewInfo4.getLockStatus();
        } else {
            lockStatus = GiftPreviewInfo.UNLOCKED;
        }
        if (lockStatus != GiftPreviewInfo.UNLOCKED) {
            z = true;
        } else {
            z = false;
        }
        if (c1651860syj != null && (iGift3 = c1651860syj.LIZ) != null && (giftPreviewInfo3 = iGift3.getGiftPreviewInfo()) != null && giftPreviewInfo3.getClientBlockUseSchemeUrl()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Object objLJFF = null;
        if (z2 && (giftPreviewInfo2 = c1651860syj.LIZ.getGiftPreviewInfo()) != null && (blockSchemeUrl = giftPreviewInfo2.getBlockSchemeUrl()) != null && blockSchemeUrl.length() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z) {
            if (z3) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z) {
                if (c1651860syj != null && (iGift2 = c1651860syj.LIZ) != null) {
                    id = iGift2.getId();
                } else {
                    id = 0;
                }
                Map<? extends String, ? extends String> mapLJI = LJI(giftExtraRepo, id);
                giftPanelLogService.getClass();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("gift_id", String.valueOf(id));
                IBaseUseHonor userHonor = giftPanelLogService.g.m51().getUserHonor();
                if (userHonor == null || (string = Integer.valueOf(userHonor.getLevel()).toString()) == null) {
                    string = "0";
                }
                pairArr[1] = TuplesKt.to("privilege_level", string);
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                giftPanelLogService.LIZJ(mapMutableMapOf);
                C1645770sou.LJIIJJI(mapMutableMapOf);
                if (mapLJI != null) {
                    mapMutableMapOf.putAll(mapLJI);
                }
                giftPanelLogService.LJJLI("gift_unlock_click", mapMutableMapOf, true);
            }
            if (z4 && c1651860syj != null && (iGift = c1651860syj.LIZ) != null && (giftPreviewInfo = iGift.getGiftPreviewInfo()) != null && giftPreviewInfo.getClientBlockUseSchemeUrl()) {
                if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftInRoomService.class);
                    }
                    GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF;
                    if (giftInRoomService != null) {
                        giftInRoomService.LIZ(1001);
                    } else {
                        C1644670sn8.LJFF(new C1648160ssl(1001));
                    }
                    LJIIL(c1651860syj, 505, "unlogin", receiverService, giftSendService);
                    return true;
                }
                if (giftPreviewInfo.getBlockToast().length() > 0 && ((host = Uri.parse(giftPreviewInfo.getBlockSchemeUrl()).getHost()) == null || !StringsKt__StringsJVMKt.startsWith$default(host, "webcast_inroom_toast", false, 2, null))) {
                    C21198317qk.LIZIZ(giftPreviewInfo.getBlockToast(), 0);
                }
                LJIIL(c1651860syj, 501, "", receiverService, giftSendService);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS874S0100000_43(giftPreviewInfo, 85));
                return true;
            }
        }
        return false;
    }
}
