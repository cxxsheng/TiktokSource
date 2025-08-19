package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.errorhandler.HPErrorHandlerService;
import com.ss.android.ugc.aweme.errorhandler.IHPErrorHandlerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790990Uti implements IHPErrorHandlerService {
    public static final C790990Uti LIZIZ = new C790990Uti();
    public final /* synthetic */ IHPErrorHandlerService LIZ;

    @Override // com.ss.android.ugc.aweme.errorhandler.IHPErrorHandlerService
    public final InterfaceC790980Uth LIZ(C2309591FLu config, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LIZ(config, lifecycleOwner);
    }

    @Override // com.ss.android.ugc.aweme.errorhandler.IHPErrorHandlerService
    public final void LIZIZ(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ.LIZIZ(sceneId);
    }

    public C790990Uti() {
        IHPErrorHandlerService iHPErrorHandlerServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHPErrorHandlerService.class, false);
        if (serviceFromMap != null) {
            iHPErrorHandlerServiceLIZJ = (IHPErrorHandlerService) serviceFromMap;
        } else {
            iHPErrorHandlerServiceLIZJ = HPErrorHandlerService.LIZJ();
        }
        this.LIZ = iHPErrorHandlerServiceLIZJ;
    }
}
