package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService;
import com.ss.android.ugc.aweme.interaction.profilevisitor.ProfileVisitorServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.119o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194969119o implements IProfileVisitorService {
    public static final C194969119o LIZIZ = new C194969119o();
    public final /* synthetic */ IProfileVisitorService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZJ(User user) {
        return this.LIZ.LIZJ(user);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZLLL(Bundle bundle) {
        return this.LIZ.LIZLLL(bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LJ(Activity activity) {
        return this.LIZ.LJ(activity);
    }

    public C194969119o() {
        IProfileVisitorService iProfileVisitorServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileVisitorService.class, false);
        if (serviceFromMap != null) {
            iProfileVisitorServiceLJFF = (IProfileVisitorService) serviceFromMap;
        } else {
            iProfileVisitorServiceLJFF = ProfileVisitorServiceImpl.LJFF();
        }
        this.LIZ = iProfileVisitorServiceLJFF;
    }
}
