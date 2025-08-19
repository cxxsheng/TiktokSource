package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService;
import com.ss.android.ugc.aweme.familiar.tab.framework.SocialTabFrameworkServiceImp;
import com.ss.android.ugc.aweme.familiar.tab.framework.config.SocialTabConfigBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1Y, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D1Y implements ISocialTabFrameworkService {
    public static final C1D1Y LIZIZ = new C1D1Y();
    public final /* synthetic */ ISocialTabFrameworkService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final InterfaceC2252981D0b LIZ(Class clazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.LIZ.LIZ(clazz, fragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final C1D11 LIZIZ(Function1<? super SocialTabConfigBuilder, Unit> builderBlock) {
        Intrinsics.checkNotNullParameter(builderBlock, "builderBlock");
        return this.LIZ.LIZIZ(builderBlock);
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final Fragment LIZJ(C1D11 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final InterfaceC2252991D0c LIZLLL(C2253121D0p socialTabContext, C1103490eiG apiFactory) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        Intrinsics.checkNotNullParameter(apiFactory, "apiFactory");
        return this.LIZ.LIZLLL(socialTabContext, apiFactory);
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.framework.ISocialTabFrameworkService
    public final <T extends Fragment> T LJ(String key, C1D11 config) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        return (T) this.LIZ.LJ(key, config);
    }

    public C1D1Y() {
        ISocialTabFrameworkService iSocialTabFrameworkServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISocialTabFrameworkService.class, false);
        if (serviceFromMap != null) {
            iSocialTabFrameworkServiceLJFF = (ISocialTabFrameworkService) serviceFromMap;
        } else {
            iSocialTabFrameworkServiceLJFF = SocialTabFrameworkServiceImp.LJFF();
        }
        this.LIZ = iSocialTabFrameworkServiceLJFF;
    }
}
