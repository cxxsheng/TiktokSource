package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15JX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15JX implements State {
    public final boolean a;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.a)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15JX) {
            return CheckNpe.checkEqual(((C15JX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabPushBannerStateV3:%s", LIZ());
    }

    public C15JX() {
        this(false);
    }

    public C15JX(boolean z) {
        this.a = z;
    }
}
