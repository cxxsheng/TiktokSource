package X;

import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayStatus;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642580sjl extends BaseMVIComposableViewModel<C1642640sjr, AbstractC1642670sju> {
    public final CrossRoomTrayDataStore v;
    public String w;
    public final Set<BaseMVIDataStore<?>> x;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.x;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C1642640sjr();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1642580sjl(CrossRoomTrayDataStore dataStore) {
        super(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.v = dataStore;
        this.w = "";
        this.x = SetsKt__SetsJVMKt.setOf(dataStore);
        LJIJI();
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJIILL(InterfaceC1642620sjp interfaceC1642620sjp, InterfaceC289520BGh action) {
        Intrinsics.checkNotNullParameter(interfaceC1642620sjp, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1642660sjt) {
            CrossRoomTrayDataStore crossRoomTrayDataStore = this.v;
            String key = this.w;
            crossRoomTrayDataStore.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            if (((LinkedHashMap) crossRoomTrayDataStore.n).get(key) == TrayStatus.Busy) {
                crossRoomTrayDataStore.LIZLLL(null, new ALambdaS157S1100000_32(crossRoomTrayDataStore, key, 5));
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        C1642640sjr state = (C1642640sjr) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LJ(this.v.LJIIJJI(), new ALambdaS608S0200000_32(this, state, 37));
        c21109317cO.LJ(this.v.LJIIJ(), new ALambdaS608S0200000_32(this, state, 38));
    }
}
