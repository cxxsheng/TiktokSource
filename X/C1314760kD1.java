package X;

import com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeLockServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314760kD1 implements ITeenTimeLockService {
    public static final C1314760kD1 LIZIZ = new C1314760kD1();
    public final /* synthetic */ ITeenTimeLockService LIZ = TeenTimeLockServiceImpl.LJII();

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZ(InterfaceC1314900kDF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final InterfaceC1277160jEN LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZJ(InterfaceC1277160jEN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZLLL(InterfaceC1277160jEN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZLLL(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LJFF(InterfaceC1314900kDF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJFF(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean isExemptionPayTimeLock() {
        return this.LIZ.isExemptionPayTimeLock();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void setBlockTimeLockPageShow(boolean z) {
        this.LIZ.setBlockTimeLockPageShow(z);
    }
}
