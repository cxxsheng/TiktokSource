package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01d0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C417101d0 {
    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(0.0f), Float.valueOf(0.0f)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C417101d0) {
            return CheckNpe.checkEqual(((C417101d0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewNleImageRender$TranslateResult:%s,%s", LIZ());
    }
}
