package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726830uve implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1726830uve) {
            return CheckNpe.checkEqual(((C1726830uve) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedirectTrafficTipsState:%s", LIZ());
    }

    public C1726830uve() {
        this(false);
    }

    public C1726830uve(boolean z) {
        this.a = z;
    }
}
