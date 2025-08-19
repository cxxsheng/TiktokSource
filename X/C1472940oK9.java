package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppBanner;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472940oK9 extends AbstractC1473030oKI {
    public final List<MiniAppBanner> LIZ;
    public final C0A66 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1472940oK9) {
            return CheckNpe.checkEqual(((C1472940oK9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerListUiState$Success:%s,%s", LIZ());
    }

    public C1472940oK9(List<MiniAppBanner> bannerList, C0A66 groupProperty) {
        Intrinsics.checkNotNullParameter(bannerList, "bannerList");
        Intrinsics.checkNotNullParameter(groupProperty, "groupProperty");
        this.LIZ = bannerList;
        this.LIZIZ = groupProperty;
    }
}
