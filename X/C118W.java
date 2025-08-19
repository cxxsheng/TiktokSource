package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.mate.obd.service.IMateObdService;
import com.ss.android.ugc.aweme.mate.obd.service.MateObdServiceImpl;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118W, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C118W implements IMateObdService {
    public static final C118W LIZIZ = new C118W();
    public final /* synthetic */ IMateObdService LIZ;

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final void LIZ(Context context, C118V config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LIZ(context, config);
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LIZJ(FragmentManager fm, String str, String str2) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        return this.LIZ.LIZJ(fm, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final DialogFragment LIZLLL(Fragment fragment, Function0<Unit> doOnShow, Function0<Unit> doOnDone) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(doOnShow, "doOnShow");
        Intrinsics.checkNotNullParameter(doOnDone, "doOnDone");
        return this.LIZ.LIZLLL(fragment, doOnShow, doOnDone);
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJIIIIZZ(Fragment fragment, Function0 doOnDone) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(doOnDone, "doOnDone");
        return this.LIZ.LJIIIIZZ(fragment, doOnDone);
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final Observable<Boolean> LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.mate.obd.service.IMateObdService
    public final boolean isObdRunningInFamiliarTab() {
        return this.LIZ.isObdRunningInFamiliarTab();
    }

    public C118W() {
        IMateObdService iMateObdServiceLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMateObdService.class, false);
        if (serviceFromMap != null) {
            iMateObdServiceLJIIJJI = (IMateObdService) serviceFromMap;
        } else {
            iMateObdServiceLJIIJJI = MateObdServiceImpl.LJIIJJI();
        }
        this.LIZ = iMateObdServiceLJIIJJI;
    }
}
