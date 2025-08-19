package X;

import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032J, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032J {
    public final List<PlayletCinemaCardFeedStruct> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C032J) {
            return CheckNpe.checkEqual(((C032J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletTabInsertSeriesEvent:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C032J(List<? extends PlayletCinemaCardFeedStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
