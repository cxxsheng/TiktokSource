package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777140UTt implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C777140UTt) {
            return CheckNpe.checkEqual(((C777140UTt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatLiveVideoState:%s", LIZ());
    }

    public C777140UTt() {
        this(false);
    }

    public C777140UTt(boolean z) {
        this.a = z;
    }
}
