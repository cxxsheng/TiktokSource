package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777160UTv implements State {
    public final boolean a;

    public C777160UTv() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C777160UTv) {
            return CheckNpe.checkEqual(((C777160UTv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveTitleState:%s", LIZ());
    }

    public C777160UTv(int i) {
        this.a = false;
    }
}
