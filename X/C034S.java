package X;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.IDuoshanLoginService;
import com.ss.android.ugc.aweme.service.defaultimpl.DuoshanLoginServiceDefaultmpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034S, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034S implements IDuoshanLoginService {
    public static final C034S LIZIZ = new C034S();
    public final /* synthetic */ IDuoshanLoginService LIZ;

    @Override // com.ss.android.ugc.aweme.service.IDuoshanLoginService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanLoginService
    public final void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LIZIZ(activity);
    }

    public C034S() {
        IDuoshanLoginService iDuoshanLoginServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuoshanLoginService.class, false);
        if (serviceFromMap != null) {
            iDuoshanLoginServiceLIZJ = (IDuoshanLoginService) serviceFromMap;
        } else {
            iDuoshanLoginServiceLIZJ = DuoshanLoginServiceDefaultmpl.LIZJ();
        }
        this.LIZ = iDuoshanLoginServiceLIZJ;
    }
}
