package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1J, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E1J implements State {
    public final C714000Rsp a;
    public final boolean b;
    public final boolean c;

    public final Object[] LIZ() {
        return new Object[]{this.a, Boolean.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1E1J) {
            return CheckNpe.checkEqual(((C1E1J) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveExplainSubtitleState:%s,%s,%s", LIZ());
    }

    public C1E1J() {
        this(new C714000Rsp("", 2), false, false);
    }

    public C1E1J(C714000Rsp content, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = content;
        this.b = z;
        this.c = z2;
    }
}
