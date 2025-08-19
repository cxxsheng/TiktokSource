package X;

import com.bytedance.android.livesdk.gift.grouplive.component.GroupScope;
import com.bytedance.android.livesdk.gift.grouplive.component.repo.GroupComponentRepo;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.0spO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646070spO {
    public final boolean LIZ(int i) {
        GroupComponentRepo groupComponentRepo;
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, GroupScope.class);
        if (interfaceC1530005s7LIZJ != null && (groupComponentRepo = (GroupComponentRepo) ScopeManager.LJFF(interfaceC1530005s7LIZJ, GroupComponentRepo.class)) != null) {
            return groupComponentRepo.checkGroupContainerType(i);
        }
        return false;
    }
}
