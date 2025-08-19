package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService;
import com.ss.android.ugc.aweme.homepage.operation.impl.HomeOperationServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561660Lth implements IHomeOperationService {
    public static final C561660Lth LIZIZ = new C561660Lth();
    public final /* synthetic */ IHomeOperationService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZ(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZ(callback);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZIZ(InterfaceC561550LtW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void LIZJ(Map<String, ? extends List<C561610Ltc>> msgs) {
        Intrinsics.checkNotNullParameter(msgs, "msgs");
        this.LIZ.LIZJ(msgs);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final <T> T LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (T) this.LIZ.LIZLLL(name);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final void init() {
        this.LIZ.init();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.IHomeOperationService
    public final boolean LJ() {
        C561580LtZ listener = C561580LtZ.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LJ();
    }

    public C561660Lth() {
        IHomeOperationService iHomeOperationServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeOperationService.class, false);
        if (serviceFromMap != null) {
            iHomeOperationServiceLJFF = (IHomeOperationService) serviceFromMap;
        } else {
            iHomeOperationServiceLJFF = HomeOperationServiceImpl.LJFF();
        }
        this.LIZ = iHomeOperationServiceLJFF;
    }
}
