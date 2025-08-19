package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService;
import com.ss.android.ugc.aweme.pad_impl.performance.PadEventDistributor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Urw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789890Urw implements IPadDistributeService {
    public static final C789890Urw LIZIZ = new C789890Urw();
    public final /* synthetic */ IPadDistributeService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService
    public final void LIZ(AbstractC786750Ums event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LIZ(event);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.performance.IPadDistributeService
    public final void init(Context context) {
        this.LIZ.init(context);
    }

    public C789890Urw() {
        IPadDistributeService iPadDistributeServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadDistributeService.class, false);
        if (serviceFromMap != null) {
            iPadDistributeServiceLIZIZ = (IPadDistributeService) serviceFromMap;
        } else {
            iPadDistributeServiceLIZIZ = PadEventDistributor.LIZIZ();
        }
        this.LIZ = iPadDistributeServiceLIZIZ;
    }
}
