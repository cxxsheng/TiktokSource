package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi;
import com.ss.android.ugc.aweme.main.landing.newgenerallanding.GeneralBootLandingApiImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEO implements IGeneralBootLandingApi {
    public static final C1DEO LIZIZ = new C1DEO();
    public final /* synthetic */ IGeneralBootLandingApi LIZ;

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final void LIZ(C2203151B4k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final void LIZIZ(C2203151B4k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final C1DEZ LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.main.landing.IGeneralBootLandingApi
    public final List<C1DEZ> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    public C1DEO() {
        IGeneralBootLandingApi iGeneralBootLandingApiLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGeneralBootLandingApi.class, false);
        if (serviceFromMap != null) {
            iGeneralBootLandingApiLJ = (IGeneralBootLandingApi) serviceFromMap;
        } else {
            iGeneralBootLandingApiLJ = GeneralBootLandingApiImpl.LJ();
        }
        this.LIZ = iGeneralBootLandingApiLJ;
    }
}
