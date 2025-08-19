package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0umR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721120umR implements State {
    public static final /* synthetic */ int d = 0;
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721120umR) {
            return CheckNpe.checkEqual(((C1721120umR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatProfileState:%s,%s,%s", LIZ());
    }

    public C1721120umR() {
        this(false, false, false);
    }

    public C1721120umR(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
