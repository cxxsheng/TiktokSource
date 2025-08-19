package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UUS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUS implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UUS) {
            return CheckNpe.checkEqual(((C0UUS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleUI2State:%s", LIZ());
    }

    public C0UUS() {
        this(false);
    }

    public C0UUS(boolean z) {
        this.a = z;
    }
}
