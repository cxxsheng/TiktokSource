package X;

import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.TeenGeckoLottieModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309510k4Y {
    public final TeenGeckoLottieModel LIZ;
    public final TeenGeckoLottieModel LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1309510k4Y) {
            return CheckNpe.checkEqual(((C1309510k4Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenActionLottieModel:%s,%s", LIZ());
    }

    public C1309510k4Y(TeenGeckoLottieModel selectGeckoLottie, TeenGeckoLottieModel unSelectGeckoLottie) {
        Intrinsics.checkNotNullParameter(selectGeckoLottie, "selectGeckoLottie");
        Intrinsics.checkNotNullParameter(unSelectGeckoLottie, "unSelectGeckoLottie");
        this.LIZ = selectGeckoLottie;
        this.LIZIZ = unSelectGeckoLottie;
    }
}
