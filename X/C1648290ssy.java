package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftTabViewModelNew;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ssy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648290ssy {
    public static final List<AbsPanel<?>> LIZJ() {
        GiftListViewModelNew giftListViewModelNewLJIIJJI = LJIIJJI();
        if (giftListViewModelNewLJIIJJI != null) {
            return giftListViewModelNewLJIIJJI.LIZLLL(LJFF());
        }
        return new ArrayList();
    }

    public static final AbsPanel<?> LIZLLL() {
        C1648370st6 c1648370st6LJIIIZ = LJIIIZ();
        if (c1648370st6LJIIIZ != null) {
            return c1648370st6LJIIIZ.g.LIZIZ().LIZ();
        }
        return null;
    }

    @Deprecated(message = "no")
    public static final AbstractC1652650t00 LJIIIIZZ() {
        C1648370st6 c1648370st6LJIIIZ = LJIIIZ();
        if (c1648370st6LJIIIZ != null) {
            return c1648370st6LJIIIZ.g.LIZIZ();
        }
        return null;
    }

    public static final List<IBaseUser> LJIILJJIL() {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL != null) {
            abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL();
        } else {
            abstractC1648330st2LIZLLL = null;
        }
        if (!(abstractC1648330st2LIZLLL instanceof C1648350st4) || !LJIJ()) {
            return null;
        }
        return ((C1648350st4) abstractC1648330st2LIZLLL).LIZLLL;
    }

    public static final boolean LJIJI() {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL != null) {
            abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL();
        } else {
            abstractC1648330st2LIZLLL = null;
        }
        if (!(abstractC1648330st2LIZLLL instanceof C1648350st4) || ((C1648350st4) abstractC1648330st2LIZLLL).LJFF != ReceiverType.Audience) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "no")
    public static final int LJFF() {
        GiftTabViewModelNew giftTabViewModelNewLJIILIIL = LJIILIIL();
        if (giftTabViewModelNewLJIILIIL == null || !(giftTabViewModelNewLJIILIIL.e.LIZIZ() instanceof C1648570stQ)) {
            return 0;
        }
        AbstractC1648530stM abstractC1648530stMLIZIZ = giftTabViewModelNewLJIILIIL.e.LIZIZ();
        Intrinsics.checkNotNull(abstractC1648530stMLIZIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
        return ((C1648570stQ) abstractC1648530stMLIZIZ).LIZ;
    }

    public static final IGiftPage LJI() {
        List<IGiftPage> arrayList;
        GiftListViewModelNew giftListViewModelNewLJIIJJI = LJIIJJI();
        if (giftListViewModelNewLJIIJJI != null) {
            arrayList = giftListViewModelNewLJIIJJI.LJFF();
        } else {
            arrayList = new ArrayList<>();
        }
        for (IGiftPage iGiftPage : arrayList) {
            if (iGiftPage.getPageType() == LJFF()) {
                return iGiftPage;
            }
        }
        return null;
    }

    public static final int LJII() {
        List<IGiftPage> listLJIIJ = LJIIJ();
        int size = listLJIIJ.size();
        for (int i = 0; i < size; i++) {
            if (((IGiftPage) ((ArrayList) listLJIIJ).get(i)).getPageType() == LJFF()) {
                return i;
            }
        }
        return 0;
    }

    public static final C1648370st6 LJIIIZ() {
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel;
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null) {
            absGiftStateMachineViewModel = value.get("GiftDialogViewModel");
        } else {
            absGiftStateMachineViewModel = null;
        }
        if (!(absGiftStateMachineViewModel instanceof C1648370st6)) {
            return null;
        }
        return (C1648370st6) absGiftStateMachineViewModel;
    }

    public static final List<IGiftPage> LJIIJ() {
        GiftListViewModelNew giftListViewModelNewLJIIJJI = LJIIJJI();
        if (giftListViewModelNewLJIIJJI != null) {
            List<IGiftPage> listLJFF = giftListViewModelNewLJIIJJI.LJFF();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJFF) {
                if (((IGiftPage) obj).getDisplay()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static final GiftListViewModelNew LJIIJJI() {
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel;
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null) {
            absGiftStateMachineViewModel = value.get("GiftListViewModel");
        } else {
            absGiftStateMachineViewModel = null;
        }
        if (!(absGiftStateMachineViewModel instanceof GiftListViewModelNew)) {
            return null;
        }
        return (GiftListViewModelNew) absGiftStateMachineViewModel;
    }

    public static final C1647300srN LJIIL() {
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel;
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null) {
            absGiftStateMachineViewModel = value.get("GiftReceiverViewModel");
        } else {
            absGiftStateMachineViewModel = null;
        }
        if (!(absGiftStateMachineViewModel instanceof C1647300srN)) {
            return null;
        }
        return (C1647300srN) absGiftStateMachineViewModel;
    }

    public static final GiftTabViewModelNew LJIILIIL() {
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel;
        InterfaceC1702306eo<Map<String, AbsGiftStateMachineViewModel>> interfaceC1702306eoRl1;
        Map<String, AbsGiftStateMachineViewModel> value;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1702306eoRl1 = giftContextLIZIZ.rl1()) != null && (value = interfaceC1702306eoRl1.getValue()) != null) {
            absGiftStateMachineViewModel = value.get("GiftTabViewModel");
        } else {
            absGiftStateMachineViewModel = null;
        }
        if (!(absGiftStateMachineViewModel instanceof GiftTabViewModelNew)) {
            return null;
        }
        return (GiftTabViewModelNew) absGiftStateMachineViewModel;
    }

    public static final IBaseUser LJIIZILJ() {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        IBaseUser owner;
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL != null) {
            abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL();
        } else {
            abstractC1648330st2LIZLLL = null;
        }
        if (abstractC1648330st2LIZLLL instanceof C1648350st4) {
            return ((C1648350st4) abstractC1648330st2LIZLLL).LIZ;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ != null && (owner = iRoomLJIIIIZZ.getOwner()) != null) {
            return owner;
        }
        return (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
    }

    public static final boolean LJIJ() {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        if (!LIZ(2) || LIZ(4)) {
            return false;
        }
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL != null) {
            abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL();
        } else {
            abstractC1648330st2LIZLLL = null;
        }
        if (!(abstractC1648330st2LIZLLL instanceof C1648350st4)) {
            return false;
        }
        return ((C1648350st4) abstractC1648330st2LIZLLL).LJ;
    }

    public static final List<IBaseUser> LJ() {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        Object objLJFF;
        List<IBaseUser> list;
        C266510APu c266510APu = null;
        Object objLJFF2 = null;
        if (!GiftUtilsKt.LJIJJLI()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
            }
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF2;
            if (giftReceiverRepoService == null || (list = giftReceiverRepoService.LJII().LIZ) == null) {
                return new ArrayList();
            }
            return list;
        }
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL != null && (abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL()) != null) {
            Collection arrayList = new ArrayList();
            Collection collection = arrayList;
            if (abstractC1648330st2LIZLLL instanceof C1648350st4) {
                C266510APu c266510APu2 = null;
                for (Map.Entry<Integer, C1648300ssz> entry : ((C1648350st4) abstractC1648330st2LIZLLL).LIZJ.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ2 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, GiftReceiverRepoService.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftReceiverRepoService giftReceiverRepoService2 = (GiftReceiverRepoService) objLJFF;
                    arrayList = arrayList;
                    if (giftReceiverRepoService2 != null) {
                        arrayList = arrayList;
                        if (giftReceiverRepoService2.LJIIJ(iIntValue)) {
                            arrayList = CollectionsKt___CollectionsKt.plus(arrayList, (Iterable) entry.getValue().LIZ);
                        }
                    }
                    if (entry.getKey().intValue() == 4) {
                        c266510APu2 = entry.getValue().LIZIZ;
                    }
                }
                c266510APu = c266510APu2;
                collection = arrayList;
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collection) {
                if (hashSet.add(((IBaseUserBase) obj).getIdString())) {
                    arrayList2.add(obj);
                }
            }
            List<IBaseUser> list2 = new C1648300ssz(c266510APu, arrayList2).LIZ;
            if (list2 != null) {
                return list2;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.util.List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?>>> LIZIZ() {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1648290ssy.LIZIZ():java.util.List");
    }

    public static final boolean LIZ(int i) {
        AbstractC1648330st2 abstractC1648330st2LIZLLL;
        C1647300srN c1647300srNLJIIL = LJIIL();
        if (c1647300srNLJIIL == null || (abstractC1648330st2LIZLLL = c1647300srNLJIIL.LIZLLL()) == null || !(abstractC1648330st2LIZLLL instanceof C1648350st4)) {
            return false;
        }
        return !abstractC1648330st2LIZLLL.LIZIZ(i).LIZ.isEmpty();
    }

    public static final List<AbsPanel<?>> LJIILLIIL(int i) {
        GiftListViewModelNew giftListViewModelNewLJIIJJI = LJIIJJI();
        if (giftListViewModelNewLJIIJJI != null) {
            return giftListViewModelNewLJIIJJI.LIZLLL(i);
        }
        return new ArrayList();
    }

    public static final int LJIILL(int i) {
        GiftTabViewModelNew giftTabViewModelNewLJIILIIL = LJIILIIL();
        if (giftTabViewModelNewLJIILIIL == null || !(giftTabViewModelNewLJIILIIL.e.LIZIZ() instanceof C1648570stQ)) {
            return 0;
        }
        AbstractC1648530stM abstractC1648530stMLIZIZ = giftTabViewModelNewLJIILIIL.e.LIZIZ();
        Intrinsics.checkNotNull(abstractC1648530stMLIZIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
        return abstractC1648530stMLIZIZ.LIZ(i);
    }
}
