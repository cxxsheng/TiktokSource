package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020920cZ5 {
    public final List<Aweme> LIZ;
    public final Bundle LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1020920cZ5) {
            return CheckNpe.checkEqual(((C1020920cZ5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedCacheResponse:%s,%s", LIZ());
    }

    public C1020920cZ5(Bundle extra, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = data;
        this.LIZIZ = extra;
    }
}
