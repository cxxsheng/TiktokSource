package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.services.eldermode.IElderModeBusinessService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.ElderModeBusinessService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import java.util.List;

/* renamed from: X.02dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C673602dH implements IElderModeBusinessService {
    public static final C673602dH LIZIZ = new C673602dH();
    public final /* synthetic */ IElderModeBusinessService LIZ;

    @Override // com.ss.android.ugc.aweme.compliance.api.services.eldermode.IElderModeBusinessService
    public final List<LegoComponent> LIZ() {
        return this.LIZ.LIZ();
    }

    public C673602dH() {
        IElderModeBusinessService iElderModeBusinessServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IElderModeBusinessService.class, false);
        if (serviceFromMap != null) {
            iElderModeBusinessServiceLIZIZ = (IElderModeBusinessService) serviceFromMap;
        } else {
            iElderModeBusinessServiceLIZIZ = ElderModeBusinessService.LIZIZ();
        }
        this.LIZ = iElderModeBusinessServiceLIZIZ;
    }
}
