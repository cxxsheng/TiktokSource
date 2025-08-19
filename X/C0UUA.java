package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UUA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUA implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UUA) {
            return CheckNpe.checkEqual(((C0UUA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatRtcStreamAudioState:%s", LIZ());
    }

    public C0UUA() {
        this(false);
    }

    public C0UUA(boolean z) {
        this.a = z;
    }
}
