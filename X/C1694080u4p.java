package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService;
import com.ss.android.ugc.aweme.payment.service.PaidContentStatusMapService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694080u4p implements IPaidContentStatusMapService {
    public static final C1694080u4p LIZIZ = new C1694080u4p();
    public final /* synthetic */ IPaidContentStatusMapService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LIZLLL(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJFF(int i, String str, String str2, List<Integer> list) {
        this.LIZ.LJFF(i, str, str2, list);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJII(activity);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJIIIIZZ(String str, long j) {
        return this.LIZ.LJIIIIZZ(str, j);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
    public final void LJIIJ() {
        this.LIZ.LJIIJ();
    }

    public C1694080u4p() {
        IPaidContentStatusMapService iPaidContentStatusMapServiceLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaidContentStatusMapService.class, false);
        if (serviceFromMap != null) {
            iPaidContentStatusMapServiceLJIIJJI = (IPaidContentStatusMapService) serviceFromMap;
        } else {
            iPaidContentStatusMapServiceLJIIJJI = PaidContentStatusMapService.LJIIJJI();
        }
        this.LIZ = iPaidContentStatusMapServiceLJIIJJI == null ? new IPaidContentStatusMapService() { // from class: X.0Av9
            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LIZ(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LIZIZ(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LIZJ(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LIZLLL(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LJ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final void LJFF(int i, String str, String str2, List<Integer> list) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LJI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final void LJII(FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LJIIIIZZ(String str, long j) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaidContentStatusMapService
            public final void LJIIJ() {
            }
        } : iPaidContentStatusMapServiceLJIIJJI;
    }
}
