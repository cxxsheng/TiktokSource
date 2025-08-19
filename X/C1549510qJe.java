package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AdLandPageDependProviderImpl;
import com.ss.android.ugc.aweme.ad.depend.IAdLandPageDependProvider;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPageDependConfig;
import com.ss.android.ugc.aweme.commercialize.depend.AdLandPageDependConfigImpl;

/* renamed from: X.0qJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549510qJe {
    public final C1549530qJg LIZ = new AbstractC1549540qJh<InterfaceC1549190qJ8>() { // from class: X.0qJg
        @Override // X.AbstractC1549540qJh
        public final InterfaceC1549190qJ8 LIZIZ() {
            IAdLandPageDependProvider adLandPageDependProviderImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandPageDependProvider.class, false);
            if (serviceFromMap != null) {
                adLandPageDependProviderImpl = (IAdLandPageDependProvider) serviceFromMap;
            } else {
                adLandPageDependProviderImpl = new AdLandPageDependProviderImpl();
            }
            return adLandPageDependProviderImpl.LIZ();
        }
    };
    public final C1549500qJd LIZIZ = new AbstractC1549540qJh<InterfaceC1549070qIw>() { // from class: X.0qJd
        @Override // X.AbstractC1549540qJh
        public final InterfaceC1549070qIw LIZIZ() {
            IAdLandPageDependConfig adLandPageDependConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandPageDependConfig.class, false);
            if (serviceFromMap != null) {
                adLandPageDependConfigImpl = (IAdLandPageDependConfig) serviceFromMap;
            } else {
                adLandPageDependConfigImpl = new AdLandPageDependConfigImpl();
            }
            return adLandPageDependConfigImpl.LIZ();
        }
    };
    public final C1549520qJf LIZJ = new AbstractC1549540qJh<InterfaceC1545710qDW>() { // from class: X.0qJf
        @Override // X.AbstractC1549540qJh
        public final InterfaceC1545710qDW LIZIZ() {
            IAdLandPageDependConfig adLandPageDependConfigImpl;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandPageDependConfig.class, false);
            if (serviceFromMap != null) {
                adLandPageDependConfigImpl = (IAdLandPageDependConfig) serviceFromMap;
            } else {
                adLandPageDependConfigImpl = new AdLandPageDependConfigImpl();
            }
            return adLandPageDependConfigImpl.LIZIZ();
        }
    };

    public final InterfaceC1549190qJ8 LIZ() {
        return LIZ();
    }

    public final InterfaceC1545710qDW LIZIZ() {
        return LIZ();
    }

    public final InterfaceC1549070qIw LIZJ() {
        return LIZ();
    }
}
