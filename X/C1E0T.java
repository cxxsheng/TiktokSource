package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E0T, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E0T implements State {
    public final String a;
    public final boolean b;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1E0T) {
            return CheckNpe.checkEqual(((C1E0T) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveSubtitleState:%s,%s", LIZIZ());
    }

    public C1E0T() {
        this("", false);
    }

    public C1E0T(String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = content;
        this.b = z;
    }

    public static C1E0T LIZ(C1E0T c1e0t, String content, boolean z, int i) {
        if ((i & 1) != 0) {
            content = c1e0t.a;
        }
        if ((i & 2) != 0) {
            z = c1e0t.b;
        }
        c1e0t.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return new C1E0T(content, z);
    }
}
