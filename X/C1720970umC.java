package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720970umC implements State {
    public final String a;
    public final int b;
    public final boolean c;

    public C1720970umC() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1720970umC) {
            return CheckNpe.checkEqual(((C1720970umC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatTitleState:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1720970umC(String str, int i) {
        this((i & 1) != 0 ? "" : str, 0, false);
    }

    public C1720970umC(String name, int i, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
        this.b = i;
        this.c = z;
    }
}
