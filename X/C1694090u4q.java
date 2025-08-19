package X;

import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694090u4q implements InterfaceC1693070u3C {
    public final SeriesViewModel LIZ;

    public C1694090u4q(SeriesViewModel seriesViewModel) {
        this.LIZ = seriesViewModel;
    }

    public final String LIZ(String str) {
        SeriesViewModel seriesViewModel = this.LIZ;
        if (seriesViewModel != null) {
            return seriesViewModel.Ll1(str);
        }
        return null;
    }

    public final int LIZLLL(String str) {
        SeriesViewModel seriesViewModel = this.LIZ;
        if (seriesViewModel == null || !Intrinsics.areEqual(str, seriesViewModel.B)) {
            return 0;
        }
        return seriesViewModel.L;
    }

    public final long LIZIZ(String str) {
        SeriesViewModel seriesViewModel = this.LIZ;
        if (seriesViewModel == null || !Intrinsics.areEqual(str, seriesViewModel.B)) {
            return 0L;
        }
        return seriesViewModel.p1;
    }

    public final long LIZJ(String str) {
        SeriesViewModel seriesViewModel = this.LIZ;
        if (seriesViewModel == null || !Intrinsics.areEqual(str, seriesViewModel.B)) {
            return 0L;
        }
        return seriesViewModel.f11642J;
    }
}
