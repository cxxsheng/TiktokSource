package X;

import com.ss.android.ugc.aweme.commercialize.feed.FeedAdComponentPreloadStage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522411Jj {
    public final FeedAdComponentPreloadStage LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19522411Jj) {
            return CheckNpe.checkEqual(((C19522411Jj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdComponentPreloadCondition:%s,%s", LIZ());
    }

    public C19522411Jj(FeedAdComponentPreloadStage stage, int i) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = stage;
        this.LIZIZ = i;
    }
}
