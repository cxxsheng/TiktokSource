package X;

import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642680sjv extends AbstractC21113717d6 implements C07VH {
    public final ConcurrentHashMap<String, Boolean> a = new ConcurrentHashMap<>();
    public final List<BaseMVIViewModel<?, ?>> b = new ArrayList();
    public final List<BaseMVIView<?, ?>> c = new ArrayList();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AbstractC21113717d6
    public final Collection<BaseMVIViewModel<?, ?>> LIZJ() {
        return this.b;
    }

    @Override // X.AbstractC21113717d6
    public final <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> type) {
        Object objLJFF;
        C1642580sjl c1642580sjl;
        Intrinsics.checkNotNullParameter(type, "type");
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, CrossRoomTrayScope.class);
        C1642580sjl c1642580sjl2 = null;
        if (interfaceC1530005s7LIZJ != null) {
            objLJFF = ScopeManager.LJFF(interfaceC1530005s7LIZJ, CrossRoomTrayDataStore.class);
        } else {
            objLJFF = null;
        }
        CrossRoomTrayDataStore crossRoomTrayDataStore = (CrossRoomTrayDataStore) objLJFF;
        if (crossRoomTrayDataStore != null) {
            c1642580sjl = new C1642580sjl(crossRoomTrayDataStore);
        } else {
            c1642580sjl = null;
        }
        if ((c1642580sjl instanceof BaseMVIViewModel) && (c1642580sjl2 = c1642580sjl) != null) {
            ((ArrayList) this.b).add(c1642580sjl2);
        }
        return c1642580sjl2;
    }
}
