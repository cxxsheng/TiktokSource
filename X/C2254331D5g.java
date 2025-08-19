package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService;
import com.ss.android.ugc.aweme.pad_impl.business.dux.PadBusinessDuxServiceImpl;
import java.util.List;

/* renamed from: X.1D5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254331D5g implements IPadBusinessDuxService {
    public static final C2254331D5g LIZIZ = new C2254331D5g();
    public final /* synthetic */ IPadBusinessDuxService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final int LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.dux.IPadBusinessDuxService
    public final List<String> LJ() {
        return this.LIZ.LJ();
    }

    public C2254331D5g() {
        IPadBusinessDuxService iPadBusinessDuxServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessDuxService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessDuxServiceLJFF = (IPadBusinessDuxService) serviceFromMap;
        } else {
            iPadBusinessDuxServiceLJFF = PadBusinessDuxServiceImpl.LJFF();
        }
        this.LIZ = iPadBusinessDuxServiceLJFF;
    }
}
