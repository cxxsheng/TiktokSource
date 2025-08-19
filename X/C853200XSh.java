package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C853200XSh implements IMsgReachSideBarEntranceService {
    public static final /* synthetic */ C853200XSh LIZJ = new C853200XSh();
    public final /* synthetic */ IMsgReachSideBarEntranceService LIZIZ;

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C853210XSi LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZIZ(boolean z) {
        this.LIZIZ.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZJ(C1021510ca2 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LIZJ(data);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZLLL(String str) {
        this.LIZIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJ(C964800b6Z c964800b6Z) {
        this.LIZIZ.LJ(c964800b6Z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJFF(C853640XTz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJFF(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJI(InterfaceC1022260cbF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJI(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJII() {
        return this.LIZIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIIIZZ(int i) {
        this.LIZIZ.LJIIIIZZ(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIIZ() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIJ(int i) {
        this.LIZIZ.LJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIJJI() {
        return this.LIZIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final InterfaceC565180LzN LJIIL() {
        return this.LIZIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final boolean Y() {
        return this.LIZIZ.Y();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void c0() {
        this.LIZIZ.c0();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C0XGD d0() {
        return this.LIZIZ.d0();
    }

    public C853200XSh() {
        IMsgReachSideBarEntranceService iMsgReachSideBarEntranceServiceLJIILIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMsgReachSideBarEntranceService.class, false);
        if (serviceFromMap != null) {
            iMsgReachSideBarEntranceServiceLJIILIIL = (IMsgReachSideBarEntranceService) serviceFromMap;
        } else {
            iMsgReachSideBarEntranceServiceLJIILIIL = MsgReachSideBarEntranceServiceImpl.LJIILIIL();
        }
        this.LIZIZ = iMsgReachSideBarEntranceServiceLJIILIIL;
    }
}
