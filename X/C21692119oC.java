package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.privacy.service.ISnapshotService;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.spi.SnapshotServiceImp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21692119oC implements ISnapshotService {
    public static final C21692119oC LIZIZ = new C21692119oC();
    public final /* synthetic */ ISnapshotService LIZ;

    @Override // com.ss.android.ugc.aweme.privacy.service.ISnapshotService
    public final void LIZ(SnapshotAction action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.LIZ(action, str);
    }

    public C21692119oC() {
        ISnapshotService iSnapshotServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISnapshotService.class, false);
        if (serviceFromMap != null) {
            iSnapshotServiceLIZIZ = (ISnapshotService) serviceFromMap;
        } else {
            iSnapshotServiceLIZIZ = SnapshotServiceImp.LIZIZ();
        }
        this.LIZ = iSnapshotServiceLIZIZ;
    }
}
