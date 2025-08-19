package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchEasterEggConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880450YZc {
    public final SearchEasterEggConfig LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenSearchEasterEggEvent:%s", this.LIZ);
    }

    public C880450YZc(SearchEasterEggConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C880450YZc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C880450YZc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
