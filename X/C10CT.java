package X;

import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadImageMonitorServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CT implements IPadImageMonitorService {
    public static final C10CT LIZIZ = new C10CT();
    public final /* synthetic */ IPadImageMonitorService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.LIZ(obj, key);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.mob.IPadImageMonitorService
    public void onCoverEvent(Object obj, Uri uri, Integer num, Integer num2, int i, boolean z, String str) {
        this.LIZ.onCoverEvent(obj, uri, num, num2, i, z, str);
    }

    public C10CT() {
        IPadImageMonitorService iPadImageMonitorServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadImageMonitorService.class, false);
        if (serviceFromMap != null) {
            iPadImageMonitorServiceLIZIZ = (IPadImageMonitorService) serviceFromMap;
        } else {
            iPadImageMonitorServiceLIZIZ = PadImageMonitorServiceImpl.LIZIZ();
        }
        this.LIZ = iPadImageMonitorServiceLIZIZ;
    }
}
