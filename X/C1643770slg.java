package X;

import android.util.SparseArray;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643770slg implements C07VH, InterfaceC1610706Cg, InterfaceC1643780slh, InterfaceC21225117v4 {
    public final RevenueGlobalScope a;
    public long b;
    public Observable<Unit> c;
    public final Map<Integer, Integer> d;
    public final Map<Integer, String> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final Map<Integer, Integer> LJIIIZ() {
        return this.d;
    }

    public final C1643700slZ b() {
        return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).b();
    }

    public static RenamedLongSparseArray LIZ() {
        Object objLJFF;
        Object objLJFF2;
        RenamedLongSparseArray<Integer> renamedLongSparseArray;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftListSortDataStore.class);
        } else {
            objLJFF = null;
        }
        GiftListSortDataStore giftListSortDataStore = (GiftListSortDataStore) objLJFF;
        if (giftListSortDataStore != null && (renamedLongSparseArray = giftListSortDataStore.i) != null) {
            return renamedLongSparseArray;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF2 = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF2;
        if (c1643550slK == null) {
            return null;
        }
        return c1643550slK.e;
    }

    public static String LIZLLL() {
        Object objLJFF;
        Object objLJFF2;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftListSortDataStore.class);
        } else {
            objLJFF = null;
        }
        GiftListSortDataStore giftListSortDataStore = (GiftListSortDataStore) objLJFF;
        if (giftListSortDataStore != null) {
            return giftListSortDataStore.k;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ, C1643550slK.class);
        } else {
            objLJFF2 = null;
        }
        C1643550slK c1643550slK = (C1643550slK) objLJFF2;
        if (c1643550slK == null) {
            return null;
        }
        return c1643550slK.h;
    }

    public final String A1(int i) {
        return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).A1(i);
    }

    @Override // X.InterfaceC21225117v4
    public final IGift findGiftById(long j) {
        return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).h1(j, null);
    }

    @Override // X.InterfaceC1643780slh
    public final C1643790sli getGiftById(long j) {
        IGift iGiftH1 = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).h1(j, null);
        C1643790sli c1643790sli = new C1643790sli();
        c1643790sli.LIZ(iGiftH1);
        return c1643790sli;
    }

    public final void LJIIJ(List<? extends IGiftPage> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        for (IGiftPage iGiftPage : pages) {
            this.e.put(Integer.valueOf(iGiftPage.getPageType()), iGiftPage.getPageName());
        }
    }

    @Override // X.InterfaceC1643780slh
    public final C1643800slj checkGiftResourceReadyById(long j) {
        long primaryEffectId;
        IGift iGiftFindGiftById = findGiftById(j);
        C1643800slj c1643800slj = new C1643800slj();
        AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
        if (iGiftFindGiftById != null) {
            primaryEffectId = iGiftFindGiftById.getPrimaryEffectId();
        } else {
            primaryEffectId = 0;
        }
        c1643800slj.LIZ(assetsService.V9(primaryEffectId));
        return c1643800slj;
    }

    public C1643770slg(RevenueGlobalScope scope, GiftListCacheRepo listGlobalCacheRepo, C1643310skw fastGiftCacheRepo) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(listGlobalCacheRepo, "listGlobalCacheRepo");
        Intrinsics.checkNotNullParameter(fastGiftCacheRepo, "fastGiftCacheRepo");
        this.a = scope;
        this.b = -1L;
        new LinkedHashSet();
        new HashMap();
        new HashMap();
        new HashMap();
        new RenamedLongSparseArray(10);
        new RenamedLongSparseArray(10);
        new RenamedLongSparseArray(10);
        new LinkedHashMap();
        new SparseArray();
        new ArrayList();
        new ArrayList();
        this.d = new LinkedHashMap();
        new HashMap();
        this.e = new LinkedHashMap();
        new LinkedHashMap();
    }
}
