package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.moment3.db.AwemeDbService;
import com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* renamed from: X.035B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C035B implements IAwemeDbService {
    public static final C035B LIZIZ = new C035B();
    public final /* synthetic */ IAwemeDbService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService
    public final BaseComponent<ViewModel> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IAwemeDbService
    public final LegoTask LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public C035B() {
        IAwemeDbService iAwemeDbServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemeDbService.class, false);
        if (serviceFromMap != null) {
            iAwemeDbServiceLIZJ = (IAwemeDbService) serviceFromMap;
        } else {
            iAwemeDbServiceLIZJ = AwemeDbService.LIZJ();
        }
        this.LIZ = iAwemeDbServiceLIZJ;
    }
}
