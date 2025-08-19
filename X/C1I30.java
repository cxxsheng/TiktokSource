package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I30, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I30 implements IMomentPageShareAnimService {
    public static final C1I30 LIZIZ = new C1I30();
    public final /* synthetic */ IMomentPageShareAnimService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZ(C2381141I2z skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        this.LIZ.LIZ(skyline);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZIZ(C2381141I2z skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        this.LIZ.LIZIZ(skyline);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final Bundle LIZLLL(FragmentActivity activity, View view, View view2, boolean z, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZLLL(activity, view, view2, z, i);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJ(InterfaceC2381131I2y callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJ(callback);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final void LJII(InterfaceC2381091I2u view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJII(view);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    public C1I30() {
        IMomentPageShareAnimService iMomentPageShareAnimServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMomentPageShareAnimService.class, false);
        if (serviceFromMap != null) {
            iMomentPageShareAnimServiceLJIIIIZZ = (IMomentPageShareAnimService) serviceFromMap;
        } else {
            iMomentPageShareAnimServiceLJIIIIZZ = MomentPageShareAnimServiceImp.LJIIIIZZ();
        }
        this.LIZ = iMomentPageShareAnimServiceLJIIIIZZ;
    }
}
