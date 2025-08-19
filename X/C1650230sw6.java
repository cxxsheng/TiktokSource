package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftPanelAssetDownloadDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0sw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650230sw6 implements InterfaceC1650810sx2, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650810sx2
    public final List<Long> lA0() {
        Object objLJFF;
        List<Long> list;
        C17ZK.j4.getClass();
        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
        if (giftPanelScopeLIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftPanelAssetDownloadDataStore.class);
        } else {
            objLJFF = null;
        }
        GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore = (GiftPanelAssetDownloadDataStore) objLJFF;
        if (giftPanelAssetDownloadDataStore == null || (list = CollectionsKt___CollectionsKt.toList(giftPanelAssetDownloadDataStore.c)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
