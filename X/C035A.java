package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.IDuoshanTabService;
import com.ss.android.ugc.aweme.service.defaultimpl.DuoshanTabServiceDefaultImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;

/* renamed from: X.035A, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C035A implements IDuoshanTabService {
    public static final C035A LIZIZ = new C035A();
    public final /* synthetic */ IDuoshanTabService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IDuoshanTabService
    public final List<BaseComponent<ViewModel>> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanTabService
    public final boolean LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    public C035A() {
        IDuoshanTabService iDuoshanTabServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanTabService.class, false);
        if (serviceFromMap != null) {
            iDuoshanTabServiceLIZJ = (IDuoshanTabService) serviceFromMap;
        } else {
            iDuoshanTabServiceLIZJ = DuoshanTabServiceDefaultImpl.LIZJ();
        }
        this.LIZ = iDuoshanTabServiceLIZJ;
    }
}
