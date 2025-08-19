package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftReceiverViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftTabViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648520stL {
    public static final AbsPanel<?> LIZIZ() {
        C1648380st7 c1648380st7LJFF = LJFF();
        if (c1648380st7LJFF != null) {
            return c1648380st7LJFF.g.LIZIZ().LIZ();
        }
        return null;
    }

    public static final AbstractC1652650t00 LJ() {
        C1648380st7 c1648380st7LJFF = LJFF();
        if (c1648380st7LJFF != null) {
            return c1648380st7LJFF.g.LIZIZ();
        }
        return null;
    }

    public static final C1648380st7 LJFF() {
        Object objLJFF;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, C1648380st7.class);
        } else {
            objLJFF = null;
        }
        return (C1648380st7) objLJFF;
    }

    public static final FormatGiftListViewModel LJII() {
        Object objLJFF;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftListViewModel.class);
        } else {
            objLJFF = null;
        }
        return (FormatGiftListViewModel) objLJFF;
    }

    public static final FormatGiftReceiverViewModel LJIIIIZZ() {
        Object objLJFF;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftReceiverViewModel.class);
        } else {
            objLJFF = null;
        }
        return (FormatGiftReceiverViewModel) objLJFF;
    }

    public static final IBaseUser LJIIL() {
        IBaseUser owner;
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ == null || (owner = iRoomLJIIIIZZ.getOwner()) == null) {
            return (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        }
        return owner;
    }

    public static final int LIZJ() {
        Object objLJFF;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftTabViewModel.class);
        } else {
            objLJFF = null;
        }
        FormatGiftTabViewModel formatGiftTabViewModel = (FormatGiftTabViewModel) objLJFF;
        if (formatGiftTabViewModel != null && (formatGiftTabViewModel.e.LIZIZ() instanceof C1648570stQ)) {
            AbstractC1648530stM abstractC1648530stMLIZIZ = formatGiftTabViewModel.e.LIZIZ();
            Intrinsics.checkNotNull(abstractC1648530stMLIZIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
            return ((C1648570stQ) abstractC1648530stMLIZIZ).LIZ;
        }
        return 0;
    }

    public static final IGiftPage LIZLLL() {
        List<IGiftPage> arrayList;
        FormatGiftListViewModel formatGiftListViewModelLJII = LJII();
        if (formatGiftListViewModelLJII != null) {
            arrayList = formatGiftListViewModelLJII.LJFF();
        } else {
            arrayList = new ArrayList<>();
        }
        for (IGiftPage iGiftPage : arrayList) {
            if (iGiftPage.getPageType() == LIZJ()) {
                return iGiftPage;
            }
        }
        return null;
    }

    public static final List<IGiftPage> LJI() {
        FormatGiftListViewModel formatGiftListViewModelLJII = LJII();
        if (formatGiftListViewModelLJII != null) {
            List<IGiftPage> listLJFF = formatGiftListViewModelLJII.LJFF();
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

    public static final List<IBaseUser> LJIIIZ() {
        AbstractC1648540stN abstractC1648540stNLIZIZ;
        AbstractC1648540stN abstractC1648540stNLIZIZ2;
        FormatGiftReceiverViewModel formatGiftReceiverViewModelLJIIIIZZ = LJIIIIZZ();
        if (formatGiftReceiverViewModelLJIIIIZZ != null) {
            abstractC1648540stNLIZIZ = formatGiftReceiverViewModelLJIIIIZZ.f.LIZIZ();
        } else {
            abstractC1648540stNLIZIZ = null;
        }
        if ((abstractC1648540stNLIZIZ instanceof C1648550stO) && LIZ(2) && !LIZ(4)) {
            FormatGiftReceiverViewModel formatGiftReceiverViewModelLJIIIIZZ2 = LJIIIIZZ();
            if (formatGiftReceiverViewModelLJIIIIZZ2 != null) {
                abstractC1648540stNLIZIZ2 = formatGiftReceiverViewModelLJIIIIZZ2.f.LIZIZ();
            } else {
                abstractC1648540stNLIZIZ2 = null;
            }
            if ((abstractC1648540stNLIZIZ2 instanceof C1648550stO) && ((C1648550stO) abstractC1648540stNLIZIZ2).LJ) {
                return ((C1648550stO) abstractC1648540stNLIZIZ).LIZLLL;
            }
        }
        return null;
    }

    public static final List<AbsPanel<?>> LJIIJJI(int i) {
        FormatGiftListViewModel formatGiftListViewModelLJII = LJII();
        if (formatGiftListViewModelLJII != null) {
            return formatGiftListViewModelLJII.LIZLLL(i);
        }
        return new ArrayList();
    }

    public static final boolean LIZ(int i) {
        AbstractC1648540stN abstractC1648540stNLIZIZ;
        FormatGiftReceiverViewModel formatGiftReceiverViewModelLJIIIIZZ = LJIIIIZZ();
        if (formatGiftReceiverViewModelLJIIIIZZ != null && (abstractC1648540stNLIZIZ = formatGiftReceiverViewModelLJIIIIZZ.f.LIZIZ()) != null && (abstractC1648540stNLIZIZ instanceof C1648550stO)) {
            return !abstractC1648540stNLIZIZ.LIZIZ(i).LIZ.isEmpty();
        }
        return false;
    }

    public static final int LJIIJ(int i) {
        Object objLJFF;
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftTabViewModel.class);
        } else {
            objLJFF = null;
        }
        FormatGiftTabViewModel formatGiftTabViewModel = (FormatGiftTabViewModel) objLJFF;
        if (formatGiftTabViewModel != null && (formatGiftTabViewModel.e.LIZIZ() instanceof C1648570stQ)) {
            AbstractC1648530stM abstractC1648530stMLIZIZ = formatGiftTabViewModel.e.LIZIZ();
            Intrinsics.checkNotNull(abstractC1648530stMLIZIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.TabState.Tab");
            return abstractC1648530stMLIZIZ.LIZ(i);
        }
        return 0;
    }
}
