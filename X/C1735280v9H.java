package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0v9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735280v9H implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1735280v9H) {
            return CheckNpe.checkEqual(((C1735280v9H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoEmojiState:%s", LIZ());
    }

    public C1735280v9H() {
        this(false);
    }

    public C1735280v9H(boolean z) {
        this.a = z;
    }
}
