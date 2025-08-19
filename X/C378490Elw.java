package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.localize.LocalizeToolServiceImpl;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService;
import java.util.List;

/* renamed from: X.0Elw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378490Elw implements ILocalizeToolService {
    public static final C378490Elw LIZIZ = new C378490Elw();
    public final /* synthetic */ ILocalizeToolService LIZ;

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final List<ILocalizeTableDefineService> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final InterfaceC378560Em3 LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeToolService
    public final InterfaceC379100Emv initService() {
        return this.LIZ.initService();
    }

    public C378490Elw() {
        ILocalizeToolService iLocalizeToolServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalizeToolService.class, false);
        if (serviceFromMap != null) {
            iLocalizeToolServiceLIZJ = (ILocalizeToolService) serviceFromMap;
        } else {
            iLocalizeToolServiceLIZJ = LocalizeToolServiceImpl.LIZJ();
        }
        this.LIZ = iLocalizeToolServiceLIZJ;
    }
}
