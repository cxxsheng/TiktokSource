package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0sln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643840sln implements InterfaceC1643850slo, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643850slo
    public final List<List<IGift>> vo() {
        IProp iProp;
        IGift gift;
        List<IProp> list;
        List<IProp> list2;
        GiftManagerKt.LIZ.getClass();
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        Object objLJFF = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
        }
        PropListService propListService = (PropListService) objLJFF;
        ArrayList arrayList = new ArrayList();
        if (!GiftUtilsKt.LJIJJLI()) {
            for (IGiftPage iGiftPage : ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).b().LIZ) {
                if (iGiftPage.getDisplay()) {
                    ArrayList arrayList2 = new ArrayList();
                    if (iGiftPage.getPageType() == 5 && propListService != null && (list = propListService.b) != null && !list.isEmpty()) {
                        if (propListService != null && (list2 = propListService.b) != null) {
                            Iterator it = ((ArrayList) list2).iterator();
                            while (it.hasNext()) {
                                arrayList2.add(((IProp) it.next()).getGift());
                            }
                        }
                    } else {
                        for (IGift iGift : iGiftPage.getGifts()) {
                            if (iGift.isDisplayedOnPanel()) {
                                arrayList2.add(iGift);
                            }
                        }
                    }
                    arrayList.add(arrayList2);
                }
            }
        } else {
            Iterator it2 = ((ArrayList) C1648290ssy.LIZIZ()).iterator();
            while (it2.hasNext()) {
                List list3 = (List) it2.next();
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    T t2 = ((AbsPanel) it3.next()).LJII;
                    if (t2 instanceof IGift) {
                        if (((IGift) t2).isDisplayedOnPanel()) {
                            arrayList3.add(t2);
                        }
                    } else if ((t2 instanceof IProp) && (iProp = (IProp) t2) != null && (gift = iProp.getGift()) != null) {
                        arrayList3.add(gift);
                    }
                }
                arrayList.add(arrayList3);
            }
        }
        return arrayList;
    }
}
