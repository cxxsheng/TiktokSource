package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AccountGoogleServiceDefaultImpl;
import com.ss.android.ugc.aweme.account.service.IAccountGoogleService;

/* renamed from: X.0V8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797210V8y implements IAccountGoogleService {
    public static final C797210V8y LIZIZ = new C797210V8y();
    public final /* synthetic */ IAccountGoogleService LIZ;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean enable() {
        return this.LIZ.enable();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountGoogleService
    public final boolean isReady() {
        return this.LIZ.isReady();
    }

    public C797210V8y() {
        IAccountGoogleService iAccountGoogleServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAccountGoogleService.class, false);
        if (serviceFromMap != null) {
            iAccountGoogleServiceLIZIZ = (IAccountGoogleService) serviceFromMap;
        } else {
            iAccountGoogleServiceLIZIZ = AccountGoogleServiceDefaultImpl.LIZIZ();
        }
        this.LIZ = iAccountGoogleServiceLIZIZ;
    }
}
