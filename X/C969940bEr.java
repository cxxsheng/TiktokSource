package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969940bEr implements State {
    public static final /* synthetic */ int b = 0;
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969940bEr) {
            return CheckNpe.checkEqual(((C969940bEr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareGroupState:%s", LIZ());
    }

    public C969940bEr() {
        this(false);
    }

    public C969940bEr(boolean z) {
        this.a = z;
    }
}
