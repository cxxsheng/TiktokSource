package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899512mk {
    public final Aweme LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19899512mk) {
            return CheckNpe.checkEqual(((C19899512mk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadAdAwemeMeta:%s,%s", LIZ());
    }

    public C19899512mk(Aweme adAweme, long j) {
        Intrinsics.checkNotNullParameter(adAweme, "adAweme");
        this.LIZ = adAweme;
        this.LIZIZ = j;
    }
}
