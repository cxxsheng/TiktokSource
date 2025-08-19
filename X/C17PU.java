package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PU, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PU {
    public final FragmentActivity LIZ;

    public C17PU(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    public final Single<Boolean> LIZ(RevVcdAuthorizationSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        FragmentActivity fragmentActivity = this.LIZ;
        if (fragmentActivity != null && c17o1.Qy(fragmentActivity)) {
            Single<Boolean> singleJust = Single.just(Boolean.valueOf(!c17pt.Sb1(this.LIZ, source)));
            Intrinsics.checkNotNull(singleJust);
            return singleJust;
        }
        FragmentActivity fragmentActivity2 = this.LIZ;
        if (fragmentActivity2 == null) {
            Single<Boolean> singleJust2 = Single.just(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(singleJust2, "just(...)");
            return singleJust2;
        }
        return c17pt.U90(fragmentActivity2, source);
    }
}
