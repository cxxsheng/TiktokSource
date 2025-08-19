package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865360yX5 implements State {
    public final String a;
    public final boolean b;

    public final Object[] LIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1865360yX5) {
            return CheckNpe.checkEqual(((C1865360yX5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionEnterpriseModeTitleState:%s,%s", LIZ());
    }

    public C1865360yX5(String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.a = title;
        this.b = z;
    }
}
