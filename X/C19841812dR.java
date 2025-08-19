package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService;
import com.ss.android.ugc.aweme.homepage.popview.service.DynamicPopViewServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19841812dR implements IDynamicPopViewService {
    public static final C19841812dR LIZIZ = new C19841812dR();
    public final /* synthetic */ IDynamicPopViewService LIZ;

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final InterfaceC19822612aL LJ(String componentId, CommonForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return this.LIZ.LJ(componentId, trigger);
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final InterfaceC19819512Zq LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    public C19841812dR() {
        IDynamicPopViewService iDynamicPopViewServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDynamicPopViewService.class, false);
        if (serviceFromMap != null) {
            iDynamicPopViewServiceLIZ = (IDynamicPopViewService) serviceFromMap;
        } else {
            iDynamicPopViewServiceLIZ = DynamicPopViewServiceImpl.LIZ();
        }
        this.LIZ = iDynamicPopViewServiceLIZ;
    }
}
