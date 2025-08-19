package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.intelligentpopup.IIntelligentPopupService;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114170ezU implements IIntelligentPopupService {
    public static final C1114170ezU LIZIZ = new C1114170ezU();
    public final /* synthetic */ IIntelligentPopupService LIZ;

    @Override // com.ss.android.ugc.aweme.intelligentpopup.IIntelligentPopupService
    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LIZ(key);
    }

    @Override // com.ss.android.ugc.aweme.intelligentpopup.IIntelligentPopupService
    public final void LIZIZ(String key, InterfaceC1114200ezX listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(key, listener);
    }

    public C1114170ezU() {
        IIntelligentPopupService iIntelligentPopupServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIntelligentPopupService.class, false);
        if (serviceFromMap != null) {
            iIntelligentPopupServiceLIZJ = (IIntelligentPopupService) serviceFromMap;
        } else {
            iIntelligentPopupServiceLIZJ = IntelligentPopupServiceImpl.LIZJ();
        }
        this.LIZ = iIntelligentPopupServiceLIZJ;
    }
}
