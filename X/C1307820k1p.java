package X;

import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307820k1p {
    public final TeenAwemeListFragment LIZ;
    public final C1307800k1n LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1307820k1p) {
            return CheckNpe.checkEqual(((C1307820k1p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenProfileTabModel:%s,%s", LIZ());
    }

    public C1307820k1p(TeenAwemeListFragment fragment, C1307800k1n config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = fragment;
        this.LIZIZ = config;
    }
}
