package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.homepage.operation.business.lottie.skin.TabBarSkinServiceImpl;
import com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312880k9z implements ITabBarSkinService {
    public static final C1312880k9z LIZIZ = new C1312880k9z();
    public final /* synthetic */ ITabBarSkinService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final InterfaceC20281814Hl LIZIZ(ConfigMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return this.LIZ.LIZIZ(mode);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final long LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final void LJ(InterfaceC20282114Ho interfaceC20282114Ho) {
        this.LIZ.LJ(interfaceC20282114Ho);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LJFF(boolean z, boolean z2) {
        return this.LIZ.LJFF(z, z2);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final void LJI(ConfigMode mode, C1312860k9x listener) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJI(mode, listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.skin.ITabBarSkinService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    public C1312880k9z() {
        ITabBarSkinService iTabBarSkinServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITabBarSkinService.class, false);
        if (serviceFromMap != null) {
            iTabBarSkinServiceLJIIIIZZ = (ITabBarSkinService) serviceFromMap;
        } else {
            iTabBarSkinServiceLJIIIIZZ = TabBarSkinServiceImpl.LJIIIIZZ();
        }
        this.LIZ = iTabBarSkinServiceLJIIIIZZ;
    }
}
