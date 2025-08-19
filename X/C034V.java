package X;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.IDuoshanPushService;
import com.ss.android.ugc.aweme.service.defaultimpl.DuoshanPushServiceDefaultImpl;

/* renamed from: X.034V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034V implements IDuoshanPushService {
    public static final C034V LIZIZ = new C034V();
    public final /* synthetic */ IDuoshanPushService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IDuoshanPushService
    public final void LIZ(Activity activity, C821750W5i c821750W5i) {
        this.LIZ.LIZ(activity, c821750W5i);
    }

    public C034V() {
        IDuoshanPushService iDuoshanPushServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanPushService.class, false);
        if (serviceFromMap != null) {
            iDuoshanPushServiceLIZIZ = (IDuoshanPushService) serviceFromMap;
        } else {
            iDuoshanPushServiceLIZIZ = DuoshanPushServiceDefaultImpl.LIZIZ();
        }
        this.LIZ = iDuoshanPushServiceLIZIZ;
    }
}
