package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.popview.IPopViewService;
import com.ss.android.ugc.aweme.service.PopViewService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320800Cb5 implements IPopViewService {
    public static final C320800Cb5 LIZIZ = new C320800Cb5();
    public final /* synthetic */ IPopViewService LIZ;

    @Override // com.ss.android.ugc.aweme.popview.IPopViewService
    public final List<InterfaceC856580XcD> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.popview.IPopViewService
    public final void LIZIZ(C856570XcC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(listener);
    }

    public C320800Cb5() {
        IPopViewService iPopViewServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPopViewService.class, false);
        if (serviceFromMap != null) {
            iPopViewServiceLIZJ = (IPopViewService) serviceFromMap;
        } else {
            iPopViewServiceLIZJ = PopViewService.LIZJ();
        }
        this.LIZ = iPopViewServiceLIZJ;
    }
}
