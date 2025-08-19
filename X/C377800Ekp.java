package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.localize.LocalizeSDKIntegrateServiceImpl;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService;

/* renamed from: X.0Ekp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377800Ekp implements ILocalizeSDKIntegrateService {
    public static final C377800Ekp LIZIZ = new C377800Ekp();
    public final /* synthetic */ ILocalizeSDKIntegrateService LIZ;

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final InterfaceC377900Ekz LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final Object LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final InterfaceC376600Eit LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    public C377800Ekp() {
        ILocalizeSDKIntegrateService iLocalizeSDKIntegrateServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalizeSDKIntegrateService.class, false);
        if (serviceFromMap != null) {
            iLocalizeSDKIntegrateServiceLJ = (ILocalizeSDKIntegrateService) serviceFromMap;
        } else {
            iLocalizeSDKIntegrateServiceLJ = LocalizeSDKIntegrateServiceImpl.LJ();
        }
        this.LIZ = iLocalizeSDKIntegrateServiceLJ;
    }
}
