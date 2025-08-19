package X;

import com.bytedance.nita.api.INitaView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService;
import com.ss.android.ugc.aweme.homepage.cta.impl.TopCornerServiceImpl;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import java.util.List;

/* renamed from: X.14VX, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VX implements ITopCornerService {
    public static final C14VX LIZIZ = new C14VX();
    public final /* synthetic */ ITopCornerService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final List<Integer> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final INitaView LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final List<Integer> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.cta.api.ITopCornerService
    public final void LIZLLL(TopCornerLocation.Position position) {
        this.LIZ.LIZLLL(position);
    }

    public C14VX() {
        ITopCornerService iTopCornerServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopCornerService.class, false);
        if (serviceFromMap != null) {
            iTopCornerServiceLJ = (ITopCornerService) serviceFromMap;
        } else {
            iTopCornerServiceLJ = TopCornerServiceImpl.LJ();
        }
        this.LIZ = iTopCornerServiceLJ;
    }
}
