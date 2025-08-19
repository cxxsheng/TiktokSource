package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432410nGm {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public C1432410nGm() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1432410nGm) {
            return CheckNpe.checkEqual(((C1432410nGm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerPanelExtraInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1432410nGm(int i) {
        this("", CollectionsKt__CollectionsKt.emptyList(), "");
    }

    public C1432410nGm(String liveSearchTips, List<String> liveSearchRecommend, String liveRecommendTips) {
        Intrinsics.checkNotNullParameter(liveSearchTips, "liveSearchTips");
        Intrinsics.checkNotNullParameter(liveSearchRecommend, "liveSearchRecommend");
        Intrinsics.checkNotNullParameter(liveRecommendTips, "liveRecommendTips");
        this.LIZ = liveSearchTips;
        this.LIZIZ = liveSearchRecommend;
        this.LIZJ = liveRecommendTips;
    }
}
