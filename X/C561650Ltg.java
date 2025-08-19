package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService;
import com.ss.android.ugc.aweme.homepage.operation.impl.HomeOperationSyncMsgServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561650Ltg implements IHomeOperationSyncMsgService {
    public static final C561650Ltg LIZIZ = new C561650Ltg();
    public final /* synthetic */ IHomeOperationSyncMsgService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final long LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final Map<String, List<C561610Ltc>> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final Map<String, List<C561610Ltc>> LIZJ(long j) {
        return this.LIZ.LIZJ(j);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationSyncMsgService
    public final void LIZLLL(String dataStr) {
        Intrinsics.checkNotNullParameter(dataStr, "dataStr");
        this.LIZ.LIZLLL(dataStr);
    }

    public C561650Ltg() {
        IHomeOperationSyncMsgService iHomeOperationSyncMsgServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeOperationSyncMsgService.class, false);
        if (serviceFromMap != null) {
            iHomeOperationSyncMsgServiceLJ = (IHomeOperationSyncMsgService) serviceFromMap;
        } else {
            iHomeOperationSyncMsgServiceLJ = HomeOperationSyncMsgServiceImpl.LJ();
        }
        this.LIZ = iHomeOperationSyncMsgServiceLJ;
    }
}
