package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905512ni {
    public static final /* synthetic */ int LIZJ = 0;
    public final Object LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19905512ni) {
            return CheckNpe.checkEqual(((C19905512ni) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartUserProfileProducerImpl$UserProfileData:%s,%s", LIZ());
    }

    public C19905512ni(Object value, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        this.LIZIZ = j;
    }
}
