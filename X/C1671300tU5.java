package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgConnectionServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671300tU5 implements IKeepBgConnectionService {
    public static final C1671300tU5 LIZIZ = new C1671300tU5();
    public final /* synthetic */ IKeepBgConnectionService LIZ;

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final void LIZ(boolean z) {
        this.LIZ.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService
    public final boolean LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    public C1671300tU5() {
        IKeepBgConnectionService iKeepBgConnectionServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IKeepBgConnectionService.class, false);
        if (serviceFromMap != null) {
            iKeepBgConnectionServiceLJ = (IKeepBgConnectionService) serviceFromMap;
        } else {
            iKeepBgConnectionServiceLJ = KeepBgConnectionServiceImpl.LJ();
        }
        this.LIZ = iKeepBgConnectionServiceLJ;
    }
}
