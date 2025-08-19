package X;

import bolts.Task;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.forward.service.ForwardServiceImpl;
import com.ss.android.ugc.aweme.forward.service.IForwardPlayContinueService;
import com.ss.android.ugc.aweme.forward.service.IForwardService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093580eSH implements IForwardService {
    public static final C1093580eSH LIZIZ = new C1093580eSH();
    public final /* synthetic */ IForwardService LIZ;

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC763270Tq6 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1673860tYD LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1067360dlz LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final IForwardPlayContinueService LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final Task LJ(int i, String str, long j, String str2, long j2) {
        return this.LIZ.LJ(i, str, j, str2, j2);
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1067380dm1 LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC887950Yli LJI(InterfaceC1073240dvT view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.LIZ.LJI(view);
    }

    @Override // com.ss.android.ugc.aweme.forward.service.IForwardService
    public final InterfaceC1084320eDL getCommonService() {
        return this.LIZ.getCommonService();
    }

    public C1093580eSH() {
        IForwardService forwardServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IForwardService.class, false);
        if (serviceFromMap != null) {
            forwardServiceImpl = (IForwardService) serviceFromMap;
        } else {
            forwardServiceImpl = new ForwardServiceImpl();
        }
        this.LIZ = forwardServiceImpl;
    }
}
